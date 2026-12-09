package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class s95 implements zkc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s95(de deVar, zkc zkcVar, nk0 nk0Var, Context context, int i) {
        this.d = deVar;
        this.e = zkcVar;
        this.f = nk0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ma5 ma5Var;
        int i;
        boolean z;
        int i2;
        int i3;
        la5 la5Var;
        final int i4;
        CharSequence V;
        int i5;
        int i6;
        String str;
        int i7;
        qb6 qb6Var;
        String M0;
        int i8;
        int i9;
        int i10;
        TL_wallet.tonConnectSession tonconnectsession;
        int i11;
        e S;
        byte b = this.a;
        int i12 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i13 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                iwb iwbVar = (iwb) obj4;
                final qb6 qb6Var2 = (qb6) obj3;
                final ia5 ia5Var = (ia5) obj;
                String str2 = (String) obj2;
                if (ia5Var != null) {
                    int i14 = ia5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ia5Var.a;
                    String str3 = ia5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || bna.w || bna.B || njc.t0 != i12) {
                            cVar.g.u(ia5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final ma5 ma5Var2 = c.D(i12).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ia5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            uq7 uq7Var = new uq7(context, iwbVar, new View[0]);
                            uq7Var.z0(nwb.w0(nwb.a7, iwbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = bh4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            lxb.s(k, nwb.G6, iwbVar, PorterDuff.Mode.SRC_IN);
                            int i15 = nwb.i6;
                            pg0 f0 = nwb.f0(nwb.w0(i15, iwbVar), 1, -1);
                            hxb M = lxb.M(i15);
                            k.setBackground(f0);
                            lxb.j(k, f0, null, M, iwbVar);
                            k.setContentDescription(kh6.M0(2131751999, null));
                            k.setOnClickListener(new tg3(ia5Var, uq7Var, (byte) 25));
                            linearLayout2.addView(k, k1f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            lf0 lf0Var = new lf0(context);
                            lf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                qb6Var = qb6Var2;
                                lf0Var.q(ws5.p(q6d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            } else {
                                qb6Var = qb6Var2;
                            }
                            linearLayout2.addView(lf0Var, k1f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = ma5.v(context, kh6.M0(2131742575, null), 18, iwbVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, k1f.o(-1, -2));
                            TextView v2 = ma5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, iwbVar);
                            int i16 = nwb.z6;
                            lxb.X(v2, i16, iwbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, k1f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, k1f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, k1f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i17 = nwb.d6;
                            ShapeDrawable b0 = nwb.b0(M2, nwb.w0(i17, iwbVar));
                            hxb M3 = lxb.M(i17);
                            linearLayout4.setBackground(b0);
                            lxb.j(linearLayout4, b0, M3, null, iwbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i8 = 14;
                            } else {
                                M0 = kh6.M0(2131742767, null);
                                i8 = 16;
                            }
                            TextView v3 = ma5.v(context, M0, i8, iwbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = ma5.v(context, kh6.M0(2131742574, null), 14, iwbVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                lxb.X(v4, nwb.L6, iwbVar);
                                linearLayout4.addView(v4, k1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i9 = -2;
                                i10 = -1;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = ma5.v(context, "!", 12, iwbVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i18 = nwb.q7;
                                ShapeDrawable b02 = nwb.b0(M4, nwb.w0(i18, iwbVar));
                                hxb M5 = lxb.M(i18);
                                v5.setBackground(b02);
                                lxb.j(v5, b02, M5, null, iwbVar);
                                linearLayout5.addView(v5, k1f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = ma5.v(context, kh6.M0(2131742768, null), 14, iwbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i9 = -2;
                                i10 = -1;
                                linearLayout5.addView(v6, k1f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, k1f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, k1f.o(i10, i9));
                            if (equals) {
                                v3.setOnClickListener(new n15(jSONObject, uq7Var, iwbVar, (byte) 3));
                            }
                            bl3 bl3Var = new bl3(context, (byte) 1);
                            bl3Var.addView(linearLayout4);
                            linearLayout.addView(bl3Var, k1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            tq7 tq7Var = new tq7(context);
                            tq7Var.getContent().addView(linearLayout, k1f.c(-2.0f, -1));
                            uq7Var.y0(tq7Var);
                            LinearLayout j = op9.j(context, 1);
                            if (equals) {
                                TextView v7 = ma5.v(context, kh6.M0(2131742593, null), 14, iwbVar);
                                v7.setGravity(3);
                                lxb.X(v7, i16, iwbVar);
                                j.addView(v7, k1f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            l61 l61Var = new l61(iwbVar, context, true);
                            l61Var.setRoundRadius(24);
                            l61Var.e();
                            l61Var.setText(kh6.M0(2131752563, null));
                            l61 i19 = kwb.i(24, iwbVar, context, true);
                            i19.setText(kh6.M0(2131742576, null));
                            i19.setEnabled(false);
                            linearLayout6.addView(l61Var, k1f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i19, k1f.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            uq7Var.A0(j);
                            uq7Var.x0 = new qu(ia5Var, (byte) 1);
                            ii4 ii4Var = new ii4(bl3Var, ia5Var, i19, (byte) 15);
                            bl3Var.getViewTreeObserver().addOnScrollChangedListener(new od(ii4Var, (byte) 1));
                            bl3Var.getViewTreeObserver().addOnGlobalLayoutListener(new x95(ii4Var, (byte) 0));
                            final y95 y95Var = new y95(i19, l61Var, ma5Var2, ia5Var, uq7Var, iwbVar, ii4Var);
                            i19.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    y95 y95Var2 = y95Var;
                                    switch (b2) {
                                        case 0:
                                            y95Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            y95Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            l61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    y95 y95Var2 = y95Var;
                                    switch (b2) {
                                        case 0:
                                            y95Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            y95Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final ga5 ga5Var = new ga5(zArr, ia5Var, uq7Var, (byte) 0);
                            ia5Var.r = new k75(uq7Var, (byte) 2);
                            final qb6 qb6Var3 = qb6Var;
                            uq7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    qb6 qb6Var4 = qb6Var3;
                                    ia5 ia5Var2 = ia5Var;
                                    ma5 ma5Var3 = ma5Var2;
                                    Runnable runnable = ga5Var;
                                    boolean[] zArr2 = zArr;
                                    ga5 ga5Var2 = (ga5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(ga5Var2);
                                            ma5Var3.u(ia5Var2);
                                            if (qb6Var4 != null) {
                                                qb6Var4.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(ga5Var2);
                                            ma5Var3.u(ia5Var2);
                                            if (qb6Var4 != null) {
                                                qb6Var4.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            uq7Var.show();
                            bm.g3(ga5Var, Math.max(0L, i14 - ma5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            ma5Var2.u(ia5Var);
                            m41.c0(ma5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i12);
                    ma5 ma5Var3 = D.g;
                    la5 la5Var2 = ia5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final uq7 uq7Var2 = new uq7(context, iwbVar, new View[0]);
                    uq7Var2.z0(nwb.w0(nwb.a7, iwbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    lf0 lf0Var2 = new lf0(context);
                    lf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        ma5Var = ma5Var3;
                        i = i12;
                        z = equals2;
                        lf0Var2.q(ws5.p(q6d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        ma5Var = ma5Var3;
                        i = i12;
                        z = equals2;
                    }
                    linearLayout7.addView(lf0Var2, k1f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742780;
                    } else {
                        i2 = 2131742779;
                    }
                    TextView v8 = ma5.v(context, kh6.V(null, null, i2, tonconnectsession2.manifest.name), 20, iwbVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, k1f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(ma5.g(context, K0, iwbVar), k1f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    b0d b0dVar = new b0d(context, 2131232845, 24);
                    b0dVar.getCardHolderView().setMaxLines(2);
                    b0dVar.getCardHolderView().setSingleLine(false);
                    List<ka5> list = la5Var2.b;
                    long j2 = la5Var2.c;
                    b0dVar.setCardHolder(w1d.a0(((ka5) list.get(0)).a));
                    b0dVar.getBalanceView().setText(ma5.j(j2));
                    b0dVar.getUsdBalanceView().setText(D.q(j2, false));
                    linearLayout7.addView(b0dVar, k1f.o(-1, -2));
                    b0dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            uq7 uq7Var3 = uq7Var2;
                            switch (b2) {
                                case 0:
                                    ts1 ts1Var = uq7Var3.h1;
                                    if (1 < uq7Var3.i1.size() && 1 != ts1Var.getCurrentPosition()) {
                                        for (View view2 : ts1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.w1(view2);
                                            }
                                        }
                                        ts1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ts1 ts1Var2 = uq7Var3.h1;
                                    if (uq7Var3.i1.size() > 0 && ts1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ts1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.w1(view3);
                                            }
                                        }
                                        ts1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    tq7 tq7Var2 = new tq7(context);
                    tq7Var2.getContent().addView(linearLayout7, k1f.c(-2.0f, -1));
                    uq7Var2.y0(tq7Var2);
                    LinearLayout j3 = op9.j(context, 1);
                    LinearLayout j4 = op9.j(context, 0);
                    j3.addView(j4, k1f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i20 = nwb.i6;
                    pg0 f02 = nwb.f0(nwb.w0(i20, iwbVar), 1, -1);
                    hxb M6 = lxb.M(i20);
                    imageView.setBackground(f02);
                    lxb.j(imageView, f02, null, M6, iwbVar);
                    int i21 = nwb.G6;
                    lxb.s(imageView, i21, iwbVar, PorterDuff.Mode.SRC_IN);
                    w7f.a(imageView);
                    j4.addView(imageView, k1f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    lf0 lf0Var3 = new lf0(context);
                    lf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        i3 = i14;
                        la5Var = la5Var2;
                        lf0Var3.q(ws5.p(q6d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        i3 = i14;
                        la5Var = la5Var2;
                    }
                    j4.addView(lf0Var3, k1f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, k1f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    lxb.X(textView, i21, iwbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, k1f.o(-1, -2));
                    textView.setText(kh6.M0(2131742751, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        lxb.X(textView2, nwb.z6, iwbVar);
                        i4 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, k1f.o(-1, -2));
                        textView2.setText(K0);
                    } else {
                        i4 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i4;
                            uq7 uq7Var3 = uq7Var2;
                            switch (b2) {
                                case 0:
                                    ts1 ts1Var = uq7Var3.h1;
                                    if (1 < uq7Var3.i1.size() && 1 != ts1Var.getCurrentPosition()) {
                                        for (View view2 : ts1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.w1(view2);
                                            }
                                        }
                                        ts1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ts1 ts1Var2 = uq7Var3.h1;
                                    if (uq7Var3.i1.size() > 0 && ts1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ts1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.w1(view3);
                                            }
                                        }
                                        ts1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i4);
                    LinearLayout F = ma5.F(context, kh6.M0(2131742615, null), iwbVar);
                    String C = ma5.C(((ka5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i4);
                    if (list.size() > i4) {
                        Integer valueOf = Integer.valueOf(list.size() - i4);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i4] = valueOf;
                        V = kh6.V(null, null, 2131742480, objArr);
                    } else {
                        Object[] objArr2 = new Object[i4];
                        objArr2[0] = C;
                        V = kh6.V(null, null, 2131742481, objArr2);
                    }
                    F.addView(ma5.b(context, w, V, null, null, iwbVar), k1f.o(-1, -2));
                    linearLayout9.addView(F, k1f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = ma5.F(context, kh6.M0(2131742791, null), iwbVar);
                    for (ka5 ka5Var : list) {
                        if (ka5Var.b != null && ka5Var.d == null) {
                            i7 = 2131742737;
                            str = null;
                        } else {
                            str = null;
                            i7 = 2131742486;
                        }
                        F2.addView(ma5.b(context, kh6.M0(i7, str), kh6.V(str, str, 2131742481, ma5.C(ka5Var.a)), ma5.a(-ka5Var.e), ka5Var.d, iwbVar), k1f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, k1f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    bl3 bl3Var2 = new bl3(context, (byte) 2);
                    bl3Var2.setFillViewport(false);
                    bl3Var2.addView(linearLayout9);
                    j3.addView(bl3Var2, k1f.o(-1, -2));
                    tq7 tq7Var3 = new tq7(context);
                    tq7Var3.getContent().addView(j3, k1f.c(-2.0f, -1));
                    uq7Var2.y0(tq7Var3);
                    LinearLayout j5 = op9.j(context, 1);
                    TextView v9 = ma5.v(context, null, 14, iwbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new tg6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(kh6.V(null, null, 2131742703, spannableStringBuilder));
                    if (z) {
                        i5 = 8;
                    } else {
                        i5 = 0;
                    }
                    v9.setVisibility(i5);
                    lxb.X(v9, nwb.z6, iwbVar);
                    j5.addView(v9, k1f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    l61 l61Var2 = new l61(iwbVar, context, true);
                    l61Var2.setRoundRadius(24);
                    l61Var2.e();
                    l61Var2.setText(kh6.M0(2131742727, null));
                    linearLayout10.addView(l61Var2, k1f.m(1.0f, 0, 44, 0, 6, 0));
                    l61 i22 = kwb.i(24, iwbVar, context, true);
                    if (z) {
                        i6 = 2131742576;
                    } else {
                        i6 = 2131742752;
                    }
                    i22.setText(kh6.M0(i6, null));
                    i22.setEnabled(false);
                    linearLayout10.addView(i22, k1f.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    uq7Var2.A0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final ma5 ma5Var4 = ma5Var;
                    final u95 u95Var = new u95(ia5Var, zArr3, i22, l61Var2, ma5Var4, uq7Var2, zArr2, iwbVar);
                    i22.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            u95 u95Var2 = u95Var;
                            switch (b2) {
                                case 0:
                                    u95Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    u95Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    l61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            u95 u95Var2 = u95Var;
                            switch (b2) {
                                case 0:
                                    u95Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    u95Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final ga5 ga5Var2 = new ga5(zArr2, ia5Var, uq7Var2, (byte) 1);
                    long j6 = i3;
                    la5 la5Var3 = la5Var;
                    long j7 = la5Var3.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    ia5Var.r = new k75(uq7Var2, (byte) 2);
                    uq7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            qb6 qb6Var4 = qb6Var2;
                            ia5 ia5Var2 = ia5Var;
                            ma5 ma5Var32 = ma5Var4;
                            Runnable runnable = ga5Var2;
                            boolean[] zArr22 = zArr2;
                            ga5 ga5Var22 = (ga5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(ga5Var22);
                                    ma5Var32.u(ia5Var2);
                                    if (qb6Var4 != null) {
                                        qb6Var4.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(ga5Var22);
                                    ma5Var32.u(ia5Var2);
                                    if (qb6Var4 != null) {
                                        qb6Var4.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uq7Var2.show();
                    bm.g3(ga5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    h92 h92Var = new h92(zArr2, ia5Var, zArr3, i22, z, D, v9, uq7Var2, iwbVar);
                    WalletEngine2 walletEngine2 = ma5Var4.b.b;
                    if (!ia5Var.n && !ma5Var4.i(ia5Var) && ma5Var4.A(ia5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(la5Var3, new rd(ma5Var4, ia5Var, h92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(la5Var3, new p(ma5Var4, ia5Var, h92Var, (byte) 21));
                            return;
                        }
                    }
                    h92Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    m41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                xi7 xi7Var = (xi7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    xi7Var.j4(user2, false, false);
                    xi7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i12, user.id, tL_error);
                return;
            case 2:
                xb6 xb6Var = (xb6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = xb6Var.a;
                xb6Var.h = -1;
                if (!xb6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        xb6Var.c();
                        if (xb6Var.a()) {
                            xb6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i13 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i13);
                                i13++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id)) {
                                    i11 = size;
                                    if (tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(xb6Var.b).getCurrentTime()) {
                                        if (xb6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            xb6Var.c();
                                            ma5.q(xb6Var.a, xb6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new qb6(xb6Var, str7, (byte) 3));
                                            return;
                                        }
                                    }
                                } else {
                                    i11 = size;
                                }
                                size = i11;
                            }
                        }
                    }
                    int i23 = this.b;
                    if (i23 < 10) {
                        md7 md7Var = new md7(xb6Var, str5, str6, str7, i23, (byte) 20);
                        xb6Var.i = md7Var;
                        bm.g3(md7Var, 500L);
                        return;
                    }
                    xb6Var.c();
                    if (xb6Var.a()) {
                        m41.c0(kh6.M0(2131742498, null));
                        return;
                    }
                    return;
                }
                xb6Var.c();
                return;
            case 3:
                zkc zkcVar = (zkc) obj4;
                nk0 nk0Var = (nk0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    zkcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        nk0Var.d(context2, new b43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new k78(new dp1(zkcVar, context2, i12, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        bm.f3(new l75(zkcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    zkcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                l61 l61Var3 = (l61) obj6;
                vy0 vy0Var = (vy0) obj5;
                View view = (View) obj4;
                ao2 ao2Var = (ao2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                l61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new m41(vy0Var.E, vy0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i12).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i12).isTestBackend();
                    StringBuilder o = lu2.o("wear-auth: sending /token account=", i12, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    mf4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = s5d.a(ao2Var, queryParameter, currentDatacenterId, isTestBackend);
                        tfd tfdVar = new ae4(applicationContext, j55.c).i;
                        mee meeVar = new mee(tfdVar, (String) ao2Var.e, "/tg-wear-auth/token", a);
                        tfdVar.b.d(0, meeVar);
                        zpd.a(meeVar, dl5.f).addOnSuccessListener(new v7a(ao2Var, l61Var3, (byte) 27)).addOnFailureListener(new q5d(l61Var3, (byte) 1));
                        vy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        mf4.g(e4, true);
                        new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = vy0Var.E;
                if (tL_error4 != null) {
                    js8.u(frameLayout, vy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public s95(l61 l61Var, vy0 vy0Var, int i, View view, ao2 ao2Var) {
        this.c = l61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = ao2Var;
    }

    public s95(xb6 xb6Var, String str, String str2, String str3, int i) {
        this.c = xb6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public s95(Context context, int i, c cVar, iwb iwbVar, qb6 qb6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = iwbVar;
        this.f = qb6Var;
    }

    public s95(LaunchActivity launchActivity, u11 u11Var, xi7 xi7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = xi7Var;
        this.b = i;
        this.f = user;
    }
}
