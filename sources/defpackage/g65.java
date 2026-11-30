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
public final class g65 implements ggc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public g65(id idVar, ggc ggcVar, vj0 vj0Var, Context context, int i) {
        this.d = idVar;
        this.e = ggcVar;
        this.f = vj0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        a75 a75Var;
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
                trb trbVar = (trb) obj4;
                final d86 d86Var = (d86) obj3;
                final w65 w65Var = (w65) obj;
                String str2 = (String) obj2;
                if (w65Var != null) {
                    int i12 = w65Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = w65Var.a;
                    String str3 = w65Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || qia.w || qia.B || wec.t0 != i10) {
                            cVar.g.u(w65Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final a75 a75Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(w65Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            fn7 fn7Var = new fn7(context, trbVar, new View[0]);
                            fn7Var.F0(xrb.v0(xrb.a7, trbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = se4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            vsb.s(k, xrb.G6, trbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = xrb.i6;
                            hf0 f0 = xrb.f0(xrb.v0(i13, trbVar), 1, -1);
                            rsb M = vsb.M(i13);
                            k.setBackground(f0);
                            vsb.j(k, f0, null, M, trbVar);
                            k.setContentDescription(xd6.M0(2131751998, null));
                            k.setOnClickListener(new ve3(w65Var, fn7Var, (byte) 22));
                            linearLayout2.addView(k, rwe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            de0 de0Var = new de0(context);
                            de0Var.setRoundRadius(hl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                de0Var.q(mp5.p(y1d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(de0Var, rwe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = a75.v(context, xd6.M0(2131742634, null), 18, trbVar);
                            v.setTypeface(hl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, rwe.o(-1, -2));
                            TextView v2 = a75.v(context, hl.K0(tonconnectsession2.manifest.url, false), 14, trbVar);
                            int i14 = xrb.z6;
                            vsb.X(v2, i14, trbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, rwe.o(-1, -2));
                            linearLayout2.addView(linearLayout3, rwe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, rwe.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(hl.M(20.0f), hl.M(16.0f), hl.M(20.0f), hl.M(16.0f));
                            int M2 = hl.M(16.0f);
                            int i15 = xrb.d6;
                            ShapeDrawable b0 = xrb.b0(M2, xrb.v0(i15, trbVar));
                            rsb M3 = vsb.M(i15);
                            linearLayout4.setBackground(b0);
                            vsb.j(linearLayout4, b0, M3, null, trbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = xd6.M0(2131742826, null);
                                i7 = 16;
                            }
                            TextView v3 = a75.v(context, M0, i7, trbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = a75.v(context, xd6.M0(2131742633, null), 14, trbVar);
                                v4.setGravity(3);
                                v4.setTypeface(hl.o());
                                vsb.X(v4, xrb.L6, trbVar);
                                linearLayout4.addView(v4, rwe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = a75.v(context, "!", 12, trbVar);
                                v5.setTypeface(hl.o());
                                v5.setTextColor(-1);
                                int M4 = hl.M(8.0f);
                                int i16 = xrb.q7;
                                ShapeDrawable b02 = xrb.b0(M4, xrb.v0(i16, trbVar));
                                rsb M5 = vsb.M(i16);
                                v5.setBackground(b02);
                                vsb.j(v5, b02, M5, null, trbVar);
                                linearLayout5.addView(v5, rwe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = a75.v(context, xd6.M0(2131742827, null), 14, trbVar);
                                v6.setGravity(3);
                                v6.setTypeface(hl.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, rwe.o(-1, -2));
                                linearLayout4.addView(linearLayout5, rwe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, rwe.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new dy4(jSONObject, fn7Var, trbVar, (byte) 3));
                            }
                            fj3 fj3Var = new fj3(context, (byte) 1);
                            fj3Var.addView(linearLayout4);
                            linearLayout.addView(fj3Var, rwe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            en7 en7Var = new en7(context);
                            en7Var.getContent().addView(linearLayout, rwe.c(-2.0f, -1));
                            fn7Var.E0(en7Var);
                            LinearLayout i17 = jl9.i(context, 1);
                            if (equals) {
                                TextView v7 = a75.v(context, xd6.M0(2131742652, null), 14, trbVar);
                                v7.setGravity(3);
                                vsb.X(v7, i14, trbVar);
                                i17.addView(v7, rwe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                            d51 d51Var = new d51(trbVar, context, true);
                            d51Var.setRoundRadius(24);
                            d51Var.e();
                            d51Var.setText(xd6.M0(2131752562, null));
                            d51 i18 = irb.i(24, trbVar, context, true);
                            i18.setText(xd6.M0(2131742635, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(d51Var, rwe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, rwe.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            fn7Var.G0(i17);
                            fn7Var.z0 = new tt(w65Var, (byte) 1);
                            uf4 uf4Var = new uf4(fj3Var, w65Var, i18, (byte) 17);
                            fj3Var.getViewTreeObserver().addOnScrollChangedListener(new cd(uf4Var, (byte) 1));
                            fj3Var.getViewTreeObserver().addOnGlobalLayoutListener(new l65(uf4Var, (byte) 0));
                            final m65 m65Var = new m65(i18, d51Var, a75Var2, w65Var, fn7Var, trbVar, uf4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m65 m65Var2 = m65Var;
                                    switch (b2) {
                                        case 0:
                                            m65Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            m65Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            d51Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m65 m65Var2 = m65Var;
                                    switch (b2) {
                                        case 0:
                                            m65Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            m65Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final u65 u65Var = new u65(zArr, w65Var, fn7Var, (byte) 0);
                            w65Var.r = new qm4(fn7Var, (byte) 25);
                            fn7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    d86 d86Var2 = d86Var;
                                    w65 w65Var2 = w65Var;
                                    a75 a75Var3 = a75Var2;
                                    Runnable runnable = u65Var;
                                    boolean[] zArr2 = zArr;
                                    u65 u65Var2 = (u65) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            hl.r(u65Var2);
                                            a75Var3.u(w65Var2);
                                            if (d86Var2 != null) {
                                                d86Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            hl.r(u65Var2);
                                            a75Var3.u(w65Var2);
                                            if (d86Var2 != null) {
                                                d86Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            fn7Var.show();
                            hl.e3(u65Var, Math.max(0L, i12 - a75Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            a75Var2.u(w65Var);
                            e31.c0(a75.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    a75 a75Var3 = D.g;
                    z65 z65Var = w65Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final fn7 fn7Var2 = new fn7(context, trbVar, new View[0]);
                    fn7Var2.F0(xrb.v0(xrb.a7, trbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    de0 de0Var2 = new de0(context);
                    de0Var2.setRoundRadius(hl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        a75Var = a75Var3;
                        i = i10;
                        z = equals2;
                        de0Var2.q(mp5.p(y1d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        a75Var = a75Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(de0Var2, rwe.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742839;
                    } else {
                        i2 = 2131742838;
                    }
                    TextView v8 = a75.v(context, xd6.V(null, null, i2, tonconnectsession2.manifest.name), 20, trbVar);
                    v8.setTypeface(hl.o());
                    linearLayout7.addView(v8, rwe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = hl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(a75.g(context, K0, trbVar), rwe.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    lvc lvcVar = new lvc(context, 2131232837, 24);
                    lvcVar.getCardHolderView().setMaxLines(2);
                    lvcVar.getCardHolderView().setSingleLine(false);
                    List<y65> list = z65Var.b;
                    long j = z65Var.c;
                    lvcVar.setCardHolder(hxc.Z(((y65) list.get(0)).a));
                    lvcVar.getBalanceView().setText(a75.j(j));
                    lvcVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(lvcVar, rwe.o(-1, -2));
                    lvcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            fn7 fn7Var3 = fn7Var2;
                            switch (b2) {
                                case 0:
                                    kr1 kr1Var = fn7Var3.l1;
                                    if (1 < fn7Var3.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                        for (View view2 : kr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                hl.u1(view2);
                                            }
                                        }
                                        kr1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    kr1 kr1Var2 = fn7Var3.l1;
                                    if (fn7Var3.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : kr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                hl.u1(view3);
                                            }
                                        }
                                        kr1Var2.F(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    en7 en7Var2 = new en7(context);
                    en7Var2.getContent().addView(linearLayout7, rwe.c(-2.0f, -1));
                    fn7Var2.E0(en7Var2);
                    ViewGroup i19 = jl9.i(context, 1);
                    LinearLayout i20 = jl9.i(context, 0);
                    i19.addView(i20, rwe.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = xrb.i6;
                    hf0 f02 = xrb.f0(xrb.v0(i21, trbVar), 1, -1);
                    rsb M6 = vsb.M(i21);
                    imageView.setBackground(f02);
                    vsb.j(imageView, f02, null, M6, trbVar);
                    int i22 = xrb.G6;
                    vsb.s(imageView, i22, trbVar, PorterDuff.Mode.SRC_IN);
                    c3f.a(imageView);
                    i20.addView(imageView, rwe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    de0 de0Var3 = new de0(context);
                    de0Var3.setRoundRadius(hl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        de0Var3.q(mp5.p(y1d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(de0Var3, rwe.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, rwe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hl.o());
                    vsb.X(textView, i22, trbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, rwe.o(-1, -2));
                    textView.setText(xd6.M0(2131742810, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        vsb.X(textView2, xrb.z6, trbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, rwe.o(-1, -2));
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
                            fn7 fn7Var3 = fn7Var2;
                            switch (b2) {
                                case 0:
                                    kr1 kr1Var = fn7Var3.l1;
                                    if (1 < fn7Var3.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                        for (View view2 : kr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                hl.u1(view2);
                                            }
                                        }
                                        kr1Var.F(1);
                                        return;
                                    }
                                    return;
                                default:
                                    kr1 kr1Var2 = fn7Var3.l1;
                                    if (fn7Var3.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : kr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                hl.u1(view3);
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
                    LinearLayout F = a75.F(context, xd6.M0(2131742674, null), trbVar);
                    String C = a75.C(((y65) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = xd6.V(null, null, 2131742539, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = xd6.V(null, null, 2131742540, objArr2);
                    }
                    F.addView(a75.b(context, w, V, null, null, trbVar), rwe.o(-1, -2));
                    linearLayout9.addView(F, rwe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = a75.F(context, xd6.M0(2131742850, null), trbVar);
                    for (y65 y65Var : list) {
                        if (y65Var.b != null && y65Var.d == null) {
                            i6 = 2131742796;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742545;
                        }
                        F2.addView(a75.b(context, xd6.M0(i6, str), xd6.V(str, str, 2131742540, a75.C(y65Var.a)), a75.a(-y65Var.e), y65Var.d, trbVar), rwe.o(-1, -2));
                    }
                    linearLayout9.addView(F2, rwe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    fj3 fj3Var2 = new fj3(context, (byte) 2);
                    fj3Var2.setFillViewport(false);
                    fj3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(fj3Var2, rwe.o(-1, -2));
                    en7 en7Var3 = new en7(context);
                    en7Var3.getContent().addView(viewGroup2, rwe.c(-2.0f, -1));
                    fn7Var2.E0(en7Var3);
                    LinearLayout i23 = jl9.i(context, 1);
                    TextView v9 = a75.v(context, null, 14, trbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new gd6(hl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(xd6.V(null, null, 2131742762, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    vsb.X(v9, xrb.z6, trbVar);
                    i23.addView(v9, rwe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(16.0f));
                    d51 d51Var2 = new d51(trbVar, context, true);
                    d51Var2.setRoundRadius(24);
                    d51Var2.e();
                    d51Var2.setText(xd6.M0(2131742786, null));
                    linearLayout10.addView(d51Var2, rwe.m(1.0f, 0, 44, 0, 6, 0));
                    d51 i24 = irb.i(24, trbVar, context, true);
                    if (z) {
                        i5 = 2131742635;
                    } else {
                        i5 = 2131742811;
                    }
                    i24.setText(xd6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, rwe.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    fn7Var2.G0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final a75 a75Var4 = a75Var;
                    final i65 i65Var = new i65(w65Var, zArr3, i24, d51Var2, a75Var4, fn7Var2, zArr2, trbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            i65 i65Var2 = i65Var;
                            switch (b2) {
                                case 0:
                                    i65Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    i65Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    d51Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            i65 i65Var2 = i65Var;
                            switch (b2) {
                                case 0:
                                    i65Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    i65Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final u65 u65Var2 = new u65(zArr2, w65Var, fn7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = z65Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    w65Var.r = new qm4(fn7Var2, (byte) 25);
                    fn7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            d86 d86Var2 = d86Var;
                            w65 w65Var2 = w65Var;
                            a75 a75Var32 = a75Var4;
                            Runnable runnable = u65Var2;
                            boolean[] zArr22 = zArr2;
                            u65 u65Var22 = (u65) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    hl.r(u65Var22);
                                    a75Var32.u(w65Var2);
                                    if (d86Var2 != null) {
                                        d86Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    hl.r(u65Var22);
                                    a75Var32.u(w65Var2);
                                    if (d86Var2 != null) {
                                        d86Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    fn7Var2.show();
                    hl.e3(u65Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    q72 q72Var = new q72(zArr2, w65Var, zArr3, i24, z, D, v9, fn7Var2, trbVar);
                    WalletEngine2 walletEngine2 = a75Var4.b.b;
                    if (!w65Var.n && !a75Var4.i(w65Var) && a75Var4.A(w65Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(z65Var, new ft(a75Var4, w65Var, q72Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(z65Var, new p(a75Var4, w65Var, q72Var, (byte) 21));
                            return;
                        }
                    }
                    q72Var.a(null, "Request expired, was processed, or the wallet changed");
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
                ef7 ef7Var = (ef7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if (user2 != null) {
                    ef7Var.i4(user2, false, false);
                    ef7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                k86 k86Var = (k86) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = k86Var.a;
                k86Var.h = -1;
                if (!k86Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        k86Var.c();
                        if (k86Var.a()) {
                            k86.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(k86Var.b).getCurrentTime()) {
                                    if (k86Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        k86Var.c();
                                        a75.q(k86Var.a, k86Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new d86(k86Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        u97 u97Var = new u97(k86Var, str5, str6, str7, i25, (byte) 20);
                        k86Var.i = u97Var;
                        hl.e3(u97Var, 500L);
                        return;
                    }
                    k86Var.c();
                    if (k86Var.a()) {
                        e31.c0(xd6.M0(2131742557, null));
                        return;
                    }
                    return;
                }
                k86Var.c();
                return;
            case 3:
                ggc ggcVar = (ggc) obj4;
                vj0 vj0Var = (vj0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((id) obj5).dismiss();
                if (tL_error3 != null) {
                    ggcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        vj0Var.c(context2, new d23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new u28(new rn1(ggcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                        hl.d3(new z35(ggcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    ggcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                d51 d51Var3 = (d51) obj6;
                nx0 nx0Var = (nx0) obj5;
                View view = (View) obj4;
                km2 km2Var = (km2) obj3;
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
                    StringBuilder o = ls2.o("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    ed4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = y0d.a(km2Var, queryParameter, currentDatacenterId, isTestBackend);
                        dbd dbdVar = new sb4(applicationContext, x15.c).i;
                        x9e x9eVar = new x9e(dbdVar, (String) km2Var.e, "/tg-wear-auth/token", a);
                        dbdVar.b.d(0, x9eVar);
                        ild.a(x9eVar, sh5.f).addOnSuccessListener(new r0a(km2Var, d51Var3, (byte) 27)).addOnFailureListener(new w0d(d51Var3, (byte) 1));
                        nx0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ed4.g(e4, true);
                        new e31(nx0Var.F, nx0Var.J0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = nx0Var.F;
                if (tL_error4 != null) {
                    tn8.u(frameLayout, nx0Var.J0, tL_error4, false);
                    return;
                } else {
                    new e31(frameLayout, nx0Var.J0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public g65(d51 d51Var, nx0 nx0Var, int i, View view, km2 km2Var) {
        this.c = d51Var;
        this.d = nx0Var;
        this.b = i;
        this.e = view;
        this.f = km2Var;
    }

    public g65(k86 k86Var, String str, String str2, String str3, int i) {
        this.c = k86Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public g65(Context context, int i, c cVar, trb trbVar, d86 d86Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = trbVar;
        this.f = d86Var;
    }

    public g65(LaunchActivity launchActivity, m01 m01Var, ef7 ef7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = m01Var;
        this.e = ef7Var;
        this.b = i;
        this.f = user;
    }
}
