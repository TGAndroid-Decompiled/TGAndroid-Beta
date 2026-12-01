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
public final class e75 implements lhc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public e75(hd hdVar, lhc lhcVar, m33 m33Var, Context context, int i) {
        this.d = hdVar;
        this.e = lhcVar;
        this.f = m33Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        y75 y75Var;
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
                ysb ysbVar = (ysb) obj4;
                final a96 a96Var = (a96) obj3;
                final u75 u75Var = (u75) obj;
                String str2 = (String) obj2;
                if (u75Var != null) {
                    int i12 = u75Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = u75Var.a;
                    String str3 = u75Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || vja.w || vja.B || bgc.t0 != i10) {
                            cVar.g.u(u75Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final y75 y75Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(u75Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            fo7 fo7Var = new fo7(context, ysbVar, new View[0]);
                            fo7Var.z0(ctb.v0(ctb.a7, ysbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = of4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            aub.s(k, ctb.G6, ysbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = ctb.i6;
                            rf0 f0 = ctb.f0(ctb.v0(i13, ysbVar), 1, -1);
                            wtb M = aub.M(i13);
                            k.setBackground(f0);
                            aub.j(k, f0, null, M, ysbVar);
                            k.setContentDescription(ve6.M0(2131751998, null));
                            k.setOnClickListener(new pf3(u75Var, fo7Var, (byte) 22));
                            linearLayout2.addView(k, uxe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            ne0 ne0Var = new ne0(context);
                            ne0Var.setRoundRadius(gl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                ne0Var.q(jq5.p(b3d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(ne0Var, uxe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = y75.v(context, ve6.M0(2131742634, null), 18, ysbVar);
                            v.setTypeface(gl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, uxe.o(-1, -2));
                            TextView v2 = y75.v(context, gl.K0(tonconnectsession2.manifest.url, false), 14, ysbVar);
                            int i14 = ctb.z6;
                            aub.X(v2, i14, ysbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, uxe.o(-1, -2));
                            linearLayout2.addView(linearLayout3, uxe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, uxe.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
                            int M2 = gl.M(16.0f);
                            int i15 = ctb.d6;
                            ShapeDrawable b0 = ctb.b0(M2, ctb.v0(i15, ysbVar));
                            wtb M3 = aub.M(i15);
                            linearLayout4.setBackground(b0);
                            aub.j(linearLayout4, b0, M3, null, ysbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ve6.M0(2131742826, null);
                                i7 = 16;
                            }
                            TextView v3 = y75.v(context, M0, i7, ysbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = y75.v(context, ve6.M0(2131742633, null), 14, ysbVar);
                                v4.setGravity(3);
                                v4.setTypeface(gl.o());
                                aub.X(v4, ctb.L6, ysbVar);
                                linearLayout4.addView(v4, uxe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = y75.v(context, "!", 12, ysbVar);
                                v5.setTypeface(gl.o());
                                v5.setTextColor(-1);
                                int M4 = gl.M(8.0f);
                                int i16 = ctb.q7;
                                ShapeDrawable b02 = ctb.b0(M4, ctb.v0(i16, ysbVar));
                                wtb M5 = aub.M(i16);
                                v5.setBackground(b02);
                                aub.j(v5, b02, M5, null, ysbVar);
                                linearLayout5.addView(v5, uxe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = y75.v(context, ve6.M0(2131742827, null), 14, ysbVar);
                                v6.setGravity(3);
                                v6.setTypeface(gl.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, uxe.o(-1, -2));
                                linearLayout4.addView(linearLayout5, uxe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, uxe.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new az4(jSONObject, fo7Var, ysbVar, (byte) 3));
                            }
                            yj3 yj3Var = new yj3(context, (byte) 1);
                            yj3Var.addView(linearLayout4);
                            linearLayout.addView(yj3Var, uxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            eo7 eo7Var = new eo7(context);
                            eo7Var.getContent().addView(linearLayout, uxe.c(-2.0f, -1));
                            fo7Var.y0(eo7Var);
                            LinearLayout i17 = mm9.i(context, 1);
                            if (equals) {
                                TextView v7 = y75.v(context, ve6.M0(2131742652, null), 14, ysbVar);
                                v7.setGravity(3);
                                aub.X(v7, i14, ysbVar);
                                i17.addView(v7, uxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                            o51 o51Var = new o51(ysbVar, context, true);
                            o51Var.setRoundRadius(24);
                            o51Var.e();
                            o51Var.setText(ve6.M0(2131752562, null));
                            o51 i18 = nsb.i(24, ysbVar, context, true);
                            i18.setText(ve6.M0(2131742635, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o51Var, uxe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, uxe.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            fo7Var.A0(i17);
                            fo7Var.x0 = new st(u75Var, (byte) 1);
                            ug4 ug4Var = new ug4(yj3Var, u75Var, i18, (byte) 16);
                            yj3Var.getViewTreeObserver().addOnScrollChangedListener(new bd(ug4Var, (byte) 1));
                            yj3Var.getViewTreeObserver().addOnGlobalLayoutListener(new j75(ug4Var, (byte) 0));
                            final k75 k75Var = new k75(i18, o51Var, y75Var2, u75Var, fo7Var, ysbVar, ug4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    k75 k75Var2 = k75Var;
                                    switch (b2) {
                                        case 0:
                                            k75Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            k75Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o51Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    k75 k75Var2 = k75Var;
                                    switch (b2) {
                                        case 0:
                                            k75Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            k75Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final s75 s75Var = new s75(zArr, u75Var, fo7Var, (byte) 0);
                            u75Var.r = new ql4(fo7Var, (byte) 26);
                            fo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    a96 a96Var2 = a96Var;
                                    u75 u75Var2 = u75Var;
                                    y75 y75Var3 = y75Var2;
                                    Runnable runnable = s75Var;
                                    boolean[] zArr2 = zArr;
                                    s75 s75Var2 = (s75) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            gl.r(s75Var2);
                                            y75Var3.u(u75Var2);
                                            if (a96Var2 != null) {
                                                a96Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            gl.r(s75Var2);
                                            y75Var3.u(u75Var2);
                                            if (a96Var2 != null) {
                                                a96Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            fo7Var.show();
                            gl.e3(s75Var, Math.max(0L, i12 - y75Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            y75Var2.u(u75Var);
                            p31.c0(y75.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    y75 y75Var3 = D.g;
                    x75 x75Var = u75Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final fo7 fo7Var2 = new fo7(context, ysbVar, new View[0]);
                    fo7Var2.z0(ctb.v0(ctb.a7, ysbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    ne0 ne0Var2 = new ne0(context);
                    ne0Var2.setRoundRadius(gl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        y75Var = y75Var3;
                        i = i10;
                        z = equals2;
                        ne0Var2.q(jq5.p(b3d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        y75Var = y75Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(ne0Var2, uxe.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742839;
                    } else {
                        i2 = 2131742838;
                    }
                    TextView v8 = y75.v(context, ve6.V(null, null, i2, tonconnectsession2.manifest.name), 20, ysbVar);
                    v8.setTypeface(gl.o());
                    linearLayout7.addView(v8, uxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = gl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(y75.g(context, K0, ysbVar), uxe.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    owc owcVar = new owc(context, 2131232837, 24);
                    owcVar.getCardHolderView().setMaxLines(2);
                    owcVar.getCardHolderView().setSingleLine(false);
                    List<w75> list = x75Var.b;
                    long j = x75Var.c;
                    owcVar.setCardHolder(lyc.Z(((w75) list.get(0)).a));
                    owcVar.getBalanceView().setText(y75.j(j));
                    owcVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(owcVar, uxe.o(-1, -2));
                    owcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            fo7 fo7Var3 = fo7Var2;
                            switch (b2) {
                                case 0:
                                    vr1 vr1Var = fo7Var3.h1;
                                    if (1 < fo7Var3.i1.size() && 1 != vr1Var.getCurrentPosition()) {
                                        for (View view2 : vr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                gl.u1(view2);
                                            }
                                        }
                                        vr1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    vr1 vr1Var2 = fo7Var3.h1;
                                    if (fo7Var3.i1.size() > 0 && vr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : vr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                gl.u1(view3);
                                            }
                                        }
                                        vr1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    eo7 eo7Var2 = new eo7(context);
                    eo7Var2.getContent().addView(linearLayout7, uxe.c(-2.0f, -1));
                    fo7Var2.y0(eo7Var2);
                    ViewGroup i19 = mm9.i(context, 1);
                    LinearLayout i20 = mm9.i(context, 0);
                    i19.addView(i20, uxe.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = ctb.i6;
                    rf0 f02 = ctb.f0(ctb.v0(i21, ysbVar), 1, -1);
                    wtb M6 = aub.M(i21);
                    imageView.setBackground(f02);
                    aub.j(imageView, f02, null, M6, ysbVar);
                    int i22 = ctb.G6;
                    aub.s(imageView, i22, ysbVar, PorterDuff.Mode.SRC_IN);
                    f4f.a(imageView);
                    i20.addView(imageView, uxe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    ne0 ne0Var3 = new ne0(context);
                    ne0Var3.setRoundRadius(gl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        ne0Var3.q(jq5.p(b3d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(ne0Var3, uxe.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, uxe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    aub.X(textView, i22, ysbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, uxe.o(-1, -2));
                    textView.setText(ve6.M0(2131742810, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        aub.X(textView2, ctb.z6, ysbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, uxe.o(-1, -2));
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
                            fo7 fo7Var3 = fo7Var2;
                            switch (b2) {
                                case 0:
                                    vr1 vr1Var = fo7Var3.h1;
                                    if (1 < fo7Var3.i1.size() && 1 != vr1Var.getCurrentPosition()) {
                                        for (View view2 : vr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                gl.u1(view2);
                                            }
                                        }
                                        vr1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    vr1 vr1Var2 = fo7Var3.h1;
                                    if (fo7Var3.i1.size() > 0 && vr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : vr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                gl.u1(view3);
                                            }
                                        }
                                        vr1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = y75.F(context, ve6.M0(2131742674, null), ysbVar);
                    String C = y75.C(((w75) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ve6.V(null, null, 2131742539, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ve6.V(null, null, 2131742540, objArr2);
                    }
                    F.addView(y75.b(context, w, V, null, null, ysbVar), uxe.o(-1, -2));
                    linearLayout9.addView(F, uxe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = y75.F(context, ve6.M0(2131742850, null), ysbVar);
                    for (w75 w75Var : list) {
                        if (w75Var.b != null && w75Var.d == null) {
                            i6 = 2131742796;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742545;
                        }
                        F2.addView(y75.b(context, ve6.M0(i6, str), ve6.V(str, str, 2131742540, y75.C(w75Var.a)), y75.a(-w75Var.e), w75Var.d, ysbVar), uxe.o(-1, -2));
                    }
                    linearLayout9.addView(F2, uxe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    yj3 yj3Var2 = new yj3(context, (byte) 2);
                    yj3Var2.setFillViewport(false);
                    yj3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(yj3Var2, uxe.o(-1, -2));
                    eo7 eo7Var3 = new eo7(context);
                    eo7Var3.getContent().addView(viewGroup2, uxe.c(-2.0f, -1));
                    fo7Var2.y0(eo7Var3);
                    LinearLayout i23 = mm9.i(context, 1);
                    TextView v9 = y75.v(context, null, 14, ysbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new ee6(gl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ve6.V(null, null, 2131742762, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    aub.X(v9, ctb.z6, ysbVar);
                    i23.addView(v9, uxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
                    o51 o51Var2 = new o51(ysbVar, context, true);
                    o51Var2.setRoundRadius(24);
                    o51Var2.e();
                    o51Var2.setText(ve6.M0(2131742786, null));
                    linearLayout10.addView(o51Var2, uxe.m(1.0f, 0, 44, 0, 6, 0));
                    o51 i24 = nsb.i(24, ysbVar, context, true);
                    if (z) {
                        i5 = 2131742635;
                    } else {
                        i5 = 2131742811;
                    }
                    i24.setText(ve6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, uxe.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    fo7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final y75 y75Var4 = y75Var;
                    final g75 g75Var = new g75(u75Var, zArr3, i24, o51Var2, y75Var4, fo7Var2, zArr2, ysbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            g75 g75Var2 = g75Var;
                            switch (b2) {
                                case 0:
                                    g75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    g75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o51Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            g75 g75Var2 = g75Var;
                            switch (b2) {
                                case 0:
                                    g75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    g75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final s75 s75Var2 = new s75(zArr2, u75Var, fo7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = x75Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    u75Var.r = new ql4(fo7Var2, (byte) 26);
                    fo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            a96 a96Var2 = a96Var;
                            u75 u75Var2 = u75Var;
                            y75 y75Var32 = y75Var4;
                            Runnable runnable = s75Var2;
                            boolean[] zArr22 = zArr2;
                            s75 s75Var22 = (s75) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    gl.r(s75Var22);
                                    y75Var32.u(u75Var2);
                                    if (a96Var2 != null) {
                                        a96Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    gl.r(s75Var22);
                                    y75Var32.u(u75Var2);
                                    if (a96Var2 != null) {
                                        a96Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    fo7Var2.show();
                    gl.e3(s75Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    l82 l82Var = new l82(zArr2, u75Var, zArr3, i24, z, D, v9, fo7Var2, ysbVar);
                    WalletEngine2 walletEngine2 = y75Var4.b.b;
                    if (!u75Var.n && !y75Var4.i(u75Var) && y75Var4.A(u75Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(x75Var, new et(y75Var4, u75Var, l82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(x75Var, new p(y75Var4, u75Var, l82Var, (byte) 21));
                            return;
                        }
                    }
                    l82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    p31.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                x01 x01Var = (x01) obj5;
                fg7 fg7Var = (fg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (x01Var != null) {
                    x01Var.b();
                }
                if (user2 != null) {
                    fg7Var.i4(user2, false, false);
                    fg7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                i96 i96Var = (i96) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = i96Var.a;
                i96Var.h = -1;
                if (!i96Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        i96Var.c();
                        if (i96Var.a()) {
                            i96.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(i96Var.b).getCurrentTime()) {
                                    if (i96Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        i96Var.c();
                                        y75.q(i96Var.a, i96Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new a96(i96Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        va7 va7Var = new va7(i96Var, str5, str6, str7, i25, (byte) 20);
                        i96Var.i = va7Var;
                        gl.e3(va7Var, 500L);
                        return;
                    }
                    i96Var.c();
                    if (i96Var.a()) {
                        p31.c0(ve6.M0(2131742557, null));
                        return;
                    }
                    return;
                }
                i96Var.c();
                return;
            case 3:
                lhc lhcVar = (lhc) obj4;
                m33 m33Var = (m33) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj5).dismiss();
                if (tL_error3 != null) {
                    lhcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        m33Var.c(context2, new x23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new x38(new do1(lhcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        gl.d3(new x45(lhcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    lhcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                o51 o51Var3 = (o51) obj6;
                yx0 yx0Var = (yx0) obj5;
                View view = (View) obj4;
                dn2 dn2Var = (dn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                o51Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new p31(yx0Var.E, yx0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder o = et2.o("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    ae4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = b2d.a(dn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        gcd gcdVar = new oc4(applicationContext, w25.c).i;
                        zae zaeVar = new zae(gcdVar, (String) dn2Var.e, "/tg-wear-auth/token", a);
                        gcdVar.b.d(0, zaeVar);
                        lmd.a(zaeVar, qi5.f).addOnSuccessListener(new t1a(dn2Var, o51Var3, (byte) 27)).addOnFailureListener(new z1d(o51Var3, (byte) 1));
                        yx0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ae4.g(e4, true);
                        new p31(yx0Var.E, yx0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = yx0Var.E;
                if (tL_error4 != null) {
                    yo8.u(frameLayout, yx0Var.H0, tL_error4, false);
                    return;
                } else {
                    new p31(frameLayout, yx0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public e75(o51 o51Var, yx0 yx0Var, int i, View view, dn2 dn2Var) {
        this.c = o51Var;
        this.d = yx0Var;
        this.b = i;
        this.e = view;
        this.f = dn2Var;
    }

    public e75(i96 i96Var, String str, String str2, String str3, int i) {
        this.c = i96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public e75(Context context, int i, c cVar, ysb ysbVar, a96 a96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = ysbVar;
        this.f = a96Var;
    }

    public e75(LaunchActivity launchActivity, x01 x01Var, fg7 fg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = x01Var;
        this.e = fg7Var;
        this.b = i;
        this.f = user;
    }
}
