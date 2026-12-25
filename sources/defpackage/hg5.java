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
public final class hg5 implements vwc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hg5(ef efVar, vwc vwcVar, h73 h73Var, Context context, int i) {
        this.d = efVar;
        this.e = vwcVar;
        this.f = h73Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        xg5 xg5Var;
        bh5 bh5Var;
        boolean z;
        int i;
        ViewGroup viewGroup;
        final int i2;
        CharSequence V;
        int i3;
        int i4;
        String str;
        int i5;
        String M0;
        int i6;
        int i7;
        int i8;
        TL_wallet.tonConnectSession tonconnectsession;
        e T;
        byte b = this.a;
        int i9 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i10 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                z6c z6cVar = (z6c) obj4;
                final bj6 bj6Var = (bj6) obj3;
                final xg5 xg5Var2 = (xg5) obj;
                String str2 = (String) obj2;
                if (xg5Var2 != null) {
                    int i11 = xg5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = xg5Var2.a;
                    String str3 = xg5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || xwa.v || xwa.A || yuc.w0 != i9) {
                            cVar.g.u(xg5Var2);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final bh5 bh5Var2 = c.F(i9).g;
                        try {
                            JSONObject jSONObject = new JSONObject(xg5Var2.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            jy7 jy7Var = new jy7(context, z6cVar, new View[0]);
                            jy7Var.A0(d7c.u0(d7c.U6, z6cVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = pl4.l(context, 2131231250);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            f8c.s(l, d7c.A6, z6cVar, PorterDuff.Mode.SRC_IN);
                            int i12 = d7c.c6;
                            k3a d0 = d7c.d0(d7c.u0(i12, z6cVar), 1, -1);
                            b8c M = f8c.M(i12);
                            l.setBackground(d0);
                            f8c.j(l, d0, null, M, z6cVar);
                            l.setContentDescription(uo6.M0(2131751964, null));
                            l.setOnClickListener(new wk3(xg5Var2, jy7Var, (byte) 25));
                            linearLayout2.addView(l, eff.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            yg0 yg0Var = new yg0(context);
                            yg0Var.setRoundRadius(cn.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                yg0Var.q(tz5.p(bkd.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(yg0Var, eff.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = bh5.v(context, uo6.M0(2131742433, null), 18, z6cVar);
                            v.setTypeface(cn.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, eff.o(-1, -2));
                            TextView v2 = bh5.v(context, cn.L0(tonconnectsession2.manifest.url, false), 14, z6cVar);
                            int i13 = d7c.t6;
                            f8c.X(v2, i13, z6cVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, eff.o(-1, -2));
                            linearLayout2.addView(linearLayout3, eff.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, eff.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(cn.M(20.0f), cn.M(16.0f), cn.M(20.0f), cn.M(16.0f));
                            int M2 = cn.M(16.0f);
                            int i14 = d7c.X5;
                            ShapeDrawable Z = d7c.Z(M2, d7c.u0(i14, z6cVar));
                            b8c M3 = f8c.M(i14);
                            linearLayout4.setBackground(Z);
                            f8c.j(linearLayout4, Z, M3, null, z6cVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i6 = 14;
                            } else {
                                M0 = uo6.M0(2131742627, null);
                                i6 = 16;
                            }
                            TextView v3 = bh5.v(context, M0, i6, z6cVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = bh5.v(context, uo6.M0(2131742432, null), 14, z6cVar);
                                v4.setGravity(3);
                                v4.setTypeface(cn.o());
                                f8c.X(v4, d7c.F6, z6cVar);
                                linearLayout4.addView(v4, eff.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i7 = -1;
                                i8 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = bh5.v(context, "!", 12, z6cVar);
                                v5.setTypeface(cn.o());
                                v5.setTextColor(-1);
                                int M4 = cn.M(8.0f);
                                int i15 = d7c.k7;
                                ShapeDrawable Z2 = d7c.Z(M4, d7c.u0(i15, z6cVar));
                                b8c M5 = f8c.M(i15);
                                v5.setBackground(Z2);
                                f8c.j(v5, Z2, M5, null, z6cVar);
                                linearLayout5.addView(v5, eff.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = bh5.v(context, uo6.M0(2131742628, null), 14, z6cVar);
                                v6.setGravity(3);
                                v6.setTypeface(cn.o());
                                i7 = -1;
                                i8 = -2;
                                linearLayout5.addView(v6, eff.o(-1, -2));
                                linearLayout4.addView(linearLayout5, eff.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, eff.o(i7, i8));
                            if (equals) {
                                v3.setOnClickListener(new o75(jSONObject, jy7Var, z6cVar, (byte) 3));
                            }
                            ep3 ep3Var = new ep3(context, (byte) 1);
                            ep3Var.addView(linearLayout4);
                            linearLayout.addView(ep3Var, eff.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            iy7 iy7Var = new iy7(context);
                            iy7Var.getContent().addView(linearLayout, eff.c(-2.0f, -1));
                            jy7Var.z0(iy7Var);
                            LinearLayout j = hd9.j(context, 1);
                            if (equals) {
                                TextView v7 = bh5.v(context, uo6.M0(2131742451, null), 14, z6cVar);
                                v7.setGravity(3);
                                f8c.X(v7, i13, z6cVar);
                                j.addView(v7, eff.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                            d81 d81Var = new d81(z6cVar, context, true);
                            d81Var.setRoundRadius(24);
                            d81Var.e();
                            d81Var.setText(uo6.M0(2131752532, null));
                            d81 g = bxb.g(24, z6cVar, context, true);
                            g.setText(uo6.M0(2131742434, null));
                            g.setEnabled(false);
                            linearLayout6.addView(d81Var, eff.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(g, eff.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            jy7Var.B0(j);
                            jy7Var.A0 = new sv(xg5Var2, (byte) 1);
                            on4 on4Var = new on4(ep3Var, xg5Var2, g, (byte) 16);
                            ep3Var.getViewTreeObserver().addOnScrollChangedListener(new pe(on4Var, (byte) 1));
                            ep3Var.getViewTreeObserver().addOnGlobalLayoutListener(new mg5(on4Var, (byte) 0));
                            final ng5 ng5Var = new ng5(g, d81Var, bh5Var2, xg5Var2, jy7Var, z6cVar, on4Var);
                            g.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ng5 ng5Var2 = ng5Var;
                                    switch (b2) {
                                        case 0:
                                            ng5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ng5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            d81Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ng5 ng5Var2 = ng5Var;
                                    switch (b2) {
                                        case 0:
                                            ng5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ng5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final vg5 vg5Var = new vg5(zArr, xg5Var2, jy7Var, (byte) 0);
                            xg5Var2.r = new w85(jy7Var, (byte) 8);
                            jy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    bj6 bj6Var2 = bj6Var;
                                    xg5 xg5Var3 = xg5Var2;
                                    bh5 bh5Var3 = bh5Var2;
                                    Runnable runnable = vg5Var;
                                    boolean[] zArr2 = zArr;
                                    vg5 vg5Var2 = (vg5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            cn.r(vg5Var2);
                                            bh5Var3.u(xg5Var3);
                                            if (bj6Var2 != null) {
                                                bj6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            cn.r(vg5Var2);
                                            bh5Var3.u(xg5Var3);
                                            if (bj6Var2 != null) {
                                                bj6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            jy7Var.show();
                            cn.h3(vg5Var, Math.max(0L, i11 - bh5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            bh5Var2.u(xg5Var2);
                            b61.c0(bh5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i9);
                    bh5 bh5Var3 = F.g;
                    ah5 ah5Var = xg5Var2.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final jy7 jy7Var2 = new jy7(context, z6cVar, new View[0]);
                    jy7Var2.A0(d7c.u0(d7c.U6, z6cVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    yg0 yg0Var2 = new yg0(context);
                    yg0Var2.setRoundRadius(cn.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        xg5Var = xg5Var2;
                        bh5Var = bh5Var3;
                        z = equals2;
                        yg0Var2.q(tz5.p(bkd.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        xg5Var = xg5Var2;
                        bh5Var = bh5Var3;
                        z = equals2;
                    }
                    linearLayout7.addView(yg0Var2, eff.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i = 2131742640;
                    } else {
                        i = 2131742639;
                    }
                    TextView v8 = bh5.v(context, uo6.V(null, null, i, tonconnectsession2.manifest.name), 20, z6cVar);
                    v8.setTypeface(cn.o());
                    linearLayout7.addView(v8, eff.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = cn.L0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(bh5.g(context, L0, z6cVar), eff.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    kdd kddVar = new kdd(context, 2131232850, 24);
                    kddVar.getCardHolderView().setMaxLines(2);
                    kddVar.getCardHolderView().setSingleLine(false);
                    List<zg5> list = ah5Var.b;
                    long j2 = ah5Var.c;
                    kddVar.setCardHolder(hfd.h0(((zg5) list.get(0)).a));
                    kddVar.getBalanceView().setText(bh5.j(j2));
                    kddVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(kddVar, eff.o(-1, -2));
                    kddVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            jy7 jy7Var3 = jy7Var2;
                            switch (b2) {
                                case 0:
                                    eu1 eu1Var = jy7Var3.k1;
                                    if (1 < jy7Var3.l1.size() && 1 != eu1Var.getCurrentPosition()) {
                                        for (View view2 : eu1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cn.x1(view2);
                                            }
                                        }
                                        eu1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    eu1 eu1Var2 = jy7Var3.k1;
                                    if (jy7Var3.l1.size() > 0 && eu1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : eu1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cn.x1(view3);
                                            }
                                        }
                                        eu1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    iy7 iy7Var2 = new iy7(context);
                    iy7Var2.getContent().addView(linearLayout7, eff.c(-2.0f, -1));
                    jy7Var2.z0(iy7Var2);
                    ViewGroup j3 = hd9.j(context, 1);
                    LinearLayout j4 = hd9.j(context, 0);
                    j3.addView(j4, eff.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i16 = d7c.c6;
                    k3a d02 = d7c.d0(d7c.u0(i16, z6cVar), 1, -1);
                    b8c M6 = f8c.M(i16);
                    imageView.setBackground(d02);
                    f8c.j(imageView, d02, null, M6, z6cVar);
                    int i17 = d7c.A6;
                    f8c.s(imageView, i17, z6cVar, PorterDuff.Mode.SRC_IN);
                    slf.a(imageView);
                    j4.addView(imageView, eff.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    yg0 yg0Var3 = new yg0(context);
                    yg0Var3.setRoundRadius(cn.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        yg0Var3.q(tz5.p(bkd.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(yg0Var3, eff.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, eff.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    f8c.X(textView, i17, z6cVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, eff.o(-1, -2));
                    textView.setText(uo6.M0(2131742610, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        f8c.X(textView2, d7c.t6, z6cVar);
                        i2 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, eff.o(-1, -2));
                        textView2.setText(L0);
                    } else {
                        i2 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i2;
                            jy7 jy7Var3 = jy7Var2;
                            switch (b2) {
                                case 0:
                                    eu1 eu1Var = jy7Var3.k1;
                                    if (1 < jy7Var3.l1.size() && 1 != eu1Var.getCurrentPosition()) {
                                        for (View view2 : eu1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cn.x1(view2);
                                            }
                                        }
                                        eu1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    eu1 eu1Var2 = jy7Var3.k1;
                                    if (jy7Var3.l1.size() > 0 && eu1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : eu1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cn.x1(view3);
                                            }
                                        }
                                        eu1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i2);
                    LinearLayout F2 = bh5.F(context, uo6.M0(2131742474, null), z6cVar);
                    String C = bh5.C(((zg5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i2);
                    if (list.size() > i2) {
                        Integer valueOf = Integer.valueOf(list.size() - i2);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i2] = valueOf;
                        V = uo6.V(null, null, 2131742335, objArr);
                    } else {
                        Object[] objArr2 = new Object[i2];
                        objArr2[0] = C;
                        V = uo6.V(null, null, 2131742336, objArr2);
                    }
                    F2.addView(bh5.b(context, y, V, null, null, z6cVar), eff.o(-1, -2));
                    linearLayout9.addView(F2, eff.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = bh5.F(context, uo6.M0(2131742651, null), z6cVar);
                    for (zg5 zg5Var : list) {
                        if (zg5Var.b != null && zg5Var.d == null) {
                            i5 = 2131742596;
                            str = null;
                        } else {
                            str = null;
                            i5 = 2131742341;
                        }
                        F3.addView(bh5.b(context, uo6.M0(i5, str), uo6.V(str, str, 2131742336, bh5.C(zg5Var.a)), bh5.a(-zg5Var.e), zg5Var.d, z6cVar), eff.o(-1, -2));
                    }
                    linearLayout9.addView(F3, eff.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    ep3 ep3Var2 = new ep3(context, (byte) 2);
                    ep3Var2.setFillViewport(false);
                    ep3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(ep3Var2, eff.o(-1, -2));
                    iy7 iy7Var3 = new iy7(context);
                    iy7Var3.getContent().addView(viewGroup2, eff.c(-2.0f, -1));
                    jy7Var2.z0(iy7Var3);
                    LinearLayout j5 = hd9.j(context, 1);
                    TextView v9 = bh5.v(context, null, 14, z6cVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new do6(cn.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(uo6.V(null, null, 2131742562, spannableStringBuilder));
                    if (z) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    v9.setVisibility(i3);
                    f8c.X(v9, d7c.t6, z6cVar);
                    j5.addView(v9, eff.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
                    d81 d81Var2 = new d81(z6cVar, context, true);
                    d81Var2.setRoundRadius(24);
                    d81Var2.e();
                    d81Var2.setText(uo6.M0(2131742586, null));
                    linearLayout10.addView(d81Var2, eff.m(1.0f, 0, 44, 0, 6, 0));
                    d81 g2 = bxb.g(24, z6cVar, context, true);
                    if (z) {
                        i4 = 2131742434;
                    } else {
                        i4 = 2131742611;
                    }
                    g2.setText(uo6.M0(i4, null));
                    g2.setEnabled(false);
                    linearLayout10.addView(g2, eff.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    jy7Var2.B0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final xg5 xg5Var3 = xg5Var;
                    final bh5 bh5Var4 = bh5Var;
                    final jg5 jg5Var = new jg5(xg5Var3, zArr3, g2, d81Var2, bh5Var4, jy7Var2, zArr2, z6cVar);
                    g2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            jg5 jg5Var2 = jg5Var;
                            switch (b2) {
                                case 0:
                                    jg5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    jg5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    d81Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            jg5 jg5Var2 = jg5Var;
                            switch (b2) {
                                case 0:
                                    jg5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    jg5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final vg5 vg5Var2 = new vg5(zArr2, xg5Var3, jy7Var2, (byte) 1);
                    long j6 = i11;
                    long j7 = ah5Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    xg5Var3.r = new w85(jy7Var2, (byte) 8);
                    jy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            bj6 bj6Var2 = bj6Var;
                            xg5 xg5Var32 = xg5Var3;
                            bh5 bh5Var32 = bh5Var4;
                            Runnable runnable = vg5Var2;
                            boolean[] zArr22 = zArr2;
                            vg5 vg5Var22 = (vg5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    cn.r(vg5Var22);
                                    bh5Var32.u(xg5Var32);
                                    if (bj6Var2 != null) {
                                        bj6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    cn.r(vg5Var22);
                                    bh5Var32.u(xg5Var32);
                                    if (bj6Var2 != null) {
                                        bj6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    jy7Var2.show();
                    cn.h3(vg5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i9).getCurrentTime()) * 1000);
                    db2 db2Var = new db2(zArr2, xg5Var3, zArr3, g2, z, F, v9, jy7Var2, z6cVar);
                    WalletEngine2 walletEngine2 = bh5Var4.b.b;
                    if (!xg5Var3.n && !bh5Var4.i(xg5Var3) && bh5Var4.A(xg5Var3) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(ah5Var, new se(bh5Var4, xg5Var3, db2Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(ah5Var, new o(bh5Var4, xg5Var3, db2Var, (byte) 21));
                            return;
                        }
                    }
                    db2Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    b61.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                j31 j31Var = (j31) obj5;
                cq7 cq7Var = (cq7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (j31Var != null) {
                    j31Var.b();
                }
                if (user2 != null) {
                    cq7Var.o4(user2, false, false);
                    cq7Var.k3(user2, 0, true, null);
                }
                launchActivity.n0(i9, user.id, tL_error);
                return;
            case 2:
                ij6 ij6Var = (ij6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ij6Var.a;
                ij6Var.h = -1;
                if (!ij6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ij6Var.c();
                        if (ij6Var.a()) {
                            ij6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i10 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i10);
                                i10++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ij6Var.b).getCurrentTime()) {
                                    if (ij6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        ij6Var.c();
                                        bh5.q(ij6Var.a, ij6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new bj6(ij6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i18 = this.b;
                    if (i18 < 10) {
                        pk7 pk7Var = new pk7(ij6Var, str5, str6, str7, i18, (byte) 20);
                        ij6Var.j = pk7Var;
                        cn.h3(pk7Var, 500L);
                        return;
                    }
                    ij6Var.c();
                    if (ij6Var.a()) {
                        b61.c0(uo6.M0(2131742353, null));
                        return;
                    }
                    return;
                }
                ij6Var.c();
                return;
            case 3:
                vwc vwcVar = (vwc) obj4;
                h73 h73Var = (h73) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ef) obj5).dismiss();
                if (tL_error3 != null) {
                    vwcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        h73Var.c(context2, new r63(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new jf8(new lq1(vwcVar, context2, i9, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        cn.g3(new yd5(vwcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    vwcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                d81 d81Var3 = (d81) obj6;
                h01 h01Var = (h01) obj5;
                View view = (View) obj4;
                pq2 pq2Var = (pq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                d81Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new b61(h01Var.H, h01Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i9).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                    StringBuilder p = yw2.p("wear-auth: sending /token account=", i9, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    rk4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = cjd.a(pq2Var, queryParameter, currentDatacenterId, isTestBackend);
                        itd itdVar = new fj4(applicationContext, xb5.c).i;
                        xre xreVar = new xre(itdVar, (String) pq2Var.e, "/tg-wear-auth/token", a);
                        itdVar.b.d(0, xreVar);
                        q3e.a(xreVar, jxe.e).addOnSuccessListener(new jfd(pq2Var, d81Var3, (byte) 3)).addOnFailureListener(new ajd(d81Var3, (byte) 1));
                        h01Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        new b61(h01Var.H, h01Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = h01Var.H;
                if (tL_error4 != null) {
                    k09.v(frameLayout, h01Var.K0, tL_error4, false);
                    return;
                } else {
                    new b61(frameLayout, h01Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public hg5(d81 d81Var, h01 h01Var, int i, View view, pq2 pq2Var) {
        this.c = d81Var;
        this.d = h01Var;
        this.b = i;
        this.e = view;
        this.f = pq2Var;
    }

    public hg5(ij6 ij6Var, String str, String str2, String str3, int i) {
        this.c = ij6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public hg5(Context context, int i, c cVar, z6c z6cVar, bj6 bj6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = z6cVar;
        this.f = bj6Var;
    }

    public hg5(LaunchActivity launchActivity, j31 j31Var, cq7 cq7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j31Var;
        this.e = cq7Var;
        this.b = i;
        this.f = user;
    }
}
