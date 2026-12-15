package defpackage;

import android.animation.ValueAnimator;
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
import android.view.Window;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class rd implements cnc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rd(Object obj, Object obj2, Object obj3, byte b) {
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
        boolean z2 = true;
        Object[] objArr2 = null;
        boolean z3 = false;
        int i3 = 0;
        switch (this.a) {
            case 0:
                sd sdVar = (sd) this.b;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (sdVar.l == ((ValueAnimator[]) this.c)[0]) {
                    window.setDimAmount(f.floatValue());
                    de deVar = sdVar.o;
                    rm0 rm0Var = deVar.E0;
                    if (rm0Var != null) {
                        rm0Var.updateColors();
                        deVar.Y0.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    bm.c(spannableStringBuilder, 1, false, true);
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
                            str3 = v11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    ib.b(activity, str3);
                    uw0 webView = mVar.getWebView();
                    String str4 = b5a.a().b;
                    if (str4 != null) {
                        str2 = str4 + URLEncoder.encode(str3);
                    }
                    webView.loadUrl(str2);
                    return;
                }
                return;
            case 2:
                o oVar2 = (o) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Boolean bool = (Boolean) obj;
                oj7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    oj7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.K1 = new xt(oVar2, (byte) 5);
                    return;
                }
            case 3:
                e00 e00Var = (e00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(e00Var.getContext(), (cyb) this.d, e00Var.c2, (List) obj).show();
                return;
            case 4:
                p00 p00Var = (p00) this.b;
                cyb cybVar = (cyb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (p00Var.d2 != null) {
                    new p5(p00Var.getContext(), cybVar, p00Var.d2, list).show();
                    p00Var.dismiss();
                    return;
                }
                return;
            case 5:
                p30 p30Var = (p30) this.b;
                de deVar2 = (de) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    deVar2.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = oj7.s1(p30Var.a).j1(ilc.h(p30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_messages_uploadMedia, new km(p30Var, deVar2, (byte) 1));
                return;
            case 6:
                zw0 zw0Var = (zw0) this.b;
                String str7 = (String) this.c;
                ww0 ww0Var = (ww0) this.d;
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
                    zw0Var.u(ww0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 7:
                ii1 ii1Var = (ii1) this.b;
                cnc cncVar = (cnc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                ii1Var.m = z2;
                ii1Var.a(tL_premium_myBoosts);
                cncVar.a(ii1Var);
                return;
            case 8:
                gw1 gw1Var = (gw1) this.b;
                ya7 ya7Var = (ya7) this.c;
                db7 db7Var = (db7) this.d;
                Long l = (Long) obj;
                if (ya7Var != null) {
                    ArrayList arrayList2 = ya7Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!gw1Var.getSendMessagesHelper().j0(l.longValue(), (db7) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && gw1Var.g4 == 0) {
                        gw1Var.aa(false);
                        return;
                    }
                    return;
                } else if (gw1Var.getSendMessagesHelper().j0(l.longValue(), db7Var, false)) {
                    gw1Var.Hd(false);
                    if (gw1Var.g4 == 0) {
                        gw1Var.aa(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 9:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", by2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f2 = gw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            cg4.g(e2, true);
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
                                String str11 = f2.phone;
                                int i7 = 4;
                                while (true) {
                                    if (i7 >= 1) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i7));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((x03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = jo4.x("+", str12, str8);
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
                                    str8 = jo4.x("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    gw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 10:
                Boolean bool4 = (Boolean) obj;
                ((gw1) this.b).g9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 11:
                qv1 qv1Var = (qv1) this.b;
                yd2 yd2Var = (yd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((de) this.c).b(200L);
                if (qv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(qv1Var.a.getMessagesController().n4.Y2.f)) {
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
                FrameLayout frameLayout = new FrameLayout(qv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    dj2 dj2Var = new dj2(1, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                    dj2Var.setBackground(gyb.K0(false));
                    dj2Var.e(ki6.M0(2131748200, null), "", zArr[0], false, false);
                    if (ki6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    dj2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(dj2Var, l3f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    dj2Var.setOnClickListener(new xe(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131748191, null);
                if (objArr != null) {
                    i = 2131748193;
                } else {
                    i = 2131748194;
                }
                alertDialog$Builder.a.U = ki6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748192;
                } else {
                    i2 = 2131752564;
                }
                alertDialog$Builder.g(ki6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(ki6.M0(2131748199, null), new mg(qv1Var, yd2Var, zArr, z, contentsettings));
                }
                qv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 12:
                qv1 qv1Var2 = (qv1) this.b;
                db7 db7Var2 = (db7) this.c;
                av1 av1Var = (av1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    gw1 gw1Var3 = qv1Var2.a;
                    int D0 = db7Var2.D0();
                    TLRPC.MessageMedia o1 = db7.o1(db7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(qv1Var2, db7Var2, (byte) 26);
                    int i8 = m0b.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = oj7.s1(gw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        l31 l31Var = new l31(gw1Var3.getContext(), gw1Var3.getResourceProvider());
                        l31Var.a.setScaleX(1.25f);
                        l31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            l31Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            l31Var.a.setImageResource(2131231062);
                        } else {
                            jb9 jb9Var = l31Var.a;
                            if (D0 == 3) {
                                jb9Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                jb9Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                jb9Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                jb9Var.setImageResource(2131231066);
                            } else {
                                jb9Var.setScaleX(0.8f);
                                l31Var.a.setScaleY(0.8f);
                                l31Var.a.setImageDrawable(ry3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131744796, null));
                        spannableStringBuilder2.append((CharSequence) m9b.L0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) l61.b(ki6.M0(2131744794, null), new dra(gw1Var3, y0Var, (byte) 6), gw1Var3.getResourceProvider(), null));
                        bm.E2(l31Var.b);
                        k61 k61Var = new k61(gw1Var3.getContext());
                        l31Var.b = k61Var;
                        k61Var.setSingleLine();
                        l31Var.b.setTypeface(Typeface.SANS_SERIF);
                        l31Var.b.setTextSize(1, 15.0f);
                        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        l31Var.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                        l31Var.addView(l31Var.b, l3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        l31Var.b.setText(m9b.T0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        izb.G(l31Var.b, gyb.pj, gw1Var3.getResourceProvider());
                        l31Var.setTextColor(gyb.u0(gyb.qj, gw1Var3.getResourceProvider()));
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(2);
                        c41 c41Var = new c41(gw1Var3.getResourceProvider(), gw1Var3.getContext(), true);
                        c41Var.e(ki6.M0(2131744795, null));
                        c41Var.b = new j0b(y0Var, j, (byte) 0);
                        l31Var.setButton(c41Var);
                        m41.b0(gw1Var3).b(l31Var, 2750).j();
                        return;
                    }
                    return;
                }
                av1Var.run();
                return;
            case 13:
                v82 v82Var = (v82) this.b;
                gw1 gw1Var4 = (gw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (gw1Var4.T7()) {
                    dk.J(gw1Var4.getParentActivity(), gw1Var4.a(), new cf(v82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                v82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                v82Var.d.W(true);
                return;
            case 14:
                Boolean bool5 = (Boolean) obj;
                ((om3) this.b).d4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 15:
                om3 om3Var = (om3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((de) this.c).r(150L);
                Boolean bool6 = om3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    om3Var.getMessagesController().k(l3.longValue(), om3Var.getMessagesController().X1(Long.valueOf(om3Var.I)), null, om3Var, false, runnable, new oe(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 16:
                o44 o44Var = (o44) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = sy6.d0(o44Var.a.G.d1).m0(sy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new i44(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 17:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((ob4) this.b).b.put(((nb4) this.c).b, tL_factCheck);
                ((db7) this.d).k.factcheck = tL_factCheck;
                return;
            case 18:
                Utilities.d.b(new kp1((yg4) this.b, (String) this.c, (String) this.d, (qfb) obj, (byte) 19));
                return;
            case 19:
                c cVar = (c) this.b;
                vmc vmcVar = (vmc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    vmcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.Q.put(str13, walletuseraddress);
                vmcVar.a(walletuseraddress, null);
                return;
            case 20:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (cnc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 21:
                o95 o95Var = (o95) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    o95Var.h(walletstakinginfo);
                } else {
                    o95Var.m();
                    o95Var.g(true);
                }
                cVar3.M();
                return;
            case 22:
                ib5 ib5Var = (ib5) this.b;
                ib5Var.getClass();
                bm.f3(new kp1(ib5Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (g82) this.d, (byte) 28));
                return;
            case 23:
                ib5 ib5Var2 = (ib5) this.b;
                eb5 eb5Var = (eb5) this.c;
                f92 f92Var = (f92) this.d;
                String str14 = (String) obj;
                ib5Var2.getClass();
                eb5Var.p = (eb5Var.n || ib5Var2.i(eb5Var) || !ib5Var2.A(eb5Var) || str14 != null) ? false : false;
                f92Var.a(null, str14);
                return;
            case 24:
                ib5 ib5Var3 = (ib5) this.b;
                eb5 eb5Var2 = (eb5) this.c;
                cnc cncVar2 = (cnc) this.d;
                String str15 = (String) obj;
                eb5Var2.m = false;
                if (eb5Var2.r == null && ib5Var3.g == eb5Var2) {
                    ib5Var3.g = null;
                }
                cncVar2.a(str15);
                return;
            case 25:
                eb6 eb6Var = (eb6) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((fh6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    eb6Var.S1.boosts++;
                    if (eb6Var.Y1 == 32 && (N0 = oj7.s1(eb6Var.a).N0(-eb6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    eb6Var.f1();
                    eb6Var.l1(tL_premium_boostsStatus, eb6Var.V1);
                    ii1 ii1Var2 = eb6Var.T1;
                    if (eb6Var.S1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    ii1Var2.m = z3;
                    ii1Var2.l = true;
                    ii1Var2.a(tL_premium_myBoosts2);
                    eb6Var.h1();
                    return;
                }
                return;
            case 26:
                xc6 xc6Var = (xc6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                kb5 kb5Var = (kb5) this.d;
                Long l4 = (Long) obj;
                if (l4 == null) {
                    X1 = null;
                } else {
                    X1 = oj7.s1(xc6Var.b).X1(l4);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    xc6Var.c();
                    n4c.x(null, 2131747780, xc6.d(), null);
                    return;
                }
                kb5Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                mx6 mx6Var = (mx6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    mx6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 28:
                String str16 = (String) this.b;
                mf0 mf0Var = (mf0) this.c;
                String str17 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = ry3.j(str16, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((py3) j2.get(i9)).c = ry3.c(((py3) j2.get(i9)).c.toString());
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
                                py3 py3Var = (py3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(ry3.c(tL_messages_stickerSet.packs.get(i12).emoticon), py3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        mf0Var.q(vt5.b(document), str17, ls3.f(document, gyb.g6, 0.2f, null), document);
                        mf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                qf7 qf7Var = (qf7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    bm.f3(qf7Var);
                    return;
                }
                return;
        }
    }
}
