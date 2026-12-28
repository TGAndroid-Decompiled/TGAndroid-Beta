package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class j40 extends dz0 implements uv7, yt3 {
    public static j40 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final z30 A1;
    public float A2;
    public final a40 B1;
    public int B2;
    public final o30 C1;
    public long C2;
    public final p30 D1;
    public long D2;
    public final a40 E1;
    public boolean E2;
    public final r7 F1;
    public float F2;
    public final yi2 G1;
    public final o1 G2;
    public a8 H1;
    public u30 H2;
    public final q30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final ib6 K1;
    public final w30 K2;
    public final b40 L1;
    public ValueAnimator L2;
    public final hua M1;
    public int M2;
    public final r7 N1;
    public boolean N2;
    public final axa O1;
    public int O2;
    public final v7 P1;
    public int P2;
    public boolean Q1;
    public int Q2;
    public final a8[] R1;
    public final TextView S1;
    public final r7 T1;
    public final a8 U1;
    public final a8 V1;
    public final a8 W1;
    public final a8 X1;
    public final ImageView Y1;
    public final xn8 Z1;
    public final m30 a2;
    public final cg0 b2;
    public final r7 c2;
    public final r7 d2;
    public boolean e2;
    public final View[] f2;
    public final xxa g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final y30 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public bj7 o2;
    public boolean p1;
    public ArrayList p2;
    public final r30 q1;
    public xa7 q2;
    public final tb6 r1;
    public boolean r2;
    public final i40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final m30 w1;
    public int w2;
    public final v61 x1;
    public final int x2;
    public final v61 y1;
    public final LaunchActivity y2;
    public final m16 z1;
    public int z2;

    public j40(Activity activity, final wie wieVar) {
        super(1, wieVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        qzc b2;
        int i2;
        int i3;
        int i4;
        a8[] a8VarArr = new a8[6];
        this.R1 = a8VarArr;
        View[] viewArr = new View[5];
        this.f2 = viewArr;
        this.j2 = true;
        this.k2 = -1;
        this.s2 = Integer.MAX_VALUE;
        this.A2 = -1.0f;
        this.F2 = -1.0f;
        this.G2 = new o1(this, (byte) 5);
        this.K2 = new w30(this);
        this.n = true;
        D();
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            i = xa7Var.K1;
            this.a = i;
        } else {
            i = b6f.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = au3.q(i).k();
        yv7.f(this.a).b(this, yv7.h2);
        yv7.f(this.a).b(this, yv7.i2);
        yv7.f(this.a).b(this, yv7.j2);
        yv7.f(this.a).b(this, yv7.g2);
        yv7.f(this.a).b(this, yv7.a2);
        yv7.f(this.a).b(this, yv7.Z1);
        yv7.f(this.a).b(this, yv7.M0);
        yv7.f(this.a).b(this, yv7.N0);
        yv7.f(this.a).b(this, yv7.b4);
        yv7.e().b(this, yv7.S4);
        x30 x30Var = new x30(this, activity);
        this.b = x30Var;
        x30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        y30 y30Var = new y30(this, activity, wieVar, (byte) 0);
        this.l1 = y30Var;
        y30Var.setBackgroundColor(0);
        y30Var.setBackButtonImage(2131231249);
        int i6 = aje.xj;
        cke.l(y30Var, 1, i6, wieVar);
        cke.l(y30Var, 3, aje.wj, wieVar);
        cke.l(y30Var, 5, i6, wieVar);
        cke.l(y30Var, 6, aje.yj, wieVar);
        y30Var.setOccupyStatusBar(true);
        r6 y = y30Var.y();
        y.setLayoutParams(nqh.e(-1, -1, 119));
        View view = new View(activity);
        this.k1 = view;
        cke.h(aje.b5, wieVar, view);
        y30Var.addView(view, 0, nqh.e(-1, -1, 119));
        view.setAlpha(0.0f);
        y30Var.setAlpha(0.0f);
        y30Var.setActionBarMenuOnItemClick(new s8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231246);
        View view3 = new View(activity);
        this.n1 = view3;
        cke.h(aje.P5, wieVar, view3);
        m30 m30Var = new m30(this, activity, (byte) 2);
        this.w1 = m30Var;
        z30 z30Var = new z30(this, activity);
        this.A1 = z30Var;
        m30Var.addView(z30Var, nqh.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        a40 a40Var = new a40(this, activity, activity, (byte) 0);
        this.B1 = a40Var;
        m30Var.addView(a40Var, nqh.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        a40 a40Var2 = new a40(this, activity, activity, (byte) 1);
        this.E1 = a40Var2;
        m30Var.addView(a40Var2, nqh.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        b40 b40Var = new b40(this, activity, wieVar);
        this.L1 = b40Var;
        b40Var.setLineWidth(4);
        b40Var.setDelegate(new i75(this, (byte) 8));
        b40Var.setReportChanges(true);
        m30Var.addView(b40Var, nqh.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        xxa xxaVar = new xxa(new op4(0.0f));
        yxa yxaVar = new yxa();
        yxaVar.b(750.0f);
        yxaVar.a(1.0f);
        xxaVar.m = yxaVar;
        xxaVar.b(new j30(this, (byte) 0));
        this.g2 = xxaVar;
        ib6 ib6Var = new ib6(activity);
        this.K1 = ib6Var;
        ib6Var.setVisibility(4);
        cke.h(aje.Cj, wieVar, ib6Var);
        ib6Var.setProgressColor(aje.u0(aje.Ej, this.K0));
        m30Var.addView(ib6Var, nqh.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        hua huaVar = new hua(activity);
        this.M1 = huaVar;
        huaVar.setTextSize(12);
        huaVar.l("0:00", false);
        int i7 = aje.Bj;
        cke.W(huaVar, i7, wieVar);
        huaVar.setImportantForAccessibility(2);
        m30Var.addView(huaVar, nqh.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        cke.X(textView, i7, wieVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        m30Var.addView(textView, nqh.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, aje.u0(i7, this.K0), false, wieVar);
        this.N1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-nm.M(224.0f));
        r7Var.setContentDescription(ki6.M0(2131754800, null));
        r7Var.setDelegate(new w20(this, (byte) 0));
        axa axaVar = new axa();
        this.O1 = axaVar;
        r7Var.setIcon(axaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wieVar);
        this.P1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new x20(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232388, ki6.M0(2131744719, null));
        a8VarArr[1] = r7Var.e(1, 2131232387, ki6.M0(2131744720, null));
        a8VarArr[2] = r7Var.e(2, 2131232386, ki6.M0(2131744721, null));
        a8VarArr[3] = r7Var.e(3, 2131232385, ki6.M0(2131744723, null));
        a8VarArr[4] = r7Var.e(4, 2131232390, ki6.M0(2131744717, null));
        a8VarArr[5] = r7Var.e(5, 2131232389, ki6.M0(2131744718, null));
        if (nm.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(nm.M(8.0f));
        r7Var.setAdditionalYOffset(-nm.M(400.0f));
        r7Var.setShowedFromBottom(true);
        m30Var.addView(r7Var, nqh.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new u0(this, wieVar, (byte) 1));
        R0(false);
        m30 m30Var2 = new m30(this, activity, (byte) 0);
        m30Var.addView(m30Var2, nqh.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, wieVar);
        this.T1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-nm.M(166.0f));
        int i8 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i8, this.K0), 1, nm.M(18.0f));
        yje M = cke.M(i8);
        r7Var2.setBackground(d0);
        cke.j(r7Var2, d0, null, M, wieVar);
        m30Var2.addView(r7Var2, nqh.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        j40Var.U0();
                        j40Var.T1.U(null, null);
                        return;
                    default:
                        q30 q30Var = j40Var.I1;
                        xa7 xa7Var2 = MediaController.x().y0;
                        if (xa7Var2 != null) {
                            boolean z3 = true;
                            g16 J = g16.J(j40Var.c, j40Var.K0, view4, true);
                            g16 z0 = j40Var.z0(J, xa7Var2);
                            if (!j40Var.E0()) {
                                J.l(2131232405, ki6.M0(2131753870, null), new d30(J, z0, (byte) 0), !j40Var.r2);
                                if (!j40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, ki6.M0(2131750505, null), new e30(j40Var, J, (byte) 0), !j40Var.r2);
                            J.l(2131232380, ki6.M0(2131745015, null), new e30(j40Var, J, (byte) 1), !j40Var.r2);
                            if (xa7Var2.j1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, ki6.M0(2131744898, null), new e30(j40Var, J, (byte) 2), z3);
                            if (j40Var.J1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                j40Var.H1 = a8Var;
                                a8Var.k(ki6.M0(2131743038, null), 2131231925, null);
                                j40Var.H1.setOnClickListener(new s(j40Var, J, (byte) 20));
                                nm.F2(q30Var);
                                j40Var.H1.addView(q30Var, 0, nqh.c(-1.0f, -1));
                                j40Var.updateColors();
                            }
                            J.m(2131232123, new e30(j40Var, J, (byte) 3), ki6.M0(2131746209, null), j40Var.E0(), true);
                            J.a0(nm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.U1 = r7Var2.e(3, 2131232587, ki6.M0(2131745835, null));
        this.V1 = r7Var2.e(4, 2131232586, ki6.M0(2131745838, null));
        r7Var2.a(-1).getLayoutParams().height = nm.M(4.0f);
        this.W1 = r7Var2.e(2, 2131232588, ki6.M0(2131744878, null));
        r7Var2.a(-1).getLayoutParams().height = nm.M(4.0f);
        this.X1 = r7Var2.e(1, 2131232582, ki6.M0(2131745588, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new w20(this, (byte) 1));
        int i9 = aje.Fj;
        int u0 = aje.u0(i9, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        o30 o30Var = new o30(this, activity, scaledTouchSlop);
        this.C1 = o30Var;
        viewArr[1] = o30Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        o30Var.setScaleType(scaleType);
        o30Var.f(2131624157, 20, 20, null);
        o30Var.h(u0, "Triangle 3");
        o30Var.h(u0, "Triangle 4");
        o30Var.h(u0, "Rectangle 4");
        wu9 d02 = aje.d0(aje.u0(i8, this.K0), 1, nm.M(22.0f));
        yje M2 = cke.M(i8);
        o30Var.setBackground(d02);
        cke.j(o30Var, d02, null, M2, wieVar);
        m30Var2.addView(o30Var, nqh.e(48, 48, 51));
        o30Var.setContentDescription(ki6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        xn8 xn8Var = new xn8(28);
        this.Z1 = xn8Var;
        imageView.setImageDrawable(xn8Var);
        xn8Var.a(!MediaController.x().G(), false);
        cke.s(imageView, i9, wieVar, PorterDuff.Mode.MULTIPLY);
        wu9 d03 = aje.d0(aje.u0(i8, this.K0), 1, nm.M(24.0f));
        yje M3 = cke.M(i8);
        imageView.setBackground(d03);
        cke.j(imageView, d03, null, M3, wieVar);
        m30Var2.addView(imageView, nqh.e(48, 48, 51));
        imageView.setOnClickListener(new z20((byte) 0));
        p30 p30Var = new p30(this, activity, scaledTouchSlop);
        this.D1 = p30Var;
        viewArr[3] = p30Var;
        p30Var.setScaleType(scaleType);
        p30Var.f(2131624157, 20, 20, null);
        p30Var.h(u0, "Triangle 3");
        p30Var.h(u0, "Triangle 4");
        p30Var.h(u0, "Rectangle 4");
        p30Var.setRotation(180.0f);
        wu9 d04 = aje.d0(aje.u0(i8, this.K0), 1, nm.M(22.0f));
        yje M4 = cke.M(i8);
        p30Var.setBackground(d04);
        cke.j(p30Var, d04, null, M4, wieVar);
        m30Var2.addView(p30Var, nqh.e(48, 48, 51));
        p30Var.setContentDescription(ki6.M0(2131747819, null));
        r7 r7Var3 = new r7(activity, null, 0, u0, false, wieVar);
        this.F1 = r7Var3;
        viewArr[4] = r7Var3;
        yi2 yi2Var = new yi2(activity, 2131231253, wieVar);
        this.G1 = yi2Var;
        r7Var3.setIcon(yi2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-nm.M(197.0f));
        wu9 d05 = aje.d0(aje.u0(i8, this.K0), 1, nm.M(18.0f));
        yje M5 = cke.M(i8);
        r7Var3.setBackground(d05);
        cke.j(r7Var3, d05, null, M5, wieVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        j40Var.U0();
                        j40Var.T1.U(null, null);
                        return;
                    default:
                        q30 q30Var = j40Var.I1;
                        xa7 xa7Var2 = MediaController.x().y0;
                        if (xa7Var2 != null) {
                            boolean z3 = true;
                            g16 J = g16.J(j40Var.c, j40Var.K0, view4, true);
                            g16 z0 = j40Var.z0(J, xa7Var2);
                            if (!j40Var.E0()) {
                                J.l(2131232405, ki6.M0(2131753870, null), new d30(J, z0, (byte) 0), !j40Var.r2);
                                if (!j40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, ki6.M0(2131750505, null), new e30(j40Var, J, (byte) 0), !j40Var.r2);
                            J.l(2131232380, ki6.M0(2131745015, null), new e30(j40Var, J, (byte) 1), !j40Var.r2);
                            if (xa7Var2.j1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, ki6.M0(2131744898, null), new e30(j40Var, J, (byte) 2), z3);
                            if (j40Var.J1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                j40Var.H1 = a8Var;
                                a8Var.k(ki6.M0(2131743038, null), 2131231925, null);
                                j40Var.H1.setOnClickListener(new s(j40Var, J, (byte) 20));
                                nm.F2(q30Var);
                                j40Var.H1.addView(q30Var, 0, nqh.c(-1.0f, -1));
                                j40Var.updateColors();
                            }
                            J.m(2131232123, new e30(j40Var, J, (byte) 3), ki6.M0(2131746209, null), j40Var.E0(), true);
                            J.a0(nm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        m30Var2.addView(r7Var3, nqh.e(48, 48, 51));
        q30 q30Var = new q30(this, activity, (byte) 0);
        this.I1 = q30Var;
        this.J1 = true;
        try {
            q30Var.setRouteSelector(ye1.c(activity).a());
        } catch (Exception e) {
            tg4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        yi2 yi2Var2 = this.G1;
        if (yi2Var2 != null) {
            yi2Var2.a(sp.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new w20(this, (byte) 2));
        this.F1.setContentDescription(ki6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, nqh.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232456);
        cke.s(imageView2, aje.Q5, wieVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, nqh.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i10 = aje.R5;
        cke.X(textView2, i10, wieVar);
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131747812, null));
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(textView2, nqh.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        cke.X(textView3, i10, wieVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(textView3, nqh.t(-2, -2, 17, 0, 6, 0, 0));
        r30 r30Var = new r30(this, activity);
        this.q1 = r30Var;
        r30Var.setClipToPadding(false);
        getContext();
        tb6 tb6Var = new tb6(1, false);
        this.r1 = tb6Var;
        r30Var.setLayoutManager(tb6Var);
        r30Var.setHorizontalScrollBarEnabled(false);
        r30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(r30Var, nqh.e(-1, -1, 51));
        i40 i40Var = new i40(this, activity);
        this.s1 = i40Var;
        r30Var.setAdapter(i40Var);
        cke.l(r30Var, 21, aje.u5, wieVar);
        r30Var.setOnItemClickListener(new l5((byte) 1));
        r30Var.setOnItemLongClickListener(new w20(this, (byte) 3));
        r30Var.setOnScrollListener(new x(this, (byte) 6));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        this.x1 = v61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new so2(2131231184, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131753878, null));
        v61Var.setText(spannableStringBuilder);
        v61Var.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                wie wieVar2 = wieVar;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        xa7 xa7Var2 = MediaController.x().y0;
                        if (xa7Var2 != null && j40Var.y2 != null) {
                            j40Var.H0(xa7Var2, true, new sd((byte) 10), false);
                            j40Var.K0(true);
                            du2.v(null, 2131753866, new u41((FrameLayout) j40Var.b, wieVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        xa7 xa7Var3 = MediaController.x().y0;
                        if (xa7Var3 != null && j40Var.y2 != null) {
                            j40Var.H0(xa7Var3, false, new sd((byte) 10), false);
                            j40Var.K0(false);
                            du2.v(null, 2131753865, new u41((FrameLayout) j40Var.b, wieVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(v61Var, nqh.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        v61 v61Var2 = new v61(wieVar, activity, true);
        v61Var2.setRoundRadius(24);
        v61Var2.e();
        this.y1 = v61Var2;
        v61Var2.setText(ki6.M0(2131753871, null));
        v61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                wie wieVar2 = wieVar;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        xa7 xa7Var2 = MediaController.x().y0;
                        if (xa7Var2 != null && j40Var.y2 != null) {
                            j40Var.H0(xa7Var2, true, new sd((byte) 10), false);
                            j40Var.K0(true);
                            du2.v(null, 2131753866, new u41((FrameLayout) j40Var.b, wieVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        xa7 xa7Var3 = MediaController.x().y0;
                        if (xa7Var3 != null && j40Var.y2 != null) {
                            j40Var.H0(xa7Var3, false, new sd((byte) 10), false);
                            j40Var.K0(false);
                            du2.v(null, 2131753865, new u41((FrameLayout) j40Var.b, wieVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(v61Var2, nqh.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        bj7 bj7Var = MediaController.x().U0;
        this.o2 = bj7Var;
        if (bj7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            r6Var = y;
            this.c2 = r6Var.a(8, 2131232057);
        } else {
            r6Var = y;
        }
        r7 a = r6Var.a(0, 2131232517);
        a.N();
        a.L = new s30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(ki6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ki6.M0(2131745398, null));
        int i11 = aje.xj;
        cke.X(searchField, i11, wieVar);
        cke.D(searchField, aje.Bj, wieVar);
        cke.l(searchField, 30, i11, wieVar);
        if (z) {
            r30Var.z1();
            p0(aje.u0(aje.U6, wieVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            w30 w30Var = this.K2;
            y30 y30Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            w30Var.getClass();
            w30Var.a(y30Var2, valueOf);
        }
        if (this.p2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        i40Var.h = z2;
        if (z2) {
            r30Var.setVisibility(0);
            r30Var.setTranslationY(0.0f);
        } else {
            r30Var.setVisibility(8);
            r30Var.setTranslationY(nm.q.y);
        }
        i40Var.f();
        this.l1.setTitle(ki6.M0(2131753905, null));
        bj7 bj7Var2 = this.o2;
        if (bj7Var2 != null) {
            int i12 = (bj7Var2.b > b6f.h(this.a).e() ? 1 : (bj7Var2.b == b6f.h(this.a).e() ? 0 : -1));
            y30 y30Var3 = this.l1;
            if (i12 == 0) {
                y30Var3.setTitle(ki6.M0(2131746207, null));
            } else {
                y30Var3.setTitle(ki6.a0(null, null, 2131746208, fj3.s(this.o2.b)));
            }
        } else if (xa7Var != null && MediaController.x().G0 == null) {
            long E0 = xa7.E0(xa7Var.k);
            boolean B = fj3.B(E0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = gj7.w1(i13).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = gj7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(hx2.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == b6f.h(i13).e()) {
                int i14 = (xa7Var.X1() > 2666000L ? 1 : (xa7Var.X1() == 2666000L ? 0 : -1));
                y30 y30Var4 = this.l1;
                if (i14 == 0) {
                    y30Var4.setTitle(ki6.M0(2131754205, null));
                } else {
                    y30Var4.setTitle(ki6.M0(2131745463, null));
                }
            } else {
                boolean D = fj3.D(E0);
                int i15 = this.a;
                if (D) {
                    qzc b22 = gj7.w1(i15).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(hx2.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    tub O0 = gj7.w1(i15).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            v61Var.setVisibility(8);
            v61Var2.setVisibility(8);
            m16 m16Var = new m16(new t30(this, (byte) 0));
            this.z1 = m16Var;
            m16Var.h(r30Var);
        }
        ViewGroup viewGroup2 = this.b;
        m30 m30Var3 = this.w1;
        int i16 = 52;
        if (!E0() && !this.r2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(m30Var3, nqh.e(-1, i2 + 179, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, nm.i1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w1.getLayoutParams();
        if (!E0() && !this.r2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = nm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = nm.M(179 + ((E0() || this.r2) ? 0 : 0));
        this.b.addView(this.m1, nqh.c(3.0f, -1));
        this.b.addView(this.l1);
        m30 m30Var4 = new m30(this, activity, (byte) 1);
        this.a2 = m30Var4;
        m30Var4.setAlpha(0.0f);
        m30Var4.setVisibility(4);
        this.c.addView(m30Var4);
        cg0 cg0Var = new cg0(activity);
        this.b2 = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setRoundRadius(nm.M(8.0f));
        cg0Var.setScaleX(0.9f);
        cg0Var.setScaleY(0.9f);
        m30Var4.addView(cg0Var, nqh.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && i40Var.b() == 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        linearLayout.setVisibility(i4);
        P0();
    }

    public static boolean B0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static yt5 D0(xa7 xa7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null) {
            photoSize = og4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return yt5.c(photoSize, I0);
        }
        String v0 = xa7Var.v0(true);
        if (v0 == null) {
            return null;
        }
        return yt5.g(v0);
    }

    public final void A0() {
        r7 r7Var = this.T1;
        int u0 = aje.u0(((Integer) r7Var.getTag()).intValue(), this.K0);
        int u02 = aje.u0(aje.Fj, this.K0);
        int u03 = aje.u0(aje.c6, this.K0);
        if (!this.N2 || u0 != this.O2) {
            this.O2 = u0;
            r7Var.setIconColor(u0);
        }
        boolean z = this.N2;
        r7 r7Var2 = this.F1;
        if (!z || u02 != this.P2) {
            this.P2 = u02;
            r7Var2.setIconColor(u02);
        }
        if (!this.N2 || u03 != this.Q2) {
            this.Q2 = u03;
            aje.G1(r7Var.getBackground(), u03, true);
            aje.G1(r7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(aje.u0(aje.Ej, this.K0));
        U0();
        int i = aje.A8;
        r7Var.I(aje.u0(i, this.K0));
        int i2 = aje.y8;
        r7Var2.O(aje.u0(i2, this.K0), false);
        r7Var2.O(aje.u0(i2, this.K0), true);
        r7Var2.I(aje.u0(i, this.K0));
    }

    public final void C0(xa7 xa7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = b6f.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        zm3 zm3Var = new zm3(k);
        if (xa7Var.j1() < 0) {
            if (!(xa7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) xa7Var.I0();
            t = null;
        } else {
            t = ss6.t(xa7Var);
            tL_document = null;
        }
        zm3Var.H2 = new yu(this, t, tL_document, xa7Var, (byte) 1);
        launchActivity.u0(zm3Var);
        dismiss();
    }

    public final boolean E0() {
        bj7 bj7Var = this.o2;
        if (bj7Var != null && bj7Var.b == b6f.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && (launchActivity = this.y2) != null) {
            if (i == 1) {
                C0(xa7Var);
            } else if (i == 2) {
                L0(xa7Var);
            } else if (i == 4) {
                int i2 = b6f.w0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.P0(i3);
                }
                Bundle bundle = new Bundle();
                long E0 = xa7.E0(xa7Var.k);
                if (fj3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (fj3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    tub O0 = gj7.w1(this.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", xa7Var.j1());
                yv7.f(this.a).k(yv7.s, new Object[0]);
                launchActivity.v0(new yv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                G0(xa7Var);
            } else if (i == 6) {
                fj2.M().j0(MediaController.x().v());
                this.I1.performClick();
            } else if (i == 7) {
                H0(xa7Var, false, new a30(this, xa7Var, (byte) 0), false);
            } else if (i == 8) {
                z9a z9aVar = new z9a(getContext(), true, null, new c30(this, (byte) 0), null);
                z9aVar.b2 = true;
                z9aVar.T1 = false;
                z9aVar.i2.O(true);
                z9aVar.show();
            }
        }
    }

    public final void G0(xa7 xa7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || y21.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = og4.D(xa7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = xa7Var.W0();
        }
        String str2 = D;
        String str3 = xa7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !mq1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            og4.I(this.a);
            str3 = og4.P(xa7Var.k, false, true).toString();
        }
        if (xa7Var.I0() != null) {
            str = xa7Var.I0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.y2, 3, str2, str4, new c30(this, (byte) 1));
    }

    public final void H0(xa7 xa7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        ?? tLMethod = new TLMethod();
        tLMethod.unsave = !z;
        i3c i3cVar = new i3c((byte) 0);
        tLMethod.id = i3cVar;
        i3cVar.id = j;
        i3cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        i3cVar.file_reference = bArr;
        if (bArr == null) {
            i3cVar.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new g30(this, z2, xa7Var, z, runnable, j, I0));
    }

    public final boolean I0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.I0(boolean):boolean");
    }

    public final void J0(a8 a8Var, boolean z) {
        if (z) {
            int i = aje.Gj;
            a8Var.setTextColor(aje.u0(i, this.K0));
            a8Var.setIconColor(aje.u0(i, this.K0));
            return;
        }
        int i2 = aje.y8;
        a8Var.setTextColor(aje.u0(i2, this.K0));
        a8Var.setIconColor(aje.u0(i2, this.K0));
    }

    public final void K0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean E0 = E0();
        v61 v61Var = this.y1;
        v61 v61Var2 = this.x1;
        if (!E0 && !this.r2) {
            v61Var2.setVisibility(0);
            v61Var.setVisibility(0);
            ViewPropertyAnimator animate = v61Var2.animate();
            float f5 = 0.0f;
            float f6 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 0.8f;
            } else {
                f3 = 1.0f;
            }
            ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(420L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).withEndAction(new Runnable(this) {
                public final j40 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    j40 j40Var = this.b;
                    switch (b) {
                        case 0:
                            v61 v61Var3 = j40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            v61Var3.setVisibility(i);
                            return;
                        default:
                            v61 v61Var4 = j40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            v61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = v61Var.animate();
            if (z) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f5);
            if (!z) {
                f4 = 0.8f;
            } else {
                f4 = 1.0f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
            if (!z) {
                f6 = 0.8f;
            }
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(h63Var).withEndAction(new Runnable(this) {
                public final j40 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    j40 j40Var = this.b;
                    switch (b) {
                        case 0:
                            v61 v61Var3 = j40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            v61Var3.setVisibility(i);
                            return;
                        default:
                            v61 v61Var4 = j40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            v61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        v61Var2.setVisibility(8);
        v61Var.setVisibility(8);
    }

    @Override
    public final int L() {
        m30 m30Var = this.w1;
        if (m30Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return m30Var.getMeasuredHeight() + this.u0;
        }
        int M = nm.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = nm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + nm.m);
    }

    public final void L0(defpackage.xa7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.L0(xa7):void");
    }

    public final void M0(boolean z, boolean z2) {
        cg0 cg0Var = this.b2;
        m30 m30Var = this.a2;
        if (z) {
            if (m30Var.getVisibility() != 0 && !this.e2) {
                m30Var.setTag(1);
                z30 z30Var = this.A1;
                cg0Var.setImageBitmap(z30Var.a[z30Var.b ? 1 : 0].getImageReceiver().m());
                this.e2 = true;
                q2a.d(new x20(this, (byte) 1));
                m30Var.setVisibility(0);
                m30Var.animate().alpha(1.0f).setDuration(180L).setListener(new v30(this, (byte) 0)).start();
                cg0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (m30Var.getVisibility() != 0) {
        } else {
            m30Var.setTag(null);
            if (z2) {
                this.e2 = true;
                m30Var.animate().alpha(0.0f).setDuration(180L).setListener(new v30(this, (byte) 1)).start();
                cg0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            m30Var.setAlpha(0.0f);
            m30Var.setVisibility(4);
            cg0Var.setImageBitmap(null);
            cg0Var.setScaleX(0.9f);
            cg0Var.setScaleY(0.9f);
        }
    }

    public final void N0(k40 k40Var, xa7 xa7Var) {
        boolean z;
        g16 J = g16.J(this.c, this.K0, k40Var, true);
        int i = 5;
        if (E0()) {
            J.l(2131232180, ki6.M0(2131750505, null), new f30(this, J, xa7Var, (byte) 3), !this.r2);
            J.l(2131232380, ki6.M0(2131745015, null), new f30(this, J, xa7Var, (byte) 4), !this.r2);
            J.b(2131232123, ki6.M0(2131751521, null), new f30(this, xa7Var, J, (byte) 5), true);
        } else {
            J.l(2131232405, ki6.M0(2131753870, null), new d30(J, z0(J, xa7Var), (byte) 1), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(2131232074);
            }
            J.k();
            J.l(2131232180, ki6.M0(2131750505, null), new f30(this, J, xa7Var, (byte) 6), !this.r2);
            J.l(2131232378, ki6.M0(2131745015, null), new f30(this, J, xa7Var, (byte) 7), !this.r2);
            if (xa7Var.j1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232435, ki6.M0(2131744898, null), new a30(this, xa7Var, (byte) 1), z);
        }
        if (ki6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 0);
        int i = aje.xj;
        arrayList.add(new eke(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        int i2 = aje.Bj;
        arrayList.add(new eke(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (dke) null, aje.b5));
        arrayList.add(new eke(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ej));
        int i3 = aje.q7;
        r7 r7Var = this.N1;
        arrayList.add(new eke(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.r7));
        int i4 = aje.Fj;
        r7 r7Var2 = this.T1;
        arrayList.add(new eke(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new eke(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.Gj));
        int i5 = aje.y8;
        arrayList.add(new eke(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i5));
        int i6 = aje.A8;
        arrayList.add(new eke(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i6));
        r7 r7Var3 = this.F1;
        arrayList.add(new eke(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new eke(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i5));
        arrayList.add(new eke(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i6));
        o30 o30Var = this.C1;
        arrayList.add(new eke(o30Var, new pa9[]{o30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new eke(o30Var, new pa9[]{o30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new eke(o30Var, new pa9[]{o30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = aje.c6;
        arrayList.add(new eke(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
        arrayList.add(new eke(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
        p30 p30Var = this.D1;
        arrayList.add(new eke(p30Var, new pa9[]{p30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new eke(p30Var, new pa9[]{p30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new eke(p30Var, new pa9[]{p30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new eke(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
        int i8 = aje.R5;
        arrayList.add(new eke(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i8));
        arrayList.add(new eke(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i8));
        arrayList.add(new eke(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        a40 a40Var = this.B1;
        arrayList.add(new eke(a40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(a40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        a40 a40Var2 = this.E1;
        arrayList.add(new eke(a40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(a40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.rj));
        return arrayList;
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            nm.r(o1Var);
            nm.h3(o1Var);
        }
    }

    public final void P0() {
        int i;
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.w1.getVisibility() == 0) {
            i = nm.M(150.0f);
        } else {
            i = -nm.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final boolean Q(float f, float f2) {
        int i;
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.t0;
        if (drawable != null) {
            i = drawable.getBounds().top;
        } else {
            i = 0;
        }
        if (f2 >= top + i && f >= this.b.getLeft() && f <= this.b.getRight()) {
            return false;
        }
        return true;
    }

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.Q0():void");
    }

    public final void R0(boolean z) {
        if (this.N1 != null) {
            float f = MediaController.x().u0;
            this.O1.b(z, f);
            this.P1.e(z, f);
            updateColors();
            boolean z2 = this.Q1;
            int i = 0;
            this.Q1 = false;
            while (true) {
                a8[] a8VarArr = this.R1;
                if (i < a8VarArr.length) {
                    if (!z2 && B0(f, S2[i])) {
                        a8 a8Var = a8VarArr[i];
                        int i2 = aje.zi;
                        a8Var.d(aje.u0(i2, this.K0), aje.u0(i2, this.K0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = aje.y8;
                        a8Var2.d(aje.u0(i3, this.K0), aje.u0(i3, this.K0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S0(defpackage.xa7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.S0(xa7, boolean):void");
    }

    public final void T0() {
        int i = fna.O0;
        r7 r7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232587);
                int i2 = aje.Gj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(aje.u0(i2, this.K0));
                aje.G1(r7Var.getBackground(), aje.u0(i2, this.K0) & 436207615, true);
                r7Var.setContentDescription(ki6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (fna.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232588);
            } else {
                r7Var.setIcon(2131232585);
            }
        } else if (fna.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232582);
            } else {
                r7Var.setIcon(2131232584);
            }
        } else {
            r7Var.setIcon(2131232586);
        }
        if (i == 0 && !fna.J0 && !fna.K0) {
            int i3 = aje.Fj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(aje.u0(i3, this.K0));
            aje.G1(r7Var.getBackground(), aje.u0(aje.c6, this.K0), true);
            r7Var.setContentDescription(ki6.M0(2131754781, null));
            return;
        }
        int i4 = aje.Gj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(aje.u0(i4, this.K0));
        aje.G1(r7Var.getBackground(), aje.u0(i4, this.K0) & 436207615, true);
        if (i == 0) {
            if (fna.J0) {
                r7Var.setContentDescription(ki6.M0(2131744878, null));
                return;
            } else {
                r7Var.setContentDescription(ki6.M0(2131745588, null));
                return;
            }
        }
        r7Var.setContentDescription(ki6.M0(2131754782, null));
    }

    public final void U0() {
        boolean z;
        J0(this.W1, fna.J0);
        J0(this.X1, fna.K0);
        boolean z2 = false;
        if (fna.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        J0(this.V1, z);
        if (fna.O0 == 2) {
            z2 = true;
        }
        J0(this.U1, z2);
    }

    public final void V0() {
        int i;
        int u0;
        int i2;
        int i3;
        if (this.m2) {
            i = aje.U6;
        } else {
            i = aje.b5;
        }
        int u02 = aje.u0(i, this.K0);
        if (u02 != this.M2) {
            this.M2 = u02;
            p0(u02);
        }
        int u03 = aje.u0(aje.Fj, this.K0);
        o30 o30Var = this.C1;
        if (o30Var != null) {
            o30Var.h(u03, "Triangle 3");
            o30Var.h(u03, "Triangle 4");
            o30Var.h(u03, "Rectangle 4");
        }
        p30 p30Var = this.D1;
        if (p30Var != null) {
            p30Var.h(u03, "Triangle 3");
            p30Var.h(u03, "Triangle 4");
            p30Var.h(u03, "Rectangle 4");
        }
        b40 b40Var = this.L1;
        if (b40Var != null) {
            b40Var.setOuterColor(aje.u0(aje.Ej, this.K0));
        }
        boolean z = false;
        r7 r7Var = this.N1;
        if (r7Var != null) {
            float f = MediaController.x().u0;
            if (!B0(f, 1.0f)) {
                i2 = aje.zi;
            } else {
                i2 = aje.r7;
            }
            int u04 = aje.u0(i2, this.K0);
            axa axaVar = this.O1;
            if (axaVar != null) {
                axaVar.a.u(u04);
                Paint paint = axaVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            aje.G1(r7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.R1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (B0(f, S2[i4])) {
                        i3 = aje.zi;
                    } else {
                        i3 = aje.y8;
                    }
                    int u05 = aje.u0(i3, this.K0);
                    a8VarArr[i4].d(u05, u05);
                }
                i4++;
            }
        }
        a8 a8Var = this.H1;
        if (a8Var != null) {
            q30 q30Var = this.I1;
            if (q30Var != null && q30Var.b()) {
                z = true;
            }
            int u06 = aje.u0(aje.y8, this.K0);
            int u07 = aje.u0(aje.z8, this.K0);
            int i5 = aje.xi;
            a8Var.f(u06, u07, aje.u0(i5, this.K0), z);
            a8 a8Var2 = this.H1;
            if (q30Var != null && q30Var.b()) {
                u0 = aje.q1(0.1f, aje.u0(i5, this.K0));
            } else {
                u0 = aje.u0(aje.c6, this.K0);
            }
            a8Var2.setSelectorColor(u0);
        }
    }

    public final void W0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.W0(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        k40 k40Var;
        xa7 messageObject;
        k40 k40Var2;
        xa7 messageObject2;
        xa7 xa7Var;
        int i3 = yv7.j2;
        int i4 = yv7.h2;
        int i5 = yv7.i2;
        r30 r30Var = this.q1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == yv7.g2) {
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null && xa7Var2.V3()) {
                    S0(xa7Var2, false);
                    return;
                }
                return;
            } else if (i == yv7.S4) {
                R0(true);
                return;
            } else {
                int i7 = yv7.M0;
                i40 i40Var = this.s1;
                if (i == i7) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    i40Var.f();
                    return;
                } else if (i == yv7.N0) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    i40Var.f();
                    if (fna.K0) {
                        r30Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        tb6 tb6Var = this.r1;
                        tb6Var.K0();
                        int M0 = tb6Var.M0();
                        if (M0 != -1) {
                            View m = tb6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            tb6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == yv7.a2) {
                    if (((String) objArr[0]).equals(this.t2)) {
                        W0(false);
                        this.i2 = true;
                        return;
                    }
                    return;
                } else if (i == yv7.Z1) {
                    if (((String) objArr[0]).equals(this.t2) && (xa7Var = MediaController.x().y0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.i2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                                if (MediaController.x().p0) {
                                    f = og4.I(this.a).v(this.t2, xa7Var.b0);
                                }
                                this.h2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            xxa xxaVar = this.g2;
                            xxaVar.m.i = f * 1000.0f;
                            xxaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == yv7.b4) {
                    W0(false);
                    return;
                } else {
                    return;
                }
            }
        }
        if (i == i4 && ((Boolean) objArr[1]).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        W0(z);
        if (i != i4 && i != i5) {
            if (((xa7) objArr[0]).T == 0) {
                int childCount = r30Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = r30Var.getChildAt(i8);
                    if ((childAt instanceof k40) && (messageObject2 = (k40Var2 = (k40) childAt).getMessageObject()) != null && (xa7.e5(messageObject2.k) || messageObject2.V3())) {
                        k40Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = r30Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = r30Var.getChildAt(i9);
                if ((childAt2 instanceof k40) && (messageObject = (k40Var = (k40) childAt2).getMessageObject()) != null && (xa7.e5(messageObject.k) || messageObject.V3())) {
                    k40Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.x().y0 != null) {
                if (MediaController.x().G()) {
                    O0();
                } else if (this.z2 == 1 && this.A2 != -1.0f) {
                    o1 o1Var = this.G2;
                    nm.r(o1Var);
                    this.D2 = 0L;
                    o1Var.run();
                    this.A2 = -1.0f;
                }
            }
        }
        yi2 yi2Var = this.G1;
        if (yi2Var != null) {
            yi2Var.a(sp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.f(this.a).n(this, yv7.h2);
        yv7.f(this.a).n(this, yv7.i2);
        yv7.f(this.a).n(this, yv7.j2);
        yv7.f(this.a).n(this, yv7.g2);
        yv7.f(this.a).n(this, yv7.a2);
        yv7.f(this.a).n(this, yv7.Z1);
        yv7.f(this.a).n(this, yv7.M0);
        yv7.f(this.a).n(this, yv7.N0);
        yv7.f(this.a).n(this, yv7.b4);
        yv7.e().n(this, yv7.S4);
        au3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        m30 m30Var = this.a2;
        if (view != m30Var) {
            return false;
        }
        m30Var.layout(0, 0, m30Var.getMeasuredWidth(), m30Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final boolean f0(View view) {
        m30 m30Var = this.a2;
        if (view == m30Var) {
            uy0 uy0Var = this.c;
            m30Var.measure(View.MeasureSpec.makeMeasureSpec(uy0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(uy0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.x2;
    }

    @Override
    public final void j(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void m0() {
        boolean z;
        super.m0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                if (f <= 0.5f && ro2.h(aje.u0(aje.b5, this.K0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.E2) {
                    this.E2 = z;
                    nm.q3(this, z);
                }
            }
        } catch (Exception e3) {
            tg4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        y30 y30Var = this.l1;
        if (y30Var != null && y30Var.r0) {
            y30Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        int u0;
        int i;
        boolean z = true;
        r7 r7Var = this.N1;
        if (r7Var != null) {
            if (!B0(MediaController.x().u0, 1.0f)) {
                i = aje.zi;
            } else {
                i = aje.r7;
            }
            int u02 = aje.u0(i, this.K0);
            axa axaVar = this.O1;
            if (axaVar != null) {
                axaVar.a.u(u02);
                Paint paint = axaVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            r7Var.setBackground(aje.d0(u02 & 436207615, 1, nm.M(14.0f)));
        }
        a8 a8Var = this.H1;
        if (a8Var != null) {
            q30 q30Var = this.I1;
            z = (q30Var == null || !q30Var.b()) ? false : false;
            int u03 = aje.u0(aje.y8, this.K0);
            int u04 = aje.u0(aje.z8, this.K0);
            int i2 = aje.xi;
            a8Var.f(u03, u04, aje.u0(i2, this.K0), z);
            a8 a8Var2 = this.H1;
            if (q30Var != null && q30Var.b()) {
                u0 = aje.q1(0.1f, aje.u0(i2, this.K0));
            } else {
                u0 = aje.u0(aje.c6, this.K0);
            }
            a8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.Aj));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.Dj));
        hashSet.add(Integer.valueOf(aje.Td));
        hashSet.add(Integer.valueOf(aje.Ud));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.gd));
        hashSet.add(Integer.valueOf(aje.fd));
        hashSet.add(Integer.valueOf(aje.Ue));
        hashSet.add(Integer.valueOf(aje.yc));
        hashSet.add(Integer.valueOf(aje.Te));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final g16 z0(g16 g16Var, xa7 xa7Var) {
        long j;
        aj7 K1 = gj7.w1(this.a).K1();
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null) {
            j = I0.id;
        } else {
            j = 0;
        }
        g16 M = g16Var.M();
        M.b(2131231249, ki6.M0(2131753710, null), new dp1(g16Var, (byte) 0), false);
        M.k();
        M.l(2131231631, ki6.M0(2131753867, null), new f30(this, xa7Var, g16Var, (byte) 0), !K1.b.contains(Long.valueOf(j)));
        M.b(2131232366, ki6.M0(2131753864, null), new f30(this, xa7Var, g16Var, (byte) 1), false);
        M.b(2131231802, ki6.M0(2131753868, null), new f30(this, xa7Var, g16Var, (byte) 2), false);
        M.k();
        M.p(12, nm.M(200.0f), ki6.M0(2131753869, null));
        return M;
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void T(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
