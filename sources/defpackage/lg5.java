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
public final class lg5 implements dyc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lg5(ef efVar, dyc dycVar, j73 j73Var, Context context, int i) {
        this.d = efVar;
        this.e = dycVar;
        this.f = j73Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        fh5 fh5Var;
        dj6 dj6Var;
        int i2;
        eh5 eh5Var;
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
        e T;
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
                h8c h8cVar = (h8c) obj4;
                final dj6 dj6Var2 = (dj6) obj3;
                final bh5 bh5Var = (bh5) obj;
                String str2 = (String) obj2;
                if (bh5Var != null) {
                    int i12 = bh5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = bh5Var.a;
                    String str3 = bh5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.N1 || yxa.v || yxa.A || hwc.w0 != i10) {
                            cVar.g.u(bh5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final fh5 fh5Var2 = c.F(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(bh5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            xy7 xy7Var = new xy7(context, h8cVar, new View[0]);
                            xy7Var.A0(l8c.u0(l8c.U6, h8cVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = rl4.l(context, 2131231250);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            n9c.s(l, l8c.A6, h8cVar, PorterDuff.Mode.SRC_IN);
                            int i13 = l8c.c6;
                            l4a d0 = l8c.d0(l8c.u0(i13, h8cVar), 1, -1);
                            j9c M = n9c.M(i13);
                            l.setBackground(d0);
                            n9c.j(l, d0, null, M, h8cVar);
                            l.setContentDescription(xo6.M0(2131751964, null));
                            l.setOnClickListener(new yk3(bh5Var, xy7Var, (byte) 25));
                            linearLayout2.addView(l, mgf.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            yg0 yg0Var = new yg0(context);
                            yg0Var.setRoundRadius(cn.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                yg0Var.q(xz5.p(kld.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(yg0Var, mgf.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = fh5.v(context, xo6.M0(2131742430, null), 18, h8cVar);
                            v.setTypeface(cn.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, mgf.o(-1, -2));
                            TextView v2 = fh5.v(context, cn.L0(tonconnectsession2.manifest.url, false), 14, h8cVar);
                            int i14 = l8c.t6;
                            n9c.X(v2, i14, h8cVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, mgf.o(-1, -2));
                            linearLayout2.addView(linearLayout3, mgf.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, mgf.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(cn.M(20.0f), cn.M(16.0f), cn.M(20.0f), cn.M(16.0f));
                            int M2 = cn.M(16.0f);
                            int i15 = l8c.X5;
                            ShapeDrawable Z = l8c.Z(M2, l8c.u0(i15, h8cVar));
                            j9c M3 = n9c.M(i15);
                            linearLayout4.setBackground(Z);
                            n9c.j(linearLayout4, Z, M3, null, h8cVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = xo6.M0(2131742624, null);
                                i7 = 16;
                            }
                            TextView v3 = fh5.v(context, M0, i7, h8cVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = fh5.v(context, xo6.M0(2131742429, null), 14, h8cVar);
                                v4.setGravity(3);
                                v4.setTypeface(cn.o());
                                n9c.X(v4, l8c.F6, h8cVar);
                                linearLayout4.addView(v4, mgf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = fh5.v(context, "!", 12, h8cVar);
                                v5.setTypeface(cn.o());
                                v5.setTextColor(-1);
                                int M4 = cn.M(8.0f);
                                int i16 = l8c.k7;
                                ShapeDrawable Z2 = l8c.Z(M4, l8c.u0(i16, h8cVar));
                                j9c M5 = n9c.M(i16);
                                v5.setBackground(Z2);
                                n9c.j(v5, Z2, M5, null, h8cVar);
                                linearLayout5.addView(v5, mgf.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = fh5.v(context, xo6.M0(2131742625, null), 14, h8cVar);
                                v6.setGravity(3);
                                v6.setTypeface(cn.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, mgf.o(-1, -2));
                                linearLayout4.addView(linearLayout5, mgf.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, mgf.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new r75(jSONObject, xy7Var, h8cVar, (byte) 3));
                            }
                            gp3 gp3Var = new gp3(context, (byte) 1);
                            gp3Var.addView(linearLayout4);
                            linearLayout.addView(gp3Var, mgf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            wy7 wy7Var = new wy7(context);
                            wy7Var.getContent().addView(linearLayout, mgf.c(-2.0f, -1));
                            xy7Var.z0(wy7Var);
                            LinearLayout j = dg9.j(context, 1);
                            if (equals) {
                                TextView v7 = fh5.v(context, xo6.M0(2131742448, null), 14, h8cVar);
                                v7.setGravity(3);
                                n9c.X(v7, i14, h8cVar);
                                j.addView(v7, mgf.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                            f81 f81Var = new f81(h8cVar, context, true);
                            f81Var.setRoundRadius(24);
                            f81Var.e();
                            f81Var.setText(xo6.M0(2131752532, null));
                            f81 g = xyb.g(24, h8cVar, context, true);
                            g.setText(xo6.M0(2131742431, null));
                            g.setEnabled(false);
                            linearLayout6.addView(f81Var, mgf.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(g, mgf.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            xy7Var.B0(j);
                            xy7Var.A0 = new sv(bh5Var, (byte) 1);
                            qn4 qn4Var = new qn4(gp3Var, bh5Var, g, (byte) 16);
                            gp3Var.getViewTreeObserver().addOnScrollChangedListener(new pe(qn4Var, (byte) 1));
                            gp3Var.getViewTreeObserver().addOnGlobalLayoutListener(new qg5(qn4Var, (byte) 0));
                            final rg5 rg5Var = new rg5(g, f81Var, fh5Var2, bh5Var, xy7Var, h8cVar, qn4Var);
                            g.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    rg5 rg5Var2 = rg5Var;
                                    switch (b2) {
                                        case 0:
                                            rg5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            rg5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            f81Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    rg5 rg5Var2 = rg5Var;
                                    switch (b2) {
                                        case 0:
                                            rg5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            rg5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final zg5 zg5Var = new zg5(zArr, bh5Var, xy7Var, (byte) 0);
                            bh5Var.r = new rb5(xy7Var, (byte) 6);
                            xy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    dj6 dj6Var3 = dj6Var2;
                                    bh5 bh5Var2 = bh5Var;
                                    fh5 fh5Var3 = fh5Var2;
                                    Runnable runnable = zg5Var;
                                    boolean[] zArr2 = zArr;
                                    zg5 zg5Var2 = (zg5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            cn.r(zg5Var2);
                                            fh5Var3.u(bh5Var2);
                                            if (dj6Var3 != null) {
                                                dj6Var3.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            cn.r(zg5Var2);
                                            fh5Var3.u(bh5Var2);
                                            if (dj6Var3 != null) {
                                                dj6Var3.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            xy7Var.show();
                            cn.h3(zg5Var, Math.max(0L, i12 - fh5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            fh5Var2.u(bh5Var);
                            d61.c0(fh5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    fh5 fh5Var3 = F.g;
                    eh5 eh5Var2 = bh5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final xy7 xy7Var2 = new xy7(context, h8cVar, new View[0]);
                    xy7Var2.A0(l8c.u0(l8c.U6, h8cVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    yg0 yg0Var2 = new yg0(context);
                    yg0Var2.setRoundRadius(cn.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        i = i10;
                        fh5Var = fh5Var3;
                        dj6Var = dj6Var2;
                        yg0Var2.q(xz5.p(kld.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        i = i10;
                        fh5Var = fh5Var3;
                        dj6Var = dj6Var2;
                    }
                    linearLayout7.addView(yg0Var2, mgf.t(76, 76, 1, 0, 24, 0, 0));
                    if (equals2) {
                        i2 = 2131742637;
                    } else {
                        i2 = 2131742636;
                    }
                    TextView v8 = fh5.v(context, xo6.V(null, null, i2, tonconnectsession2.manifest.name), 20, h8cVar);
                    v8.setTypeface(cn.o());
                    linearLayout7.addView(v8, mgf.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = cn.L0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(fh5.g(context, L0, h8cVar), mgf.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    ved vedVar = new ved(context, 2131232850, 24);
                    vedVar.getCardHolderView().setMaxLines(2);
                    vedVar.getCardHolderView().setSingleLine(false);
                    List<dh5> list = eh5Var2.b;
                    long j2 = eh5Var2.c;
                    vedVar.setCardHolder(pgd.h0(((dh5) list.get(0)).a));
                    vedVar.getBalanceView().setText(fh5.j(j2));
                    vedVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(vedVar, mgf.o(-1, -2));
                    vedVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            xy7 xy7Var3 = xy7Var2;
                            switch (b2) {
                                case 0:
                                    gu1 gu1Var = xy7Var3.k1;
                                    if (1 < xy7Var3.l1.size() && 1 != gu1Var.getCurrentPosition()) {
                                        for (View view2 : gu1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cn.x1(view2);
                                            }
                                        }
                                        gu1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    gu1 gu1Var2 = xy7Var3.k1;
                                    if (xy7Var3.l1.size() > 0 && gu1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : gu1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cn.x1(view3);
                                            }
                                        }
                                        gu1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    wy7 wy7Var2 = new wy7(context);
                    wy7Var2.getContent().addView(linearLayout7, mgf.c(-2.0f, -1));
                    xy7Var2.z0(wy7Var2);
                    LinearLayout j3 = dg9.j(context, 1);
                    LinearLayout j4 = dg9.j(context, 0);
                    j3.addView(j4, mgf.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i17 = l8c.c6;
                    l4a d02 = l8c.d0(l8c.u0(i17, h8cVar), 1, -1);
                    j9c M6 = n9c.M(i17);
                    imageView.setBackground(d02);
                    n9c.j(imageView, d02, null, M6, h8cVar);
                    int i18 = l8c.A6;
                    n9c.s(imageView, i18, h8cVar, PorterDuff.Mode.SRC_IN);
                    anf.a(imageView);
                    j4.addView(imageView, mgf.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    yg0 yg0Var3 = new yg0(context);
                    yg0Var3.setRoundRadius(cn.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        eh5Var = eh5Var2;
                        yg0Var3.q(xz5.p(kld.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        eh5Var = eh5Var2;
                    }
                    j4.addView(yg0Var3, mgf.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, mgf.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cn.o());
                    n9c.X(textView, i18, h8cVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, mgf.o(-1, -2));
                    textView.setText(xo6.M0(2131742607, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        n9c.X(textView2, l8c.t6, h8cVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, mgf.o(-1, -2));
                        textView2.setText(L0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            xy7 xy7Var3 = xy7Var2;
                            switch (b2) {
                                case 0:
                                    gu1 gu1Var = xy7Var3.k1;
                                    if (1 < xy7Var3.l1.size() && 1 != gu1Var.getCurrentPosition()) {
                                        for (View view2 : gu1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cn.x1(view2);
                                            }
                                        }
                                        gu1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    gu1 gu1Var2 = xy7Var3.k1;
                                    if (xy7Var3.l1.size() > 0 && gu1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : gu1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cn.x1(view3);
                                            }
                                        }
                                        gu1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F2 = fh5.F(context, xo6.M0(2131742471, null), h8cVar);
                    String C = fh5.C(((dh5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = xo6.V(null, null, 2131742332, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = xo6.V(null, null, 2131742333, objArr2);
                    }
                    F2.addView(fh5.b(context, y, V, null, null, h8cVar), mgf.o(-1, -2));
                    linearLayout9.addView(F2, mgf.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = fh5.F(context, xo6.M0(2131742648, null), h8cVar);
                    for (dh5 dh5Var : list) {
                        if (dh5Var.b != null && dh5Var.d == null) {
                            i6 = 2131742593;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742338;
                        }
                        F3.addView(fh5.b(context, xo6.M0(i6, str), xo6.V(str, str, 2131742333, fh5.C(dh5Var.a)), fh5.a(-dh5Var.e), dh5Var.d, h8cVar), mgf.o(-1, -2));
                    }
                    linearLayout9.addView(F3, mgf.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    gp3 gp3Var2 = new gp3(context, (byte) 2);
                    gp3Var2.setFillViewport(false);
                    gp3Var2.addView(linearLayout9);
                    j3.addView(gp3Var2, mgf.o(-1, -2));
                    wy7 wy7Var3 = new wy7(context);
                    wy7Var3.getContent().addView(j3, mgf.c(-2.0f, -1));
                    xy7Var2.z0(wy7Var3);
                    LinearLayout j5 = dg9.j(context, 1);
                    TextView v9 = fh5.v(context, null, 14, h8cVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new go6(cn.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(xo6.V(null, null, 2131742559, spannableStringBuilder));
                    if (equals2) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    n9c.X(v9, l8c.t6, h8cVar);
                    j5.addView(v9, mgf.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
                    f81 f81Var2 = new f81(h8cVar, context, true);
                    f81Var2.setRoundRadius(24);
                    f81Var2.e();
                    f81Var2.setText(xo6.M0(2131742583, null));
                    linearLayout10.addView(f81Var2, mgf.m(1.0f, 0, 44, 0, 6, 0));
                    f81 g2 = xyb.g(24, h8cVar, context, true);
                    if (equals2) {
                        i5 = 2131742431;
                    } else {
                        i5 = 2131742608;
                    }
                    g2.setText(xo6.M0(i5, null));
                    g2.setEnabled(false);
                    linearLayout10.addView(g2, mgf.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    xy7Var2.B0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final fh5 fh5Var4 = fh5Var;
                    final ng5 ng5Var = new ng5(bh5Var, zArr3, g2, f81Var2, fh5Var4, xy7Var2, zArr2, h8cVar);
                    g2.setOnClickListener(new View.OnClickListener() {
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
                    f81Var2.setOnClickListener(new View.OnClickListener() {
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
                    final zg5 zg5Var2 = new zg5(zArr2, bh5Var, xy7Var2, (byte) 1);
                    long j6 = i12;
                    eh5 eh5Var3 = eh5Var;
                    long j7 = eh5Var3.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    bh5Var.r = new rb5(xy7Var2, (byte) 6);
                    final dj6 dj6Var3 = dj6Var;
                    xy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            dj6 dj6Var32 = dj6Var3;
                            bh5 bh5Var2 = bh5Var;
                            fh5 fh5Var32 = fh5Var4;
                            Runnable runnable = zg5Var2;
                            boolean[] zArr22 = zArr2;
                            zg5 zg5Var22 = (zg5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    cn.r(zg5Var22);
                                    fh5Var32.u(bh5Var2);
                                    if (dj6Var32 != null) {
                                        dj6Var32.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    cn.r(zg5Var22);
                                    fh5Var32.u(bh5Var2);
                                    if (dj6Var32 != null) {
                                        dj6Var32.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    xy7Var2.show();
                    cn.h3(zg5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    fb2 fb2Var = new fb2(zArr2, bh5Var, zArr3, g2, equals2, F, v9, xy7Var2, h8cVar);
                    WalletEngine2 walletEngine2 = fh5Var4.b.b;
                    if (!bh5Var.n && !fh5Var4.i(bh5Var) && fh5Var4.A(bh5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(eh5Var3, new se(fh5Var4, bh5Var, fb2Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(eh5Var3, new o(fh5Var4, bh5Var, fb2Var, (byte) 21));
                            return;
                        }
                    }
                    fb2Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    d61.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                l31 l31Var = (l31) obj5;
                pq7 pq7Var = (pq7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.J1;
                if (l31Var != null) {
                    l31Var.b();
                }
                if (user2 != null) {
                    pq7Var.n4(user2, false, false);
                    pq7Var.j3(user2, 0, true, null);
                }
                launchActivity.n0(i10, user.id, tL_error);
                return;
            case 2:
                kj6 kj6Var = (kj6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = kj6Var.a;
                kj6Var.h = -1;
                if (!kj6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        kj6Var.c();
                        if (kj6Var.a()) {
                            kj6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(kj6Var.b).getCurrentTime()) {
                                    if (kj6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        kj6Var.c();
                                        fh5.q(kj6Var.a, kj6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new dj6(kj6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i19 = this.b;
                    if (i19 < 10) {
                        fl7 fl7Var = new fl7(kj6Var, str5, str6, str7, i19, (byte) 20);
                        kj6Var.j = fl7Var;
                        cn.h3(fl7Var, 500L);
                        return;
                    }
                    kj6Var.c();
                    if (kj6Var.a()) {
                        d61.c0(xo6.M0(2131742350, null));
                        return;
                    }
                    return;
                }
                kj6Var.c();
                return;
            case 3:
                dyc dycVar = (dyc) obj4;
                j73 j73Var = (j73) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ef) obj5).dismiss();
                if (tL_error3 != null) {
                    dycVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        j73Var.c(context2, new t63(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new jg8(new nq1(dycVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        cn.g3(new ce5(dycVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    dycVar.a(null, e3.getMessage());
                    return;
                }
            default:
                f81 f81Var3 = (f81) obj6;
                i01 i01Var = (i01) obj5;
                View view = (View) obj4;
                rq2 rq2Var = (rq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                f81Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d61(i01Var.H, i01Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = ax2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    tk4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = lkd.a(rq2Var, queryParameter, currentDatacenterId, isTestBackend);
                        rud rudVar = new hj4(applicationContext, ac5.c).i;
                        gte gteVar = new gte(rudVar, (String) rq2Var.e, "/tg-wear-auth/token", a);
                        rudVar.b.d(0, gteVar);
                        u4e.a(gteVar, sye.e).addOnSuccessListener(new sgd(rq2Var, f81Var3, (byte) 2)).addOnFailureListener(new jkd(f81Var3, (byte) 1));
                        i01Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                        new d61(i01Var.H, i01Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = i01Var.H;
                if (tL_error4 != null) {
                    j19.v(frameLayout, i01Var.K0, tL_error4, false);
                    return;
                } else {
                    new d61(frameLayout, i01Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public lg5(f81 f81Var, i01 i01Var, int i, View view, rq2 rq2Var) {
        this.c = f81Var;
        this.d = i01Var;
        this.b = i;
        this.e = view;
        this.f = rq2Var;
    }

    public lg5(kj6 kj6Var, String str, String str2, String str3, int i) {
        this.c = kj6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public lg5(Context context, int i, c cVar, h8c h8cVar, dj6 dj6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = h8cVar;
        this.f = dj6Var;
    }

    public lg5(LaunchActivity launchActivity, l31 l31Var, pq7 pq7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = l31Var;
        this.e = pq7Var;
        this.b = i;
        this.f = user;
    }
}
