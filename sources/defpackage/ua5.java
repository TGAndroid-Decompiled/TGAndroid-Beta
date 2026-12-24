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
public final class ua5 implements vpc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ua5(de deVar, vpc vpcVar, x43 x43Var, Context context, int i) {
        this.d = deVar;
        this.e = vpcVar;
        this.f = x43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        pb5 pb5Var;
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
                k0c k0cVar = (k0c) obj4;
                final cd6 cd6Var = (cd6) obj3;
                final lb5 lb5Var = (lb5) obj;
                String str2 = (String) obj2;
                if (lb5Var != null) {
                    int i12 = lb5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = lb5Var.a;
                    String str3 = lb5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.K1 || hqa.v || hqa.A || znc.t0 != i10) {
                            cVar.g.u(lb5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final pb5 pb5Var2 = c.F(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(lb5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            ls7 ls7Var = new ls7(context, k0cVar, new View[0]);
                            ls7Var.A0(p0c.u0(p0c.U6, k0cVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = ho4.k(context, 2131231249);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            r1c.s(k, p0c.A6, k0cVar, PorterDuff.Mode.SRC_IN);
                            int i13 = p0c.c6;
                            tx9 d0 = p0c.d0(p0c.u0(i13, k0cVar), 1, -1);
                            n1c M = r1c.M(i13);
                            k.setBackground(d0);
                            r1c.j(k, d0, null, M, k0cVar);
                            k.setContentDescription(wi6.M0(2131751997, null));
                            k.setOnClickListener(new bh3(lb5Var, ls7Var, (byte) 25));
                            linearLayout2.addView(k, o6f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                mf0Var.q(gu5.p(vbd.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(mf0Var, o6f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = pb5.v(context, wi6.M0(2131742461, null), 18, k0cVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, o6f.o(-1, -2));
                            TextView v2 = pb5.v(context, bm.L0(tonconnectsession2.manifest.url, false), 14, k0cVar);
                            int i14 = p0c.t6;
                            r1c.X(v2, i14, k0cVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, o6f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, o6f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, o6f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i15 = p0c.X5;
                            ShapeDrawable Z = p0c.Z(M2, p0c.u0(i15, k0cVar));
                            n1c M3 = r1c.M(i15);
                            linearLayout4.setBackground(Z);
                            r1c.j(linearLayout4, Z, M3, null, k0cVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = wi6.M0(2131742655, null);
                                i7 = 16;
                            }
                            TextView v3 = pb5.v(context, M0, i7, k0cVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = pb5.v(context, wi6.M0(2131742460, null), 14, k0cVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                r1c.X(v4, p0c.F6, k0cVar);
                                linearLayout4.addView(v4, o6f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = pb5.v(context, "!", 12, k0cVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i16 = p0c.k7;
                                ShapeDrawable Z2 = p0c.Z(M4, p0c.u0(i16, k0cVar));
                                n1c M5 = r1c.M(i16);
                                v5.setBackground(Z2);
                                r1c.j(v5, Z2, M5, null, k0cVar);
                                linearLayout5.addView(v5, o6f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = pb5.v(context, wi6.M0(2131742656, null), 14, k0cVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, o6f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, o6f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, o6f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new p25(jSONObject, ls7Var, k0cVar, (byte) 3));
                            }
                            nl3 nl3Var = new nl3(context, (byte) 1);
                            nl3Var.addView(linearLayout4);
                            linearLayout.addView(nl3Var, o6f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ks7 ks7Var = new ks7(context);
                            ks7Var.getContent().addView(linearLayout, o6f.c(-2.0f, -1));
                            ls7Var.z0(ks7Var);
                            LinearLayout i17 = nu9.i(context, 1);
                            if (equals) {
                                TextView v7 = pb5.v(context, wi6.M0(2131742479, null), 14, k0cVar);
                                v7.setGravity(3);
                                r1c.X(v7, i14, k0cVar);
                                i17.addView(v7, o6f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            l61 l61Var = new l61(k0cVar, context, true);
                            l61Var.setRoundRadius(24);
                            l61Var.e();
                            l61Var.setText(wi6.M0(2131752564, null));
                            l61 i18 = m0c.i(24, k0cVar, context, true);
                            i18.setText(wi6.M0(2131742462, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(l61Var, o6f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, o6f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            ls7Var.B0(i17);
                            ls7Var.x0 = new qu(lb5Var, (byte) 1);
                            ui4 ui4Var = new ui4(nl3Var, lb5Var, i18, (byte) 16);
                            nl3Var.getViewTreeObserver().addOnScrollChangedListener(new od(ui4Var, (byte) 1));
                            nl3Var.getViewTreeObserver().addOnGlobalLayoutListener(new ab5(ui4Var, (byte) 0));
                            final bb5 bb5Var = new bb5(i18, l61Var, pb5Var2, lb5Var, ls7Var, k0cVar, ui4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    bb5 bb5Var2 = bb5Var;
                                    switch (b2) {
                                        case 0:
                                            bb5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            bb5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            l61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    bb5 bb5Var2 = bb5Var;
                                    switch (b2) {
                                        case 0:
                                            bb5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            bb5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final jb5 jb5Var = new jb5(zArr, lb5Var, ls7Var, (byte) 0);
                            lb5Var.r = new ya5(ls7Var, (byte) 0);
                            ls7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    cd6 cd6Var2 = cd6Var;
                                    lb5 lb5Var2 = lb5Var;
                                    pb5 pb5Var3 = pb5Var2;
                                    Runnable runnable = jb5Var;
                                    boolean[] zArr2 = zArr;
                                    jb5 jb5Var2 = (jb5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(jb5Var2);
                                            pb5Var3.u(lb5Var2);
                                            if (cd6Var2 != null) {
                                                cd6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(jb5Var2);
                                            pb5Var3.u(lb5Var2);
                                            if (cd6Var2 != null) {
                                                cd6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            ls7Var.show();
                            bm.h3(jb5Var, Math.max(0L, i12 - pb5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            pb5Var2.u(lb5Var);
                            j41.c0(pb5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    pb5 pb5Var3 = F.g;
                    ob5 ob5Var = lb5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final ls7 ls7Var2 = new ls7(context, k0cVar, new View[0]);
                    ls7Var2.A0(p0c.u0(p0c.U6, k0cVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    mf0 mf0Var2 = new mf0(context);
                    mf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        pb5Var = pb5Var3;
                        i = i10;
                        z = equals2;
                        mf0Var2.q(gu5.p(vbd.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        pb5Var = pb5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(mf0Var2, o6f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742668;
                    } else {
                        i2 = 2131742667;
                    }
                    TextView v8 = pb5.v(context, wi6.V(null, null, i2, tonconnectsession2.manifest.name), 20, k0cVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, o6f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = bm.L0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(pb5.g(context, L0, k0cVar), o6f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    f5d f5dVar = new f5d(context, 2131232849, 24);
                    f5dVar.getCardHolderView().setMaxLines(2);
                    f5dVar.getCardHolderView().setSingleLine(false);
                    List<nb5> list = ob5Var.b;
                    long j = ob5Var.c;
                    f5dVar.setCardHolder(b7d.a0(((nb5) list.get(0)).a));
                    f5dVar.getBalanceView().setText(pb5.j(j));
                    f5dVar.getUsdBalanceView().setText(F.s(j, false));
                    linearLayout7.addView(f5dVar, o6f.o(-1, -2));
                    f5dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            ls7 ls7Var3 = ls7Var2;
                            switch (b2) {
                                case 0:
                                    ks1 ks1Var = ls7Var3.h1;
                                    if (1 < ls7Var3.i1.size() && 1 != ks1Var.getCurrentPosition()) {
                                        for (View view2 : ks1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.x1(view2);
                                            }
                                        }
                                        ks1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ks1 ks1Var2 = ls7Var3.h1;
                                    if (ls7Var3.i1.size() > 0 && ks1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ks1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.x1(view3);
                                            }
                                        }
                                        ks1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ks7 ks7Var2 = new ks7(context);
                    ks7Var2.getContent().addView(linearLayout7, o6f.c(-2.0f, -1));
                    ls7Var2.z0(ks7Var2);
                    ViewGroup i19 = nu9.i(context, 1);
                    LinearLayout i20 = nu9.i(context, 0);
                    i19.addView(i20, o6f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231248);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = p0c.c6;
                    tx9 d02 = p0c.d0(p0c.u0(i21, k0cVar), 1, -1);
                    n1c M6 = r1c.M(i21);
                    imageView.setBackground(d02);
                    r1c.j(imageView, d02, null, M6, k0cVar);
                    int i22 = p0c.A6;
                    r1c.s(imageView, i22, k0cVar, PorterDuff.Mode.SRC_IN);
                    cdf.a(imageView);
                    i20.addView(imageView, o6f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    mf0 mf0Var3 = new mf0(context);
                    mf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        mf0Var3.q(gu5.p(vbd.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(mf0Var3, o6f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, o6f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    r1c.X(textView, i22, k0cVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, o6f.o(-1, -2));
                    textView.setText(wi6.M0(2131742638, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        r1c.X(textView2, p0c.t6, k0cVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, o6f.o(-1, -2));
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
                            ls7 ls7Var3 = ls7Var2;
                            switch (b2) {
                                case 0:
                                    ks1 ks1Var = ls7Var3.h1;
                                    if (1 < ls7Var3.i1.size() && 1 != ks1Var.getCurrentPosition()) {
                                        for (View view2 : ks1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.x1(view2);
                                            }
                                        }
                                        ks1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    ks1 ks1Var2 = ls7Var3.h1;
                                    if (ls7Var3.i1.size() > 0 && ks1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : ks1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.x1(view3);
                                            }
                                        }
                                        ks1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F2 = pb5.F(context, wi6.M0(2131742502, null), k0cVar);
                    String C = pb5.C(((nb5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = wi6.V(null, null, 2131742363, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = wi6.V(null, null, 2131742364, objArr2);
                    }
                    F2.addView(pb5.b(context, y, V, null, null, k0cVar), o6f.o(-1, -2));
                    linearLayout9.addView(F2, o6f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = pb5.F(context, wi6.M0(2131742679, null), k0cVar);
                    for (nb5 nb5Var : list) {
                        if (nb5Var.b != null && nb5Var.d == null) {
                            i6 = 2131742624;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742369;
                        }
                        F3.addView(pb5.b(context, wi6.M0(i6, str), wi6.V(str, str, 2131742364, pb5.C(nb5Var.a)), pb5.a(-nb5Var.e), nb5Var.d, k0cVar), o6f.o(-1, -2));
                    }
                    linearLayout9.addView(F3, o6f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    nl3 nl3Var2 = new nl3(context, (byte) 2);
                    nl3Var2.setFillViewport(false);
                    nl3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(nl3Var2, o6f.o(-1, -2));
                    ks7 ks7Var3 = new ks7(context);
                    ks7Var3.getContent().addView(viewGroup2, o6f.c(-2.0f, -1));
                    ls7Var2.z0(ks7Var3);
                    LinearLayout i23 = nu9.i(context, 1);
                    TextView v9 = pb5.v(context, null, 14, k0cVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new fi6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(wi6.V(null, null, 2131742590, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    r1c.X(v9, p0c.t6, k0cVar);
                    i23.addView(v9, o6f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    l61 l61Var2 = new l61(k0cVar, context, true);
                    l61Var2.setRoundRadius(24);
                    l61Var2.e();
                    l61Var2.setText(wi6.M0(2131742614, null));
                    linearLayout10.addView(l61Var2, o6f.m(1.0f, 0, 44, 0, 6, 0));
                    l61 i24 = m0c.i(24, k0cVar, context, true);
                    if (z) {
                        i5 = 2131742462;
                    } else {
                        i5 = 2131742639;
                    }
                    i24.setText(wi6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, o6f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    ls7Var2.B0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final wa5 wa5Var = new wa5(lb5Var, zArr3, i24, l61Var2, pb5Var, ls7Var2, zArr2, k0cVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            wa5 wa5Var2 = wa5Var;
                            switch (b2) {
                                case 0:
                                    wa5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    wa5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    l61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            wa5 wa5Var2 = wa5Var;
                            switch (b2) {
                                case 0:
                                    wa5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    wa5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final jb5 jb5Var2 = new jb5(zArr2, lb5Var, ls7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = ob5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    lb5Var.r = new ya5(ls7Var2, (byte) 0);
                    final pb5 pb5Var4 = pb5Var;
                    ls7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            cd6 cd6Var2 = cd6Var;
                            lb5 lb5Var2 = lb5Var;
                            pb5 pb5Var32 = pb5Var4;
                            Runnable runnable = jb5Var2;
                            boolean[] zArr22 = zArr2;
                            jb5 jb5Var22 = (jb5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(jb5Var22);
                                    pb5Var32.u(lb5Var2);
                                    if (cd6Var2 != null) {
                                        cd6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(jb5Var22);
                                    pb5Var32.u(lb5Var2);
                                    if (cd6Var2 != null) {
                                        cd6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ls7Var2.show();
                    bm.h3(jb5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    a92 a92Var = new a92(zArr2, lb5Var, zArr3, i24, z, F, v9, ls7Var2, k0cVar);
                    WalletEngine2 walletEngine2 = pb5Var4.b.b;
                    if (!lb5Var.n && !pb5Var4.i(lb5Var) && pb5Var4.A(lb5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(ob5Var, new rd(pb5Var4, lb5Var, a92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(ob5Var, new p(pb5Var4, lb5Var, a92Var, (byte) 21));
                            return;
                        }
                    }
                    a92Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    j41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                r11 r11Var = (r11) obj5;
                pk7 pk7Var = (pk7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.G1;
                if (r11Var != null) {
                    r11Var.b();
                }
                if (user2 != null) {
                    pk7Var.l4(user2, false, false);
                    pk7Var.h3(user2, 0, true, null);
                }
                launchActivity.n0(i10, user.id, tL_error);
                return;
            case 2:
                jd6 jd6Var = (jd6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = jd6Var.a;
                jd6Var.h = -1;
                if (!jd6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        jd6Var.c();
                        if (jd6Var.a()) {
                            jd6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(jd6Var.b).getCurrentTime()) {
                                    if (jd6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        jd6Var.c();
                                        pb5.q(jd6Var.a, jd6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new cd6(jd6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        ef7 ef7Var = new ef7(jd6Var, str5, str6, str7, i25, (byte) 20);
                        jd6Var.j = ef7Var;
                        bm.h3(ef7Var, 500L);
                        return;
                    }
                    jd6Var.c();
                    if (jd6Var.a()) {
                        j41.c0(wi6.M0(2131742381, null));
                        return;
                    }
                    return;
                }
                jd6Var.c();
                return;
            case 3:
                vpc vpcVar = (vpc) obj4;
                x43 x43Var = (x43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    vpcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        x43Var.d(context2, new i43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new w98(new vo1(vpcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        bm.g3(new n85(vpcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    vpcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                l61 l61Var3 = (l61) obj6;
                ry0 ry0Var = (ry0) obj5;
                View view = (View) obj4;
                ko2 ko2Var = (ko2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                l61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new j41(ry0Var.E, ry0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder n = xu2.n("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    n.append(isTestBackend);
                    zf4.b(n.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = xad.a(ko2Var, queryParameter, currentDatacenterId, isTestBackend);
                        bld bldVar = new ne4(applicationContext, m65.c).i;
                        uje ujeVar = new uje(bldVar, (String) ko2Var.e, "/tg-wear-auth/token", a);
                        bldVar.b.d(0, ujeVar);
                        dvd.a(ujeVar, nm5.f).addOnSuccessListener(new vad(ko2Var, l61Var3)).addOnFailureListener(new uad(l61Var3, (byte) 1));
                        ry0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                        new j41(ry0Var.E, ry0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = ry0Var.E;
                if (tL_error4 != null) {
                    vu8.v(frameLayout, ry0Var.H0, tL_error4, false);
                    return;
                } else {
                    new j41(frameLayout, ry0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public ua5(l61 l61Var, ry0 ry0Var, int i, View view, ko2 ko2Var) {
        this.c = l61Var;
        this.d = ry0Var;
        this.b = i;
        this.e = view;
        this.f = ko2Var;
    }

    public ua5(jd6 jd6Var, String str, String str2, String str3, int i) {
        this.c = jd6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public ua5(Context context, int i, c cVar, k0c k0cVar, cd6 cd6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = k0cVar;
        this.f = cd6Var;
    }

    public ua5(LaunchActivity launchActivity, r11 r11Var, pk7 pk7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = r11Var;
        this.e = pk7Var;
        this.b = i;
        this.f = user;
    }
}
