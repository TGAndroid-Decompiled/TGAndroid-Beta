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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class rd implements glc {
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
        TLObject tLObject = null;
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
                    qm0 qm0Var = deVar.E0;
                    if (qm0Var != null) {
                        qm0Var.updateColors();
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
                    vw0 webView = mVar.getWebView();
                    String str4 = z3a.a().b;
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
                xi7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    xi7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new wt(oVar2, (byte) 5);
                    return;
                }
            case 3:
                e00 e00Var = (e00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(e00Var.getContext(), (iwb) this.d, e00Var.c2, (List) obj).show();
                return;
            case 4:
                p00 p00Var = (p00) this.b;
                iwb iwbVar = (iwb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (p00Var.d2 != null) {
                    new p5(p00Var.getContext(), iwbVar, p00Var.d2, list).show();
                    p00Var.dismiss();
                    return;
                }
                return;
            case 5:
                q30 q30Var = (q30) this.b;
                de deVar2 = (de) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    deVar2.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = xi7.s1(q30Var.a).j1(njc.h(q30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(q30Var.a).sendRequest(tL_messages_uploadMedia, new km(q30Var, deVar2, (byte) 1));
                return;
            case 6:
                zw0 zw0Var = (zw0) this.b;
                String str7 = (String) this.c;
                xw0 xw0Var = (xw0) this.d;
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
                    zw0Var.u(xw0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 7:
                hi1 hi1Var = (hi1) this.b;
                glc glcVar = (glc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                hi1Var.m = z2;
                hi1Var.a(tL_premium_myBoosts);
                glcVar.a(hi1Var);
                return;
            case 8:
                kw1 kw1Var = (kw1) this.b;
                ka7 ka7Var = (ka7) this.c;
                pa7 pa7Var = (pa7) this.d;
                Long l = (Long) obj;
                if (ka7Var != null) {
                    ArrayList arrayList2 = ka7Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!kw1Var.getSendMessagesHelper().j0(l.longValue(), (pa7) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && kw1Var.g4 == 0) {
                        kw1Var.da(false);
                        return;
                    }
                    return;
                } else if (kw1Var.getSendMessagesHelper().j0(l.longValue(), pa7Var, false)) {
                    kw1Var.Id(false);
                    if (kw1Var.g4 == 0) {
                        kw1Var.da(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 9:
                kw1 kw1Var2 = (kw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (kw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", sx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f2 = kw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
                                            String str12 = ((n03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = bh4.y("+", str12, str8);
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
                                    str8 = bh4.y("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    kw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 10:
                Boolean bool4 = (Boolean) obj;
                ((kw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 11:
                uv1 uv1Var = (uv1) this.b;
                vd2 vd2Var = (vd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((de) this.c).b(200L);
                if (uv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(uv1Var.a.getMessagesController().n4.a3.f)) {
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
                FrameLayout frameLayout = new FrameLayout(uv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ri2 ri2Var = new ri2(1, uv1Var.a.getResourceProvider(), uv1Var.a.getParentActivity());
                    ri2Var.setBackground(nwb.M0(false));
                    ri2Var.e(kh6.M0(2131748217, null), "", zArr[0], false, false);
                    if (kh6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (kh6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    ri2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ri2Var.setOnClickListener(new xe(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uv1Var.a.getResourceProvider(), uv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131748208, null);
                if (objArr != null) {
                    i = 2131748210;
                } else {
                    i = 2131748211;
                }
                alertDialog$Builder.a.U = kh6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748209;
                } else {
                    i2 = 2131752563;
                }
                alertDialog$Builder.g(kh6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(kh6.M0(2131748216, null), new mg(uv1Var, vd2Var, zArr, z, contentsettings));
                }
                uv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 12:
                uv1 uv1Var2 = (uv1) this.b;
                pa7 pa7Var2 = (pa7) this.c;
                ev1 ev1Var = (ev1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    kw1 kw1Var3 = uv1Var2.a;
                    int D0 = pa7Var2.D0();
                    TLRPC.MessageMedia o1 = pa7.o1(pa7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(uv1Var2, pa7Var2, (byte) 26);
                    int i8 = cza.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = xi7.s1(kw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        l31 l31Var = new l31(kw1Var3.getContext(), kw1Var3.getResourceProvider());
                        l31Var.a.setScaleX(1.25f);
                        l31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            l31Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            l31Var.a.setImageResource(2131231062);
                        } else {
                            la9 la9Var = l31Var.a;
                            if (D0 == 3) {
                                la9Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                la9Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                la9Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                la9Var.setImageResource(2131231066);
                            } else {
                                la9Var.setScaleX(0.8f);
                                l31Var.a.setScaleY(0.8f);
                                l31Var.a.setImageDrawable(dy3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131744826, null));
                        spannableStringBuilder2.append((CharSequence) y7b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) i61.b(kh6.M0(2131744824, null), new fqa(kw1Var3, y0Var, (byte) 5), kw1Var3.getResourceProvider(), null));
                        bm.E2(l31Var.b);
                        h61 h61Var = new h61(kw1Var3.getContext());
                        l31Var.b = h61Var;
                        h61Var.setSingleLine();
                        l31Var.b.setTypeface(Typeface.SANS_SERIF);
                        l31Var.b.setTextSize(1, 15.0f);
                        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        l31Var.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                        l31Var.addView(l31Var.b, k1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        l31Var.b.setText(y7b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        lxb.G(l31Var.b, nwb.vj, kw1Var3.getResourceProvider());
                        l31Var.setTextColor(nwb.w0(nwb.wj, kw1Var3.getResourceProvider()));
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(2);
                        c41 c41Var = new c41(kw1Var3.getResourceProvider(), kw1Var3.getContext(), true);
                        c41Var.e(kh6.M0(2131744825, null));
                        c41Var.b = new zya(y0Var, j, (byte) 0);
                        l31Var.setButton(c41Var);
                        m41.b0(kw1Var3).b(l31Var, 2750).j();
                        return;
                    }
                    return;
                }
                ev1Var.run();
                return;
            case 13:
                x82 x82Var = (x82) this.b;
                kw1 kw1Var4 = (kw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (kw1Var4.W7()) {
                    dk.J(kw1Var4.getParentActivity(), kw1Var4.a(), new cf(x82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                x82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                x82Var.d.W(true);
                return;
            case 14:
                Boolean bool5 = (Boolean) obj;
                ((bm3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 15:
                bm3 bm3Var = (bm3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((de) this.c).r(150L);
                Boolean bool6 = bm3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    bm3Var.getMessagesController().k(l3.longValue(), bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I)), null, bm3Var, false, runnable, new oe(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 16:
                z34 z34Var = (z34) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = dy6.d0(z34Var.a.G.d1).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new t34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 17:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((ya4) this.b).b.put(((xa4) this.c).b, tL_factCheck);
                ((pa7) this.d).k.factcheck = tL_factCheck;
                return;
            case 18:
                Utilities.d.b(new np1((ig4) this.b, (String) this.c, (String) this.d, (deb) obj, (byte) 19));
                return;
            case 19:
                c cVar = (c) this.b;
                zkc zkcVar = (zkc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    zkcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                zkcVar.a(walletuseraddress, null);
                return;
            case 20:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (glc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 21:
                t85 t85Var = (t85) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    t85Var.h(walletstakinginfo);
                } else {
                    t85Var.m();
                    t85Var.g(true);
                }
                cVar3.M();
                return;
            case 22:
                ma5 ma5Var = (ma5) this.b;
                ma5Var.getClass();
                bm.f3(new np1(ma5Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (j82) this.d, (byte) 27));
                return;
            case 23:
                ma5 ma5Var2 = (ma5) this.b;
                ia5 ia5Var = (ia5) this.c;
                h92 h92Var = (h92) this.d;
                String str14 = (String) obj;
                ma5Var2.getClass();
                ia5Var.p = (ia5Var.n || ma5Var2.i(ia5Var) || !ma5Var2.A(ia5Var) || str14 != null) ? false : false;
                h92Var.a(null, str14);
                return;
            case 24:
                ma5 ma5Var3 = (ma5) this.b;
                ia5 ia5Var2 = (ia5) this.c;
                glc glcVar2 = (glc) this.d;
                String str15 = (String) obj;
                ia5Var2.m = false;
                if (ia5Var2.r == null && ma5Var3.g == ia5Var2) {
                    ma5Var3.g = null;
                }
                glcVar2.a(str15);
                return;
            case 25:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                u11 u11Var = (u11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (l4 != null) {
                    tLObject = xi7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof kw1)) {
                        ((kw1) Q).Rb();
                        return;
                    }
                    return;
                }
                new a35(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 26:
                fa6 fa6Var = (fa6) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((fg6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    fa6Var.S1.boosts++;
                    if (fa6Var.Y1 == 32 && (N0 = xi7.s1(fa6Var.a).N0(-fa6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    fa6Var.f1();
                    fa6Var.l1(tL_premium_boostsStatus, fa6Var.V1);
                    hi1 hi1Var2 = fa6Var.T1;
                    if (fa6Var.S1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    hi1Var2.m = z3;
                    hi1Var2.l = true;
                    hi1Var2.a(tL_premium_myBoosts2);
                    fa6Var.h1();
                    return;
                }
                return;
            case 27:
                xb6 xb6Var = (xb6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                tb5 tb5Var = (tb5) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = xi7.s1(xb6Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    xb6Var.c();
                    kwb.x(null, 2131747804, xb6.d(), null);
                    return;
                }
                tb5Var.run();
                return;
            case 28:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                xw6 xw6Var = (xw6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    xw6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            default:
                String str17 = (String) this.b;
                lf0 lf0Var = (lf0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = dy3.j(str17, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((by3) j2.get(i9)).c = dy3.c(((by3) j2.get(i9)).c.toString());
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
                                by3 by3Var = (by3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(dy3.c(tL_messages_stickerSet.packs.get(i12).emoticon), by3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        lf0Var.q(ws5.b(document), str18, vr3.f(document, nwb.m6, 0.2f, null), document);
                        lf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
