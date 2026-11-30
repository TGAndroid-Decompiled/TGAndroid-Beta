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
public final class ft implements ngc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ft(Object obj, Object obj2, Object obj3, byte b) {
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
                    hl.c(spannableStringBuilder, 1, false, true);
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
                            str3 = n01.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    fb.b(activity, str3);
                    nv0 webView = mVar.getWebView();
                    String str4 = sz9.a().b;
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
                ef7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    ef7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new xs(oVar2, (byte) 5);
                    return;
                }
            case 2:
                ty tyVar = (ty) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tyVar.getContext(), (trb) this.d, tyVar.g2, (List) obj).show();
                return;
            case 3:
                ez ezVar = (ez) this.b;
                trb trbVar = (trb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (ezVar.h2 != null) {
                    new p5(ezVar.getContext(), trbVar, ezVar.h2, list).show();
                    ezVar.dismiss();
                    return;
                }
                return;
            case 4:
                i20 i20Var = (i20) this.b;
                id idVar = (id) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    idVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = ef7.s1(i20Var.a).j1(wec.h(i20Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_messages_uploadMedia, new ql(i20Var, idVar, (byte) 1));
                return;
            case 5:
                rv0 rv0Var = (rv0) this.b;
                String str7 = (String) this.c;
                pv0 pv0Var = (pv0) this.d;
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
                    rv0Var.u(pv0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 6:
                yg1 yg1Var = (yg1) this.b;
                ngc ngcVar = (ngc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                yg1Var.m = z2;
                yg1Var.a(tL_premium_myBoosts);
                ngcVar.a(yg1Var);
                return;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                v67 v67Var = (v67) this.c;
                a77 a77Var = (a77) this.d;
                Long l = (Long) obj;
                if (v67Var != null) {
                    ArrayList arrayList2 = v67Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!cv1Var.getSendMessagesHelper().j0(l.longValue(), (a77) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && cv1Var.g4 == 0) {
                        cv1Var.ca(false);
                        return;
                    }
                    return;
                } else if (cv1Var.getSendMessagesHelper().j0(l.longValue(), a77Var, false)) {
                    cv1Var.Fd(false);
                    if (cv1Var.g4 == 0) {
                        cv1Var.ca(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (cv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", wv2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = cv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            ed4.g(e2, true);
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
                                            String str12 = ((ry2) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = uv6.o("+", str12, str8);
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
                                    str8 = uv6.o("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    cv1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((cv1) this.b).i9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                mu1 mu1Var = (mu1) this.b;
                fc2 fc2Var = (fc2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((id) this.c).b(200L);
                if (mu1Var.a.getMessagesController().l4.l.f && !TextUtils.isEmpty(mu1Var.a.getMessagesController().l4.Y2.f)) {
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
                FrameLayout frameLayout = new FrameLayout(mu1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ch2 ch2Var = new ch2(1, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                    ch2Var.setBackground(xrb.L0(false));
                    ch2Var.e(xd6.M0(2131748228, null), "", zArr[0], false, false);
                    if (xd6.a0) {
                        M = hl.M(16.0f);
                    } else {
                        M = hl.M(8.0f);
                    }
                    if (xd6.a0) {
                        M2 = hl.M(8.0f);
                    } else {
                        M2 = hl.M(16.0f);
                    }
                    ch2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ch2Var, rwe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ch2Var.setOnClickListener(new de(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131748219, null);
                if (objArr != null) {
                    i = 2131748221;
                } else {
                    i = 2131748222;
                }
                alertDialog$Builder.a.U = xd6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748220;
                } else {
                    i2 = 2131752562;
                }
                alertDialog$Builder.g(xd6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(xd6.M0(2131748227, null), new sf(mu1Var, fc2Var, zArr, z, contentsettings));
                }
                mu1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                mu1 mu1Var2 = (mu1) this.b;
                a77 a77Var2 = (a77) this.c;
                wt1 wt1Var = (wt1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    cv1 cv1Var3 = mu1Var2.a;
                    int D0 = a77Var2.D0();
                    TLRPC.MessageMedia n1 = a77.n1(a77Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(mu1Var2, a77Var2, (byte) 25);
                    int i8 = mua.Y1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ef7.s1(cv1Var3.getCurrentAccount()).m5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d21 d21Var = new d21(cv1Var3.getContext(), cv1Var3.getResourceProvider());
                        d21Var.a.setScaleX(1.25f);
                        d21Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            d21Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            d21Var.a.setImageResource(2131231062);
                        } else {
                            s59 s59Var = d21Var.a;
                            if (D0 == 3) {
                                s59Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                s59Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                s59Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                s59Var.setImageResource(2131231066);
                            } else {
                                s59Var.setScaleX(0.8f);
                                d21Var.a.setScaleY(0.8f);
                                d21Var.a.setImageDrawable(bw3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131744885, null));
                        spannableStringBuilder2.append((CharSequence) h3b.J0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) a51.b(xd6.M0(2131744883, null), new yaa(cv1Var3, y0Var, (byte) 15), cv1Var3.getResourceProvider(), null));
                        hl.C2(d21Var.b);
                        z41 z41Var = new z41(cv1Var3.getContext());
                        d21Var.b = z41Var;
                        z41Var.setSingleLine();
                        d21Var.b.setTypeface(Typeface.SANS_SERIF);
                        d21Var.b.setTextSize(1, 15.0f);
                        d21Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d21Var.b.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
                        d21Var.addView(d21Var.b, rwe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d21Var.b.setText(h3b.R0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        vsb.G(d21Var.b, xrb.xj, cv1Var3.getResourceProvider());
                        d21Var.setTextColor(xrb.v0(xrb.yj, cv1Var3.getResourceProvider()));
                        d21Var.b.setSingleLine(false);
                        d21Var.b.setMaxLines(2);
                        u21 u21Var = new u21(cv1Var3.getResourceProvider(), cv1Var3.getContext(), true);
                        u21Var.e(xd6.M0(2131744884, null));
                        u21Var.b = new jua(y0Var, j, (byte) 0);
                        d21Var.setButton(u21Var);
                        e31.b0(cv1Var3).b(d21Var, 2750).j();
                        return;
                    }
                    return;
                }
                wt1Var.run();
                return;
            case 12:
                h72 h72Var = (h72) this.b;
                cv1 cv1Var4 = (cv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (cv1Var4.V7()) {
                    jj.I(cv1Var4.getParentActivity(), cv1Var4.a(), new ie(h72Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                h72Var.k0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                h72Var.b.a(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((gk3) this.b).b4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                gk3 gk3Var = (gk3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((id) this.c).q(150L);
                Boolean bool6 = gk3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    gk3Var.getMessagesController().k(l3.longValue(), gk3Var.getMessagesController().X1(Long.valueOf(gk3Var.I)), null, gk3Var, false, runnable, new td(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 15:
                z14 z14Var = (z14) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = qu6.d0(z14Var.a.G.d1).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new t14(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 16:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((b94) this.b).b.put(((a94) this.c).b, tL_factCheck);
                ((a77) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.c(new co1((zd4) this.b, (String) this.c, (String) this.d, (l9b) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                ggc ggcVar = (ggc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    ggcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                ggcVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (ngc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                h55 h55Var = (h55) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    h55Var.h(walletstakinginfo);
                } else {
                    h55Var.m();
                    h55Var.g(true);
                }
                cVar3.M();
                return;
            case 21:
                a75 a75Var = (a75) this.b;
                a75Var.getClass();
                hl.d3(new co1(a75Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (t62) this.d, (byte) 27));
                return;
            case 22:
                a75 a75Var2 = (a75) this.b;
                w65 w65Var = (w65) this.c;
                q72 q72Var = (q72) this.d;
                String str14 = (String) obj;
                a75Var2.getClass();
                w65Var.p = (w65Var.n || a75Var2.i(w65Var) || !a75Var2.A(w65Var) || str14 != null) ? false : false;
                q72Var.a(null, str14);
                return;
            case 23:
                a75 a75Var3 = (a75) this.b;
                w65 w65Var2 = (w65) this.c;
                ngc ngcVar2 = (ngc) this.d;
                String str15 = (String) obj;
                w65Var2.m = false;
                if (w65Var2.r == null && a75Var3.g == w65Var2) {
                    a75Var3.g = null;
                }
                ngcVar2.a(str15);
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                m01 m01Var = (m01) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if (l4 != null) {
                    tLObject = ef7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof cv1)) {
                        ((cv1) Q).Pb();
                        return;
                    }
                    return;
                }
                new qz4(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 25:
                s66 s66Var = (s66) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((sc6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    s66Var.W1.boosts++;
                    if (s66Var.c2 == 32 && (N0 = ef7.s1(s66Var.a).N0(-s66Var.V1)) != null) {
                        N0.boosts_applied++;
                    }
                    s66Var.l1();
                    s66Var.r1(tL_premium_boostsStatus, s66Var.Z1);
                    yg1 yg1Var2 = s66Var.X1;
                    if (s66Var.W1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    yg1Var2.m = z3;
                    yg1Var2.l = true;
                    yg1Var2.a(tL_premium_myBoosts2);
                    s66Var.n1();
                    return;
                }
                return;
            case 26:
                k86 k86Var = (k86) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                h85 h85Var = (h85) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = ef7.s1(k86Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    k86Var.c();
                    irb.y(null, 2131747857, k86.d(), null);
                    return;
                }
                h85Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                kt6 kt6Var = (kt6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    kt6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 28:
                String str17 = (String) this.b;
                de0 de0Var = (de0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = bw3.j(str17, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((zv3) j2.get(i9)).c = bw3.c(((zv3) j2.get(i9)).c.toString());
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
                                zv3 zv3Var = (zv3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(bw3.c(tL_messages_stickerSet.packs.get(i12).emoticon), zv3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        de0Var.q(mp5.b(document), str18, yp3.f(document, xrb.m6, 0.2f, null), document);
                        de0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                kb7 kb7Var = (kb7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    hl.d3(kb7Var);
                    return;
                }
                return;
        }
    }
}
