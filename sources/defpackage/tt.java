package defpackage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class tt implements fkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void a(Object obj) {
        Uri uri;
        String str;
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        boolean z;
        Object[] objArr;
        int M;
        int M2;
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
        TLRPC.User X1;
        TLRPC.Document document;
        String str2 = null;
        TLObject tLObject = null;
        boolean z2 = true;
        Object[] objArr2 = null;
        boolean z3 = false;
        int i3 = 0;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    pl.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i4 = 0;
                    for (int i5 = 0; i5 < uRLSpanArr.length; i5++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i5]), length);
                        i4 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i5]), i4);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i4 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = l11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    fb.b(activity, str3);
                    lw0 webView = mVar.getWebView();
                    String str4 = s2a.a().b;
                    if (str4 != null) {
                        str2 = str4 + URLEncoder.encode(str3);
                    }
                    webView.loadUrl(str2);
                    return;
                }
                return;
            case 1:
                o oVar2 = (o) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Boolean bool = (Boolean) obj;
                kh7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    kh7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new lt(oVar2, (byte) 5);
                    return;
                }
            case 2:
                tz tzVar = (tz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tzVar.getContext(), (hvb) this.d, tzVar.c2, (List) obj).show();
                return;
            case 3:
                e00 e00Var = (e00) this.b;
                hvb hvbVar = (hvb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (e00Var.d2 != null) {
                    new p5(e00Var.getContext(), hvbVar, e00Var.d2, list).show();
                    e00Var.dismiss();
                    return;
                }
                return;
            case 4:
                g30 g30Var = (g30) this.b;
                qd qdVar = (qd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    qdVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = kh7.s1(g30Var.a).j1(nic.h(g30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_messages_uploadMedia, new yl(g30Var, qdVar, (byte) 1));
                return;
            case 5:
                pw0 pw0Var = (pw0) this.b;
                String str7 = (String) this.c;
                nw0 nw0Var = (nw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (bool2.booleanValue()) {
                        if (TextUtils.isEmpty(str7)) {
                            str = "removed";
                        } else {
                            str = "updated";
                        }
                    } else {
                        str = "failed";
                    }
                    jSONObject.put("status", str);
                    pw0Var.u(nw0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 6:
                xh1 xh1Var = (xh1) this.b;
                fkc fkcVar = (fkc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                xh1Var.m = z2;
                xh1Var.a(tL_premium_myBoosts);
                fkcVar.a(xh1Var);
                return;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                z87 z87Var = (z87) this.c;
                e97 e97Var = (e97) this.d;
                Long l = (Long) obj;
                if (z87Var != null) {
                    ArrayList arrayList2 = z87Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!bw1Var.getSendMessagesHelper().j0(l.longValue(), (e97) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && bw1Var.g4 == 0) {
                        bw1Var.da(false);
                        return;
                    }
                    return;
                } else if (bw1Var.getSendMessagesHelper().j0(l.longValue(), e97Var, false)) {
                    bw1Var.Hd(false);
                    if (bw1Var.g4 == 0) {
                        bw1Var.da(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                bw1 bw1Var2 = (bw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (bw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", ix2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = bw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ?? obj2 = new Object();
                                obj2.a = split[2];
                                String str9 = split[0];
                                obj2.c = str9;
                                obj2.d = split[1];
                                List list2 = (List) hashMap.get(str9);
                                if (list2 == null) {
                                    String str10 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str10, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(obj2);
                            } else {
                                bufferedReader.close();
                                String str11 = f.phone;
                                int i7 = 4;
                                while (true) {
                                    if (i7 >= 1) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i7));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((d03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = wx6.o("+", str12, str8);
                                            objArr2 = 1;
                                        } else {
                                            i7--;
                                        }
                                    }
                                }
                                if (objArr2 == null) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str8.startsWith("0")) {
                                        str8 = str8.substring(1);
                                    }
                                    str8 = wx6.o("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    bw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((bw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                lv1 lv1Var = (lv1) this.b;
                ld2 ld2Var = (ld2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((qd) this.c).b(200L);
                if (lv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(lv1Var.a.getMessagesController().n4.a3.f)) {
                    z = true;
                } else {
                    z = false;
                }
                if ((contentsettings == null || !contentsettings.sensitive_can_change) && z) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(lv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ii2 ii2Var = new ii2(1, lv1Var.a.getResourceProvider(), lv1Var.a.getParentActivity());
                    ii2Var.setBackground(lvb.L0(false));
                    ii2Var.e(ag6.M0(2131748225, null), "", zArr[0], false, false);
                    if (ag6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (ag6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ii2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ii2Var, j0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ii2Var.setOnClickListener(new le(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lv1Var.a.getResourceProvider(), lv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131748216, null);
                if (objArr != null) {
                    i = 2131748218;
                } else {
                    i = 2131748219;
                }
                alertDialog$Builder.a.U = ag6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748217;
                } else {
                    i2 = 2131752562;
                }
                alertDialog$Builder.g(ag6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(ag6.M0(2131748224, null), new ag(lv1Var, ld2Var, zArr, z, contentsettings));
                }
                lv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                lv1 lv1Var2 = (lv1) this.b;
                e97 e97Var2 = (e97) this.c;
                vu1 vu1Var = (vu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    bw1 bw1Var3 = lv1Var2.a;
                    int D0 = e97Var2.D0();
                    TLRPC.MessageMedia o1 = e97.o1(e97Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(lv1Var2, e97Var2, (byte) 25);
                    int i8 = xxa.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = kh7.s1(bw1Var3.getCurrentAccount()).o5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        b31 b31Var = new b31(bw1Var3.getContext(), bw1Var3.getResourceProvider());
                        b31Var.a.setScaleX(1.25f);
                        b31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            b31Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            b31Var.a.setImageResource(2131231062);
                        } else {
                            x89 x89Var = b31Var.a;
                            if (D0 == 3) {
                                x89Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                x89Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                x89Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                x89Var.setImageResource(2131231066);
                            } else {
                                x89Var.setScaleX(0.8f);
                                b31Var.a.setScaleY(0.8f);
                                b31Var.a.setImageDrawable(ux3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131744834, null));
                        spannableStringBuilder2.append((CharSequence) t6b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) y51.b(ag6.M0(2131744832, null), new r3a(bw1Var3, y0Var, (byte) 27), bw1Var3.getResourceProvider(), null));
                        pl.D2(b31Var.b);
                        x51 x51Var = new x51(bw1Var3.getContext());
                        b31Var.b = x51Var;
                        x51Var.setSingleLine();
                        b31Var.b.setTypeface(Typeface.SANS_SERIF);
                        b31Var.b.setTextSize(1, 15.0f);
                        b31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        b31Var.b.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                        b31Var.addView(b31Var.b, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        b31Var.b.setText(t6b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        jwb.G(b31Var.b, lvb.xj, bw1Var3.getResourceProvider());
                        b31Var.setTextColor(lvb.v0(lvb.yj, bw1Var3.getResourceProvider()));
                        b31Var.b.setSingleLine(false);
                        b31Var.b.setMaxLines(2);
                        s31 s31Var = new s31(bw1Var3.getResourceProvider(), bw1Var3.getContext(), true);
                        s31Var.e(ag6.M0(2131744833, null));
                        s31Var.b = new uxa(y0Var, j, (byte) 0);
                        b31Var.setButton(s31Var);
                        c41.b0(bw1Var3).b(b31Var, 2750).j();
                        return;
                    }
                    return;
                }
                vu1Var.run();
                return;
            case 12:
                o82 o82Var = (o82) this.b;
                bw1 bw1Var4 = (bw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (bw1Var4.W7()) {
                    rj.J(bw1Var4.getParentActivity(), bw1Var4.a(), new qe(o82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                o82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                o82Var.d.W(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((rl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                rl3 rl3Var = (rl3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((qd) this.c).q(150L);
                Boolean bool6 = rl3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    rl3Var.getMessagesController().k(l3.longValue(), rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I)), null, rl3Var, false, runnable, new be(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 15:
                r34 r34Var = (r34) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i3 < size) {
                    Object obj3 = arrayList6.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = sw6.d0(r34Var.a.G.d1).m0(sw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new l34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 16:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((qa4) this.b).b.put(((pa4) this.c).b, tL_factCheck);
                ((e97) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.b(new dp1((ag4) this.b, (String) this.c, (String) this.d, (ycb) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                yjc yjcVar = (yjc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    yjcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                yjcVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (fkc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                i75 i75Var = (i75) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    i75Var.h(walletstakinginfo);
                } else {
                    i75Var.m();
                    i75Var.g(true);
                }
                cVar3.M();
                return;
            case 21:
                b95 b95Var = (b95) this.b;
                b95Var.getClass();
                pl.e3(new dp1(b95Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (a82) this.d, (byte) 27));
                return;
            case 22:
                b95 b95Var2 = (b95) this.b;
                x85 x85Var = (x85) this.c;
                y82 y82Var = (y82) this.d;
                String str14 = (String) obj;
                b95Var2.getClass();
                x85Var.p = (x85Var.n || b95Var2.i(x85Var) || !b95Var2.A(x85Var) || str14 != null) ? false : false;
                y82Var.a(null, str14);
                return;
            case 23:
                b95 b95Var3 = (b95) this.b;
                x85 x85Var2 = (x85) this.c;
                fkc fkcVar2 = (fkc) this.d;
                String str15 = (String) obj;
                x85Var2.m = false;
                if (x85Var2.r == null && b95Var3.g == x85Var2) {
                    b95Var3.g = null;
                }
                fkcVar2.a(str15);
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                k11 k11Var = (k11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (k11Var != null) {
                    k11Var.b();
                }
                if (l4 != null) {
                    tLObject = kh7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof bw1)) {
                        ((bw1) Q).Rb();
                        return;
                    }
                    return;
                }
                new q15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 25:
                u86 u86Var = (u86) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((ve6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    u86Var.S1.boosts++;
                    if (u86Var.Y1 == 32 && (N0 = kh7.s1(u86Var.a).N0(-u86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    u86Var.f1();
                    u86Var.l1(tL_premium_boostsStatus, u86Var.V1);
                    xh1 xh1Var2 = u86Var.T1;
                    if (u86Var.S1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    xh1Var2.m = z3;
                    xh1Var2.l = true;
                    xh1Var2.a(tL_premium_myBoosts2);
                    u86Var.h1();
                    return;
                }
                return;
            case 26:
                na6 na6Var = (na6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                ia5 ia5Var = (ia5) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = kh7.s1(na6Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    na6Var.c();
                    wub.y(null, 2131747812, na6.d(), null);
                    return;
                }
                ia5Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                mv6 mv6Var = (mv6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    mv6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 28:
                String str17 = (String) this.b;
                bf0 bf0Var = (bf0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = ux3.j(str17, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((sx3) j2.get(i9)).c = ux3.c(((sx3) j2.get(i9)).c.toString());
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i10);
                            int size2 = j2.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = j2.get(i11);
                                i11++;
                                sx3 sx3Var = (sx3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(ux3.c(tL_messages_stickerSet.packs.get(i12).emoticon), sx3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        bf0Var.q(lr5.b(document), str18, nr3.f(document, lvb.m6, 0.2f, null), document);
                        bf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                qd7 qd7Var = (qd7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    pl.e3(qd7Var);
                    return;
                }
                return;
        }
    }
}
