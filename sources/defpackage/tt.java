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
public final class tt implements qic {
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
                    String str4 = m1a.a().b;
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
                ah7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    ah7.s1(oVar2.Y).m(str6, true);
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
                new p5(tzVar.getContext(), (stb) this.d, tzVar.c2, (List) obj).show();
                return;
            case 3:
                e00 e00Var = (e00) this.b;
                stb stbVar = (stb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (e00Var.d2 != null) {
                    new p5(e00Var.getContext(), stbVar, e00Var.d2, list).show();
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
                tL_messages_uploadMedia.peer = ah7.s1(g30Var.a).j1(ygc.h(g30Var.a).e());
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
                    ve4.g(e, true);
                    return;
                }
            case 6:
                yh1 yh1Var = (yh1) this.b;
                qic qicVar = (qic) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                yh1Var.m = z2;
                yh1Var.a(tL_premium_myBoosts);
                qicVar.a(yh1Var);
                return;
            case 7:
                cw1 cw1Var = (cw1) this.b;
                p87 p87Var = (p87) this.c;
                u87 u87Var = (u87) this.d;
                Long l = (Long) obj;
                if (p87Var != null) {
                    ArrayList arrayList2 = p87Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!cw1Var.getSendMessagesHelper().j0(l.longValue(), (u87) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && cw1Var.g4 == 0) {
                        cw1Var.da(false);
                        return;
                    }
                    return;
                } else if (cw1Var.getSendMessagesHelper().j0(l.longValue(), u87Var, false)) {
                    cw1Var.Gd(false);
                    if (cw1Var.g4 == 0) {
                        cw1Var.da(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                cw1 cw1Var2 = (cw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (cw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", jx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = cw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            ve4.g(e2, true);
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
                                            String str12 = ((e03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = en4.x("+", str12, str8);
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
                                    str8 = en4.x("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    cw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((cw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                mv1 mv1Var = (mv1) this.b;
                md2 md2Var = (md2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((qd) this.c).b(200L);
                if (mv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(mv1Var.a.getMessagesController().n4.Z2.f)) {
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
                FrameLayout frameLayout = new FrameLayout(mv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ji2 ji2Var = new ji2(1, mv1Var.a.getResourceProvider(), mv1Var.a.getParentActivity());
                    ji2Var.setBackground(wtb.L0(false));
                    ji2Var.e(qf6.M0(2131748225, null), "", zArr[0], false, false);
                    if (qf6.a0) {
                        M = pl.M(16.0f);
                    } else {
                        M = pl.M(8.0f);
                    }
                    if (qf6.a0) {
                        M2 = pl.M(8.0f);
                    } else {
                        M2 = pl.M(16.0f);
                    }
                    ji2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ji2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ji2Var.setOnClickListener(new le(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mv1Var.a.getResourceProvider(), mv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131748216, null);
                if (objArr != null) {
                    i = 2131748218;
                } else {
                    i = 2131748219;
                }
                alertDialog$Builder.a.U = qf6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748217;
                } else {
                    i2 = 2131752562;
                }
                alertDialog$Builder.g(qf6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(qf6.M0(2131748224, null), new ag(mv1Var, md2Var, zArr, z, contentsettings));
                }
                mv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                mv1 mv1Var2 = (mv1) this.b;
                u87 u87Var2 = (u87) this.c;
                wu1 wu1Var = (wu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    cw1 cw1Var3 = mv1Var2.a;
                    int D0 = u87Var2.D0();
                    TLRPC.MessageMedia o1 = u87.o1(u87Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(mv1Var2, u87Var2, (byte) 25);
                    int i8 = kwa.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ah7.s1(cw1Var3.getCurrentAccount()).o5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        b31 b31Var = new b31(cw1Var3.getContext(), cw1Var3.getResourceProvider());
                        b31Var.a.setScaleX(1.25f);
                        b31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            b31Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            b31Var.a.setImageResource(2131231062);
                        } else {
                            o79 o79Var = b31Var.a;
                            if (D0 == 3) {
                                o79Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                o79Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                o79Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                o79Var.setImageResource(2131231066);
                            } else {
                                o79Var.setScaleX(0.8f);
                                b31Var.a.setScaleY(0.8f);
                                b31Var.a.setImageDrawable(tx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131744876, null));
                        spannableStringBuilder2.append((CharSequence) f5b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) y51.b(qf6.M0(2131744874, null), new kca(cw1Var3, y0Var, (byte) 16), cw1Var3.getResourceProvider(), null));
                        pl.D2(b31Var.b);
                        x51 x51Var = new x51(cw1Var3.getContext());
                        b31Var.b = x51Var;
                        x51Var.setSingleLine();
                        b31Var.b.setTypeface(Typeface.SANS_SERIF);
                        b31Var.b.setTextSize(1, 15.0f);
                        b31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        b31Var.b.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                        b31Var.addView(b31Var.b, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        b31Var.b.setText(f5b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        uub.G(b31Var.b, wtb.xj, cw1Var3.getResourceProvider());
                        b31Var.setTextColor(wtb.v0(wtb.yj, cw1Var3.getResourceProvider()));
                        b31Var.b.setSingleLine(false);
                        b31Var.b.setMaxLines(2);
                        s31 s31Var = new s31(cw1Var3.getResourceProvider(), cw1Var3.getContext(), true);
                        s31Var.e(qf6.M0(2131744875, null));
                        s31Var.b = new hwa(y0Var, j, (byte) 0);
                        b31Var.setButton(s31Var);
                        c41.b0(cw1Var3).b(b31Var, 2750).j();
                        return;
                    }
                    return;
                }
                wu1Var.run();
                return;
            case 12:
                p82 p82Var = (p82) this.b;
                cw1 cw1Var4 = (cw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (cw1Var4.W7()) {
                    rj.J(cw1Var4.getParentActivity(), cw1Var4.a(), new qe(p82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                p82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                p82Var.d.W(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((sl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                sl3 sl3Var = (sl3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((qd) this.c).q(150L);
                Boolean bool6 = sl3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    sl3Var.getMessagesController().k(l3.longValue(), sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I)), null, sl3Var, false, runnable, new be(runnable, (byte) 11));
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
                        TLRPC.TL_messages_stickerSet m0 = iw6.d0(r34Var.a.G.d1).m0(iw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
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
                ((ra4) this.b).b.put(((qa4) this.c).b, tL_factCheck);
                ((u87) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.b(new ep1((rf4) this.b, (String) this.c, (String) this.d, (jbb) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                jic jicVar = (jic) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    jicVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                jicVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (qic) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                a75 a75Var = (a75) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    a75Var.h(walletstakinginfo);
                } else {
                    a75Var.m();
                    a75Var.g(true);
                }
                cVar3.M();
                return;
            case 21:
                t85 t85Var = (t85) this.b;
                t85Var.getClass();
                pl.e3(new ep1(t85Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (b82) this.d, (byte) 27));
                return;
            case 22:
                t85 t85Var2 = (t85) this.b;
                p85 p85Var = (p85) this.c;
                z82 z82Var = (z82) this.d;
                String str14 = (String) obj;
                t85Var2.getClass();
                p85Var.p = (p85Var.n || t85Var2.i(p85Var) || !t85Var2.A(p85Var) || str14 != null) ? false : false;
                z82Var.a(null, str14);
                return;
            case 23:
                t85 t85Var3 = (t85) this.b;
                p85 p85Var2 = (p85) this.c;
                qic qicVar2 = (qic) this.d;
                String str15 = (String) obj;
                p85Var2.m = false;
                if (p85Var2.r == null && t85Var3.g == p85Var2) {
                    t85Var3.g = null;
                }
                qicVar2.a(str15);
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
                    tLObject = ah7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof cw1)) {
                        ((cw1) Q).Qb();
                        return;
                    }
                    return;
                }
                new i15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 25:
                k86 k86Var = (k86) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((le6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    k86Var.S1.boosts++;
                    if (k86Var.Y1 == 32 && (N0 = ah7.s1(k86Var.a).N0(-k86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    k86Var.f1();
                    k86Var.l1(tL_premium_boostsStatus, k86Var.V1);
                    yh1 yh1Var2 = k86Var.T1;
                    if (k86Var.S1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    yh1Var2.m = z3;
                    yh1Var2.l = true;
                    yh1Var2.a(tL_premium_myBoosts2);
                    k86Var.h1();
                    return;
                }
                return;
            case 26:
                da6 da6Var = (da6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                aa5 aa5Var = (aa5) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = ah7.s1(da6Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    da6Var.c();
                    zzb.x(null, 2131747852, da6.d(), null);
                    return;
                }
                aa5Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                cv6 cv6Var = (cv6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    cv6Var.run();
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
                    ArrayList j2 = tx3.j(str17, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((rx3) j2.get(i9)).c = tx3.c(((rx3) j2.get(i9)).c.toString());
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
                                rx3 rx3Var = (rx3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(tx3.c(tL_messages_stickerSet.packs.get(i12).emoticon), rx3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        bf0Var.q(er5.b(document), str18, nr3.f(document, wtb.m6, 0.2f, null), document);
                        bf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ad7 ad7Var = (ad7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    pl.e3(ad7Var);
                    return;
                }
                return;
        }
    }
}
