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
public final class d75 implements ohc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public d75(hd hdVar, ohc ohcVar, m33 m33Var, Context context, int i) {
        this.d = hdVar;
        this.e = ohcVar;
        this.f = m33Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        x75 x75Var;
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
                atb atbVar = (atb) obj4;
                final z86 z86Var = (z86) obj3;
                final t75 t75Var = (t75) obj;
                String str2 = (String) obj2;
                if (t75Var != null) {
                    int i12 = t75Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = t75Var.a;
                    String str3 = t75Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || wja.w || wja.B || dgc.t0 != i10) {
                            cVar.g.u(t75Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final x75 x75Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(t75Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            fo7 fo7Var = new fo7(context, atbVar, new View[0]);
                            fo7Var.z0(etb.v0(etb.a7, atbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = nf4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            cub.s(k, etb.G6, atbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = etb.i6;
                            rf0 f0 = etb.f0(etb.v0(i13, atbVar), 1, -1);
                            ytb M = cub.M(i13);
                            k.setBackground(f0);
                            cub.j(k, f0, null, M, atbVar);
                            k.setContentDescription(ue6.M0(2131751998, null));
                            k.setOnClickListener(new pf3(t75Var, fo7Var, (byte) 22));
                            linearLayout2.addView(k, vxe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            ne0 ne0Var = new ne0(context);
                            ne0Var.setRoundRadius(gl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                ne0Var.q(iq5.p(c3d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(ne0Var, vxe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = x75.v(context, ue6.M0(2131742629, null), 18, atbVar);
                            v.setTypeface(gl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, vxe.o(-1, -2));
                            TextView v2 = x75.v(context, gl.K0(tonconnectsession2.manifest.url, false), 14, atbVar);
                            int i14 = etb.z6;
                            cub.X(v2, i14, atbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, vxe.o(-1, -2));
                            linearLayout2.addView(linearLayout3, vxe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, vxe.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
                            int M2 = gl.M(16.0f);
                            int i15 = etb.d6;
                            ShapeDrawable b0 = etb.b0(M2, etb.v0(i15, atbVar));
                            ytb M3 = cub.M(i15);
                            linearLayout4.setBackground(b0);
                            cub.j(linearLayout4, b0, M3, null, atbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ue6.M0(2131742821, null);
                                i7 = 16;
                            }
                            TextView v3 = x75.v(context, M0, i7, atbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = x75.v(context, ue6.M0(2131742628, null), 14, atbVar);
                                v4.setGravity(3);
                                v4.setTypeface(gl.o());
                                cub.X(v4, etb.L6, atbVar);
                                linearLayout4.addView(v4, vxe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = x75.v(context, "!", 12, atbVar);
                                v5.setTypeface(gl.o());
                                v5.setTextColor(-1);
                                int M4 = gl.M(8.0f);
                                int i16 = etb.q7;
                                ShapeDrawable b02 = etb.b0(M4, etb.v0(i16, atbVar));
                                ytb M5 = cub.M(i16);
                                v5.setBackground(b02);
                                cub.j(v5, b02, M5, null, atbVar);
                                linearLayout5.addView(v5, vxe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = x75.v(context, ue6.M0(2131742822, null), 14, atbVar);
                                v6.setGravity(3);
                                v6.setTypeface(gl.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, vxe.o(-1, -2));
                                linearLayout4.addView(linearLayout5, vxe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, vxe.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new zy4(jSONObject, fo7Var, atbVar, (byte) 3));
                            }
                            yj3 yj3Var = new yj3(context, (byte) 1);
                            yj3Var.addView(linearLayout4);
                            linearLayout.addView(yj3Var, vxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            eo7 eo7Var = new eo7(context);
                            eo7Var.getContent().addView(linearLayout, vxe.c(-2.0f, -1));
                            fo7Var.y0(eo7Var);
                            LinearLayout i17 = nm9.i(context, 1);
                            if (equals) {
                                TextView v7 = x75.v(context, ue6.M0(2131742647, null), 14, atbVar);
                                v7.setGravity(3);
                                cub.X(v7, i14, atbVar);
                                i17.addView(v7, vxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                            o51 o51Var = new o51(atbVar, context, true);
                            o51Var.setRoundRadius(24);
                            o51Var.e();
                            o51Var.setText(ue6.M0(2131752562, null));
                            o51 i18 = psb.i(24, atbVar, context, true);
                            i18.setText(ue6.M0(2131742630, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o51Var, vxe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, vxe.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            fo7Var.A0(i17);
                            fo7Var.x0 = new st(t75Var, (byte) 1);
                            tg4 tg4Var = new tg4(yj3Var, t75Var, i18, (byte) 16);
                            yj3Var.getViewTreeObserver().addOnScrollChangedListener(new bd(tg4Var, (byte) 1));
                            yj3Var.getViewTreeObserver().addOnGlobalLayoutListener(new i75(tg4Var, (byte) 0));
                            final j75 j75Var = new j75(i18, o51Var, x75Var2, t75Var, fo7Var, atbVar, tg4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    j75 j75Var2 = j75Var;
                                    switch (b2) {
                                        case 0:
                                            j75Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            j75Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o51Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    j75 j75Var2 = j75Var;
                                    switch (b2) {
                                        case 0:
                                            j75Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            j75Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final r75 r75Var = new r75(zArr, t75Var, fo7Var, (byte) 0);
                            t75Var.r = new lj4(fo7Var, (byte) 28);
                            fo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    z86 z86Var2 = z86Var;
                                    t75 t75Var2 = t75Var;
                                    x75 x75Var3 = x75Var2;
                                    Runnable runnable = r75Var;
                                    boolean[] zArr2 = zArr;
                                    r75 r75Var2 = (r75) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            gl.r(r75Var2);
                                            x75Var3.u(t75Var2);
                                            if (z86Var2 != null) {
                                                z86Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            gl.r(r75Var2);
                                            x75Var3.u(t75Var2);
                                            if (z86Var2 != null) {
                                                z86Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            fo7Var.show();
                            gl.e3(r75Var, Math.max(0L, i12 - x75Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            x75Var2.u(t75Var);
                            p31.c0(x75.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    x75 x75Var3 = D.g;
                    w75 w75Var = t75Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final fo7 fo7Var2 = new fo7(context, atbVar, new View[0]);
                    fo7Var2.z0(etb.v0(etb.a7, atbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    ne0 ne0Var2 = new ne0(context);
                    ne0Var2.setRoundRadius(gl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        x75Var = x75Var3;
                        i = i10;
                        z = equals2;
                        ne0Var2.q(iq5.p(c3d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        x75Var = x75Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(ne0Var2, vxe.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742834;
                    } else {
                        i2 = 2131742833;
                    }
                    TextView v8 = x75.v(context, ue6.V(null, null, i2, tonconnectsession2.manifest.name), 20, atbVar);
                    v8.setTypeface(gl.o());
                    linearLayout7.addView(v8, vxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = gl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(x75.g(context, K0, atbVar), vxe.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    pwc pwcVar = new pwc(context, 2131232838, 24);
                    pwcVar.getCardHolderView().setMaxLines(2);
                    pwcVar.getCardHolderView().setSingleLine(false);
                    List<v75> list = w75Var.b;
                    long j = w75Var.c;
                    pwcVar.setCardHolder(myc.a0(((v75) list.get(0)).a));
                    pwcVar.getBalanceView().setText(x75.j(j));
                    pwcVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(pwcVar, vxe.o(-1, -2));
                    pwcVar.setCardOnClickListener(new View.OnClickListener() {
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
                    eo7Var2.getContent().addView(linearLayout7, vxe.c(-2.0f, -1));
                    fo7Var2.y0(eo7Var2);
                    ViewGroup i19 = nm9.i(context, 1);
                    LinearLayout i20 = nm9.i(context, 0);
                    i19.addView(i20, vxe.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = etb.i6;
                    rf0 f02 = etb.f0(etb.v0(i21, atbVar), 1, -1);
                    ytb M6 = cub.M(i21);
                    imageView.setBackground(f02);
                    cub.j(imageView, f02, null, M6, atbVar);
                    int i22 = etb.G6;
                    cub.s(imageView, i22, atbVar, PorterDuff.Mode.SRC_IN);
                    g4f.a(imageView);
                    i20.addView(imageView, vxe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    ne0 ne0Var3 = new ne0(context);
                    ne0Var3.setRoundRadius(gl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        ne0Var3.q(iq5.p(c3d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(ne0Var3, vxe.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, vxe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    cub.X(textView, i22, atbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, vxe.o(-1, -2));
                    textView.setText(ue6.M0(2131742805, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        cub.X(textView2, etb.z6, atbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, vxe.o(-1, -2));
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
                    LinearLayout F = x75.F(context, ue6.M0(2131742669, null), atbVar);
                    String C = x75.C(((v75) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ue6.V(null, null, 2131742534, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ue6.V(null, null, 2131742535, objArr2);
                    }
                    F.addView(x75.b(context, w, V, null, null, atbVar), vxe.o(-1, -2));
                    linearLayout9.addView(F, vxe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = x75.F(context, ue6.M0(2131742845, null), atbVar);
                    for (v75 v75Var : list) {
                        if (v75Var.b != null && v75Var.d == null) {
                            i6 = 2131742791;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742540;
                        }
                        F2.addView(x75.b(context, ue6.M0(i6, str), ue6.V(str, str, 2131742535, x75.C(v75Var.a)), x75.a(-v75Var.e), v75Var.d, atbVar), vxe.o(-1, -2));
                    }
                    linearLayout9.addView(F2, vxe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    yj3 yj3Var2 = new yj3(context, (byte) 2);
                    yj3Var2.setFillViewport(false);
                    yj3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(yj3Var2, vxe.o(-1, -2));
                    eo7 eo7Var3 = new eo7(context);
                    eo7Var3.getContent().addView(viewGroup2, vxe.c(-2.0f, -1));
                    fo7Var2.y0(eo7Var3);
                    LinearLayout i23 = nm9.i(context, 1);
                    TextView v9 = x75.v(context, null, 14, atbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new de6(gl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ue6.V(null, null, 2131742757, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    cub.X(v9, etb.z6, atbVar);
                    i23.addView(v9, vxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
                    o51 o51Var2 = new o51(atbVar, context, true);
                    o51Var2.setRoundRadius(24);
                    o51Var2.e();
                    o51Var2.setText(ue6.M0(2131742781, null));
                    linearLayout10.addView(o51Var2, vxe.m(1.0f, 0, 44, 0, 6, 0));
                    o51 i24 = psb.i(24, atbVar, context, true);
                    if (z) {
                        i5 = 2131742630;
                    } else {
                        i5 = 2131742806;
                    }
                    i24.setText(ue6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, vxe.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    fo7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final x75 x75Var4 = x75Var;
                    final f75 f75Var = new f75(t75Var, zArr3, i24, o51Var2, x75Var4, fo7Var2, zArr2, atbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            f75 f75Var2 = f75Var;
                            switch (b2) {
                                case 0:
                                    f75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    f75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o51Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            f75 f75Var2 = f75Var;
                            switch (b2) {
                                case 0:
                                    f75Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    f75Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final r75 r75Var2 = new r75(zArr2, t75Var, fo7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = w75Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    t75Var.r = new lj4(fo7Var2, (byte) 28);
                    fo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            z86 z86Var2 = z86Var;
                            t75 t75Var2 = t75Var;
                            x75 x75Var32 = x75Var4;
                            Runnable runnable = r75Var2;
                            boolean[] zArr22 = zArr2;
                            r75 r75Var22 = (r75) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    gl.r(r75Var22);
                                    x75Var32.u(t75Var2);
                                    if (z86Var2 != null) {
                                        z86Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    gl.r(r75Var22);
                                    x75Var32.u(t75Var2);
                                    if (z86Var2 != null) {
                                        z86Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    fo7Var2.show();
                    gl.e3(r75Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    l82 l82Var = new l82(zArr2, t75Var, zArr3, i24, z, D, v9, fo7Var2, atbVar);
                    WalletEngine2 walletEngine2 = x75Var4.b.b;
                    if (!t75Var.n && !x75Var4.i(t75Var) && x75Var4.A(t75Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(w75Var, new et(x75Var4, t75Var, l82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(w75Var, new p(x75Var4, t75Var, l82Var, (byte) 21));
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
                                        x75.q(i96Var.a, i96Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new z86(i96Var, str7, (byte) 3));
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
                        p31.c0(ue6.M0(2131742552, null));
                        return;
                    }
                    return;
                }
                i96Var.c();
                return;
            case 3:
                ohc ohcVar = (ohc) obj4;
                m33 m33Var = (m33) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj5).dismiss();
                if (tL_error3 != null) {
                    ohcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        m33Var.c(context2, new x23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new y38(new do1(ohcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        gl.d3(new w45(ohcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    ohcVar.a(null, e3.getMessage());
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
                    zd4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = c2d.a(dn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        hcd hcdVar = new nc4(applicationContext, v25.c).i;
                        abe abeVar = new abe(hcdVar, (String) dn2Var.e, "/tg-wear-auth/token", a);
                        hcdVar.b.d(0, abeVar);
                        mmd.a(abeVar, pi5.f).addOnSuccessListener(new u1a(dn2Var, o51Var3, (byte) 27)).addOnFailureListener(new a2d(o51Var3, (byte) 1));
                        yx0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                        new p31(yx0Var.E, yx0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = yx0Var.E;
                if (tL_error4 != null) {
                    zo8.u(frameLayout, yx0Var.H0, tL_error4, false);
                    return;
                } else {
                    new p31(frameLayout, yx0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public d75(o51 o51Var, yx0 yx0Var, int i, View view, dn2 dn2Var) {
        this.c = o51Var;
        this.d = yx0Var;
        this.b = i;
        this.e = view;
        this.f = dn2Var;
    }

    public d75(i96 i96Var, String str, String str2, String str3, int i) {
        this.c = i96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public d75(Context context, int i, c cVar, atb atbVar, z86 z86Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = atbVar;
        this.f = z86Var;
    }

    public d75(LaunchActivity launchActivity, x01 x01Var, fg7 fg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = x01Var;
        this.e = fg7Var;
        this.b = i;
        this.f = user;
    }
}
