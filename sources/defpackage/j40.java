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
public final class j40 extends dz0 implements ax7, zt3 {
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
    public final zi2 G1;
    public final o1 G2;
    public a8 H1;
    public u30 H2;
    public final q30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final mb6 K1;
    public final w30 K2;
    public final b40 L1;
    public ValueAnimator L2;
    public final bwa M1;
    public int M2;
    public final r7 N1;
    public boolean N2;
    public final vya O1;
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
    public final pp8 Z1;
    public final m30 a2;
    public final cg0 b2;
    public final r7 c2;
    public final r7 d2;
    public boolean e2;
    public final View[] f2;
    public final sza g2;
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
    public hk7 o2;
    public boolean p1;
    public ArrayList p2;
    public final r30 q1;
    public dc7 q2;
    public final xb6 r1;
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
    public final w61 x1;
    public final int x2;
    public final w61 y1;
    public final LaunchActivity y2;
    public final n16 z1;
    public int z2;

    public j40(Activity activity, final ule uleVar) {
        super(1, uleVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        k2d b2;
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
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            i = dc7Var.K1;
            this.a = i;
        } else {
            i = t9f.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = bu3.q(i).k();
        ex7.f(this.a).b(this, ex7.h2);
        ex7.f(this.a).b(this, ex7.i2);
        ex7.f(this.a).b(this, ex7.j2);
        ex7.f(this.a).b(this, ex7.g2);
        ex7.f(this.a).b(this, ex7.a2);
        ex7.f(this.a).b(this, ex7.Z1);
        ex7.f(this.a).b(this, ex7.M0);
        ex7.f(this.a).b(this, ex7.N0);
        ex7.f(this.a).b(this, ex7.b4);
        ex7.e().b(this, ex7.S4);
        x30 x30Var = new x30(this, activity);
        this.b = x30Var;
        x30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        y30 y30Var = new y30(this, activity, uleVar, (byte) 0);
        this.l1 = y30Var;
        y30Var.setBackgroundColor(0);
        y30Var.setBackButtonImage(2131231249);
        int i6 = yle.xj;
        ane.l(y30Var, 1, i6, uleVar);
        ane.l(y30Var, 3, yle.wj, uleVar);
        ane.l(y30Var, 5, i6, uleVar);
        ane.l(y30Var, 6, yle.yj, uleVar);
        y30Var.setOccupyStatusBar(true);
        r6 y = y30Var.y();
        y.setLayoutParams(euh.e(-1, -1, 119));
        View view = new View(activity);
        this.k1 = view;
        ane.h(yle.b5, uleVar, view);
        y30Var.addView(view, 0, euh.e(-1, -1, 119));
        view.setAlpha(0.0f);
        y30Var.setAlpha(0.0f);
        y30Var.setActionBarMenuOnItemClick(new s8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231246);
        View view3 = new View(activity);
        this.n1 = view3;
        ane.h(yle.P5, uleVar, view3);
        m30 m30Var = new m30(this, activity, (byte) 2);
        this.w1 = m30Var;
        z30 z30Var = new z30(this, activity);
        this.A1 = z30Var;
        m30Var.addView(z30Var, euh.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        a40 a40Var = new a40(this, activity, activity, (byte) 0);
        this.B1 = a40Var;
        m30Var.addView(a40Var, euh.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        a40 a40Var2 = new a40(this, activity, activity, (byte) 1);
        this.E1 = a40Var2;
        m30Var.addView(a40Var2, euh.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        b40 b40Var = new b40(this, activity, uleVar);
        this.L1 = b40Var;
        b40Var.setLineWidth(4);
        b40Var.setDelegate(new j75(this, (byte) 8));
        b40Var.setReportChanges(true);
        m30Var.addView(b40Var, euh.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        sza szaVar = new sza(new pp4(0.0f));
        tza tzaVar = new tza();
        tzaVar.b(750.0f);
        tzaVar.a(1.0f);
        szaVar.m = tzaVar;
        szaVar.b(new j30(this, (byte) 0));
        this.g2 = szaVar;
        mb6 mb6Var = new mb6(activity);
        this.K1 = mb6Var;
        mb6Var.setVisibility(4);
        ane.h(yle.Cj, uleVar, mb6Var);
        mb6Var.setProgressColor(yle.u0(yle.Ej, this.K0));
        m30Var.addView(mb6Var, euh.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        this.M1 = bwaVar;
        bwaVar.setTextSize(12);
        bwaVar.l("0:00", false);
        int i7 = yle.Bj;
        ane.W(bwaVar, i7, uleVar);
        bwaVar.setImportantForAccessibility(2);
        m30Var.addView(bwaVar, euh.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        ane.X(textView, i7, uleVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        m30Var.addView(textView, euh.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, yle.u0(i7, this.K0), false, uleVar);
        this.N1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-nm.M(224.0f));
        r7Var.setContentDescription(fj6.M0(2131754800, null));
        r7Var.setDelegate(new w20(this, (byte) 0));
        vya vyaVar = new vya();
        this.O1 = vyaVar;
        r7Var.setIcon(vyaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), uleVar);
        this.P1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new x20(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232388, fj6.M0(2131744686, null));
        a8VarArr[1] = r7Var.e(1, 2131232387, fj6.M0(2131744687, null));
        a8VarArr[2] = r7Var.e(2, 2131232386, fj6.M0(2131744688, null));
        a8VarArr[3] = r7Var.e(3, 2131232385, fj6.M0(2131744690, null));
        a8VarArr[4] = r7Var.e(4, 2131232390, fj6.M0(2131744684, null));
        a8VarArr[5] = r7Var.e(5, 2131232389, fj6.M0(2131744685, null));
        if (nm.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(nm.M(8.0f));
        r7Var.setAdditionalYOffset(-nm.M(400.0f));
        r7Var.setShowedFromBottom(true);
        m30Var.addView(r7Var, euh.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new u0(this, uleVar, (byte) 1));
        R0(false);
        m30 m30Var2 = new m30(this, activity, (byte) 0);
        m30Var.addView(m30Var2, euh.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, uleVar);
        this.T1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-nm.M(166.0f));
        int i8 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i8, this.K0), 1, nm.M(18.0f));
        wme M = ane.M(i8);
        r7Var2.setBackground(d0);
        ane.j(r7Var2, d0, null, M, uleVar);
        m30Var2.addView(r7Var2, euh.e(48, 48, 51));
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
                        j40Var.T1.V(null, null);
                        return;
                    default:
                        q30 q30Var = j40Var.I1;
                        dc7 dc7Var2 = MediaController.x().y0;
                        if (dc7Var2 != null) {
                            boolean z3 = true;
                            h16 J = h16.J(j40Var.c, j40Var.K0, view4, true);
                            h16 z0 = j40Var.z0(J, dc7Var2);
                            if (!j40Var.E0()) {
                                J.l(2131232405, fj6.M0(2131753870, null), new d30(J, z0, (byte) 0), !j40Var.r2);
                                if (!j40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, fj6.M0(2131750505, null), new e30(j40Var, J, (byte) 0), !j40Var.r2);
                            J.l(2131232380, fj6.M0(2131744982, null), new e30(j40Var, J, (byte) 1), !j40Var.r2);
                            if (dc7Var2.j1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, fj6.M0(2131744865, null), new e30(j40Var, J, (byte) 2), z3);
                            if (j40Var.J1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                j40Var.H1 = a8Var;
                                a8Var.k(fj6.M0(2131743003, null), 2131231925, null);
                                j40Var.H1.setOnClickListener(new s(j40Var, J, (byte) 20));
                                nm.F2(q30Var);
                                j40Var.H1.addView(q30Var, 0, euh.c(-1.0f, -1));
                                j40Var.updateColors();
                            }
                            J.m(2131232123, new e30(j40Var, J, (byte) 3), fj6.M0(2131746176, null), j40Var.E0(), true);
                            J.a0(nm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.U1 = r7Var2.e(3, 2131232587, fj6.M0(2131745802, null));
        this.V1 = r7Var2.e(4, 2131232586, fj6.M0(2131745805, null));
        r7Var2.a(-1).getLayoutParams().height = nm.M(4.0f);
        this.W1 = r7Var2.e(2, 2131232588, fj6.M0(2131744845, null));
        r7Var2.a(-1).getLayoutParams().height = nm.M(4.0f);
        this.X1 = r7Var2.e(1, 2131232582, fj6.M0(2131745555, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new w20(this, (byte) 1));
        int i9 = yle.Fj;
        int u0 = yle.u0(i9, this.K0);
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
        qw9 d02 = yle.d0(yle.u0(i8, this.K0), 1, nm.M(22.0f));
        wme M2 = ane.M(i8);
        o30Var.setBackground(d02);
        ane.j(o30Var, d02, null, M2, uleVar);
        m30Var2.addView(o30Var, euh.e(48, 48, 51));
        o30Var.setContentDescription(fj6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        pp8 pp8Var = new pp8(28);
        this.Z1 = pp8Var;
        imageView.setImageDrawable(pp8Var);
        pp8Var.a(!MediaController.x().G(), false);
        ane.s(imageView, i9, uleVar, PorterDuff.Mode.MULTIPLY);
        qw9 d03 = yle.d0(yle.u0(i8, this.K0), 1, nm.M(24.0f));
        wme M3 = ane.M(i8);
        imageView.setBackground(d03);
        ane.j(imageView, d03, null, M3, uleVar);
        m30Var2.addView(imageView, euh.e(48, 48, 51));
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
        qw9 d04 = yle.d0(yle.u0(i8, this.K0), 1, nm.M(22.0f));
        wme M4 = ane.M(i8);
        p30Var.setBackground(d04);
        ane.j(p30Var, d04, null, M4, uleVar);
        m30Var2.addView(p30Var, euh.e(48, 48, 51));
        p30Var.setContentDescription(fj6.M0(2131747786, null));
        r7 r7Var3 = new r7(activity, null, 0, u0, false, uleVar);
        this.F1 = r7Var3;
        viewArr[4] = r7Var3;
        zi2 zi2Var = new zi2(activity, 2131231253, uleVar);
        this.G1 = zi2Var;
        r7Var3.setIcon(zi2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-nm.M(197.0f));
        qw9 d05 = yle.d0(yle.u0(i8, this.K0), 1, nm.M(18.0f));
        wme M5 = ane.M(i8);
        r7Var3.setBackground(d05);
        ane.j(r7Var3, d05, null, M5, uleVar);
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
                        j40Var.T1.V(null, null);
                        return;
                    default:
                        q30 q30Var = j40Var.I1;
                        dc7 dc7Var2 = MediaController.x().y0;
                        if (dc7Var2 != null) {
                            boolean z3 = true;
                            h16 J = h16.J(j40Var.c, j40Var.K0, view4, true);
                            h16 z0 = j40Var.z0(J, dc7Var2);
                            if (!j40Var.E0()) {
                                J.l(2131232405, fj6.M0(2131753870, null), new d30(J, z0, (byte) 0), !j40Var.r2);
                                if (!j40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, fj6.M0(2131750505, null), new e30(j40Var, J, (byte) 0), !j40Var.r2);
                            J.l(2131232380, fj6.M0(2131744982, null), new e30(j40Var, J, (byte) 1), !j40Var.r2);
                            if (dc7Var2.j1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232239, fj6.M0(2131744865, null), new e30(j40Var, J, (byte) 2), z3);
                            if (j40Var.J1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                j40Var.H1 = a8Var;
                                a8Var.k(fj6.M0(2131743003, null), 2131231925, null);
                                j40Var.H1.setOnClickListener(new s(j40Var, J, (byte) 20));
                                nm.F2(q30Var);
                                j40Var.H1.addView(q30Var, 0, euh.c(-1.0f, -1));
                                j40Var.updateColors();
                            }
                            J.m(2131232123, new e30(j40Var, J, (byte) 3), fj6.M0(2131746176, null), j40Var.E0(), true);
                            J.a0(nm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        m30Var2.addView(r7Var3, euh.e(48, 48, 51));
        q30 q30Var = new q30(this, activity, (byte) 0);
        this.I1 = q30Var;
        this.J1 = true;
        try {
            q30Var.setRouteSelector(ze1.c(activity).a());
        } catch (Exception e) {
            ug4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        zi2 zi2Var2 = this.G1;
        if (zi2Var2 != null) {
            zi2Var2.a(sp.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new w20(this, (byte) 2));
        this.F1.setContentDescription(fj6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, euh.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232456);
        ane.s(imageView2, yle.Q5, uleVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, euh.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i10 = yle.R5;
        ane.X(textView2, i10, uleVar);
        textView2.setGravity(17);
        textView2.setText(fj6.M0(2131747779, null));
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(textView2, euh.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        ane.X(textView3, i10, uleVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(textView3, euh.t(-2, -2, 17, 0, 6, 0, 0));
        r30 r30Var = new r30(this, activity);
        this.q1 = r30Var;
        r30Var.setClipToPadding(false);
        getContext();
        xb6 xb6Var = new xb6(1, false);
        this.r1 = xb6Var;
        r30Var.setLayoutManager(xb6Var);
        r30Var.setHorizontalScrollBarEnabled(false);
        r30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(r30Var, euh.e(-1, -1, 51));
        i40 i40Var = new i40(this, activity);
        this.s1 = i40Var;
        r30Var.setAdapter(i40Var);
        ane.l(r30Var, 21, yle.u5, uleVar);
        r30Var.setOnItemClickListener(new l5((byte) 1));
        r30Var.setOnItemLongClickListener(new w20(this, (byte) 3));
        r30Var.setOnScrollListener(new x(this, (byte) 6));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        this.x1 = w61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new to2(2131231184, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131753878, null));
        w61Var.setText(spannableStringBuilder);
        w61Var.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                ule uleVar2 = uleVar;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        dc7 dc7Var2 = MediaController.x().y0;
                        if (dc7Var2 != null && j40Var.y2 != null) {
                            j40Var.H0(dc7Var2, true, new sd((byte) 10), false);
                            j40Var.K0(true);
                            eu2.v(null, 2131753866, new v41((FrameLayout) j40Var.b, uleVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        dc7 dc7Var3 = MediaController.x().y0;
                        if (dc7Var3 != null && j40Var.y2 != null) {
                            j40Var.H0(dc7Var3, false, new sd((byte) 10), false);
                            j40Var.K0(false);
                            eu2.v(null, 2131753865, new v41((FrameLayout) j40Var.b, uleVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(w61Var, euh.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        w61 w61Var2 = new w61(uleVar, activity, true);
        w61Var2.setRoundRadius(24);
        w61Var2.e();
        this.y1 = w61Var2;
        w61Var2.setText(fj6.M0(2131753871, null));
        w61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final j40 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                ule uleVar2 = uleVar;
                j40 j40Var = this.b;
                switch (b) {
                    case 0:
                        dc7 dc7Var2 = MediaController.x().y0;
                        if (dc7Var2 != null && j40Var.y2 != null) {
                            j40Var.H0(dc7Var2, true, new sd((byte) 10), false);
                            j40Var.K0(true);
                            eu2.v(null, 2131753866, new v41((FrameLayout) j40Var.b, uleVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        dc7 dc7Var3 = MediaController.x().y0;
                        if (dc7Var3 != null && j40Var.y2 != null) {
                            j40Var.H0(dc7Var3, false, new sd((byte) 10), false);
                            j40Var.K0(false);
                            eu2.v(null, 2131753865, new v41((FrameLayout) j40Var.b, uleVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(w61Var2, euh.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        hk7 hk7Var = MediaController.x().U0;
        this.o2 = hk7Var;
        if (hk7Var != null) {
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
        a.O();
        a.L = new s30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(fj6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(fj6.M0(2131745365, null));
        int i11 = yle.xj;
        ane.X(searchField, i11, uleVar);
        ane.D(searchField, yle.Bj, uleVar);
        ane.l(searchField, 30, i11, uleVar);
        if (z) {
            r30Var.z1();
            p0(yle.u0(yle.U6, uleVar));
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
        this.l1.setTitle(fj6.M0(2131753905, null));
        hk7 hk7Var2 = this.o2;
        if (hk7Var2 != null) {
            int i12 = (hk7Var2.b > t9f.h(this.a).e() ? 1 : (hk7Var2.b == t9f.h(this.a).e() ? 0 : -1));
            y30 y30Var3 = this.l1;
            if (i12 == 0) {
                y30Var3.setTitle(fj6.M0(2131746174, null));
            } else {
                y30Var3.setTitle(fj6.a0(null, null, 2131746175, gj3.s(this.o2.b)));
            }
        } else if (dc7Var != null && MediaController.x().G0 == null) {
            long E0 = dc7.E0(dc7Var.k);
            boolean B = gj3.B(E0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = mk7.w1(i13).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = mk7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(jx2.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == t9f.h(i13).e()) {
                int i14 = (dc7Var.X1() > 2666000L ? 1 : (dc7Var.X1() == 2666000L ? 0 : -1));
                y30 y30Var4 = this.l1;
                if (i14 == 0) {
                    y30Var4.setTitle(fj6.M0(2131754205, null));
                } else {
                    y30Var4.setTitle(fj6.M0(2131745430, null));
                }
            } else {
                boolean D = gj3.D(E0);
                int i15 = this.a;
                if (D) {
                    k2d b22 = mk7.w1(i15).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(jx2.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    bxb O0 = mk7.w1(i15).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            w61Var.setVisibility(8);
            w61Var2.setVisibility(8);
            n16 n16Var = new n16(new t30(this, (byte) 0));
            this.z1 = n16Var;
            n16Var.h(r30Var);
        }
        ViewGroup viewGroup2 = this.b;
        m30 m30Var3 = this.w1;
        int i16 = 52;
        if (!E0() && !this.r2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(m30Var3, euh.e(-1, i2 + 179, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, nm.i1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w1.getLayoutParams();
        if (!E0() && !this.r2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = nm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = nm.M(179 + ((E0() || this.r2) ? 0 : 0));
        this.b.addView(this.m1, euh.c(3.0f, -1));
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
        m30Var4.addView(cg0Var, euh.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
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

    public static au5 D0(dc7 dc7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document I0 = dc7Var.I0();
        if (I0 != null) {
            photoSize = pg4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return au5.c(photoSize, I0);
        }
        String v0 = dc7Var.v0(true);
        if (v0 == null) {
            return null;
        }
        return au5.g(v0);
    }

    public final void A0() {
        r7 r7Var = this.T1;
        int u0 = yle.u0(((Integer) r7Var.getTag()).intValue(), this.K0);
        int u02 = yle.u0(yle.Fj, this.K0);
        int u03 = yle.u0(yle.c6, this.K0);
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
            yle.G1(r7Var.getBackground(), u03, true);
            yle.G1(r7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(yle.u0(yle.Ej, this.K0));
        U0();
        int i = yle.A8;
        r7Var.J(yle.u0(i, this.K0));
        int i2 = yle.y8;
        r7Var2.P(yle.u0(i2, this.K0), false);
        r7Var2.P(yle.u0(i2, this.K0), true);
        r7Var2.J(yle.u0(i, this.K0));
    }

    public final void C0(dc7 dc7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = t9f.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        an3 an3Var = new an3(k);
        if (dc7Var.j1() < 0) {
            if (!(dc7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) dc7Var.I0();
            t = null;
        } else {
            t = zt6.t(dc7Var);
            tL_document = null;
        }
        an3Var.H2 = new yu(this, t, tL_document, dc7Var, (byte) 1);
        launchActivity.u0(an3Var);
        dismiss();
    }

    public final boolean E0() {
        hk7 hk7Var = this.o2;
        if (hk7Var != null && hk7Var.b == t9f.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null && (launchActivity = this.y2) != null) {
            if (i == 1) {
                C0(dc7Var);
            } else if (i == 2) {
                L0(dc7Var);
            } else if (i == 4) {
                int i2 = t9f.w0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.P0(i3);
                }
                Bundle bundle = new Bundle();
                long E0 = dc7.E0(dc7Var.k);
                if (gj3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (gj3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", dc7Var.j1());
                ex7.f(this.a).k(ex7.s, new Object[0]);
                launchActivity.v0(new yv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                G0(dc7Var);
            } else if (i == 6) {
                gj2.M().i0(MediaController.x().v());
                this.I1.performClick();
            } else if (i == 7) {
                H0(dc7Var, false, new a30(this, dc7Var, (byte) 0), false);
            } else if (i == 8) {
                uba ubaVar = new uba(getContext(), true, null, new c30(this, (byte) 0), null);
                ubaVar.b2 = true;
                ubaVar.T1 = false;
                ubaVar.i2.O(true);
                ubaVar.show();
            }
        }
    }

    public final void G0(dc7 dc7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || z21.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = pg4.D(dc7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = dc7Var.W0();
        }
        String str2 = D;
        String str3 = dc7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !oq1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            pg4.I(this.a);
            str3 = pg4.P(dc7Var.k, false, true).toString();
        }
        if (dc7Var.I0() != null) {
            str = dc7Var.I0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.y2, 3, str2, str4, new c30(this, (byte) 1));
    }

    public final void H0(dc7 dc7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = dc7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        ?? tLMethod = new TLMethod();
        tLMethod.unsave = !z;
        z5c z5cVar = new z5c((byte) 0);
        tLMethod.id = z5cVar;
        z5cVar.id = j;
        z5cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        z5cVar.file_reference = bArr;
        if (bArr == null) {
            z5cVar.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new g30(this, z2, dc7Var, z, runnable, j, I0));
    }

    public final boolean I0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.I0(boolean):boolean");
    }

    public final void J0(a8 a8Var, boolean z) {
        if (z) {
            int i = yle.Gj;
            a8Var.setTextColor(yle.u0(i, this.K0));
            a8Var.setIconColor(yle.u0(i, this.K0));
            return;
        }
        int i2 = yle.y8;
        a8Var.setTextColor(yle.u0(i2, this.K0));
        a8Var.setIconColor(yle.u0(i2, this.K0));
    }

    public final void K0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean E0 = E0();
        w61 w61Var = this.y1;
        w61 w61Var2 = this.x1;
        if (!E0 && !this.r2) {
            w61Var2.setVisibility(0);
            w61Var.setVisibility(0);
            ViewPropertyAnimator animate = w61Var2.animate();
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
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new Runnable(this) {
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
                            w61 w61Var3 = j40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            w61Var3.setVisibility(i);
                            return;
                        default:
                            w61 w61Var4 = j40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            w61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = w61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(i63Var).withEndAction(new Runnable(this) {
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
                            w61 w61Var3 = j40Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            w61Var3.setVisibility(i);
                            return;
                        default:
                            w61 w61Var4 = j40Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            w61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        w61Var2.setVisibility(8);
        w61Var.setVisibility(8);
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

    public final void L0(defpackage.dc7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.L0(dc7):void");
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
                l4a.d(new x20(this, (byte) 1));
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

    public final void N0(k40 k40Var, dc7 dc7Var) {
        boolean z;
        h16 J = h16.J(this.c, this.K0, k40Var, true);
        int i = 5;
        if (E0()) {
            J.l(2131232180, fj6.M0(2131750505, null), new f30(this, J, dc7Var, (byte) 3), !this.r2);
            J.l(2131232380, fj6.M0(2131744982, null), new f30(this, J, dc7Var, (byte) 4), !this.r2);
            J.b(2131232123, fj6.M0(2131751521, null), new f30(this, dc7Var, J, (byte) 5), true);
        } else {
            J.l(2131232405, fj6.M0(2131753870, null), new d30(J, z0(J, dc7Var), (byte) 1), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(2131232074);
            }
            J.k();
            J.l(2131232180, fj6.M0(2131750505, null), new f30(this, J, dc7Var, (byte) 6), !this.r2);
            J.l(2131232378, fj6.M0(2131744982, null), new f30(this, J, dc7Var, (byte) 7), !this.r2);
            if (dc7Var.j1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232435, fj6.M0(2131744865, null), new a30(this, dc7Var, (byte) 1), z);
        }
        if (fj6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 0);
        int i = yle.xj;
        arrayList.add(new cne(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        int i2 = yle.Bj;
        arrayList.add(new cne(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (bne) null, yle.b5));
        arrayList.add(new cne(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ej));
        int i3 = yle.q7;
        r7 r7Var = this.N1;
        arrayList.add(new cne(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.r7));
        int i4 = yle.Fj;
        r7 r7Var2 = this.T1;
        arrayList.add(new cne(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new cne(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.Gj));
        int i5 = yle.y8;
        arrayList.add(new cne(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i5));
        int i6 = yle.A8;
        arrayList.add(new cne(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i6));
        r7 r7Var3 = this.F1;
        arrayList.add(new cne(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new cne(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i5));
        arrayList.add(new cne(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i6));
        o30 o30Var = this.C1;
        arrayList.add(new cne(o30Var, new ic9[]{o30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new cne(o30Var, new ic9[]{o30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new cne(o30Var, new ic9[]{o30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = yle.c6;
        arrayList.add(new cne(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i7));
        arrayList.add(new cne(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i7));
        p30 p30Var = this.D1;
        arrayList.add(new cne(p30Var, new ic9[]{p30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new cne(p30Var, new ic9[]{p30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new cne(p30Var, new ic9[]{p30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new cne(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i7));
        int i8 = yle.R5;
        arrayList.add(new cne(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i8));
        arrayList.add(new cne(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i8));
        arrayList.add(new cne(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        a40 a40Var = this.B1;
        arrayList.add(new cne(a40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(a40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        a40 a40Var2 = this.E1;
        arrayList.add(new cne(a40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(a40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.rj));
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
                        int i2 = yle.zi;
                        a8Var.d(yle.u0(i2, this.K0), yle.u0(i2, this.K0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = yle.y8;
                        a8Var2.d(yle.u0(i3, this.K0), yle.u0(i3, this.K0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S0(defpackage.dc7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.S0(dc7, boolean):void");
    }

    public final void T0() {
        int i = apa.O0;
        r7 r7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232587);
                int i2 = yle.Gj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(yle.u0(i2, this.K0));
                yle.G1(r7Var.getBackground(), yle.u0(i2, this.K0) & 436207615, true);
                r7Var.setContentDescription(fj6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (apa.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232588);
            } else {
                r7Var.setIcon(2131232585);
            }
        } else if (apa.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232582);
            } else {
                r7Var.setIcon(2131232584);
            }
        } else {
            r7Var.setIcon(2131232586);
        }
        if (i == 0 && !apa.J0 && !apa.K0) {
            int i3 = yle.Fj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(yle.u0(i3, this.K0));
            yle.G1(r7Var.getBackground(), yle.u0(yle.c6, this.K0), true);
            r7Var.setContentDescription(fj6.M0(2131754781, null));
            return;
        }
        int i4 = yle.Gj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(yle.u0(i4, this.K0));
        yle.G1(r7Var.getBackground(), yle.u0(i4, this.K0) & 436207615, true);
        if (i == 0) {
            if (apa.J0) {
                r7Var.setContentDescription(fj6.M0(2131744845, null));
                return;
            } else {
                r7Var.setContentDescription(fj6.M0(2131745555, null));
                return;
            }
        }
        r7Var.setContentDescription(fj6.M0(2131754782, null));
    }

    public final void U0() {
        boolean z;
        J0(this.W1, apa.J0);
        J0(this.X1, apa.K0);
        boolean z2 = false;
        if (apa.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        J0(this.V1, z);
        if (apa.O0 == 2) {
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
            i = yle.U6;
        } else {
            i = yle.b5;
        }
        int u02 = yle.u0(i, this.K0);
        if (u02 != this.M2) {
            this.M2 = u02;
            p0(u02);
        }
        int u03 = yle.u0(yle.Fj, this.K0);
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
            b40Var.setOuterColor(yle.u0(yle.Ej, this.K0));
        }
        boolean z = false;
        r7 r7Var = this.N1;
        if (r7Var != null) {
            float f = MediaController.x().u0;
            if (!B0(f, 1.0f)) {
                i2 = yle.zi;
            } else {
                i2 = yle.r7;
            }
            int u04 = yle.u0(i2, this.K0);
            vya vyaVar = this.O1;
            if (vyaVar != null) {
                vyaVar.a.u(u04);
                Paint paint = vyaVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            yle.G1(r7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.R1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (B0(f, S2[i4])) {
                        i3 = yle.zi;
                    } else {
                        i3 = yle.y8;
                    }
                    int u05 = yle.u0(i3, this.K0);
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
            int u06 = yle.u0(yle.y8, this.K0);
            int u07 = yle.u0(yle.z8, this.K0);
            int i5 = yle.xi;
            a8Var.f(u06, u07, yle.u0(i5, this.K0), z);
            a8 a8Var2 = this.H1;
            if (q30Var != null && q30Var.b()) {
                u0 = yle.q1(0.1f, yle.u0(i5, this.K0));
            } else {
                u0 = yle.u0(yle.c6, this.K0);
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
        dc7 messageObject;
        k40 k40Var2;
        dc7 messageObject2;
        dc7 dc7Var;
        int i3 = ex7.j2;
        int i4 = ex7.h2;
        int i5 = ex7.i2;
        r30 r30Var = this.q1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == ex7.g2) {
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null && dc7Var2.W3()) {
                    S0(dc7Var2, false);
                    return;
                }
                return;
            } else if (i == ex7.S4) {
                R0(true);
                return;
            } else {
                int i7 = ex7.M0;
                i40 i40Var = this.s1;
                if (i == i7) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    i40Var.f();
                    return;
                } else if (i == ex7.N0) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    i40Var.f();
                    if (apa.K0) {
                        r30Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        xb6 xb6Var = this.r1;
                        xb6Var.K0();
                        int M0 = xb6Var.M0();
                        if (M0 != -1) {
                            View m = xb6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            xb6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ex7.a2) {
                    if (((String) objArr[0]).equals(this.t2)) {
                        W0(false);
                        this.i2 = true;
                        return;
                    }
                    return;
                } else if (i == ex7.Z1) {
                    if (((String) objArr[0]).equals(this.t2) && (dc7Var = MediaController.x().y0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.i2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                                if (MediaController.x().p0) {
                                    f = pg4.I(this.a).v(this.t2, dc7Var.b0);
                                }
                                this.h2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            sza szaVar = this.g2;
                            szaVar.m.i = f * 1000.0f;
                            szaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ex7.b4) {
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
            if (((dc7) objArr[0]).T == 0) {
                int childCount = r30Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = r30Var.getChildAt(i8);
                    if ((childAt instanceof k40) && (messageObject2 = (k40Var2 = (k40) childAt).getMessageObject()) != null && (dc7.f5(messageObject2.k) || messageObject2.W3())) {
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
                if ((childAt2 instanceof k40) && (messageObject = (k40Var = (k40) childAt2).getMessageObject()) != null && (dc7.f5(messageObject.k) || messageObject.W3())) {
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
        zi2 zi2Var = this.G1;
        if (zi2Var != null) {
            zi2Var.a(sp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ex7.f(this.a).n(this, ex7.h2);
        ex7.f(this.a).n(this, ex7.i2);
        ex7.f(this.a).n(this, ex7.j2);
        ex7.f(this.a).n(this, ex7.g2);
        ex7.f(this.a).n(this, ex7.a2);
        ex7.f(this.a).n(this, ex7.Z1);
        ex7.f(this.a).n(this, ex7.M0);
        ex7.f(this.a).n(this, ex7.N0);
        ex7.f(this.a).n(this, ex7.b4);
        ex7.e().n(this, ex7.S4);
        bu3.q(this.a).v(this);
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
            ug4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                if (f <= 0.5f && so2.h(yle.u0(yle.b5, this.K0)) > 0.699999988079071d) {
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
            ug4.g(e3, true);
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
                i = yle.zi;
            } else {
                i = yle.r7;
            }
            int u02 = yle.u0(i, this.K0);
            vya vyaVar = this.O1;
            if (vyaVar != null) {
                vyaVar.a.u(u02);
                Paint paint = vyaVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            r7Var.setBackground(yle.d0(u02 & 436207615, 1, nm.M(14.0f)));
        }
        a8 a8Var = this.H1;
        if (a8Var != null) {
            q30 q30Var = this.I1;
            z = (q30Var == null || !q30Var.b()) ? false : false;
            int u03 = yle.u0(yle.y8, this.K0);
            int u04 = yle.u0(yle.z8, this.K0);
            int i2 = yle.xi;
            a8Var.f(u03, u04, yle.u0(i2, this.K0), z);
            a8 a8Var2 = this.H1;
            if (q30Var != null && q30Var.b()) {
                u0 = yle.q1(0.1f, yle.u0(i2, this.K0));
            } else {
                u0 = yle.u0(yle.c6, this.K0);
            }
            a8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.Aj));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.Dj));
        hashSet.add(Integer.valueOf(yle.Td));
        hashSet.add(Integer.valueOf(yle.Ud));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.gd));
        hashSet.add(Integer.valueOf(yle.fd));
        hashSet.add(Integer.valueOf(yle.Ue));
        hashSet.add(Integer.valueOf(yle.yc));
        hashSet.add(Integer.valueOf(yle.Te));
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final h16 z0(h16 h16Var, dc7 dc7Var) {
        long j;
        gk7 K1 = mk7.w1(this.a).K1();
        TLRPC.Document I0 = dc7Var.I0();
        if (I0 != null) {
            j = I0.id;
        } else {
            j = 0;
        }
        h16 M = h16Var.M();
        M.b(2131231249, fj6.M0(2131753710, null), new hp1(h16Var, (byte) 0), false);
        M.k();
        M.l(2131231631, fj6.M0(2131753867, null), new f30(this, dc7Var, h16Var, (byte) 0), !K1.b.contains(Long.valueOf(j)));
        M.b(2131232366, fj6.M0(2131753864, null), new f30(this, dc7Var, h16Var, (byte) 1), false);
        M.b(2131231802, fj6.M0(2131753868, null), new f30(this, dc7Var, h16Var, (byte) 2), false);
        M.k();
        M.p(12, nm.M(200.0f), fj6.M0(2131753869, null));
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
