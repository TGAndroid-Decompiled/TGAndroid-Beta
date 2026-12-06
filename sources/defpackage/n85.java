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
import android.view.ViewGroup;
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
public final class n85 implements fkc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public n85(wd wdVar, fkc fkcVar, ik0 ik0Var, Context context, int i) {
        this.d = wdVar;
        this.e = fkcVar;
        this.f = ik0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        h95 h95Var;
        int i;
        boolean z;
        int i2;
        ViewGroup viewGroup;
        final int i3;
        CharSequence V;
        int i4;
        int i5;
        String str;
        int i6;
        String M0;
        int i7;
        int i8;
        int i9;
        TL_wallet.tonConnectSession tonconnectsession;
        e S;
        byte b = this.a;
        int i10 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i11 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                nvb nvbVar = (nvb) obj4;
                final ka6 ka6Var = (ka6) obj3;
                final d95 d95Var = (d95) obj;
                String str2 = (String) obj2;
                if (d95Var != null) {
                    int i12 = d95Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = d95Var.a;
                    String str3 = d95Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || fma.w || fma.B || uic.t0 != i10) {
                            cVar.g.u(d95Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final h95 h95Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(d95Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            mp7 mp7Var = new mp7(context, nvbVar, new View[0]);
                            mp7Var.z0(svb.w0(svb.a7, nvbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = xg4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            qwb.s(k, svb.G6, nvbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = svb.i6;
                            kg0 f0 = svb.f0(svb.w0(i13, nvbVar), 1, -1);
                            mwb M = qwb.M(i13);
                            k.setBackground(f0);
                            qwb.j(k, f0, null, M, nvbVar);
                            k.setContentDescription(fg6.M0(2131751999, null));
                            k.setOnClickListener(new og3(d95Var, mp7Var, (byte) 23));
                            linearLayout2.addView(k, n0f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            gf0 gf0Var = new gf0(context);
                            gf0Var.setRoundRadius(ul.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                gf0Var.q(sr5.p(x5d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(gf0Var, n0f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = h95.v(context, fg6.M0(2131742584, null), 18, nvbVar);
                            v.setTypeface(ul.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, n0f.o(-1, -2));
                            TextView v2 = h95.v(context, ul.K0(tonconnectsession2.manifest.url, false), 14, nvbVar);
                            int i14 = svb.z6;
                            qwb.X(v2, i14, nvbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, n0f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, n0f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, n0f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(ul.M(20.0f), ul.M(16.0f), ul.M(20.0f), ul.M(16.0f));
                            int M2 = ul.M(16.0f);
                            int i15 = svb.d6;
                            ShapeDrawable b0 = svb.b0(M2, svb.w0(i15, nvbVar));
                            mwb M3 = qwb.M(i15);
                            linearLayout4.setBackground(b0);
                            qwb.j(linearLayout4, b0, M3, null, nvbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = fg6.M0(2131742776, null);
                                i7 = 16;
                            }
                            TextView v3 = h95.v(context, M0, i7, nvbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = h95.v(context, fg6.M0(2131742583, null), 14, nvbVar);
                                v4.setGravity(3);
                                v4.setTypeface(ul.o());
                                qwb.X(v4, svb.L6, nvbVar);
                                linearLayout4.addView(v4, n0f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = h95.v(context, "!", 12, nvbVar);
                                v5.setTypeface(ul.o());
                                v5.setTextColor(-1);
                                int M4 = ul.M(8.0f);
                                int i16 = svb.q7;
                                ShapeDrawable b02 = svb.b0(M4, svb.w0(i16, nvbVar));
                                mwb M5 = qwb.M(i16);
                                v5.setBackground(b02);
                                qwb.j(v5, b02, M5, null, nvbVar);
                                linearLayout5.addView(v5, n0f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = h95.v(context, fg6.M0(2131742777, null), 14, nvbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ul.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, n0f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, n0f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, n0f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new j05(jSONObject, mp7Var, nvbVar, (byte) 3));
                            }
                            xk3 xk3Var = new xk3(context, (byte) 1);
                            xk3Var.addView(linearLayout4);
                            linearLayout.addView(xk3Var, n0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            lp7 lp7Var = new lp7(context);
                            lp7Var.getContent().addView(linearLayout, n0f.c(-2.0f, -1));
                            mp7Var.y0(lp7Var);
                            LinearLayout j = to9.j(context, 1);
                            if (equals) {
                                TextView v7 = h95.v(context, fg6.M0(2131742602, null), 14, nvbVar);
                                v7.setGravity(3);
                                qwb.X(v7, i14, nvbVar);
                                j.addView(v7, n0f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                            g61 g61Var = new g61(nvbVar, context, true);
                            g61Var.setRoundRadius(24);
                            g61Var.e();
                            g61Var.setText(fg6.M0(2131752563, null));
                            g61 i17 = pvb.i(24, nvbVar, context, true);
                            i17.setText(fg6.M0(2131742585, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(g61Var, n0f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, n0f.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            mp7Var.A0(j);
                            mp7Var.x0 = new lu(d95Var, (byte) 1);
                            ei4 ei4Var = new ei4(xk3Var, d95Var, i17, (byte) 16);
                            xk3Var.getViewTreeObserver().addOnScrollChangedListener(new pd(ei4Var, (byte) 1));
                            xk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new s85(ei4Var, (byte) 0));
                            final t85 t85Var = new t85(i17, g61Var, h95Var2, d95Var, mp7Var, nvbVar, ei4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    t85 t85Var2 = t85Var;
                                    switch (b2) {
                                        case 0:
                                            t85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            t85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            g61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    t85 t85Var2 = t85Var;
                                    switch (b2) {
                                        case 0:
                                            t85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            t85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final b95 b95Var = new b95(zArr, d95Var, mp7Var, (byte) 0);
                            d95Var.r = new sk4(mp7Var, (byte) 28);
                            mp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    ka6 ka6Var2 = ka6Var;
                                    d95 d95Var2 = d95Var;
                                    h95 h95Var3 = h95Var2;
                                    Runnable runnable = b95Var;
                                    boolean[] zArr2 = zArr;
                                    b95 b95Var2 = (b95) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            ul.r(b95Var2);
                                            h95Var3.u(d95Var2);
                                            if (ka6Var2 != null) {
                                                ka6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            ul.r(b95Var2);
                                            h95Var3.u(d95Var2);
                                            if (ka6Var2 != null) {
                                                ka6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            mp7Var.show();
                            ul.f3(b95Var, Math.max(0L, i12 - h95Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            h95Var2.u(d95Var);
                            h41.c0(h95.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    h95 h95Var3 = D.g;
                    g95 g95Var = d95Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final mp7 mp7Var2 = new mp7(context, nvbVar, new View[0]);
                    mp7Var2.z0(svb.w0(svb.a7, nvbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    gf0 gf0Var2 = new gf0(context);
                    gf0Var2.setRoundRadius(ul.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        h95Var = h95Var3;
                        i = i10;
                        z = equals2;
                        gf0Var2.q(sr5.p(x5d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        h95Var = h95Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(gf0Var2, n0f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742789;
                    } else {
                        i2 = 2131742788;
                    }
                    TextView v8 = h95.v(context, fg6.V(null, null, i2, tonconnectsession2.manifest.name), 20, nvbVar);
                    v8.setTypeface(ul.o());
                    linearLayout7.addView(v8, n0f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = ul.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(h95.g(context, K0, nvbVar), n0f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    jzc jzcVar = new jzc(context, 2131232842, 24);
                    jzcVar.getCardHolderView().setMaxLines(2);
                    jzcVar.getCardHolderView().setSingleLine(false);
                    List<f95> list = g95Var.b;
                    long j2 = g95Var.c;
                    jzcVar.setCardHolder(d1d.a0(((f95) list.get(0)).a));
                    jzcVar.getBalanceView().setText(h95.j(j2));
                    jzcVar.getUsdBalanceView().setText(D.q(j2, false));
                    linearLayout7.addView(jzcVar, n0f.o(-1, -2));
                    jzcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            mp7 mp7Var3 = mp7Var2;
                            switch (b2) {
                                case 0:
                                    os1 os1Var = mp7Var3.h1;
                                    if (1 < mp7Var3.i1.size() && 1 != os1Var.getCurrentPosition()) {
                                        for (View view2 : os1Var.getViewPages()) {
                                            if (view2 != null) {
                                                ul.v1(view2);
                                            }
                                        }
                                        os1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    os1 os1Var2 = mp7Var3.h1;
                                    if (mp7Var3.i1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : os1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                ul.v1(view3);
                                            }
                                        }
                                        os1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lp7 lp7Var2 = new lp7(context);
                    lp7Var2.getContent().addView(linearLayout7, n0f.c(-2.0f, -1));
                    mp7Var2.y0(lp7Var2);
                    ViewGroup j3 = to9.j(context, 1);
                    LinearLayout j4 = to9.j(context, 0);
                    j3.addView(j4, n0f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = svb.i6;
                    kg0 f02 = svb.f0(svb.w0(i18, nvbVar), 1, -1);
                    mwb M6 = qwb.M(i18);
                    imageView.setBackground(f02);
                    qwb.j(imageView, f02, null, M6, nvbVar);
                    int i19 = svb.G6;
                    qwb.s(imageView, i19, nvbVar, PorterDuff.Mode.SRC_IN);
                    b7f.a(imageView);
                    j4.addView(imageView, n0f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    gf0 gf0Var3 = new gf0(context);
                    gf0Var3.setRoundRadius(ul.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        gf0Var3.q(sr5.p(x5d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(gf0Var3, n0f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, n0f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ul.o());
                    qwb.X(textView, i19, nvbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, n0f.o(-1, -2));
                    textView.setText(fg6.M0(2131742760, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        qwb.X(textView2, svb.z6, nvbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, n0f.o(-1, -2));
                        textView2.setText(K0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            mp7 mp7Var3 = mp7Var2;
                            switch (b2) {
                                case 0:
                                    os1 os1Var = mp7Var3.h1;
                                    if (1 < mp7Var3.i1.size() && 1 != os1Var.getCurrentPosition()) {
                                        for (View view2 : os1Var.getViewPages()) {
                                            if (view2 != null) {
                                                ul.v1(view2);
                                            }
                                        }
                                        os1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    os1 os1Var2 = mp7Var3.h1;
                                    if (mp7Var3.i1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : os1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                ul.v1(view3);
                                            }
                                        }
                                        os1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = h95.F(context, fg6.M0(2131742624, null), nvbVar);
                    String C = h95.C(((f95) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = fg6.V(null, null, 2131742489, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = fg6.V(null, null, 2131742490, objArr2);
                    }
                    F.addView(h95.b(context, w, V, null, null, nvbVar), n0f.o(-1, -2));
                    linearLayout9.addView(F, n0f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = h95.F(context, fg6.M0(2131742800, null), nvbVar);
                    for (f95 f95Var : list) {
                        if (f95Var.b != null && f95Var.d == null) {
                            i6 = 2131742746;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742495;
                        }
                        F2.addView(h95.b(context, fg6.M0(i6, str), fg6.V(str, str, 2131742490, h95.C(f95Var.a)), h95.a(-f95Var.e), f95Var.d, nvbVar), n0f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, n0f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    xk3 xk3Var2 = new xk3(context, (byte) 2);
                    xk3Var2.setFillViewport(false);
                    xk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(xk3Var2, n0f.o(-1, -2));
                    lp7 lp7Var3 = new lp7(context);
                    lp7Var3.getContent().addView(viewGroup2, n0f.c(-2.0f, -1));
                    mp7Var2.y0(lp7Var3);
                    LinearLayout j5 = to9.j(context, 1);
                    TextView v9 = h95.v(context, null, 14, nvbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new of6(ul.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(fg6.V(null, null, 2131742712, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    qwb.X(v9, svb.z6, nvbVar);
                    j5.addView(v9, n0f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(16.0f));
                    g61 g61Var2 = new g61(nvbVar, context, true);
                    g61Var2.setRoundRadius(24);
                    g61Var2.e();
                    g61Var2.setText(fg6.M0(2131742736, null));
                    linearLayout10.addView(g61Var2, n0f.m(1.0f, 0, 44, 0, 6, 0));
                    g61 i20 = pvb.i(24, nvbVar, context, true);
                    if (z) {
                        i5 = 2131742585;
                    } else {
                        i5 = 2131742761;
                    }
                    i20.setText(fg6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, n0f.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    mp7Var2.A0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final h95 h95Var4 = h95Var;
                    final p85 p85Var = new p85(d95Var, zArr3, i20, g61Var2, h95Var4, mp7Var2, zArr2, nvbVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            p85 p85Var2 = p85Var;
                            switch (b2) {
                                case 0:
                                    p85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    p85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    g61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            p85 p85Var2 = p85Var;
                            switch (b2) {
                                case 0:
                                    p85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    p85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final b95 b95Var2 = new b95(zArr2, d95Var, mp7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = g95Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    d95Var.r = new sk4(mp7Var2, (byte) 28);
                    mp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            ka6 ka6Var2 = ka6Var;
                            d95 d95Var2 = d95Var;
                            h95 h95Var32 = h95Var4;
                            Runnable runnable = b95Var2;
                            boolean[] zArr22 = zArr2;
                            b95 b95Var22 = (b95) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    ul.r(b95Var22);
                                    h95Var32.u(d95Var2);
                                    if (ka6Var2 != null) {
                                        ka6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    ul.r(b95Var22);
                                    h95Var32.u(d95Var2);
                                    if (ka6Var2 != null) {
                                        ka6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    mp7Var2.show();
                    ul.f3(b95Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    d92 d92Var = new d92(zArr2, d95Var, zArr3, i20, z, D, v9, mp7Var2, nvbVar);
                    WalletEngine2 walletEngine2 = h95Var4.b.b;
                    if (!d95Var.n && !h95Var4.i(d95Var) && h95Var4.A(d95Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(g95Var, new yt(h95Var4, d95Var, d92Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(g95Var, new p(h95Var4, d95Var, d92Var, (byte) 21));
                            return;
                        }
                    }
                    d92Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    h41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                p11 p11Var = (p11) obj5;
                qh7 qh7Var = (qh7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (p11Var != null) {
                    p11Var.b();
                }
                if (user2 != null) {
                    qh7Var.j4(user2, false, false);
                    qh7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                sa6 sa6Var = (sa6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = sa6Var.a;
                sa6Var.h = -1;
                if (!sa6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        sa6Var.c();
                        if (sa6Var.a()) {
                            sa6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i11);
                                i11++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(sa6Var.b).getCurrentTime()) {
                                    if (sa6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        sa6Var.c();
                                        h95.q(sa6Var.a, sa6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new ka6(sa6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        hc7 hc7Var = new hc7(sa6Var, str5, str6, str7, i21, (byte) 20);
                        sa6Var.i = hc7Var;
                        ul.f3(hc7Var, 500L);
                        return;
                    }
                    sa6Var.c();
                    if (sa6Var.a()) {
                        h41.c0(fg6.M0(2131742507, null));
                        return;
                    }
                    return;
                }
                sa6Var.c();
                return;
            case 3:
                fkc fkcVar = (fkc) obj4;
                ik0 ik0Var = (ik0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((wd) obj5).dismiss();
                if (tL_error3 != null) {
                    fkcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        ik0Var.c(context2, new v33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new f68(new yo1(fkcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        ul.e3(new g65(fkcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    if4.g(e3, true);
                    fkcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                g61 g61Var3 = (g61) obj6;
                qy0 qy0Var = (qy0) obj5;
                View view = (View) obj4;
                vn2 vn2Var = (vn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                g61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new h41(qy0Var.E, qy0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder o = gu2.o("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    if4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = x4d.a(vn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        afd afdVar = new wd4(applicationContext, f45.c).i;
                        tde tdeVar = new tde(afdVar, (String) vn2Var.e, "/tg-wear-auth/token", a);
                        afdVar.b.d(0, tdeVar);
                        gpd.a(tdeVar, zj5.f).addOnSuccessListener(new b7a(vn2Var, g61Var3, (byte) 27)).addOnFailureListener(new v4d(g61Var3, (byte) 1));
                        qy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        if4.g(e4, true);
                        new h41(qy0Var.E, qy0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = qy0Var.E;
                if (tL_error4 != null) {
                    er8.u(frameLayout, qy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new h41(frameLayout, qy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public n85(g61 g61Var, qy0 qy0Var, int i, View view, vn2 vn2Var) {
        this.c = g61Var;
        this.d = qy0Var;
        this.b = i;
        this.e = view;
        this.f = vn2Var;
    }

    public n85(sa6 sa6Var, String str, String str2, String str3, int i) {
        this.c = sa6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public n85(Context context, int i, c cVar, nvb nvbVar, ka6 ka6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = nvbVar;
        this.f = ka6Var;
    }

    public n85(LaunchActivity launchActivity, p11 p11Var, qh7 qh7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = p11Var;
        this.e = qh7Var;
        this.b = i;
        this.f = user;
    }
}
