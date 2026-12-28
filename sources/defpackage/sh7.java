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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class sh7 implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sh7(Object obj, Object obj2, Object obj3, byte b) {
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
        vub P0;
        qzc b2;
        TLRPC.Document document;
        String str2 = null;
        boolean z2 = false;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z3 = false;
        int i3 = 0;
        Object[] objArr2 = null;
        boolean z4 = false;
        boolean z5 = true;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ph7 ph7Var = (ph7) this.d;
                rcd rcdVar = (rcd) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!rcdVar.messages.isEmpty()) {
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i4 = 0; i4 < rcdVar.users.size(); i4++) {
                        xo6Var.k(rcdVar.users.get(i4).id, rcdVar.users.get(i4));
                    }
                    for (int i5 = 0; i5 < rcdVar.chats.size(); i5++) {
                        xo6Var2.k(rcdVar.chats.get(i5).id, rcdVar.chats.get(i5));
                    }
                    for (int i6 = 0; i6 < rcdVar.messages.size(); i6++) {
                        xa7 xa7Var = new xa7(gj7Var.currentAccount, rcdVar.messages.get(i6), xo6Var, xo6Var2, true, false);
                        xa7Var.R();
                        arrayList3.add(xa7Var);
                    }
                    gj7Var.getFileLoader().m(arrayList3);
                }
                nm.h3(new i35(gj7Var, rcdVar, arrayList2, arrayList3, ph7Var, (byte) 26));
                return;
            case 1:
                oe oeVar = (oe) this.b;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (oeVar.l == ((ValueAnimator[]) this.c)[0]) {
                    window.setDimAmount(f.floatValue());
                    ze zeVar = oeVar.o;
                    in0 in0Var = zeVar.H0;
                    if (in0Var != null) {
                        in0Var.updateColors();
                        zeVar.b1.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                l lVar = (l) this.b;
                k kVar = (k) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && kVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    nm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i7 = 0;
                    for (int i8 = 0; i8 < uRLSpanArr.length; i8++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i8]), length);
                        i7 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i8]), i7);
                    }
                    lVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i7 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = e21.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        kVar.getWebView().loadUrl(str3);
                        return;
                    }
                    gb.b(activity, str3);
                    cx0 webView = kVar.getWebView();
                    String str4 = f4a.a().b;
                    if (str4 != null) {
                        str2 = str4 + URLEncoder.encode(str3);
                    }
                    webView.loadUrl(str2);
                    return;
                }
                return;
            case 3:
                l lVar2 = (l) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Boolean bool = (Boolean) obj;
                gj7.w1(lVar2.b0).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    gj7.w1(lVar2.b0).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    lVar2.a0();
                    return;
                } else {
                    LaunchActivity.P1 = new ju(lVar2, (byte) 5);
                    return;
                }
            case 4:
                t00 t00Var = (t00) this.b;
                ((boolean[]) this.c)[0] = false;
                new o5(t00Var.getContext(), (wie) this.d, t00Var.f2, (List) obj).show();
                return;
            case 5:
                e10 e10Var = (e10) this.b;
                wie wieVar = (wie) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (e10Var.g2 != null) {
                    new o5(e10Var.getContext(), wieVar, e10Var.g2, list).show();
                    e10Var.dismiss();
                    return;
                }
                return;
            case 6:
                j40 j40Var = (j40) this.b;
                ze zeVar2 = (ze) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                p3c p3cVar = (p3c) obj;
                if (p3cVar == null) {
                    zeVar2.dismiss();
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(j40Var.a).n1(b6f.h(j40Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tLMethod.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = p3cVar;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(j40Var.a).sendRequest(tLMethod, new wm(j40Var, zeVar2, (byte) 1));
                return;
            case 7:
                hx0 hx0Var = (hx0) this.b;
                String str7 = (String) this.c;
                ex0 ex0Var = (ex0) this.d;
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
                    hx0Var.u(ex0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 8:
                ji1 ji1Var = (ji1) this.b;
                d8f d8fVar = (d8f) this.d;
                bhd bhdVar = (bhd) obj;
                if (((ahd) this.c).next_level_boosts <= 0) {
                    z4 = true;
                }
                ji1Var.m = z4;
                ji1Var.a(bhdVar);
                d8fVar.a(ji1Var);
                return;
            case 9:
                yv1 yv1Var = (yv1) this.b;
                ra7 ra7Var = (ra7) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                Long l = (Long) obj;
                if (ra7Var != null) {
                    ArrayList arrayList4 = ra7Var.d;
                    for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                        if (!yv1Var.getSendMessagesHelper().j0(l.longValue(), (xa7) arrayList4.get(i9), false)) {
                            z5 = false;
                        }
                    }
                    if (z5 && yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        return;
                    }
                    return;
                } else if (yv1Var.getSendMessagesHelper().j0(l.longValue(), xa7Var2, false)) {
                    yv1Var.Zd(false);
                    if (yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
                yv1 yv1Var2 = (yv1) this.b;
                qzc qzcVar = (qzc) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (yv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (qzcVar != null) {
                        intent2.putExtra("name", hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        qzc f2 = yv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            tg4.g(e2, true);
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
                                    ArrayList arrayList6 = new ArrayList();
                                    hashMap.put(str10, arrayList6);
                                    list2 = arrayList6;
                                }
                                list2.add(obj2);
                            } else {
                                bufferedReader.close();
                                String str11 = f2.phone;
                                int i10 = 4;
                                while (true) {
                                    if (i10 >= 1) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i10));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((b03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = ss6.o("+", str12, str8);
                                            objArr2 = 1;
                                        } else {
                                            i10--;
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
                                    str8 = ss6.o("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList5.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList5);
                    yv1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 11:
                Boolean bool4 = (Boolean) obj;
                ((yv1) this.b).u9((ppb) this.d, (qzc) this.c);
                return;
            case 12:
                kv1 kv1Var = (kv1) this.b;
                od2 od2Var = (od2) this.d;
                f3d f3dVar = (f3d) obj;
                ((ze) this.c).b(200L);
                if (kv1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty((String) kv1Var.a.getMessagesController().r4.f3.g)) {
                    z = true;
                } else {
                    z = false;
                }
                if ((f3dVar == null || !f3dVar.sensitive_can_change) && z) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(kv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (f3dVar != null && f3dVar.sensitive_can_change) {
                    ni2 ni2Var = new ni2(1, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                    ni2Var.setBackground(aje.L0(false));
                    ni2Var.e(ki6.M0(2131748121, null), "", zArr[0], false, false);
                    if (ki6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    ni2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ni2Var.setOnClickListener(new kf(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131748112, null);
                if (objArr != null) {
                    i = 2131748114;
                } else {
                    i = 2131748115;
                }
                alertDialog$Builder.a.X = ki6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748113;
                } else {
                    i2 = 2131752532;
                }
                alertDialog$Builder.g(ki6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(ki6.M0(2131748120, null), new kh(kv1Var, od2Var, zArr, z, f3dVar));
                }
                kv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 13:
                kv1 kv1Var2 = (kv1) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                xu1 xu1Var = (xu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    yv1 yv1Var3 = kv1Var2.a;
                    int G0 = xa7Var3.G0();
                    TLRPC.MessageMedia s1 = xa7.s1(xa7Var3.k);
                    if (s1 instanceof TLRPC.TL_messageMediaDice) {
                        mbd mbdVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome;
                    }
                    x0 x0Var = new x0(kv1Var2, xa7Var3, (byte) 27);
                    int i11 = sya.X1;
                    jbd jbdVar = gj7.w1(yv1Var3.getCurrentAccount()).u5;
                    if (jbdVar instanceof kbd) {
                        long j = ((kbd) jbdVar).prev_stake;
                        u31 u31Var = new u31(yv1Var3.getContext(), yv1Var3.getResourceProvider());
                        u31Var.a.setScaleX(1.25f);
                        u31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            u31Var.a.setImageResource(2131231062);
                        } else if (G0 == 2) {
                            u31Var.a.setImageResource(2131231063);
                        } else {
                            sa9 sa9Var = u31Var.a;
                            if (G0 == 3) {
                                sa9Var.setImageResource(2131231064);
                            } else if (G0 == 4) {
                                sa9Var.setImageResource(2131231065);
                            } else if (G0 == 5) {
                                sa9Var.setImageResource(2131231066);
                            } else if (G0 == 6) {
                                sa9Var.setImageResource(2131231067);
                            } else {
                                sa9Var.setScaleX(0.8f);
                                u31Var.a.setScaleY(0.8f);
                                u31Var.a.setImageDrawable(nz3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131744689, null));
                        spannableStringBuilder2.append((CharSequence) s7b.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) s61.b(ki6.M0(2131744687, null), new mda(yv1Var3, x0Var, (byte) 24), yv1Var3.getResourceProvider(), null));
                        nm.F2(u31Var.b);
                        r61 r61Var = new r61(yv1Var3.getContext());
                        u31Var.b = r61Var;
                        r61Var.setSingleLine();
                        u31Var.b.setTypeface(Typeface.SANS_SERIF);
                        u31Var.b.setTextSize(1, 15.0f);
                        u31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        u31Var.b.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                        u31Var.addView(u31Var.b, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        u31Var.b.setText(s7b.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        cke.G(u31Var.b, aje.pj, yv1Var3.getResourceProvider());
                        u31Var.setTextColor(aje.u0(aje.qj, yv1Var3.getResourceProvider()));
                        u31Var.b.setSingleLine(false);
                        u31Var.b.setMaxLines(2);
                        l41 l41Var = new l41(yv1Var3.getResourceProvider(), yv1Var3.getContext(), true);
                        l41Var.e(ki6.M0(2131744688, null));
                        l41Var.b = new vx9(x0Var, j, (byte) 3);
                        u31Var.setButton(l41Var);
                        u41.b0(yv1Var3).b(u31Var, 2750).j();
                        return;
                    }
                    return;
                }
                xu1Var.run();
                return;
            case 14:
                o82 o82Var = (o82) this.b;
                yv1 yv1Var4 = (yv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (yv1Var4.f8()) {
                    qk.J(yv1Var4.getParentActivity(), yv1Var4.a(), new ag(o82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                o82Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                o82Var.d.V(true);
                return;
            case 15:
                Boolean bool5 = (Boolean) obj;
                ((zm3) this.b).k4((ppb) this.c, (LaunchActivity) this.d);
                return;
            case 16:
                zm3 zm3Var = (zm3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((ze) this.c).r(150L);
                Boolean bool6 = zm3Var.K.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    zm3Var.getMessagesController().k(l3.longValue(), zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L)), null, zm3Var, false, runnable, new cg(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 17:
                t44 t44Var = (t44) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i3 < size) {
                    Object obj3 = arrayList8.get(i3);
                    i3++;
                    rrc rrcVar = (rrc) obj3;
                    if (rrcVar instanceof trc) {
                        arrayList = ((trc) rrcVar).documents;
                    } else if (rrcVar instanceof vrc) {
                        TLRPC.TL_messages_stickerSet n0 = sy6.e0(t44Var.a.J.g1).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                        if (n0 != null) {
                            arrayList = n0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = rrcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new n44(rrcVar, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 18:
                g0c g0cVar = (g0c) obj;
                ((ic4) this.b).b.put(((hc4) this.c).b, g0cVar);
                ((xa7) this.d).k.factcheck = g0cVar;
                return;
            case 19:
                Utilities.d.b(new mp1((qh4) this.b, (String) this.c, (String) this.d, (odb) obj, (byte) 17));
                return;
            case 20:
                c cVar = (c) this.b;
                w7f w7fVar = (w7f) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    w7fVar.a(null, null);
                    return;
                }
                ?? tLObject = new TLObject();
                tLObject.user_id = 0L;
                tLObject.address = str13;
                tLObject.public_key = bArr;
                cVar.Q.put(str13, tLObject);
                w7fVar.a(tLObject, null);
                return;
            case 21:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (d8f) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 22:
                za5 za5Var = (za5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    za5Var.l(walletstakinginfo);
                } else {
                    za5Var.q(0L);
                    za5Var.k(true);
                }
                cVar3.O();
                return;
            case 23:
                sc5 sc5Var = (sc5) this.b;
                sc5Var.getClass();
                nm.h3(new mp1(sc5Var, (ssc) this.c, (String) obj, (z72) this.d, (byte) 26));
                return;
            case 24:
                sc5 sc5Var2 = (sc5) this.b;
                pc5 pc5Var = (pc5) this.c;
                y82 y82Var = (y82) this.d;
                String str14 = (String) obj;
                sc5Var2.getClass();
                if (!pc5Var.n && !sc5Var2.i(pc5Var) && sc5Var2.A(pc5Var) && str14 == null) {
                    z3 = true;
                }
                pc5Var.p = z3;
                y82Var.a(null, str14);
                return;
            case 25:
                sc5 sc5Var3 = (sc5) this.b;
                pc5 pc5Var2 = (pc5) this.c;
                d8f d8fVar2 = (d8f) this.d;
                String str15 = (String) obj;
                pc5Var2.m = false;
                if (pc5Var2.r == null && sc5Var3.g == pc5Var2) {
                    sc5Var3.g = null;
                }
                d8fVar2.a(str15);
                return;
            case 26:
                gb6 gb6Var = (gb6) this.b;
                bhd bhdVar2 = (bhd) this.d;
                ahd ahdVar = (ahd) obj;
                ((fh6) this.c).setLoading(false);
                if (ahdVar != null) {
                    gb6Var.V1.boosts++;
                    if (gb6Var.b2 == 32 && (P0 = gj7.w1(gb6Var.a).P0(-gb6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    gb6Var.g1();
                    gb6Var.m1(ahdVar, gb6Var.Y1);
                    ji1 ji1Var2 = gb6Var.W1;
                    if (gb6Var.V1.next_level_boosts <= 0) {
                        z2 = true;
                    }
                    ji1Var2.m = z2;
                    ji1Var2.l = true;
                    ji1Var2.a(bhdVar2);
                    gb6Var.i1();
                    return;
                }
                return;
            case 27:
                zc6 zc6Var = (zc6) this.b;
                qzc[] qzcVarArr = (qzc[]) this.c;
                ke5 ke5Var = (ke5) this.d;
                Long l4 = (Long) obj;
                if (l4 == null) {
                    b2 = null;
                } else {
                    b2 = gj7.w1(zc6Var.b).b2(l4);
                }
                qzcVarArr[0] = b2;
                if (b2 == null) {
                    zc6Var.c();
                    emb.w(null, 2131747703, zc6.d(), null);
                    return;
                }
                ke5Var.run();
                return;
            case 28:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                lx6 lx6Var = (lx6) this.d;
                ArrayList arrayList9 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList9;
                    lx6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            default:
                String str16 = (String) this.b;
                cg0 cg0Var = (cg0) this.c;
                String str17 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = nz3.j(str16, null);
                    for (int i12 = 0; i12 < j2.size(); i12++) {
                        ((lz3) j2.get(i12)).c = nz3.c(((lz3) j2.get(i12)).c.toString());
                    }
                    int i13 = 0;
                    while (true) {
                        if (i13 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i13);
                            int size2 = j2.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                Object obj4 = j2.get(i14);
                                i14++;
                                lz3 lz3Var = (lz3) obj4;
                                for (int i15 = 0; i15 < tL_messages_stickerSet.packs.size(); i15++) {
                                    if (!tL_messages_stickerSet.packs.get(i15).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(nz3.c(tL_messages_stickerSet.packs.get(i15).emoticon), lz3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i13++;
                    }
                    if (document != null) {
                        cg0Var.q(yt5.b(document), str17, at3.f(document, aje.g6, 0.2f, null), document);
                        cg0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
