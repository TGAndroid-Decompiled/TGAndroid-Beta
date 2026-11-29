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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class gu implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public gu(Object obj, Object obj2, Object obj3, byte b) {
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
        int L;
        int L2;
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull O0;
        TLRPC.User Y1;
        TLRPC.Document document;
        int i3;
        String str2 = null;
        TLObject tLObject = null;
        boolean z2 = true;
        Object[] objArr2 = null;
        boolean z3 = false;
        int i4 = 0;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    hm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i5 = 0;
                    for (int i6 = 0; i6 < uRLSpanArr.length; i6++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i6]), length);
                        i5 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i6]), i5);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i5 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = m11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    fb.b(activity, str3);
                    mw0 webView = mVar.getWebView();
                    String str4 = ty9.a().b;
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
                ye7.t1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    ye7.t1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new yt(oVar2, (byte) 5);
                    return;
                }
            case 2:
                tz tzVar = (tz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tzVar.getContext(), (wqb) this.d, tzVar.g2, (List) obj).show();
                return;
            case 3:
                e00 e00Var = (e00) this.b;
                wqb wqbVar = (wqb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (e00Var.h2 != null) {
                    new p5(e00Var.getContext(), wqbVar, e00Var.h2, list).show();
                    e00Var.dismiss();
                    return;
                }
                return;
            case 4:
                i30 i30Var = (i30) this.b;
                ie ieVar = (ie) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    ieVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = ye7.t1(i30Var.a).k1(aec.h(i30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(i30Var.a).sendRequest(tL_messages_uploadMedia, new qm(i30Var, ieVar, (byte) 1));
                return;
            case 5:
                qw0 qw0Var = (qw0) this.b;
                String str7 = (String) this.c;
                ow0 ow0Var = (ow0) this.d;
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
                    qw0Var.u(ow0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                wh1 wh1Var = (wh1) this.b;
                rfc rfcVar = (rfc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                wh1Var.m = z2;
                wh1Var.a(tL_premium_myBoosts);
                rfcVar.a(wh1Var);
                return;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                n67 n67Var = (n67) this.c;
                s67 s67Var = (s67) this.d;
                Long l = (Long) obj;
                if (n67Var != null) {
                    ArrayList arrayList2 = n67Var.d;
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        if (!zv1Var.getSendMessagesHelper().j0(l.longValue(), (s67) arrayList2.get(i7), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && zv1Var.g4 == 0) {
                        zv1Var.ea(false);
                        return;
                    }
                    return;
                } else if (zv1Var.getSendMessagesHelper().j0(l.longValue(), s67Var, false)) {
                    zv1Var.Hd(false);
                    if (zv1Var.g4 == 0) {
                        zv1Var.ea(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                zv1 zv1Var2 = (zv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (zv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", rw2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = zv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            fd4.g(e2, true);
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
                                int i8 = 4;
                                while (true) {
                                    if (i8 >= 1) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i8));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((mz2) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = te4.y("+", str12, str8);
                                            objArr2 = 1;
                                        } else {
                                            i8--;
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
                                    str8 = te4.y("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    zv1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((zv1) this.b).k9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                jv1 jv1Var = (jv1) this.b;
                bd2 bd2Var = (bd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((ie) this.c).b(200L);
                if (jv1Var.a.getMessagesController().m4.l.f && !TextUtils.isEmpty(jv1Var.a.getMessagesController().m4.X2.f)) {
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
                FrameLayout frameLayout = new FrameLayout(jv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ai2 ai2Var = new ai2(1, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                    ai2Var.setBackground(brb.L0(false));
                    ai2Var.e(nd6.M0(2131748204, null), "", zArr[0], false, false);
                    if (nd6.a0) {
                        L = hm.L(16.0f);
                    } else {
                        L = hm.L(8.0f);
                    }
                    if (nd6.a0) {
                        L2 = hm.L(8.0f);
                    } else {
                        L2 = hm.L(16.0f);
                    }
                    ai2Var.setPadding(L, 0, L2, 0);
                    frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ai2Var.setOnClickListener(new df(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131748195, null);
                if (objArr != null) {
                    i = 2131748197;
                } else {
                    i = 2131748198;
                }
                alertDialog$Builder.a.U = nd6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748196;
                } else {
                    i2 = 2131752538;
                }
                alertDialog$Builder.g(nd6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(nd6.M0(2131748203, null), new sg(jv1Var, bd2Var, zArr, z, contentsettings));
                }
                jv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                jv1 jv1Var2 = (jv1) this.b;
                s67 s67Var2 = (s67) this.c;
                tu1 tu1Var = (tu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    zv1 zv1Var3 = jv1Var2.a;
                    int D0 = s67Var2.D0();
                    TLRPC.MessageMedia n1 = s67.n1(s67Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(jv1Var2, s67Var2, (byte) 26);
                    int i9 = nta.Y1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ye7.t1(zv1Var3.getCurrentAccount()).n5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        c31 c31Var = new c31(zv1Var3.getContext(), zv1Var3.getResourceProvider());
                        c31Var.a.setScaleX(1.25f);
                        c31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            c31Var.a.setImageResource(2131231059);
                        } else if (D0 == 2) {
                            c31Var.a.setImageResource(2131231060);
                        } else {
                            t49 t49Var = c31Var.a;
                            if (D0 == 3) {
                                t49Var.setImageResource(2131231061);
                            } else if (D0 == 4) {
                                t49Var.setImageResource(2131231062);
                            } else if (D0 == 5) {
                                t49Var.setImageResource(2131231063);
                            } else if (D0 == 6) {
                                t49Var.setImageResource(2131231064);
                            } else {
                                t49Var.setScaleX(0.8f);
                                c31Var.a.setScaleY(0.8f);
                                c31Var.a.setImageDrawable(uw3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131744861, null));
                        spannableStringBuilder2.append((CharSequence) h2b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) z51.b(nd6.M0(2131744859, null), new naa(zv1Var3, y0Var, (byte) 12), zv1Var3.getResourceProvider(), null));
                        hm.B2(c31Var.b);
                        y51 y51Var = new y51(zv1Var3.getContext());
                        c31Var.b = y51Var;
                        y51Var.setSingleLine();
                        c31Var.b.setTypeface(Typeface.SANS_SERIF);
                        c31Var.b.setTextSize(1, 15.0f);
                        c31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        c31Var.b.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                        c31Var.addView(c31Var.b, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        c31Var.b.setText(h2b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        asb.G(c31Var.b, brb.xj, zv1Var3.getResourceProvider());
                        c31Var.setTextColor(brb.v0(brb.yj, zv1Var3.getResourceProvider()));
                        c31Var.b.setSingleLine(false);
                        c31Var.b.setMaxLines(2);
                        t31 t31Var = new t31(zv1Var3.getResourceProvider(), zv1Var3.getContext(), true);
                        t31Var.e(nd6.M0(2131744860, null));
                        t31Var.b = new kta(y0Var, j, (byte) 0);
                        c31Var.setButton(t31Var);
                        d41.b0(zv1Var3).b(c31Var, 2750).j();
                        return;
                    }
                    return;
                }
                tu1Var.run();
                return;
            case 12:
                d82 d82Var = (d82) this.b;
                zv1 zv1Var4 = (zv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (zv1Var4.X7()) {
                    jk.I(zv1Var4.getParentActivity(), zv1Var4.a(), new jf(d82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                d82Var.k0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                d82Var.b.a(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((bl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                bl3 bl3Var = (bl3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((ie) this.c).q(150L);
                Boolean bool6 = bl3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    bl3Var.getMessagesController().k(l3.longValue(), bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.I)), null, bl3Var, false, runnable, new te(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 15:
                s24 s24Var = (s24) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i4 < size) {
                    Object obj3 = arrayList6.get(i4);
                    i4++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(s24Var.a.G.d1).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new m24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 16:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((t94) this.b).b.put(((s94) this.c).b, tL_factCheck);
                ((s67) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.c(new bp1((ae4) this.b, (String) this.c, (String) this.d, (l8b) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                kfc kfcVar = (kfc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    kfcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                kfcVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (rfc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                s65 s65Var = (s65) this.b;
                s65Var.getClass();
                hm.c3(new bp1(s65Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (p72) this.d, (byte) 27));
                return;
            case 21:
                s65 s65Var2 = (s65) this.b;
                o65 o65Var = (o65) this.c;
                m82 m82Var = (m82) this.d;
                String str14 = (String) obj;
                s65Var2.getClass();
                o65Var.p = (o65Var.n || s65Var2.i(o65Var) || !s65Var2.A(o65Var) || str14 != null) ? false : false;
                m82Var.a(null, str14);
                return;
            case 22:
                s65 s65Var3 = (s65) this.b;
                o65 o65Var2 = (o65) this.c;
                rfc rfcVar2 = (rfc) this.d;
                String str15 = (String) obj;
                o65Var2.m = false;
                if (o65Var2.r == null && s65Var3.g == o65Var2) {
                    s65Var3.g = null;
                }
                rfcVar2.a(str15);
                return;
            case 23:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                l11 l11Var = (l11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (l11Var != null) {
                    l11Var.b();
                }
                if (l4 != null) {
                    tLObject = ye7.t1(launchActivity.P).c2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof zv1)) {
                        ((zv1) Q).Qb();
                        return;
                    }
                    return;
                }
                new rz4(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 24:
                j66 j66Var = (j66) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((jc6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    j66Var.W1.boosts++;
                    if (j66Var.c2 == 32 && (O0 = ye7.t1(j66Var.a).O0(-j66Var.V1)) != null) {
                        O0.boosts_applied++;
                    }
                    j66Var.l1();
                    j66Var.r1(tL_premium_boostsStatus, j66Var.Z1);
                    wh1 wh1Var2 = j66Var.X1;
                    if (j66Var.W1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    wh1Var2.m = z3;
                    wh1Var2.l = true;
                    wh1Var2.a(tL_premium_myBoosts2);
                    j66Var.n1();
                    return;
                }
                return;
            case 25:
                c86 c86Var = (c86) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                y75 y75Var = (y75) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    Y1 = null;
                } else {
                    Y1 = ye7.t1(c86Var.b).Y1(l5);
                }
                userArr[0] = Y1;
                if (Y1 == null) {
                    c86Var.c();
                    yqb.x(null, 2131747833, c86.d(), null);
                    return;
                }
                y75Var.run();
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ct6 ct6Var = (ct6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    ct6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 27:
                String str17 = (String) this.b;
                df0 df0Var = (df0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = uw3.j(str17, null);
                    for (int i10 = 0; i10 < j2.size(); i10++) {
                        ((sw3) j2.get(i10)).c = uw3.c(((sw3) j2.get(i10)).c.toString());
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i11);
                            int size2 = j2.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj4 = j2.get(i12);
                                i12++;
                                sw3 sw3Var = (sw3) obj4;
                                for (int i13 = 0; i13 < tL_messages_stickerSet.packs.size(); i13++) {
                                    if (!tL_messages_stickerSet.packs.get(i13).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(uw3.c(tL_messages_stickerSet.packs.get(i13).emoticon), sw3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i11++;
                    }
                    if (document != null) {
                        df0Var.q(ep5.b(document), str18, sq3.f(document, brb.m6, 0.2f, null), document);
                        df0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                eb7 eb7Var = (eb7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    hm.c3(eb7Var);
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                Boolean bool7 = (Boolean) this.c;
                String str19 = (String) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    i3 = 2131749549;
                } else if (bool7.booleanValue()) {
                    i3 = 2131749546;
                } else {
                    i3 = 2131749547;
                }
                nv7.v(tL_starGiftUnique, nd6.a0(null, null, i3, str19));
                return;
        }
    }
}
