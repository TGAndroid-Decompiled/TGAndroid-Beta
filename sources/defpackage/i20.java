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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class i20 extends nx0 implements ap7, tq3 {
    public static i20 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final mv5 A1;
    public int A2;
    public final y10 B1;
    public float B2;
    public final z10 C1;
    public int C2;
    public final m10 D1;
    public long D2;
    public final n10 E1;
    public long E2;
    public final z10 F1;
    public boolean F2;
    public final r7 G1;
    public float G2;
    public final mh2 H1;
    public final p1 H2;
    public a8 I1;
    public t10 I2;
    public final o10 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final q56 L1;
    public final v10 L2;
    public final a20 M1;
    public ValueAnimator M2;
    public final qoa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final lra P1;
    public int P2;
    public final v7 Q1;
    public int Q2;
    public boolean R1;
    public int R2;
    public final a8[] S1;
    public final TextView T1;
    public final r7 U1;
    public final a8 V1;
    public final a8 W1;
    public final a8 X1;
    public final a8 Y1;
    public final ImageView Z1;
    public final oh8 a2;
    public final k10 b2;
    public final de0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final hsa h2;
    public long i2;
    public boolean j2;
    public boolean k2;
    public final View l1;
    public int l2;
    public final x10 m1;
    public int m2;
    public final View n1;
    public final boolean n2;
    public final View o1;
    public final boolean o2;
    public boolean p1;
    public xd7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p10 r1;
    public y57 r2;
    public final a66 s1;
    public boolean s2;
    public final h20 t1;
    public int t2;
    public final LinearLayout u1;
    public String u2;
    public final TextView v1;
    public AnimatorSet v2;
    public final TextView w1;
    public int w2;
    public final k10 x1;
    public int x2;
    public final d51 y1;
    public final int y2;
    public final d51 z1;
    public final LaunchActivity z2;

    public i20(Activity activity, final kqb kqbVar) {
        super(1, kqbVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        TLRPC.User X1;
        int i2;
        int i3;
        a8[] a8VarArr = new a8[6];
        this.S1 = a8VarArr;
        View[] viewArr = new View[5];
        this.g2 = viewArr;
        this.k2 = true;
        this.l2 = -1;
        this.t2 = Integer.MAX_VALUE;
        this.B2 = -1.0f;
        this.G2 = -1.0f;
        this.H2 = new p1(this, (byte) 4);
        this.L2 = new v10(this);
        this.r = true;
        J();
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            i = y57Var.K1;
            this.a = i;
        } else {
            i = pdc.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = vq3.q(i).k();
        ep7.f(this.a).b(this, ep7.f2);
        ep7.f(this.a).b(this, ep7.g2);
        ep7.f(this.a).b(this, ep7.h2);
        ep7.f(this.a).b(this, ep7.e2);
        ep7.f(this.a).b(this, ep7.Y1);
        ep7.f(this.a).b(this, ep7.X1);
        ep7.f(this.a).b(this, ep7.K0);
        ep7.f(this.a).b(this, ep7.L0);
        ep7.f(this.a).b(this, ep7.X3);
        ep7.e().b(this, ep7.M4);
        w10 w10Var = new w10(this, activity);
        this.b = w10Var;
        w10Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.u0;
        viewGroup.setPadding(i4, 0, i4, 0);
        x10 x10Var = new x10(this, activity, kqbVar, (byte) 0);
        this.m1 = x10Var;
        x10Var.setBackgroundColor(0);
        x10Var.setBackButtonImage(2131231246);
        int i5 = pqb.Fj;
        nrb.l(x10Var, 1, i5, kqbVar);
        nrb.l(x10Var, 3, pqb.Ej, kqbVar);
        nrb.l(x10Var, 5, i5, kqbVar);
        nrb.l(x10Var, 6, pqb.Gj, kqbVar);
        x10Var.setOccupyStatusBar(true);
        r6 u = x10Var.u();
        u.setLayoutParams(que.e(-1, -1, 119));
        View view = new View(activity);
        this.l1 = view;
        nrb.h(pqb.h5, kqbVar, view);
        x10Var.addView(view, 0, que.e(-1, -1, 119));
        view.setAlpha(0.0f);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.o1 = view3;
        nrb.h(pqb.V5, kqbVar, view3);
        k10 k10Var = new k10(this, activity, (byte) 2);
        this.x1 = k10Var;
        y10 y10Var = new y10(this, activity);
        this.B1 = y10Var;
        k10Var.addView(y10Var, que.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var = new z10(this, activity, activity, (byte) 0);
        this.C1 = z10Var;
        k10Var.addView(z10Var, que.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var2 = new z10(this, activity, activity, (byte) 1);
        this.F1 = z10Var2;
        k10Var.addView(z10Var2, que.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a20 a20Var = new a20(this, activity, kqbVar);
        this.M1 = a20Var;
        a20Var.setLineWidth(4);
        a20Var.setDelegate(new kp9(this, (byte) 7));
        a20Var.setReportChanges(true);
        k10Var.addView(a20Var, que.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        hsa hsaVar = new hsa(new tl4(0.0f));
        isa isaVar = new isa();
        isaVar.b(750.0f);
        isaVar.a(1.0f);
        hsaVar.m = isaVar;
        hsaVar.b(new h10(this, (byte) 0));
        this.h2 = hsaVar;
        q56 q56Var = new q56(activity);
        this.L1 = q56Var;
        q56Var.setVisibility(4);
        nrb.h(pqb.Kj, kqbVar, q56Var);
        q56Var.setProgressColor(pqb.v0(pqb.Mj, this.J0));
        k10Var.addView(q56Var, que.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        this.N1 = qoaVar;
        qoaVar.setTextSize(12);
        qoaVar.l("0:00", false);
        int i6 = pqb.Jj;
        nrb.W(qoaVar, i6, kqbVar);
        qoaVar.setImportantForAccessibility(2);
        k10Var.addView(qoaVar, que.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        nrb.X(textView, i6, kqbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k10Var.addView(textView, que.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, pqb.v0(i6, this.J0), false, kqbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-gl.M(224.0f));
        r7Var.setContentDescription(sc6.M0(2131754800, null));
        r7Var.setDelegate(new u00(this, (byte) 0));
        lra lraVar = new lra();
        this.P1 = lraVar;
        r7Var.setIcon(lraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), kqbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v00(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232381, sc6.M0(2131744915, null));
        a8VarArr[1] = r7Var.e(1, 2131232380, sc6.M0(2131744916, null));
        a8VarArr[2] = r7Var.e(2, 2131232379, sc6.M0(2131744917, null));
        a8VarArr[3] = r7Var.e(3, 2131232378, sc6.M0(2131744919, null));
        a8VarArr[4] = r7Var.e(4, 2131232383, sc6.M0(2131744913, null));
        a8VarArr[5] = r7Var.e(5, 2131232382, sc6.M0(2131744914, null));
        if (gl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(gl.M(8.0f));
        r7Var.setAdditionalYOffset(-gl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        k10Var.addView(r7Var, que.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, kqbVar, (byte) 1));
        W0(false);
        k10 k10Var2 = new k10(this, activity, (byte) 0);
        k10Var.addView(k10Var2, que.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, kqbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-gl.M(166.0f));
        int i7 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i7, this.J0), 1, gl.M(18.0f));
        jrb M = nrb.M(i7);
        r7Var2.setBackground(f0);
        nrb.j(r7Var2, f0, null, M, kqbVar);
        k10Var2.addView(r7Var2, que.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        i20Var.Z0();
                        i20Var.U1.U(null, null);
                        return;
                    default:
                        o10 o10Var = i20Var.J1;
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null) {
                            boolean z3 = true;
                            gv5 J = gv5.J(i20Var.c, i20Var.J0, view4, true);
                            gv5 E0 = i20Var.E0(J, y57Var2);
                            if (!i20Var.J0()) {
                                J.l(2131232398, sc6.M0(2131753901, null), new b10(J, E0, (byte) 0), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, sc6.M0(2131750539, null), new c10(i20Var, J, (byte) 0), !i20Var.s2);
                            J.l(2131232373, sc6.M0(2131745179, null), new c10(i20Var, J, (byte) 1), !i20Var.s2);
                            if (y57Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, sc6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), z3);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(sc6.M0(2131743236, null), 2131231919, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                gl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, que.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(2131232116, new c10(i20Var, J, (byte) 3), sc6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.V1 = r7Var2.e(3, 2131232575, sc6.M0(2131745992, null));
        this.W1 = r7Var2.e(4, 2131232574, sc6.M0(2131745995, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.X1 = r7Var2.e(2, 2131232576, sc6.M0(2131745042, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.Y1 = r7Var2.e(1, 2131232570, sc6.M0(2131745746, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u00(this, (byte) 1));
        int i8 = pqb.Nj;
        int v0 = pqb.v0(i8, this.J0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        m10 m10Var = new m10(this, activity, scaledTouchSlop);
        this.D1 = m10Var;
        viewArr[1] = m10Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m10Var.setScaleType(scaleType);
        m10Var.f(2131624139, 20, 20, null);
        m10Var.h(v0, "Triangle 3");
        m10Var.h(v0, "Triangle 4");
        m10Var.h(v0, "Rectangle 4");
        hf0 f02 = pqb.f0(pqb.v0(i7, this.J0), 1, gl.M(22.0f));
        jrb M2 = nrb.M(i7);
        m10Var.setBackground(f02);
        nrb.j(m10Var, f02, null, M2, kqbVar);
        k10Var2.addView(m10Var, que.e(48, 48, 51));
        m10Var.setContentDescription(sc6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        oh8 oh8Var = new oh8(28);
        this.a2 = oh8Var;
        imageView.setImageDrawable(oh8Var);
        oh8Var.a(!MediaController.z().G(), false);
        nrb.s(imageView, i8, kqbVar, PorterDuff.Mode.MULTIPLY);
        hf0 f03 = pqb.f0(pqb.v0(i7, this.J0), 1, gl.M(24.0f));
        jrb M3 = nrb.M(i7);
        imageView.setBackground(f03);
        nrb.j(imageView, f03, null, M3, kqbVar);
        k10Var2.addView(imageView, que.e(48, 48, 51));
        imageView.setOnClickListener(new x00((byte) 0));
        n10 n10Var = new n10(this, activity, scaledTouchSlop);
        this.E1 = n10Var;
        viewArr[3] = n10Var;
        n10Var.setScaleType(scaleType);
        n10Var.f(2131624139, 20, 20, null);
        n10Var.h(v0, "Triangle 3");
        n10Var.h(v0, "Triangle 4");
        n10Var.h(v0, "Rectangle 4");
        n10Var.setRotation(180.0f);
        hf0 f04 = pqb.f0(pqb.v0(i7, this.J0), 1, gl.M(22.0f));
        jrb M4 = nrb.M(i7);
        n10Var.setBackground(f04);
        nrb.j(n10Var, f04, null, M4, kqbVar);
        k10Var2.addView(n10Var, que.e(48, 48, 51));
        n10Var.setContentDescription(sc6.M0(2131747973, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, kqbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        mh2 mh2Var = new mh2(activity, 2131231250, kqbVar);
        this.H1 = mh2Var;
        r7Var3.setIcon(mh2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-gl.M(197.0f));
        hf0 f05 = pqb.f0(pqb.v0(i7, this.J0), 1, gl.M(18.0f));
        jrb M5 = nrb.M(i7);
        r7Var3.setBackground(f05);
        nrb.j(r7Var3, f05, null, M5, kqbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        i20Var.Z0();
                        i20Var.U1.U(null, null);
                        return;
                    default:
                        o10 o10Var = i20Var.J1;
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null) {
                            boolean z3 = true;
                            gv5 J = gv5.J(i20Var.c, i20Var.J0, view4, true);
                            gv5 E0 = i20Var.E0(J, y57Var2);
                            if (!i20Var.J0()) {
                                J.l(2131232398, sc6.M0(2131753901, null), new b10(J, E0, (byte) 0), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, sc6.M0(2131750539, null), new c10(i20Var, J, (byte) 0), !i20Var.s2);
                            J.l(2131232373, sc6.M0(2131745179, null), new c10(i20Var, J, (byte) 1), !i20Var.s2);
                            if (y57Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, sc6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), z3);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(sc6.M0(2131743236, null), 2131231919, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                gl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, que.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(2131232116, new c10(i20Var, J, (byte) 3), sc6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        k10Var2.addView(r7Var3, que.e(48, 48, 51));
        o10 o10Var = new o10(this, activity, (byte) 0);
        this.J1 = o10Var;
        this.K1 = true;
        try {
            o10Var.setRouteSelector(kd1.c(activity).a());
        } catch (Exception e) {
            yc4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        mh2 mh2Var2 = this.H1;
        if (mh2Var2 != null) {
            mh2Var2.a(fo.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u00(this, (byte) 2));
        this.G1.setContentDescription(sc6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, que.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        nrb.s(imageView2, pqb.W5, kqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, que.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i10 = pqb.X5;
        nrb.X(textView2, i10, kqbVar);
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131747966, null));
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView2, que.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        nrb.X(textView3, i10, kqbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView3, que.t(-2, -2, 17, 0, 6, 0, 0));
        p10 p10Var = new p10(this, activity);
        this.r1 = p10Var;
        p10Var.setClipToPadding(false);
        getContext();
        a66 a66Var = new a66(1, false);
        this.s1 = a66Var;
        p10Var.setLayoutManager(a66Var);
        p10Var.setHorizontalScrollBarEnabled(false);
        p10Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p10Var, que.e(-1, -1, 51));
        h20 h20Var = new h20(this, activity);
        this.t1 = h20Var;
        p10Var.setAdapter(h20Var);
        nrb.l(p10Var, 21, pqb.A5, kqbVar);
        p10Var.setOnItemClickListener(new m5((byte) 1));
        p10Var.setOnItemLongClickListener(new u00(this, (byte) 3));
        p10Var.setOnScrollListener(new y(this, (byte) 5));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.y1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new fn2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131753910, null));
        d51Var.setText(spannableStringBuilder);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                kqb kqbVar2 = kqbVar;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var2, true, new jc((byte) 10), false);
                            i20Var.P0(true);
                            ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, kqbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        y57 y57Var3 = MediaController.z().v0;
                        if (y57Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var3, false, new jc((byte) 10), false);
                            i20Var.P0(false);
                            ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, kqbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(d51Var, que.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        d51 d51Var2 = new d51(kqbVar, activity, true);
        d51Var2.setRoundRadius(24);
        d51Var2.e();
        this.z1 = d51Var2;
        d51Var2.setText(sc6.M0(2131753902, null));
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                kqb kqbVar2 = kqbVar;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var2, true, new jc((byte) 10), false);
                            i20Var.P0(true);
                            ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, kqbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        y57 y57Var3 = MediaController.z().v0;
                        if (y57Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var3, false, new jc((byte) 10), false);
                            i20Var.P0(false);
                            ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, kqbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(d51Var2, que.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        xd7 xd7Var = MediaController.z().R0;
        this.p2 = xd7Var;
        if (xd7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.n2 = z;
        this.m1.n0 = z;
        this.o2 = J0();
        this.q2 = MediaController.z().S0;
        if (J0()) {
            r6Var = u;
            this.d2 = r6Var.a(8, 2131232050);
        } else {
            r6Var = u;
        }
        r7 a = r6Var.a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(sc6.M0(2131745556, null));
        int i11 = pqb.Fj;
        nrb.X(searchField, i11, kqbVar);
        nrb.D(searchField, pqb.Jj, kqbVar);
        nrb.l(searchField, 30, i11, kqbVar);
        if (z) {
            p10Var.u1();
            s0(pqb.v0(pqb.a7, kqbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v10 v10Var = this.L2;
            x10 x10Var2 = this.m1;
            Float valueOf = Float.valueOf(0.0f);
            v10Var.getClass();
            v10Var.a(x10Var2, valueOf);
        }
        if (this.q2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        h20Var.h = z2;
        if (z2) {
            p10Var.setVisibility(0);
            p10Var.setTranslationY(0.0f);
        } else {
            p10Var.setVisibility(8);
            p10Var.setTranslationY(gl.q.y);
        }
        h20Var.f();
        this.m1.setTitle(sc6.M0(2131753937, null));
        xd7 xd7Var2 = this.p2;
        if (xd7Var2 != null) {
            int i12 = (xd7Var2.b > pdc.h(this.a).e() ? 1 : (xd7Var2.b == pdc.h(this.a).e() ? 0 : -1));
            x10 x10Var3 = this.m1;
            if (i12 == 0) {
                x10Var3.setTitle(sc6.M0(2131746362, null));
            } else {
                x10Var3.setTitle(sc6.a0(null, null, 2131746363, fg3.s(this.p2.b)));
            }
        } else if (y57Var != null && MediaController.z().D0 == null) {
            long B0 = y57.B0(y57Var.k);
            boolean B = fg3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ce7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ce7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.m1.setTitle(uv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == pdc.h(i13).e()) {
                int i14 = (y57Var.P1() > 2666000L ? 1 : (y57Var.P1() == 2666000L ? 0 : -1));
                x10 x10Var4 = this.m1;
                if (i14 == 0) {
                    x10Var4.setTitle(sc6.M0(2131754237, null));
                } else {
                    x10Var4.setTitle(sc6.M0(2131745621, null));
                }
            } else {
                boolean D = fg3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = ce7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.m1.setTitle(uv2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ce7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.m1.setTitle(M0.title);
                    }
                }
            }
        }
        if (J0()) {
            d51Var.setVisibility(8);
            d51Var2.setVisibility(8);
            mv5 mv5Var = new mv5(new r10(this, (byte) 0));
            this.A1 = mv5Var;
            mv5Var.h(p10Var);
        }
        ViewGroup viewGroup2 = this.b;
        k10 k10Var3 = this.x1;
        int i16 = 52;
        if (!J0() && !this.s2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(k10Var3, que.e(-1, i2 + 179, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x1.getLayoutParams();
        if (!J0() && !this.s2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = gl.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.o1.getLayoutParams()).bottomMargin = gl.M(179 + ((J0() || this.s2) ? 0 : 0));
        this.b.addView(this.n1, que.c(3.0f, -1));
        this.b.addView(this.m1);
        k10 k10Var4 = new k10(this, activity, (byte) 1);
        this.b2 = k10Var4;
        k10Var4.setAlpha(0.0f);
        k10Var4.setVisibility(4);
        this.c.addView(k10Var4);
        de0 de0Var = new de0(activity);
        this.c2 = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setRoundRadius(gl.M(8.0f));
        de0Var.setScaleX(0.9f);
        de0Var.setScaleY(0.9f);
        k10Var4.addView(de0Var, que.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        if (this.q1 && h20Var.b() == 0) {
            i9 = 0;
        }
        linearLayout.setVisibility(i9);
        U0();
    }

    public static boolean G0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static io5 I0(y57 y57Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = y57Var.F0();
        if (F0 != null) {
            photoSize = tc4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return io5.c(photoSize, F0);
        }
        String u0 = y57Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return io5.g(u0);
    }

    @Override
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.Ij));
        hashSet.add(Integer.valueOf(pqb.Mj));
        hashSet.add(Integer.valueOf(pqb.Lj));
        hashSet.add(Integer.valueOf(pqb.Zd));
        hashSet.add(Integer.valueOf(pqb.ae));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.md));
        hashSet.add(Integer.valueOf(pqb.ld));
        hashSet.add(Integer.valueOf(pqb.af));
        hashSet.add(Integer.valueOf(pqb.Ec));
        hashSet.add(Integer.valueOf(pqb.Ze));
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final gv5 E0(gv5 gv5Var, y57 y57Var) {
        long j;
        wd7 G1 = ce7.s1(this.a).G1();
        TLRPC.Document F0 = y57Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        gv5 M = gv5Var.M();
        M.b(2131231246, sc6.M0(2131753741, null), new xn1(gv5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, sc6.M0(2131753898, null), new d10(this, y57Var, gv5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, sc6.M0(2131753895, null), new d10(this, y57Var, gv5Var, (byte) 1), false);
        M.b(2131231796, sc6.M0(2131753899, null), new d10(this, y57Var, gv5Var, (byte) 2), false);
        M.k();
        M.p(12, gl.M(200.0f), sc6.M0(2131753900, null));
        return M;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = pqb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = pqb.v0(pqb.Nj, this.J0);
        int v03 = pqb.v0(pqb.i6, this.J0);
        if (!this.O2 || v0 != this.P2) {
            this.P2 = v0;
            r7Var.setIconColor(v0);
        }
        boolean z = this.O2;
        r7 r7Var2 = this.G1;
        if (!z || v02 != this.Q2) {
            this.Q2 = v02;
            r7Var2.setIconColor(v02);
        }
        if (!this.O2 || v03 != this.R2) {
            this.R2 = v03;
            pqb.F1(r7Var.getBackground(), v03, true);
            pqb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(pqb.v0(pqb.Mj, this.J0));
        Z0();
        int i = pqb.G8;
        r7Var.I(pqb.v0(i, this.J0));
        int i2 = pqb.E8;
        r7Var2.O(pqb.v0(i2, this.J0), false);
        r7Var2.O(pqb.v0(i2, this.J0), true);
        r7Var2.I(pqb.v0(i, this.J0));
    }

    public final void H0(y57 y57Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = pdc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        dk3 dk3Var = new dk3(j);
        if (y57Var.e1() < 0) {
            if (!(y57Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) y57Var.F0();
            t = null;
        } else {
            t = me4.t(y57Var);
            tL_document = null;
        }
        dk3Var.E2 = new ot(this, t, tL_document, y57Var, (byte) 1);
        launchActivity.t0(dk3Var);
        dismiss();
    }

    public final boolean J0() {
        xd7 xd7Var = this.p2;
        if (xd7Var != null && xd7Var.b == pdc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && (launchActivity = this.z2) != null) {
            if (i == 1) {
                H0(y57Var);
            } else if (i == 2) {
                Q0(y57Var);
            } else if (i == 4) {
                int i2 = pdc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = y57.B0(y57Var.k);
                if (fg3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (fg3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", y57Var.e1());
                ep7.f(this.a).k(ep7.s, new Object[0]);
                launchActivity.u0(new cv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                L0(y57Var);
            } else if (i == 6) {
                th2.t().T(MediaController.z().x());
                this.J1.performClick();
            } else if (i == 7) {
                M0(y57Var, false, new y00(this, y57Var, (byte) 0), false);
            } else if (i == 8) {
                c4a c4aVar = new c4a(getContext(), true, null, new a10(this, (byte) 0), null);
                c4aVar.c2 = true;
                c4aVar.U1 = false;
                c4aVar.j2.O(true);
                c4aVar.show();
            }
        }
    }

    public final void L0(y57 y57Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || g11.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = tc4.C(y57Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = y57Var.S0();
        }
        String str2 = C;
        String str3 = y57Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !dp1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            tc4.H(this.a);
            str3 = tc4.N(y57Var.k, false, true).toString();
        }
        if (y57Var.F0() != null) {
            str = y57Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.h0(str5, this.z2, 3, str2, str4, new a10(this, (byte) 1));
    }

    public final void M0(y57 y57Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = y57Var.F0();
        if (F0 == null) {
            return;
        }
        long j = F0.id;
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        tL_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = F0.access_hash;
        byte[] bArr = F0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e10(this, z2, y57Var, z, runnable, j, F0));
    }

    public final boolean N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.N0(boolean):boolean");
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = pqb.Oj;
            a8Var.setTextColor(pqb.v0(i, this.J0));
            a8Var.setIconColor(pqb.v0(i, this.J0));
            return;
        }
        int i2 = pqb.E8;
        a8Var.setTextColor(pqb.v0(i2, this.J0));
        a8Var.setIconColor(pqb.v0(i2, this.J0));
    }

    @Override
    public final int P() {
        k10 k10Var = this.x1;
        if (k10Var == null) {
            return 0;
        }
        if (this.q2.size() <= 1) {
            return k10Var.getMeasuredHeight() + this.t0;
        }
        int M = gl.M(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - M));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = gl.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + gl.m);
    }

    public final void P0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean J0 = J0();
        d51 d51Var = this.z1;
        d51 d51Var2 = this.y1;
        if (!J0 && !this.s2) {
            d51Var2.setVisibility(0);
            d51Var.setVisibility(0);
            ViewPropertyAnimator animate = d51Var2.animate();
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
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final i20 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    i20 i20Var = this.b;
                    switch (b) {
                        case 0:
                            d51 d51Var3 = i20Var.y1;
                            if (!z2) {
                                i = 0;
                            }
                            d51Var3.setVisibility(i);
                            return;
                        default:
                            d51 d51Var4 = i20Var.z1;
                            if (z2) {
                                i = 0;
                            }
                            d51Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = d51Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final i20 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    i20 i20Var = this.b;
                    switch (b) {
                        case 0:
                            d51 d51Var3 = i20Var.y1;
                            if (!z2) {
                                i = 0;
                            }
                            d51Var3.setVisibility(i);
                            return;
                        default:
                            d51 d51Var4 = i20Var.z1;
                            if (z2) {
                                i = 0;
                            }
                            d51Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        d51Var2.setVisibility(8);
        d51Var.setVisibility(8);
    }

    public final void Q0(defpackage.y57 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.Q0(y57):void");
    }

    public final void R0(boolean z, boolean z2) {
        de0 de0Var = this.c2;
        k10 k10Var = this.b2;
        if (z) {
            if (k10Var.getVisibility() != 0 && !this.f2) {
                k10Var.setTag(1);
                y10 y10Var = this.B1;
                de0Var.setImageBitmap(y10Var.a[y10Var.b ? 1 : 0].getImageReceiver().n());
                this.f2 = true;
                ww9.d(new v00(this, (byte) 1));
                k10Var.setVisibility(0);
                k10Var.animate().alpha(1.0f).setDuration(180L).setListener(new u10(this, (byte) 0)).start();
                de0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (k10Var.getVisibility() != 0) {
        } else {
            k10Var.setTag(null);
            if (z2) {
                this.f2 = true;
                k10Var.animate().alpha(0.0f).setDuration(180L).setListener(new u10(this, (byte) 1)).start();
                de0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            k10Var.setAlpha(0.0f);
            k10Var.setVisibility(4);
            de0Var.setImageBitmap(null);
            de0Var.setScaleX(0.9f);
            de0Var.setScaleY(0.9f);
        }
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 0);
        int i = pqb.Fj;
        arrayList.add(new prb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.Jj;
        arrayList.add(new prb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (orb) null, pqb.h5));
        arrayList.add(new prb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mj));
        int i3 = pqb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new prb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.x7));
        int i4 = pqb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Oj));
        int i5 = pqb.E8;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        int i6 = pqb.G8;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        m10 m10Var = this.D1;
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = pqb.i6;
        arrayList.add(new prb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        arrayList.add(new prb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        n10 n10Var = this.E1;
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new prb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        int i8 = pqb.X5;
        arrayList.add(new prb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i8));
        arrayList.add(new prb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i8));
        arrayList.add(new prb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        z10 z10Var = this.C1;
        arrayList.add(new prb(z10Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(z10Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        z10 z10Var2 = this.F1;
        arrayList.add(new prb(z10Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(z10Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.zj));
        return arrayList;
    }

    public final void S0(j20 j20Var, y57 y57Var) {
        boolean z;
        gv5 J = gv5.J(this.c, this.J0, j20Var, true);
        int i = 5;
        if (J0()) {
            J.l(2131232173, sc6.M0(2131750539, null), new d10(this, J, y57Var, (byte) 3), !this.s2);
            J.l(2131232373, sc6.M0(2131745179, null), new d10(this, J, y57Var, (byte) 4), !this.s2);
            J.b(2131232116, sc6.M0(2131751555, null), new d10(this, y57Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, sc6.M0(2131753901, null), new b10(J, E0(J, y57Var), (byte) 1), !this.s2);
            if (!this.s2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, sc6.M0(2131750539, null), new d10(this, J, y57Var, (byte) 6), !this.s2);
            J.l(2131232371, sc6.M0(2131745179, null), new d10(this, J, y57Var, (byte) 7), !this.s2);
            if (y57Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, sc6.M0(2131745062, null), new y00(this, y57Var, (byte) 1), z);
        }
        if (sc6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    public final void T0() {
        if (this.A2 == 1) {
            this.D2 = System.currentTimeMillis();
            this.B2 = MediaController.z().v0.b0;
            p1 p1Var = this.H2;
            gl.r(p1Var);
            gl.d3(p1Var);
        }
    }

    @Override
    public final boolean U(float f, float f2) {
        int i;
        FrameLayout frameLayout = this.F;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.F.getChildAt(0);
            if (f2 >= childAt.getY() + this.F.getY()) {
                if (f2 <= childAt.getY() + this.F.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.F.getX()) {
                        if (f <= childAt.getX() + this.F.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.s0;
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

    public final void U0() {
        int i;
        LinearLayout linearLayout = this.u1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.x1.getVisibility() == 0) {
            i = gl.M(150.0f);
        } else {
            i = -gl.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    public final void V0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.V0():void");
    }

    public final void W0(boolean z) {
        if (this.O1 != null) {
            float f = MediaController.z().r0;
            this.P1.b(z, f);
            this.Q1.e(z, f);
            updateColors();
            boolean z2 = this.R1;
            int i = 0;
            this.R1 = false;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i < a8VarArr.length) {
                    if (!z2 && G0(f, T2[i])) {
                        a8 a8Var = a8VarArr[i];
                        int i2 = pqb.Hi;
                        a8Var.d(pqb.v0(i2, this.J0), pqb.v0(i2, this.J0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = pqb.E8;
                        a8Var2.d(pqb.v0(i3, this.J0), pqb.v0(i3, this.J0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void X0(defpackage.y57 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.X0(y57, boolean):void");
    }

    public final void Y0() {
        int i = kha.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232575);
                int i2 = pqb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(pqb.v0(i2, this.J0));
                pqb.F1(r7Var.getBackground(), pqb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(sc6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (kha.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232576);
            } else {
                r7Var.setIcon(2131232573);
            }
        } else if (kha.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232570);
            } else {
                r7Var.setIcon(2131232572);
            }
        } else {
            r7Var.setIcon(2131232574);
        }
        if (i == 0 && !kha.J0 && !kha.K0) {
            int i3 = pqb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(pqb.v0(i3, this.J0));
            pqb.F1(r7Var.getBackground(), pqb.v0(pqb.i6, this.J0), true);
            r7Var.setContentDescription(sc6.M0(2131754781, null));
            return;
        }
        int i4 = pqb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(pqb.v0(i4, this.J0));
        pqb.F1(r7Var.getBackground(), pqb.v0(i4, this.J0) & 436207615, true);
        if (i == 0) {
            if (kha.J0) {
                r7Var.setContentDescription(sc6.M0(2131745042, null));
                return;
            } else {
                r7Var.setContentDescription(sc6.M0(2131745746, null));
                return;
            }
        }
        r7Var.setContentDescription(sc6.M0(2131754782, null));
    }

    public final void Z0() {
        boolean z;
        O0(this.X1, kha.J0);
        O0(this.Y1, kha.K0);
        boolean z2 = false;
        if (kha.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        O0(this.W1, z);
        if (kha.O0 == 2) {
            z2 = true;
        }
        O0(this.V1, z2);
    }

    public final void a1() {
        int i;
        int v0;
        int i2;
        int i3;
        if (this.n2) {
            i = pqb.a7;
        } else {
            i = pqb.h5;
        }
        int v02 = pqb.v0(i, this.J0);
        if (v02 != this.N2) {
            this.N2 = v02;
            s0(v02);
        }
        int v03 = pqb.v0(pqb.Nj, this.J0);
        m10 m10Var = this.D1;
        if (m10Var != null) {
            m10Var.h(v03, "Triangle 3");
            m10Var.h(v03, "Triangle 4");
            m10Var.h(v03, "Rectangle 4");
        }
        n10 n10Var = this.E1;
        if (n10Var != null) {
            n10Var.h(v03, "Triangle 3");
            n10Var.h(v03, "Triangle 4");
            n10Var.h(v03, "Rectangle 4");
        }
        a20 a20Var = this.M1;
        if (a20Var != null) {
            a20Var.setOuterColor(pqb.v0(pqb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            if (!G0(f, 1.0f)) {
                i2 = pqb.Hi;
            } else {
                i2 = pqb.x7;
            }
            int v04 = pqb.v0(i2, this.J0);
            lra lraVar = this.P1;
            if (lraVar != null) {
                lraVar.a.u(v04);
                Paint paint = lraVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            pqb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (G0(f, T2[i4])) {
                        i3 = pqb.Hi;
                    } else {
                        i3 = pqb.E8;
                    }
                    int v05 = pqb.v0(i3, this.J0);
                    a8VarArr[i4].d(v05, v05);
                }
                i4++;
            }
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            if (o10Var != null && o10Var.b()) {
                z = true;
            }
            int v06 = pqb.v0(pqb.E8, this.J0);
            int v07 = pqb.v0(pqb.F8, this.J0);
            int i5 = pqb.Fi;
            a8Var.e(v06, v07, pqb.v0(i5, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o10Var != null && o10Var.b()) {
                v0 = pqb.p1(0.1f, pqb.v0(i5, this.J0));
            } else {
                v0 = pqb.v0(pqb.i6, this.J0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    public final void b1(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.b1(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        j20 j20Var;
        y57 messageObject;
        j20 j20Var2;
        y57 messageObject2;
        y57 y57Var;
        int i3 = ep7.h2;
        int i4 = ep7.f2;
        int i5 = ep7.g2;
        p10 p10Var = this.r1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == ep7.e2) {
                y57 y57Var2 = MediaController.z().v0;
                if (y57Var2 != null && y57Var2.I3()) {
                    X0(y57Var2, false);
                    return;
                }
                return;
            } else if (i == ep7.M4) {
                W0(true);
                return;
            } else {
                int i7 = ep7.K0;
                h20 h20Var = this.t1;
                if (i == i7) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h20Var.f();
                    return;
                } else if (i == ep7.L0) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h20Var.f();
                    if (kha.K0) {
                        p10Var.F0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        a66 a66Var = this.s1;
                        a66Var.K0();
                        int M0 = a66Var.M0();
                        if (M0 != -1) {
                            View m = a66Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            a66Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ep7.Y1) {
                    if (((String) objArr[0]).equals(this.u2)) {
                        b1(false);
                        this.j2 = true;
                        return;
                    }
                    return;
                } else if (i == ep7.X1) {
                    if (((String) objArr[0]).equals(this.u2) && (y57Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.j2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = tc4.H(this.a).u(this.u2, y57Var.b0);
                                }
                                this.i2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            hsa hsaVar = this.h2;
                            hsaVar.m.i = f * 1000.0f;
                            hsaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ep7.X3) {
                    b1(false);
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
        b1(z);
        if (i != i4 && i != i5) {
            if (((y57) objArr[0]).T == 0) {
                int childCount = p10Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = p10Var.getChildAt(i8);
                    if ((childAt instanceof j20) && (messageObject2 = (j20Var2 = (j20) childAt).getMessageObject()) != null && (y57.Q4(messageObject2.k) || messageObject2.I3())) {
                        j20Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = p10Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = p10Var.getChildAt(i9);
                if ((childAt2 instanceof j20) && (messageObject = (j20Var = (j20) childAt2).getMessageObject()) != null && (y57.Q4(messageObject.k) || messageObject.I3())) {
                    j20Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
                    T0();
                } else if (this.A2 == 1 && this.B2 != -1.0f) {
                    p1 p1Var = this.H2;
                    gl.r(p1Var);
                    this.E2 = 0L;
                    p1Var.run();
                    this.B2 = -1.0f;
                }
            }
        }
        mh2 mh2Var = this.H1;
        if (mh2Var != null) {
            mh2Var.a(fo.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ep7.f(this.a).n(this, ep7.f2);
        ep7.f(this.a).n(this, ep7.g2);
        ep7.f(this.a).n(this, ep7.h2);
        ep7.f(this.a).n(this, ep7.e2);
        ep7.f(this.a).n(this, ep7.Y1);
        ep7.f(this.a).n(this, ep7.X1);
        ep7.f(this.a).n(this, ep7.K0);
        ep7.f(this.a).n(this, ep7.L0);
        ep7.f(this.a).n(this, ep7.X3);
        ep7.e().n(this, ep7.M4);
        vq3.q(this.a).v(this);
        if (S2 == this) {
            S2 = null;
        }
    }

    @Override
    public final int getObserverTag() {
        return this.y2;
    }

    @Override
    public final boolean h0(View view, int i, int i2, int i3, int i4) {
        k10 k10Var = this.b2;
        if (view != k10Var) {
            return false;
        }
        k10Var.layout(0, 0, k10Var.getMeasuredWidth(), k10Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void i(long j, long j2) {
        this.L1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final boolean i0(View view, int i, int i2) {
        k10 k10Var = this.b2;
        if (view == k10Var) {
            ex0 ex0Var = this.c;
            k10Var.measure(View.MeasureSpec.makeMeasureSpec(ex0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ex0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        x10 x10Var = this.m1;
        if (x10Var != null && x10Var.o0) {
            x10Var.o(true);
        } else if (this.b2.getTag() != null) {
            R0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void p0() {
        boolean z;
        super.p0();
        try {
            if (this.e2 != null && this.U1 != null && this.G1 != null && this.L1 != null) {
                F0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                if (f <= 0.5f && en2.h(pqb.v0(pqb.h5, this.J0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.F2) {
                    this.F2 = z;
                    gl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            yc4.g(e3, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        S2 = this;
    }

    public final void updateColors() {
        int v0;
        int i;
        boolean z = true;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            if (!G0(MediaController.z().r0, 1.0f)) {
                i = pqb.Hi;
            } else {
                i = pqb.x7;
            }
            int v02 = pqb.v0(i, this.J0);
            lra lraVar = this.P1;
            if (lraVar != null) {
                lraVar.a.u(v02);
                Paint paint = lraVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(pqb.f0(v02 & 436207615, 1, gl.M(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            z = (o10Var == null || !o10Var.b()) ? false : false;
            int v03 = pqb.v0(pqb.E8, this.J0);
            int v04 = pqb.v0(pqb.F8, this.J0);
            int i2 = pqb.Fi;
            a8Var.e(v03, v04, pqb.v0(i2, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o10Var != null && o10Var.b()) {
                v0 = pqb.p1(0.1f, pqb.v0(i2, this.J0));
            } else {
                v0 = pqb.v0(pqb.i6, this.J0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void M(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
