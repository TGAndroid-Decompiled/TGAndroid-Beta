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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ac5 implements nbf {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ac5(ze zeVar, nbf nbfVar, e43 e43Var, Context context, int i) {
        this.d = zeVar;
        this.e = nbfVar;
        this.f = e43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        rc5 rc5Var;
        uc5 uc5Var;
        int i;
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
        lvc lvcVar;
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
                ule uleVar = (ule) obj4;
                final xc6 xc6Var = (xc6) obj3;
                final rc5 rc5Var2 = (rc5) obj;
                String str2 = (String) obj2;
                if (rc5Var2 != null) {
                    int i12 = rc5Var2.c;
                    lvc lvcVar2 = rc5Var2.a;
                    String str3 = rc5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || apa.v || apa.A || t9f.w0 != i10) {
                            cVar.g.u(rc5Var2);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final uc5 uc5Var2 = c.F(i10).g;
                        try {
                            JSONObject c = j0i.c(rc5Var2.k);
                            boolean equals = "text".equals(c.optString("type"));
                            ts7 ts7Var = new ts7(context, uleVar, new View[0]);
                            ts7Var.A0(yle.u0(yle.U6, uleVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = sh4.l(context, 2131231250);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            ane.s(l, yle.A6, uleVar, PorterDuff.Mode.SRC_IN);
                            int i13 = yle.c6;
                            qw9 d0 = yle.d0(yle.u0(i13, uleVar), 1, -1);
                            wme M = ane.M(i13);
                            l.setBackground(d0);
                            ane.j(l, d0, null, M, uleVar);
                            l.setContentDescription(fj6.M0(2131751964, null));
                            l.setOnClickListener(new vh3(rc5Var2, ts7Var, (byte) 25));
                            linearLayout2.addView(l, euh.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            cg0 cg0Var = new cg0(context);
                            cg0Var.setRoundRadius(nm.M(22.0f));
                            z4d z4dVar = lvcVar2.manifest.icon;
                            if (z4dVar != null) {
                                cg0Var.q(au5.p(wyf.c(z4dVar)), "44_44", null, lvcVar2.manifest);
                            }
                            linearLayout2.addView(cg0Var, euh.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = uc5.v(context, fj6.M0(2131742398, null), 18, uleVar);
                            v.setTypeface(nm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, euh.o(-1, -2));
                            TextView v2 = uc5.v(context, nm.L0(lvcVar2.manifest.url, false), 14, uleVar);
                            int i14 = yle.t6;
                            ane.X(v2, i14, uleVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, euh.o(-1, -2));
                            linearLayout2.addView(linearLayout3, euh.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, euh.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(nm.M(20.0f), nm.M(16.0f), nm.M(20.0f), nm.M(16.0f));
                            int M2 = nm.M(16.0f);
                            int i15 = yle.X5;
                            ShapeDrawable Z = yle.Z(M2, yle.u0(i15, uleVar));
                            wme M3 = ane.M(i15);
                            linearLayout4.setBackground(Z);
                            ane.j(linearLayout4, Z, M3, null, uleVar);
                            if (equals) {
                                M0 = c.optString("text");
                                i7 = 14;
                            } else {
                                M0 = fj6.M0(2131742592, null);
                                i7 = 16;
                            }
                            TextView v3 = uc5.v(context, M0, i7, uleVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = uc5.v(context, fj6.M0(2131742397, null), 14, uleVar);
                                v4.setGravity(3);
                                v4.setTypeface(nm.o());
                                ane.X(v4, yle.F6, uleVar);
                                linearLayout4.addView(v4, euh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = uc5.v(context, "!", 12, uleVar);
                                v5.setTypeface(nm.o());
                                v5.setTextColor(-1);
                                int M4 = nm.M(8.0f);
                                int i16 = yle.k7;
                                ShapeDrawable Z2 = yle.Z(M4, yle.u0(i16, uleVar));
                                wme M5 = ane.M(i16);
                                v5.setBackground(Z2);
                                ane.j(v5, Z2, M5, null, uleVar);
                                linearLayout5.addView(v5, euh.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = uc5.v(context, fj6.M0(2131742593, null), 14, uleVar);
                                v6.setGravity(3);
                                v6.setTypeface(nm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, euh.o(-1, -2));
                                linearLayout4.addView(linearLayout5, euh.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, euh.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new l35(c, ts7Var, uleVar, (byte) 3));
                            }
                            cm3 cm3Var = new cm3(context, (byte) 1);
                            cm3Var.addView(linearLayout4);
                            linearLayout.addView(cm3Var, euh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ss7 ss7Var = new ss7(context);
                            ss7Var.getContent().addView(linearLayout, euh.c(-2.0f, -1));
                            ts7Var.z0(ss7Var);
                            LinearLayout j = y69.j(context, 1);
                            if (equals) {
                                TextView v7 = uc5.v(context, fj6.M0(2131742416, null), 14, uleVar);
                                v7.setGravity(3);
                                ane.X(v7, i14, uleVar);
                                j.addView(v7, euh.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                            w61 w61Var = new w61(uleVar, context, true);
                            w61Var.setRoundRadius(24);
                            w61Var.e();
                            w61Var.setText(fj6.M0(2131752532, null));
                            w61 h = mob.h(24, uleVar, context, true);
                            h.setText(fj6.M0(2131742399, null));
                            h.setEnabled(false);
                            linearLayout6.addView(w61Var, euh.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(h, euh.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            ts7Var.B0(j);
                            ts7Var.A0 = new cv(rc5Var2, (byte) 1);
                            oj4 oj4Var = new oj4(cm3Var, rc5Var2, h, (byte) 17);
                            cm3Var.getViewTreeObserver().addOnScrollChangedListener(new le(oj4Var, (byte) 1));
                            cm3Var.getViewTreeObserver().addOnGlobalLayoutListener(new fc5(oj4Var, (byte) 0));
                            final gc5 gc5Var = new gc5(h, w61Var, uc5Var2, rc5Var2, ts7Var, uleVar, oj4Var);
                            h.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    gc5 gc5Var2 = gc5Var;
                                    switch (b2) {
                                        case 0:
                                            gc5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            gc5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            w61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    gc5 gc5Var2 = gc5Var;
                                    switch (b2) {
                                        case 0:
                                            gc5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            gc5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final pc5 pc5Var = new pc5(zArr, rc5Var2, ts7Var, (byte) 0);
                            rc5Var2.r = new s45(ts7Var, (byte) 8);
                            ts7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    xc6 xc6Var2 = xc6Var;
                                    rc5 rc5Var3 = rc5Var2;
                                    uc5 uc5Var3 = uc5Var2;
                                    Runnable runnable = pc5Var;
                                    boolean[] zArr2 = zArr;
                                    pc5 pc5Var2 = (pc5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            nm.r(pc5Var2);
                                            uc5Var3.u(rc5Var3);
                                            if (xc6Var2 != null) {
                                                xc6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            nm.r(pc5Var2);
                                            uc5Var3.u(rc5Var3);
                                            if (xc6Var2 != null) {
                                                xc6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            ts7Var.show();
                            nm.i3(pc5Var, Math.max(0L, i12 - uc5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            uc5Var2.u(rc5Var2);
                            v41.c0(uc5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    uc5 uc5Var3 = F.g;
                    tc5 tc5Var = rc5Var2.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final ts7 ts7Var2 = new ts7(context, uleVar, new View[0]);
                    ts7Var2.A0(yle.u0(yle.U6, uleVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    cg0 cg0Var2 = new cg0(context);
                    cg0Var2.setRoundRadius(nm.M(38.0f));
                    z4d z4dVar2 = lvcVar2.manifest.icon;
                    if (z4dVar2 != null) {
                        rc5Var = rc5Var2;
                        uc5Var = uc5Var3;
                        i = i10;
                        cg0Var2.q(au5.p(wyf.c(z4dVar2)), "76_76", null, lvcVar2.manifest);
                    } else {
                        rc5Var = rc5Var2;
                        uc5Var = uc5Var3;
                        i = i10;
                    }
                    linearLayout7.addView(cg0Var2, euh.t(76, 76, 1, 0, 24, 0, 0));
                    if (equals2) {
                        i2 = 2131742605;
                    } else {
                        i2 = 2131742604;
                    }
                    TextView v8 = uc5.v(context, fj6.V(null, null, i2, lvcVar2.manifest.name), 20, uleVar);
                    v8.setTypeface(nm.o());
                    linearLayout7.addView(v8, euh.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = nm.L0(lvcVar2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(uc5.g(context, L0, uleVar), euh.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    isf isfVar = new isf(context, 2131232850, 24);
                    isfVar.getCardHolderView().setMaxLines(2);
                    isfVar.getCardHolderView().setSingleLine(false);
                    List<sc5> list = tc5Var.b;
                    long j2 = tc5Var.c;
                    isfVar.setCardHolder(euf.i0(((sc5) list.get(0)).a));
                    isfVar.getBalanceView().setText(uc5.j(j2));
                    isfVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(isfVar, euh.o(-1, -2));
                    isfVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            ts7 ts7Var3 = ts7Var2;
                            switch (b2) {
                                case 0:
                                    os1 os1Var = ts7Var3.k1;
                                    if (1 < ts7Var3.l1.size() && 1 != os1Var.getCurrentPosition()) {
                                        for (View view2 : os1Var.getViewPages()) {
                                            if (view2 != null) {
                                                nm.x1(view2);
                                            }
                                        }
                                        os1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    os1 os1Var2 = ts7Var3.k1;
                                    if (ts7Var3.l1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : os1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                nm.x1(view3);
                                            }
                                        }
                                        os1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ss7 ss7Var2 = new ss7(context);
                    ss7Var2.getContent().addView(linearLayout7, euh.c(-2.0f, -1));
                    ts7Var2.z0(ss7Var2);
                    ViewGroup j3 = y69.j(context, 1);
                    LinearLayout j4 = y69.j(context, 0);
                    j3.addView(j4, euh.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i17 = yle.c6;
                    qw9 d02 = yle.d0(yle.u0(i17, uleVar), 1, -1);
                    wme M6 = ane.M(i17);
                    imageView.setBackground(d02);
                    ane.j(imageView, d02, null, M6, uleVar);
                    int i18 = yle.A6;
                    ane.s(imageView, i18, uleVar, PorterDuff.Mode.SRC_IN);
                    u0i.a(imageView);
                    j4.addView(imageView, euh.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    cg0 cg0Var3 = new cg0(context);
                    cg0Var3.setRoundRadius(nm.M(22.0f));
                    z4d z4dVar3 = lvcVar2.manifest.icon;
                    if (z4dVar3 != null) {
                        viewGroup = j3;
                        cg0Var3.q(au5.p(wyf.c(z4dVar3)), "44_44", null, lvcVar2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(cg0Var3, euh.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, euh.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(nm.o());
                    ane.X(textView, i18, uleVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, euh.o(-1, -2));
                    textView.setText(fj6.M0(2131742575, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        ane.X(textView2, yle.t6, uleVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, euh.o(-1, -2));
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
                            ts7 ts7Var3 = ts7Var2;
                            switch (b2) {
                                case 0:
                                    os1 os1Var = ts7Var3.k1;
                                    if (1 < ts7Var3.l1.size() && 1 != os1Var.getCurrentPosition()) {
                                        for (View view2 : os1Var.getViewPages()) {
                                            if (view2 != null) {
                                                nm.x1(view2);
                                            }
                                        }
                                        os1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    os1 os1Var2 = ts7Var3.k1;
                                    if (ts7Var3.l1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : os1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                nm.x1(view3);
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
                    LinearLayout F2 = uc5.F(context, fj6.M0(2131742439, null), uleVar);
                    String C = uc5.C(((sc5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = fj6.V(null, null, 2131742300, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = fj6.V(null, null, 2131742301, objArr2);
                    }
                    F2.addView(uc5.b(context, y, V, null, null, uleVar), euh.o(-1, -2));
                    linearLayout9.addView(F2, euh.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = uc5.F(context, fj6.M0(2131742616, null), uleVar);
                    for (sc5 sc5Var : list) {
                        if (sc5Var.b != null && sc5Var.d == null) {
                            i6 = 2131742561;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742306;
                        }
                        F3.addView(uc5.b(context, fj6.M0(i6, str), fj6.V(str, str, 2131742301, uc5.C(sc5Var.a)), uc5.a(-sc5Var.e), sc5Var.d, uleVar), euh.o(-1, -2));
                    }
                    linearLayout9.addView(F3, euh.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    cm3 cm3Var2 = new cm3(context, (byte) 2);
                    cm3Var2.setFillViewport(false);
                    cm3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(cm3Var2, euh.o(-1, -2));
                    ss7 ss7Var3 = new ss7(context);
                    ss7Var3.getContent().addView(viewGroup2, euh.c(-2.0f, -1));
                    ts7Var2.z0(ss7Var3);
                    LinearLayout j5 = y69.j(context, 1);
                    TextView v9 = uc5.v(context, null, 14, uleVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new xh6(nm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(fj6.V(null, null, 2131742527, spannableStringBuilder));
                    if (equals2) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    ane.X(v9, yle.t6, uleVar);
                    j5.addView(v9, euh.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
                    w61 w61Var2 = new w61(uleVar, context, true);
                    w61Var2.setRoundRadius(24);
                    w61Var2.e();
                    w61Var2.setText(fj6.M0(2131742551, null));
                    linearLayout10.addView(w61Var2, euh.m(1.0f, 0, 44, 0, 6, 0));
                    w61 h2 = mob.h(24, uleVar, context, true);
                    if (equals2) {
                        i5 = 2131742399;
                    } else {
                        i5 = 2131742576;
                    }
                    h2.setText(fj6.M0(i5, null));
                    h2.setEnabled(false);
                    linearLayout10.addView(h2, euh.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    ts7Var2.B0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final rc5 rc5Var3 = rc5Var;
                    final uc5 uc5Var4 = uc5Var;
                    final cc5 cc5Var = new cc5(rc5Var3, zArr3, h2, w61Var2, uc5Var4, ts7Var2, zArr2, uleVar);
                    h2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            cc5 cc5Var2 = cc5Var;
                            switch (b2) {
                                case 0:
                                    cc5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    cc5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    w61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            cc5 cc5Var2 = cc5Var;
                            switch (b2) {
                                case 0:
                                    cc5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    cc5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final pc5 pc5Var2 = new pc5(zArr2, rc5Var3, ts7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = tc5Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    rc5Var3.r = new s45(ts7Var2, (byte) 8);
                    ts7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            xc6 xc6Var2 = xc6Var;
                            rc5 rc5Var32 = rc5Var3;
                            uc5 uc5Var32 = uc5Var4;
                            Runnable runnable = pc5Var2;
                            boolean[] zArr22 = zArr2;
                            pc5 pc5Var22 = (pc5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    nm.r(pc5Var22);
                                    uc5Var32.u(rc5Var32);
                                    if (xc6Var2 != null) {
                                        xc6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    nm.r(pc5Var22);
                                    uc5Var32.u(rc5Var32);
                                    if (xc6Var2 != null) {
                                        xc6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ts7Var2.show();
                    nm.i3(pc5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    z82 z82Var = new z82(zArr2, rc5Var3, zArr3, h2, equals2, F, v9, ts7Var2, uleVar);
                    WalletEngine2 walletEngine2 = uc5Var4.b.b;
                    if (!rc5Var3.n && !uc5Var4.i(rc5Var3) && uc5Var4.A(rc5Var3) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(tc5Var, new xi7(uc5Var4, rc5Var3, z82Var, (byte) 25));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(tc5Var, new p(uc5Var4, rc5Var3, z82Var, (byte) 21));
                            return;
                        }
                    }
                    z82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    v41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                e21 e21Var = (e21) obj5;
                mk7 mk7Var = (mk7) obj4;
                k2d k2dVar = (k2d) obj3;
                k2d k2dVar2 = (k2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (e21Var != null) {
                    e21Var.b();
                }
                if (k2dVar2 != null) {
                    mk7Var.n4(k2dVar2, false, false);
                    mk7Var.i3(k2dVar2, 0, true, null);
                }
                launchActivity.n0(i10, k2dVar.id, tL_error);
                return;
            case 2:
                dd6 dd6Var = (dd6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                dmd dmdVar = (dmd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = dd6Var.a;
                dd6Var.h = -1;
                if (!dd6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        dd6Var.c();
                        if (dd6Var.a()) {
                            dd6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (dmdVar != null && (lvcVar = dmdVar.session) != null && !lvcVar.closed && !lvcVar.closing && !lvcVar.pending && str5.equals(lvcVar.dapp_client_id)) {
                        ArrayList<kvc> arrayList = dmdVar.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                kvc kvcVar = arrayList.get(i11);
                                i11++;
                                kvc kvcVar2 = kvcVar;
                                if (str6.equals(kvcVar2.trace_id) && kvcVar2.session_id == dmdVar.session.id && kvcVar2.expires > ConnectionsManager.getInstance(dd6Var.b).getCurrentTime()) {
                                    if (dd6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        dd6Var.c();
                                        uc5.q(dd6Var.a, dd6Var.b, kvcVar2.session_id, kvcVar2.msg_id, T.getResourceProvider(), new xc6(dd6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i19 = this.b;
                    if (i19 < 10) {
                        xe7 xe7Var = new xe7(dd6Var, str5, str6, str7, i19, (byte) 20);
                        dd6Var.j = xe7Var;
                        nm.i3(xe7Var, 500L);
                        return;
                    }
                    dd6Var.c();
                    if (dd6Var.a()) {
                        v41.c0(fj6.M0(2131742318, null));
                        return;
                    }
                    return;
                }
                dd6Var.c();
                return;
            case 3:
                nbf nbfVar = (nbf) obj4;
                e43 e43Var = (e43) obj3;
                Context context2 = (Context) obj6;
                h6d h6dVar = (h6d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ze) obj5).dismiss();
                if (tL_error3 != null) {
                    nbfVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        e43Var.b(context2, new p33(new JSONObject(h6dVar.options.data).getJSONObject("publicKey").toString()), new ba8(new ap1(nbfVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        nm.h3(new t95(nbfVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    nbfVar.a(null, e3.getMessage());
                    return;
                }
            default:
                w61 w61Var3 = (w61) obj6;
                dz0 dz0Var = (dz0) obj5;
                View view = (View) obj4;
                vn2 vn2Var = (vn2) obj3;
                g2d g2dVar = (g2d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                w61Var3.setLoading(false);
                if (g2dVar instanceof h2d) {
                    Uri parse = Uri.parse(((h2d) g2dVar).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new v41(dz0Var.H, dz0Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = eu2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    ug4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = zxf.a(vn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        b8g b8gVar = new if4(applicationContext, t75.c).i;
                        o6h o6hVar = new o6h(b8gVar, (String) vn2Var.e, "/tg-wear-auth/token", a);
                        b8gVar.b.d(0, o6hVar);
                        iig.a(o6hVar, ach.e).addOnSuccessListener(new wkf(vn2Var, w61Var3, (byte) 5)).addOnFailureListener(new xxf(w61Var3, (byte) 1));
                        dz0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                        new v41(dz0Var.H, dz0Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = dz0Var.H;
                if (tL_error4 != null) {
                    nu8.v(frameLayout, dz0Var.K0, tL_error4, false);
                    return;
                } else {
                    new v41(frameLayout, dz0Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public ac5(w61 w61Var, dz0 dz0Var, int i, View view, vn2 vn2Var) {
        this.c = w61Var;
        this.d = dz0Var;
        this.b = i;
        this.e = view;
        this.f = vn2Var;
    }

    public ac5(dd6 dd6Var, String str, String str2, String str3, int i) {
        this.c = dd6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public ac5(Context context, int i, c cVar, ule uleVar, xc6 xc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = uleVar;
        this.f = xc6Var;
    }

    public ac5(LaunchActivity launchActivity, e21 e21Var, mk7 mk7Var, int i, k2d k2dVar) {
        this.c = launchActivity;
        this.d = e21Var;
        this.e = mk7Var;
        this.b = i;
        this.f = k2dVar;
    }
}
