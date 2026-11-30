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
public final class d55 implements zec {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public d55(hd hdVar, zec zecVar, vj0 vj0Var, Context context, int i) {
        this.d = hdVar;
        this.e = zecVar;
        this.f = vj0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        x55 x55Var;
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
                kqb kqbVar = (kqb) obj4;
                final z66 z66Var = (z66) obj3;
                final t55 t55Var = (t55) obj;
                String str2 = (String) obj2;
                if (t55Var != null) {
                    int i12 = t55Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = t55Var.a;
                    String str3 = t55Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || kha.w || kha.B || pdc.t0 != i10) {
                            cVar.g.u(t55Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final x55 x55Var2 = c.C(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(t55Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            dm7 dm7Var = new dm7(context, kqbVar, new View[0]);
                            dm7Var.F0(pqb.v0(pqb.a7, kqbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = me4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            nrb.s(k, pqb.G6, kqbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = pqb.i6;
                            hf0 f0 = pqb.f0(pqb.v0(i13, kqbVar), 1, -1);
                            jrb M = nrb.M(i13);
                            k.setBackground(f0);
                            nrb.j(k, f0, null, M, kqbVar);
                            k.setContentDescription(sc6.M0(2131751998, null));
                            k.setOnClickListener(new se3(t55Var, dm7Var, (byte) 22));
                            linearLayout2.addView(k, que.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            de0 de0Var = new de0(context);
                            de0Var.setRoundRadius(gl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                de0Var.q(io5.p(g0d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(de0Var, que.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = x55.v(context, sc6.M0(2131742634, null), 18, kqbVar);
                            v.setTypeface(gl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, que.o(-1, -2));
                            TextView v2 = x55.v(context, gl.K0(tonconnectsession2.manifest.url, false), 14, kqbVar);
                            int i14 = pqb.z6;
                            nrb.X(v2, i14, kqbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, que.o(-1, -2));
                            linearLayout2.addView(linearLayout3, que.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, que.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
                            int M2 = gl.M(16.0f);
                            int i15 = pqb.d6;
                            ShapeDrawable b0 = pqb.b0(M2, pqb.v0(i15, kqbVar));
                            jrb M3 = nrb.M(i15);
                            linearLayout4.setBackground(b0);
                            nrb.j(linearLayout4, b0, M3, null, kqbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = sc6.M0(2131742826, null);
                                i7 = 16;
                            }
                            TextView v3 = x55.v(context, M0, i7, kqbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = x55.v(context, sc6.M0(2131742633, null), 14, kqbVar);
                                v4.setGravity(3);
                                v4.setTypeface(gl.o());
                                nrb.X(v4, pqb.L6, kqbVar);
                                linearLayout4.addView(v4, que.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = x55.v(context, "!", 12, kqbVar);
                                v5.setTypeface(gl.o());
                                v5.setTextColor(-1);
                                int M4 = gl.M(8.0f);
                                int i16 = pqb.q7;
                                ShapeDrawable b02 = pqb.b0(M4, pqb.v0(i16, kqbVar));
                                jrb M5 = nrb.M(i16);
                                v5.setBackground(b02);
                                nrb.j(v5, b02, M5, null, kqbVar);
                                linearLayout5.addView(v5, que.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = x55.v(context, sc6.M0(2131742827, null), 14, kqbVar);
                                v6.setGravity(3);
                                v6.setTypeface(gl.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, que.o(-1, -2));
                                linearLayout4.addView(linearLayout5, que.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, que.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new ix4(jSONObject, dm7Var, kqbVar, (byte) 3));
                            }
                            cj3 cj3Var = new cj3(context, (byte) 1);
                            cj3Var.addView(linearLayout4);
                            linearLayout.addView(cj3Var, que.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            cm7 cm7Var = new cm7(context);
                            cm7Var.getContent().addView(linearLayout, que.c(-2.0f, -1));
                            dm7Var.E0(cm7Var);
                            LinearLayout j = ck9.j(context, 1);
                            if (equals) {
                                TextView v7 = x55.v(context, sc6.M0(2131742652, null), 14, kqbVar);
                                v7.setGravity(3);
                                nrb.X(v7, i14, kqbVar);
                                j.addView(v7, que.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                            d51 d51Var = new d51(kqbVar, context, true);
                            d51Var.setRoundRadius(24);
                            d51Var.e();
                            d51Var.setText(sc6.M0(2131752562, null));
                            d51 i17 = mqb.i(24, kqbVar, context, true);
                            i17.setText(sc6.M0(2131742635, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(d51Var, que.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, que.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            dm7Var.G0(j);
                            dm7Var.z0 = new tt(t55Var, (byte) 1);
                            of4 of4Var = new of4(cj3Var, t55Var, i17, (byte) 17);
                            cj3Var.getViewTreeObserver().addOnScrollChangedListener(new bd(of4Var, (byte) 1));
                            cj3Var.getViewTreeObserver().addOnGlobalLayoutListener(new i55(of4Var, (byte) 0));
                            final j55 j55Var = new j55(i17, d51Var, x55Var2, t55Var, dm7Var, kqbVar, of4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    j55 j55Var2 = j55Var;
                                    switch (b2) {
                                        case 0:
                                            j55Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            j55Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            d51Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    j55 j55Var2 = j55Var;
                                    switch (b2) {
                                        case 0:
                                            j55Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            j55Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final r55 r55Var = new r55(zArr, t55Var, dm7Var, (byte) 0);
                            t55Var.r = new lm4(dm7Var, (byte) 23);
                            dm7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    z66 z66Var2 = z66Var;
                                    t55 t55Var2 = t55Var;
                                    x55 x55Var3 = x55Var2;
                                    Runnable runnable = r55Var;
                                    boolean[] zArr2 = zArr;
                                    r55 r55Var2 = (r55) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            gl.r(r55Var2);
                                            x55Var3.u(t55Var2);
                                            if (z66Var2 != null) {
                                                z66Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            gl.r(r55Var2);
                                            x55Var3.u(t55Var2);
                                            if (z66Var2 != null) {
                                                z66Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            dm7Var.show();
                            gl.e3(r55Var, Math.max(0L, i12 - x55Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            x55Var2.u(t55Var);
                            e31.c0(x55.h("display signing data", e));
                            return;
                        }
                    }
                    c C = c.C(i10);
                    x55 x55Var3 = C.g;
                    w55 w55Var = t55Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final dm7 dm7Var2 = new dm7(context, kqbVar, new View[0]);
                    dm7Var2.F0(pqb.v0(pqb.a7, kqbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    de0 de0Var2 = new de0(context);
                    de0Var2.setRoundRadius(gl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        x55Var = x55Var3;
                        i = i10;
                        z = equals2;
                        de0Var2.q(io5.p(g0d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        x55Var = x55Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(de0Var2, que.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742839;
                    } else {
                        i2 = 2131742838;
                    }
                    TextView v8 = x55.v(context, sc6.V(null, null, i2, tonconnectsession2.manifest.name), 20, kqbVar);
                    v8.setTypeface(gl.o());
                    linearLayout7.addView(v8, que.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = gl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(x55.g(context, K0, kqbVar), que.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    auc aucVar = new auc(context, 2131232837, 24);
                    aucVar.getCardHolderView().setMaxLines(2);
                    aucVar.getCardHolderView().setSingleLine(false);
                    List<v55> list = w55Var.b;
                    long j2 = w55Var.c;
                    aucVar.setCardHolder(wvc.Y(((v55) list.get(0)).a));
                    aucVar.getBalanceView().setText(x55.j(j2));
                    aucVar.getUsdBalanceView().setText(C.q(j2, false));
                    linearLayout7.addView(aucVar, que.o(-1, -2));
                    aucVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            dm7 dm7Var3 = dm7Var2;
                            switch (b2) {
                                case 0:
                                    kr1 kr1Var = dm7Var3.l1;
                                    if (1 < dm7Var3.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                        for (View view2 : kr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                gl.u1(view2);
                                            }
                                        }
                                        kr1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    kr1 kr1Var2 = dm7Var3.l1;
                                    if (dm7Var3.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : kr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                gl.u1(view3);
                                            }
                                        }
                                        kr1Var2.F(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    cm7 cm7Var2 = new cm7(context);
                    cm7Var2.getContent().addView(linearLayout7, que.c(-2.0f, -1));
                    dm7Var2.E0(cm7Var2);
                    ViewGroup j3 = ck9.j(context, 1);
                    LinearLayout j4 = ck9.j(context, 0);
                    j3.addView(j4, que.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = pqb.i6;
                    hf0 f02 = pqb.f0(pqb.v0(i18, kqbVar), 1, -1);
                    jrb M6 = nrb.M(i18);
                    imageView.setBackground(f02);
                    nrb.j(imageView, f02, null, M6, kqbVar);
                    int i19 = pqb.G6;
                    nrb.s(imageView, i19, kqbVar, PorterDuff.Mode.SRC_IN);
                    g1f.a(imageView);
                    j4.addView(imageView, que.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    de0 de0Var3 = new de0(context);
                    de0Var3.setRoundRadius(gl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        de0Var3.q(io5.p(g0d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(de0Var3, que.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, que.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    nrb.X(textView, i19, kqbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, que.o(-1, -2));
                    textView.setText(sc6.M0(2131742810, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        nrb.X(textView2, pqb.z6, kqbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, que.o(-1, -2));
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
                            dm7 dm7Var3 = dm7Var2;
                            switch (b2) {
                                case 0:
                                    kr1 kr1Var = dm7Var3.l1;
                                    if (1 < dm7Var3.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                        for (View view2 : kr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                gl.u1(view2);
                                            }
                                        }
                                        kr1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    kr1 kr1Var2 = dm7Var3.l1;
                                    if (dm7Var3.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : kr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                gl.u1(view3);
                                            }
                                        }
                                        kr1Var2.F(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = x55.F(context, sc6.M0(2131742674, null), kqbVar);
                    String C2 = x55.C(((v55) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C2;
                        objArr[i3] = valueOf;
                        V = sc6.V(null, null, 2131742598, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C2;
                        V = sc6.V(null, null, 2131742599, objArr2);
                    }
                    F.addView(x55.b(context, w, V, null, null, kqbVar), que.o(-1, -2));
                    linearLayout9.addView(F, que.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = x55.F(context, sc6.M0(2131742850, null), kqbVar);
                    for (v55 v55Var : list) {
                        if (v55Var.b != null && v55Var.d == null) {
                            i6 = 2131742796;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742604;
                        }
                        F2.addView(x55.b(context, sc6.M0(i6, str), sc6.V(str, str, 2131742599, x55.C(v55Var.a)), x55.a(-v55Var.e), v55Var.d, kqbVar), que.o(-1, -2));
                    }
                    linearLayout9.addView(F2, que.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    cj3 cj3Var2 = new cj3(context, (byte) 2);
                    cj3Var2.setFillViewport(false);
                    cj3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(cj3Var2, que.o(-1, -2));
                    cm7 cm7Var3 = new cm7(context);
                    cm7Var3.getContent().addView(viewGroup2, que.c(-2.0f, -1));
                    dm7Var2.E0(cm7Var3);
                    LinearLayout j5 = ck9.j(context, 1);
                    TextView v9 = x55.v(context, null, 14, kqbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new cc6(gl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(sc6.V(null, null, 2131742762, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    nrb.X(v9, pqb.z6, kqbVar);
                    j5.addView(v9, que.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
                    d51 d51Var2 = new d51(kqbVar, context, true);
                    d51Var2.setRoundRadius(24);
                    d51Var2.e();
                    d51Var2.setText(sc6.M0(2131742786, null));
                    linearLayout10.addView(d51Var2, que.m(1.0f, 0, 44, 0, 6, 0));
                    d51 i20 = mqb.i(24, kqbVar, context, true);
                    if (z) {
                        i5 = 2131742635;
                    } else {
                        i5 = 2131742811;
                    }
                    i20.setText(sc6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, que.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    dm7Var2.G0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final x55 x55Var4 = x55Var;
                    final f55 f55Var = new f55(t55Var, zArr3, i20, d51Var2, x55Var4, dm7Var2, zArr2, kqbVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            f55 f55Var2 = f55Var;
                            switch (b2) {
                                case 0:
                                    f55Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    f55Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    d51Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            f55 f55Var2 = f55Var;
                            switch (b2) {
                                case 0:
                                    f55Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    f55Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final r55 r55Var2 = new r55(zArr2, t55Var, dm7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = w55Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    t55Var.r = new lm4(dm7Var2, (byte) 23);
                    dm7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            z66 z66Var2 = z66Var;
                            t55 t55Var2 = t55Var;
                            x55 x55Var32 = x55Var4;
                            Runnable runnable = r55Var2;
                            boolean[] zArr22 = zArr2;
                            r55 r55Var22 = (r55) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    gl.r(r55Var22);
                                    x55Var32.u(t55Var2);
                                    if (z66Var2 != null) {
                                        z66Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    gl.r(r55Var22);
                                    x55Var32.u(t55Var2);
                                    if (z66Var2 != null) {
                                        z66Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    dm7Var2.show();
                    gl.e3(r55Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    p72 p72Var = new p72(zArr2, t55Var, zArr3, i20, z, C, v9, dm7Var2, kqbVar);
                    WalletEngine2 walletEngine2 = x55Var4.b.b;
                    if (!t55Var.n && !x55Var4.i(t55Var) && x55Var4.A(t55Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(w55Var, new ft(x55Var4, t55Var, p72Var, (byte) 21));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(w55Var, new p(x55Var4, t55Var, p72Var, (byte) 21));
                            return;
                        }
                    }
                    p72Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    e31.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                m01 m01Var = (m01) obj5;
                ce7 ce7Var = (ce7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if (user2 != null) {
                    ce7Var.i4(user2, false, false);
                    ce7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                h76 h76Var = (h76) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = h76Var.a;
                h76Var.h = -1;
                if (!h76Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        h76Var.c();
                        if (h76Var.a()) {
                            h76.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(h76Var.b).getCurrentTime()) {
                                    if (h76Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        h76Var.c();
                                        x55.q(h76Var.a, h76Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new z66(h76Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        s87 s87Var = new s87(h76Var, str5, str6, str7, i21, (byte) 19);
                        h76Var.i = s87Var;
                        gl.e3(s87Var, 500L);
                        return;
                    }
                    h76Var.c();
                    if (h76Var.a()) {
                        e31.c0(sc6.M0(2131742616, null));
                        return;
                    }
                    return;
                }
                h76Var.c();
                return;
            case 3:
                zec zecVar = (zec) obj4;
                vj0 vj0Var = (vj0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj5).dismiss();
                if (tL_error3 != null) {
                    zecVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        vj0Var.c(context2, new c23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new n18(new rn1(zecVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        gl.d3(new e35(zecVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    zecVar.a(null, e3.getMessage());
                    return;
                }
            default:
                d51 d51Var3 = (d51) obj6;
                nx0 nx0Var = (nx0) obj5;
                View view = (View) obj4;
                jm2 jm2Var = (jm2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                d51Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new e31(nx0Var.F, nx0Var.J0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = ks2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    yc4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = izc.a(jm2Var, queryParameter, currentDatacenterId, isTestBackend);
                        l9d l9dVar = new mb4(applicationContext, d15.c).i;
                        d8e d8eVar = new d8e(l9dVar, (String) jm2Var.e, "/tg-wear-auth/token", a);
                        l9dVar.b.d(0, d8eVar);
                        mjd.a(d8eVar, og5.f).addOnSuccessListener(new kz9(jm2Var, d51Var3, (byte) 27)).addOnFailureListener(new gzc(d51Var3, (byte) 1));
                        nx0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        yc4.g(e4, true);
                        new e31(nx0Var.F, nx0Var.J0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = nx0Var.F;
                if (tL_error4 != null) {
                    km8.u(frameLayout, nx0Var.J0, tL_error4, false);
                    return;
                } else {
                    new e31(frameLayout, nx0Var.J0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public d55(d51 d51Var, nx0 nx0Var, int i, View view, jm2 jm2Var) {
        this.c = d51Var;
        this.d = nx0Var;
        this.b = i;
        this.e = view;
        this.f = jm2Var;
    }

    public d55(h76 h76Var, String str, String str2, String str3, int i) {
        this.c = h76Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public d55(Context context, int i, c cVar, kqb kqbVar, z66 z66Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = kqbVar;
        this.f = z66Var;
    }

    public d55(LaunchActivity launchActivity, m01 m01Var, ce7 ce7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = m01Var;
        this.e = ce7Var;
        this.b = i;
        this.f = user;
    }
}
