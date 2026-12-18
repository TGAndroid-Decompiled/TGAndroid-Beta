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
public final class sd implements yvc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sd(Object obj, Object obj2, Object obj3, byte b) {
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
                td tdVar = (td) this.b;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (tdVar.l == ((ValueAnimator[]) this.c)[0]) {
                    window.setDimAmount(f.floatValue());
                    ee eeVar = tdVar.o;
                    hn0 hn0Var = eeVar.H0;
                    if (hn0Var != null) {
                        hn0Var.updateColors();
                        eeVar.b1.invalidate();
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
                    cm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i4 = 0;
                    for (int i5 = 0; i5 < uRLSpanArr.length; i5++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i5]), length);
                        i4 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i5]), i4);
                    }
                    oVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i4 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = l21.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    ib.b(activity, str3);
                    ix0 webView = mVar.getWebView();
                    String str4 = sca.a().b;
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
                ep7.s1(oVar2.b0).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    ep7.s1(oVar2.b0).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.N1 = new zt(oVar2, (byte) 5);
                    return;
                }
            case 3:
                k00 k00Var = (k00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(k00Var.getContext(), (f6c) this.d, k00Var.f2, (List) obj).show();
                return;
            case 4:
                v00 v00Var = (v00) this.b;
                f6c f6cVar = (f6c) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (v00Var.g2 != null) {
                    new p5(v00Var.getContext(), f6cVar, v00Var.g2, list).show();
                    v00Var.dismiss();
                    return;
                }
                return;
            case 5:
                z30 z30Var = (z30) this.b;
                ee eeVar2 = (ee) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    eeVar2.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = ep7.s1(z30Var.a).j1(ztc.h(z30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(z30Var.a).sendRequest(tL_messages_uploadMedia, new lm(z30Var, eeVar2, (byte) 1));
                return;
            case 6:
                nx0 nx0Var = (nx0) this.b;
                String str7 = (String) this.c;
                kx0 kx0Var = (kx0) this.d;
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
                    nx0Var.u(kx0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 7:
                cj1 cj1Var = (cj1) this.b;
                yvc yvcVar = (yvc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                cj1Var.m = z2;
                cj1Var.a(tL_premium_myBoosts);
                yvcVar.a(cj1Var);
                return;
            case 8:
                zw1 zw1Var = (zw1) this.b;
                pg7 pg7Var = (pg7) this.c;
                ug7 ug7Var = (ug7) this.d;
                Long l = (Long) obj;
                if (pg7Var != null) {
                    ArrayList arrayList2 = pg7Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!zw1Var.getSendMessagesHelper().j0(l.longValue(), (ug7) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && zw1Var.j4 == 0) {
                        zw1Var.ha(false);
                        return;
                    }
                    return;
                } else if (zw1Var.getSendMessagesHelper().j0(l.longValue(), ug7Var, false)) {
                    zw1Var.Od(false);
                    if (zw1Var.j4 == 0) {
                        zw1Var.ha(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 9:
                zw1 zw1Var2 = (zw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (zw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", gz2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f2 = zw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            pj4.g(e2, true);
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
                                            String str12 = ((c23) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = ny6.m("+", str12, str8);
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
                                    str8 = ny6.m("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    zw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 10:
                Boolean bool4 = (Boolean) obj;
                ((zw1) this.b).n9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 11:
                jw1 jw1Var = (jw1) this.b;
                bf2 bf2Var = (bf2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((ee) this.c).b(200L);
                if (jw1Var.a.getMessagesController().q4.l.f && !TextUtils.isEmpty(jw1Var.a.getMessagesController().q4.Z2.f)) {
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
                FrameLayout frameLayout = new FrameLayout(jw1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    gk2 gk2Var = new gk2(1, jw1Var.a.getResourceProvider(), jw1Var.a.getParentActivity());
                    gk2Var.setBackground(j6c.K0(false));
                    gk2Var.e(on6.M0(2131748164, null), "", zArr[0], false, false);
                    if (on6.a0) {
                        M = cm.M(16.0f);
                    } else {
                        M = cm.M(8.0f);
                    }
                    if (on6.a0) {
                        M2 = cm.M(8.0f);
                    } else {
                        M2 = cm.M(16.0f);
                    }
                    gk2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    gk2Var.setOnClickListener(new ye(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jw1Var.a.getResourceProvider(), jw1Var.a.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131748155, null);
                if (objArr != null) {
                    i = 2131748157;
                } else {
                    i = 2131748158;
                }
                alertDialog$Builder.a.X = on6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748156;
                } else {
                    i2 = 2131752564;
                }
                alertDialog$Builder.g(on6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(on6.M0(2131748163, null), new ng(jw1Var, bf2Var, zArr, z, contentsettings));
                }
                jw1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 12:
                jw1 jw1Var2 = (jw1) this.b;
                ug7 ug7Var2 = (ug7) this.c;
                tv1 tv1Var = (tv1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    zw1 zw1Var3 = jw1Var2.a;
                    int D0 = ug7Var2.D0();
                    TLRPC.MessageMedia o1 = ug7.o1(ug7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    x0 x0Var = new x0(jw1Var2, ug7Var2, (byte) 26);
                    int i8 = f8b.X1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ep7.s1(zw1Var3.getCurrentAccount()).t5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d41 d41Var = new d41(zw1Var3.getContext(), zw1Var3.getResourceProvider());
                        d41Var.a.setScaleX(1.25f);
                        d41Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            d41Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            d41Var.a.setImageResource(2131231062);
                        } else {
                            ei9 ei9Var = d41Var.a;
                            if (D0 == 3) {
                                ei9Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                ei9Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                ei9Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                ei9Var.setImageResource(2131231066);
                            } else {
                                ei9Var.setScaleX(0.8f);
                                d41Var.a.setScaleY(0.8f);
                                d41Var.a.setImageDrawable(m14.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131744760, null));
                        spannableStringBuilder2.append((CharSequence) fhb.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) c71.b(on6.M0(2131744758, null), new gka(zw1Var3, x0Var, (byte) 21), zw1Var3.getResourceProvider(), null));
                        cm.E2(d41Var.b);
                        b71 b71Var = new b71(zw1Var3.getContext());
                        d41Var.b = b71Var;
                        b71Var.setSingleLine();
                        d41Var.b.setTypeface(Typeface.SANS_SERIF);
                        d41Var.b.setTextSize(1, 15.0f);
                        d41Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d41Var.b.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
                        d41Var.addView(d41Var.b, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d41Var.b.setText(fhb.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        m7c.G(d41Var.b, j6c.pj, zw1Var3.getResourceProvider());
                        d41Var.setTextColor(j6c.u0(j6c.qj, zw1Var3.getResourceProvider()));
                        d41Var.b.setSingleLine(false);
                        d41Var.b.setMaxLines(2);
                        u41 u41Var = new u41(zw1Var3.getResourceProvider(), zw1Var3.getContext(), true);
                        u41Var.e(on6.M0(2131744759, null));
                        u41Var.b = new hw9(x0Var, j, (byte) 5);
                        d41Var.setButton(u41Var);
                        d51.b0(zw1Var3).b(d41Var, 2750).j();
                        return;
                    }
                    return;
                }
                tv1Var.run();
                return;
            case 13:
                y92 y92Var = (y92) this.b;
                zw1 zw1Var4 = (zw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (zw1Var4.a8()) {
                    ek.J(zw1Var4.getParentActivity(), zw1Var4.a(), new df(y92Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                y92Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                y92Var.d.V(true);
                return;
            case 14:
                Boolean bool5 = (Boolean) obj;
                ((bp3) this.b).k4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 15:
                bp3 bp3Var = (bp3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((ee) this.c).r(150L);
                Boolean bool6 = bp3Var.K.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    bp3Var.getMessagesController().k(l3.longValue(), bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L)), null, bp3Var, false, runnable, new pe(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 16:
                h74 h74Var = (h74) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = l47.d0(h74Var.a.J.g1).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new b74(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 17:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((bf4) this.b).b.put(((af4) this.c).b, tL_factCheck);
                ((ug7) this.d).k.factcheck = tL_factCheck;
                return;
            case 18:
                Utilities.d.b(new eq1((mk4) this.b, (String) this.c, (String) this.d, (hnb) obj, (byte) 19));
                return;
            case 19:
                c cVar = (c) this.b;
                rvc rvcVar = (rvc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    rvcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.Q.put(str13, walletuseraddress);
                rvcVar.a(walletuseraddress, null);
                return;
            case 20:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (yvc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 21:
                ce5 ce5Var = (ce5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    ce5Var.h(walletstakinginfo);
                } else {
                    ce5Var.m();
                    ce5Var.g(true);
                }
                cVar3.M();
                return;
            case 22:
                wf5 wf5Var = (wf5) this.b;
                wf5Var.getClass();
                cm.f3(new eq1(wf5Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (j92) this.d, (byte) 28));
                return;
            case 23:
                wf5 wf5Var2 = (wf5) this.b;
                sf5 sf5Var = (sf5) this.c;
                ia2 ia2Var = (ia2) this.d;
                String str14 = (String) obj;
                wf5Var2.getClass();
                sf5Var.p = (sf5Var.n || wf5Var2.i(sf5Var) || !wf5Var2.A(sf5Var) || str14 != null) ? false : false;
                ia2Var.a(null, str14);
                return;
            case 24:
                wf5 wf5Var3 = (wf5) this.b;
                sf5 sf5Var2 = (sf5) this.c;
                yvc yvcVar2 = (yvc) this.d;
                String str15 = (String) obj;
                sf5Var2.m = false;
                if (sf5Var2.r == null && wf5Var3.g == sf5Var2) {
                    wf5Var3.g = null;
                }
                yvcVar2.a(str15);
                return;
            case 25:
                ig6 ig6Var = (ig6) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((jm6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    ig6Var.V1.boosts++;
                    if (ig6Var.b2 == 32 && (N0 = ep7.s1(ig6Var.a).N0(-ig6Var.U1)) != null) {
                        N0.boosts_applied++;
                    }
                    ig6Var.f1();
                    ig6Var.l1(tL_premium_boostsStatus, ig6Var.Y1);
                    cj1 cj1Var2 = ig6Var.W1;
                    if (ig6Var.V1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    cj1Var2.m = z3;
                    cj1Var2.l = true;
                    cj1Var2.a(tL_premium_myBoosts2);
                    ig6Var.h1();
                    return;
                }
                return;
            case 26:
                bi6 bi6Var = (bi6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                yf5 yf5Var = (yf5) this.d;
                Long l4 = (Long) obj;
                if (l4 == null) {
                    X1 = null;
                } else {
                    X1 = ep7.s1(bi6Var.b).X1(l4);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    bi6Var.c();
                    cyb.v(null, 2131747744, bi6.d(), null);
                    return;
                }
                yf5Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                e37 e37Var = (e37) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    e37Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 28:
                String str16 = (String) this.b;
                xf0 xf0Var = (xf0) this.c;
                String str17 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = m14.j(str16, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((k14) j2.get(i9)).c = m14.c(((k14) j2.get(i9)).c.toString());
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
                                k14 k14Var = (k14) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(m14.c(tL_messages_stickerSet.packs.get(i12).emoticon), k14Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        xf0Var.q(qy5.b(document), str17, av3.f(document, j6c.g6, 0.2f, null), document);
                        xf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                fl7 fl7Var = (fl7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    cm.f3(fl7Var);
                    return;
                }
                return;
        }
    }
}
