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
public final class i20 extends nx0 implements hq7, wq3 {
    public static i20 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final pw5 A1;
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
    public final nh2 H1;
    public final p1 H2;
    public a8 I1;
    public t10 I2;
    public final o10 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final u66 L1;
    public final v10 L2;
    public final a20 M1;
    public ValueAnimator M2;
    public final xpa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final tsa P1;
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
    public final wi8 a2;
    public final k10 b2;
    public final de0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final pta h2;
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
    public ze7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p10 r1;
    public a77 r2;
    public final e76 s1;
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

    public i20(Activity activity, final trb trbVar) {
        super(1, trbVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        TLRPC.User X1;
        int i2;
        int i3;
        int i4;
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
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            i = a77Var.K1;
            this.a = i;
        } else {
            i = wec.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = yq3.q(i).k();
        lq7.f(this.a).b(this, lq7.f2);
        lq7.f(this.a).b(this, lq7.g2);
        lq7.f(this.a).b(this, lq7.h2);
        lq7.f(this.a).b(this, lq7.e2);
        lq7.f(this.a).b(this, lq7.Y1);
        lq7.f(this.a).b(this, lq7.X1);
        lq7.f(this.a).b(this, lq7.K0);
        lq7.f(this.a).b(this, lq7.L0);
        lq7.f(this.a).b(this, lq7.W3);
        lq7.e().b(this, lq7.M4);
        w10 w10Var = new w10(this, activity);
        this.b = w10Var;
        w10Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        x10 x10Var = new x10(this, activity, trbVar, (byte) 0);
        this.m1 = x10Var;
        x10Var.setBackgroundColor(0);
        x10Var.setBackButtonImage(2131231246);
        int i6 = xrb.Fj;
        vsb.l(x10Var, 1, i6, trbVar);
        vsb.l(x10Var, 3, xrb.Ej, trbVar);
        vsb.l(x10Var, 5, i6, trbVar);
        vsb.l(x10Var, 6, xrb.Gj, trbVar);
        x10Var.setOccupyStatusBar(true);
        r6 t = x10Var.t();
        t.setLayoutParams(rwe.e(-1, -1, 119));
        View view = new View(activity);
        this.l1 = view;
        vsb.h(xrb.h5, trbVar, view);
        x10Var.addView(view, 0, rwe.e(-1, -1, 119));
        view.setAlpha(0.0f);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.o1 = view3;
        vsb.h(xrb.V5, trbVar, view3);
        k10 k10Var = new k10(this, activity, (byte) 2);
        this.x1 = k10Var;
        y10 y10Var = new y10(this, activity);
        this.B1 = y10Var;
        k10Var.addView(y10Var, rwe.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var = new z10(this, activity, activity, (byte) 0);
        this.C1 = z10Var;
        k10Var.addView(z10Var, rwe.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var2 = new z10(this, activity, activity, (byte) 1);
        this.F1 = z10Var2;
        k10Var.addView(z10Var2, rwe.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a20 a20Var = new a20(this, activity, trbVar);
        this.M1 = a20Var;
        a20Var.setLineWidth(4);
        a20Var.setDelegate(new rq9(this, (byte) 8));
        a20Var.setReportChanges(true);
        k10Var.addView(a20Var, rwe.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        pta ptaVar = new pta(new yl4(0.0f));
        qta qtaVar = new qta();
        qtaVar.b(750.0f);
        qtaVar.a(1.0f);
        ptaVar.m = qtaVar;
        ptaVar.b(new h10(this, (byte) 0));
        this.h2 = ptaVar;
        u66 u66Var = new u66(activity);
        this.L1 = u66Var;
        u66Var.setVisibility(4);
        vsb.h(xrb.Kj, trbVar, u66Var);
        u66Var.setProgressColor(xrb.v0(xrb.Mj, this.J0));
        k10Var.addView(u66Var, rwe.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.N1 = xpaVar;
        xpaVar.setTextSize(12);
        xpaVar.l("0:00", false);
        int i7 = xrb.Jj;
        vsb.W(xpaVar, i7, trbVar);
        xpaVar.setImportantForAccessibility(2);
        k10Var.addView(xpaVar, rwe.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        vsb.X(textView, i7, trbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k10Var.addView(textView, rwe.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, xrb.v0(i7, this.J0), false, trbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-hl.M(224.0f));
        r7Var.setContentDescription(xd6.M0(2131754800, null));
        r7Var.setDelegate(new u00(this, (byte) 0));
        tsa tsaVar = new tsa();
        this.P1 = tsaVar;
        r7Var.setIcon(tsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), trbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v00(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232381, xd6.M0(2131744915, null));
        a8VarArr[1] = r7Var.e(1, 2131232380, xd6.M0(2131744916, null));
        a8VarArr[2] = r7Var.e(2, 2131232379, xd6.M0(2131744917, null));
        a8VarArr[3] = r7Var.e(3, 2131232378, xd6.M0(2131744919, null));
        a8VarArr[4] = r7Var.e(4, 2131232383, xd6.M0(2131744913, null));
        a8VarArr[5] = r7Var.e(5, 2131232382, xd6.M0(2131744914, null));
        if (hl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(hl.M(8.0f));
        r7Var.setAdditionalYOffset(-hl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        k10Var.addView(r7Var, rwe.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, trbVar, (byte) 1));
        W0(false);
        k10 k10Var2 = new k10(this, activity, (byte) 0);
        k10Var.addView(k10Var2, rwe.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, trbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-hl.M(166.0f));
        int i8 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i8, this.J0), 1, hl.M(18.0f));
        rsb M = vsb.M(i8);
        r7Var2.setBackground(f0);
        vsb.j(r7Var2, f0, null, M, trbVar);
        k10Var2.addView(r7Var2, rwe.e(48, 48, 51));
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
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null) {
                            boolean z3 = true;
                            jw5 J = jw5.J(i20Var.c, i20Var.J0, view4, true);
                            jw5 E0 = i20Var.E0(J, a77Var2);
                            if (!i20Var.J0()) {
                                J.l(2131232398, xd6.M0(2131753901, null), new b10(J, E0, (byte) 0), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, xd6.M0(2131750539, null), new c10(i20Var, J, (byte) 0), !i20Var.s2);
                            J.l(2131232373, xd6.M0(2131745179, null), new c10(i20Var, J, (byte) 1), !i20Var.s2);
                            if (a77Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, xd6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), z3);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(xd6.M0(2131743236, null), 2131231919, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                hl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, rwe.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(2131232116, new c10(i20Var, J, (byte) 3), xd6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(hl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.V1 = r7Var2.e(3, 2131232575, xd6.M0(2131745992, null));
        this.W1 = r7Var2.e(4, 2131232574, xd6.M0(2131745995, null));
        r7Var2.a(-1).getLayoutParams().height = hl.M(4.0f);
        this.X1 = r7Var2.e(2, 2131232576, xd6.M0(2131745042, null));
        r7Var2.a(-1).getLayoutParams().height = hl.M(4.0f);
        this.Y1 = r7Var2.e(1, 2131232570, xd6.M0(2131745746, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u00(this, (byte) 1));
        int i9 = xrb.Nj;
        int v0 = xrb.v0(i9, this.J0);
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
        hf0 f02 = xrb.f0(xrb.v0(i8, this.J0), 1, hl.M(22.0f));
        rsb M2 = vsb.M(i8);
        m10Var.setBackground(f02);
        vsb.j(m10Var, f02, null, M2, trbVar);
        k10Var2.addView(m10Var, rwe.e(48, 48, 51));
        m10Var.setContentDescription(xd6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        wi8 wi8Var = new wi8(28);
        this.a2 = wi8Var;
        imageView.setImageDrawable(wi8Var);
        wi8Var.a(!MediaController.z().G(), false);
        vsb.s(imageView, i9, trbVar, PorterDuff.Mode.MULTIPLY);
        hf0 f03 = xrb.f0(xrb.v0(i8, this.J0), 1, hl.M(24.0f));
        rsb M3 = vsb.M(i8);
        imageView.setBackground(f03);
        vsb.j(imageView, f03, null, M3, trbVar);
        k10Var2.addView(imageView, rwe.e(48, 48, 51));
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
        hf0 f04 = xrb.f0(xrb.v0(i8, this.J0), 1, hl.M(22.0f));
        rsb M4 = vsb.M(i8);
        n10Var.setBackground(f04);
        vsb.j(n10Var, f04, null, M4, trbVar);
        k10Var2.addView(n10Var, rwe.e(48, 48, 51));
        n10Var.setContentDescription(xd6.M0(2131747973, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, trbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        nh2 nh2Var = new nh2(activity, 2131231250, trbVar);
        this.H1 = nh2Var;
        r7Var3.setIcon(nh2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-hl.M(197.0f));
        hf0 f05 = xrb.f0(xrb.v0(i8, this.J0), 1, hl.M(18.0f));
        rsb M5 = vsb.M(i8);
        r7Var3.setBackground(f05);
        vsb.j(r7Var3, f05, null, M5, trbVar);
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
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null) {
                            boolean z3 = true;
                            jw5 J = jw5.J(i20Var.c, i20Var.J0, view4, true);
                            jw5 E0 = i20Var.E0(J, a77Var2);
                            if (!i20Var.J0()) {
                                J.l(2131232398, xd6.M0(2131753901, null), new b10(J, E0, (byte) 0), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, xd6.M0(2131750539, null), new c10(i20Var, J, (byte) 0), !i20Var.s2);
                            J.l(2131232373, xd6.M0(2131745179, null), new c10(i20Var, J, (byte) 1), !i20Var.s2);
                            if (a77Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, xd6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), z3);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(xd6.M0(2131743236, null), 2131231919, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                hl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, rwe.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(2131232116, new c10(i20Var, J, (byte) 3), xd6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(hl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        k10Var2.addView(r7Var3, rwe.e(48, 48, 51));
        o10 o10Var = new o10(this, activity, (byte) 0);
        this.J1 = o10Var;
        this.K1 = true;
        try {
            o10Var.setRouteSelector(kd1.c(activity).a());
        } catch (Exception e) {
            ed4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        nh2 nh2Var2 = this.H1;
        if (nh2Var2 != null) {
            nh2Var2.a(go.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u00(this, (byte) 2));
        this.G1.setContentDescription(xd6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, rwe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        vsb.s(imageView2, xrb.W5, trbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, rwe.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i10 = xrb.X5;
        vsb.X(textView2, i10, trbVar);
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131747966, null));
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        linearLayout.addView(textView2, rwe.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        vsb.X(textView3, i10, trbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        linearLayout.addView(textView3, rwe.t(-2, -2, 17, 0, 6, 0, 0));
        p10 p10Var = new p10(this, activity);
        this.r1 = p10Var;
        p10Var.setClipToPadding(false);
        getContext();
        e76 e76Var = new e76(1, false);
        this.s1 = e76Var;
        p10Var.setLayoutManager(e76Var);
        p10Var.setHorizontalScrollBarEnabled(false);
        p10Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p10Var, rwe.e(-1, -1, 51));
        h20 h20Var = new h20(this, activity);
        this.t1 = h20Var;
        p10Var.setAdapter(h20Var);
        vsb.l(p10Var, 21, xrb.A5, trbVar);
        p10Var.setOnItemClickListener(new m5((byte) 1));
        p10Var.setOnItemLongClickListener(new u00(this, (byte) 3));
        p10Var.setOnScrollListener(new y(this, (byte) 5));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.y1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new gn2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131753910, null));
        d51Var.setText(spannableStringBuilder);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                trb trbVar2 = trbVar;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var2, true, new kc((byte) 10), false);
                            i20Var.P0(true);
                            ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, trbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        a77 a77Var3 = MediaController.z().v0;
                        if (a77Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var3, false, new kc((byte) 10), false);
                            i20Var.P0(false);
                            ls2.u(null, 2131753896, new e31((FrameLayout) i20Var.b, trbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(d51Var, rwe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        d51 d51Var2 = new d51(trbVar, activity, true);
        d51Var2.setRoundRadius(24);
        d51Var2.e();
        this.z1 = d51Var2;
        d51Var2.setText(xd6.M0(2131753902, null));
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                trb trbVar2 = trbVar;
                i20 i20Var = this.b;
                switch (b) {
                    case 0:
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var2, true, new kc((byte) 10), false);
                            i20Var.P0(true);
                            ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, trbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        a77 a77Var3 = MediaController.z().v0;
                        if (a77Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var3, false, new kc((byte) 10), false);
                            i20Var.P0(false);
                            ls2.u(null, 2131753896, new e31((FrameLayout) i20Var.b, trbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(d51Var2, rwe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ze7 ze7Var = MediaController.z().R0;
        this.p2 = ze7Var;
        if (ze7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.n2 = z;
        this.m1.n0 = z;
        this.o2 = J0();
        this.q2 = MediaController.z().S0;
        if (J0()) {
            r6Var = t;
            this.d2 = r6Var.a(8, 2131232050);
        } else {
            r6Var = t;
        }
        r7 a = r6Var.a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(xd6.M0(2131745556, null));
        int i11 = xrb.Fj;
        vsb.X(searchField, i11, trbVar);
        vsb.D(searchField, xrb.Jj, trbVar);
        vsb.l(searchField, 30, i11, trbVar);
        if (z) {
            p10Var.u1();
            t0(xrb.v0(xrb.a7, trbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v10 v10Var = this.L2;
            x10 x10Var2 = this.m1;
            v10Var.getClass();
            v10Var.b(x10Var2, 0.0f);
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
            p10Var.setTranslationY(hl.q.y);
        }
        h20Var.f();
        this.m1.setTitle(xd6.M0(2131753937, null));
        ze7 ze7Var2 = this.p2;
        if (ze7Var2 != null) {
            int i12 = (ze7Var2.b > wec.h(this.a).e() ? 1 : (ze7Var2.b == wec.h(this.a).e() ? 0 : -1));
            x10 x10Var3 = this.m1;
            if (i12 == 0) {
                x10Var3.setTitle(xd6.M0(2131746362, null));
            } else {
                x10Var3.setTitle(xd6.a0(null, null, 2131746363, ig3.s(this.p2.b)));
            }
        } else if (a77Var != null && MediaController.z().D0 == null) {
            long B0 = a77.B0(a77Var.k);
            boolean B = ig3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ef7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ef7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.m1.setTitle(wv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == wec.h(i13).e()) {
                int i14 = (a77Var.P1() > 2666000L ? 1 : (a77Var.P1() == 2666000L ? 0 : -1));
                x10 x10Var4 = this.m1;
                if (i14 == 0) {
                    x10Var4.setTitle(xd6.M0(2131754237, null));
                } else {
                    x10Var4.setTitle(xd6.M0(2131745621, null));
                }
            } else {
                boolean D = ig3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = ef7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.m1.setTitle(wv2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ef7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.m1.setTitle(M0.title);
                    }
                }
            }
        }
        if (J0()) {
            d51Var.setVisibility(8);
            d51Var2.setVisibility(8);
            pw5 pw5Var = new pw5(new r10(this, (byte) 0));
            this.A1 = pw5Var;
            pw5Var.h(p10Var);
        }
        ViewGroup viewGroup2 = this.b;
        k10 k10Var3 = this.x1;
        int i16 = 52;
        if (!J0() && !this.s2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(k10Var3, rwe.e(-1, i2 + 179, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, hl.f1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x1.getLayoutParams();
        if (!J0() && !this.s2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = hl.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.o1.getLayoutParams()).bottomMargin = hl.M(179 + ((J0() || this.s2) ? 0 : 0));
        this.b.addView(this.n1, rwe.c(3.0f, -1));
        this.b.addView(this.m1);
        k10 k10Var4 = new k10(this, activity, (byte) 1);
        this.b2 = k10Var4;
        k10Var4.setAlpha(0.0f);
        k10Var4.setVisibility(4);
        this.c.addView(k10Var4);
        de0 de0Var = new de0(activity);
        this.c2 = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setRoundRadius(hl.M(8.0f));
        de0Var.setScaleX(0.9f);
        de0Var.setScaleY(0.9f);
        k10Var4.addView(de0Var, rwe.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        if (this.q1 && h20Var.b() == 0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        linearLayout.setVisibility(i4);
        U0();
    }

    public static boolean G0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static mp5 I0(a77 a77Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = a77Var.F0();
        if (F0 != null) {
            photoSize = zc4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return mp5.c(photoSize, F0);
        }
        String u0 = a77Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return mp5.g(u0);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final jw5 E0(jw5 jw5Var, a77 a77Var) {
        long j;
        ye7 G1 = ef7.s1(this.a).G1();
        TLRPC.Document F0 = a77Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        jw5 M = jw5Var.M();
        M.b(2131231246, xd6.M0(2131753741, null), new xn1(jw5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, xd6.M0(2131753898, null), new d10(this, a77Var, jw5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, xd6.M0(2131753895, null), new d10(this, a77Var, jw5Var, (byte) 1), false);
        M.b(2131231796, xd6.M0(2131753899, null), new d10(this, a77Var, jw5Var, (byte) 2), false);
        M.k();
        M.p(12, hl.M(200.0f), xd6.M0(2131753900, null));
        return M;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = xrb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = xrb.v0(xrb.Nj, this.J0);
        int v03 = xrb.v0(xrb.i6, this.J0);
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
            xrb.F1(r7Var.getBackground(), v03, true);
            xrb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(xrb.v0(xrb.Mj, this.J0));
        Z0();
        int i = xrb.G8;
        r7Var.I(xrb.v0(i, this.J0));
        int i2 = xrb.E8;
        r7Var2.O(xrb.v0(i2, this.J0), false);
        r7Var2.O(xrb.v0(i2, this.J0), true);
        r7Var2.I(xrb.v0(i, this.J0));
    }

    public final void H0(a77 a77Var) {
        ArrayList u;
        TLRPC.TL_document tL_document;
        int i = wec.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        gk3 gk3Var = new gk3(j);
        if (a77Var.e1() < 0) {
            if (!(a77Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) a77Var.F0();
            u = null;
        } else {
            u = se4.u(a77Var);
            tL_document = null;
        }
        gk3Var.E2 = new ot(this, u, tL_document, a77Var, (byte) 1);
        launchActivity.t0(gk3Var);
        dismiss();
    }

    public final boolean J0() {
        ze7 ze7Var = this.p2;
        if (ze7Var != null && ze7Var.b == wec.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && (launchActivity = this.z2) != null) {
            if (i == 1) {
                H0(a77Var);
            } else if (i == 2) {
                Q0(a77Var);
            } else if (i == 4) {
                int i2 = wec.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = a77.B0(a77Var.k);
                if (ig3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (ig3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", a77Var.e1());
                lq7.f(this.a).k(lq7.s, new Object[0]);
                launchActivity.u0(new cv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                L0(a77Var);
            } else if (i == 6) {
                uh2.G().V(MediaController.z().x());
                this.J1.performClick();
            } else if (i == 7) {
                M0(a77Var, false, new y00(this, a77Var, (byte) 0), false);
            } else if (i == 8) {
                j5a j5aVar = new j5a(getContext(), true, null, new a10(this, (byte) 0), null);
                j5aVar.c2 = true;
                j5aVar.U1 = false;
                j5aVar.j2.O(true);
                j5aVar.show();
            }
        }
    }

    public final void L0(a77 a77Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || g11.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = zc4.C(a77Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = a77Var.S0();
        }
        String str2 = C;
        String str3 = a77Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !dp1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            zc4.H(this.a);
            str3 = zc4.N(a77Var.k, false, true).toString();
        }
        if (a77Var.F0() != null) {
            str = a77Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.g0(str5, this.z2, 3, str2, str4, new a10(this, (byte) 1));
    }

    public final void M0(a77 a77Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = a77Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e10(this, z2, a77Var, z, runnable, j, F0));
    }

    public final boolean N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.N0(boolean):boolean");
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = xrb.Oj;
            a8Var.setTextColor(xrb.v0(i, this.J0));
            a8Var.setIconColor(xrb.v0(i, this.J0));
            return;
        }
        int i2 = xrb.E8;
        a8Var.setTextColor(xrb.v0(i2, this.J0));
        a8Var.setIconColor(xrb.v0(i2, this.J0));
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
        int M = hl.M(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - M));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = hl.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + hl.m);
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
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new Runnable(this) {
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) {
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

    public final void Q0(defpackage.a77 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.Q0(a77):void");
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
                dy9.d(new v00(this, (byte) 1));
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
        int i = xrb.Fj;
        arrayList.add(new xsb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.Jj;
        arrayList.add(new xsb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (wsb) null, xrb.h5));
        arrayList.add(new xsb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mj));
        int i3 = xrb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new xsb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.x7));
        int i4 = xrb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Oj));
        int i5 = xrb.E8;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        int i6 = xrb.G8;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        m10 m10Var = this.D1;
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = xrb.i6;
        arrayList.add(new xsb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        arrayList.add(new xsb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        n10 n10Var = this.E1;
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new xsb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        int i8 = xrb.X5;
        arrayList.add(new xsb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i8));
        arrayList.add(new xsb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i8));
        arrayList.add(new xsb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        z10 z10Var = this.C1;
        arrayList.add(new xsb(z10Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(z10Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        z10 z10Var2 = this.F1;
        arrayList.add(new xsb(z10Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(z10Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.zj));
        return arrayList;
    }

    public final void S0(j20 j20Var, a77 a77Var) {
        boolean z;
        jw5 J = jw5.J(this.c, this.J0, j20Var, true);
        int i = 5;
        if (J0()) {
            J.l(2131232173, xd6.M0(2131750539, null), new d10(this, J, a77Var, (byte) 3), !this.s2);
            J.l(2131232373, xd6.M0(2131745179, null), new d10(this, J, a77Var, (byte) 4), !this.s2);
            J.b(2131232116, xd6.M0(2131751555, null), new d10(this, a77Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, xd6.M0(2131753901, null), new b10(J, E0(J, a77Var), (byte) 1), !this.s2);
            if (!this.s2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, xd6.M0(2131750539, null), new d10(this, J, a77Var, (byte) 6), !this.s2);
            J.l(2131232371, xd6.M0(2131745179, null), new d10(this, J, a77Var, (byte) 7), !this.s2);
            if (a77Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, xd6.M0(2131745062, null), new y00(this, a77Var, (byte) 1), z);
        }
        if (xd6.a0) {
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
            hl.r(p1Var);
            hl.d3(p1Var);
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
            i = hl.M(150.0f);
        } else {
            i = -hl.M(30.0f);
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
                        int i2 = xrb.Hi;
                        a8Var.d(xrb.v0(i2, this.J0), xrb.v0(i2, this.J0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = xrb.E8;
                        a8Var2.d(xrb.v0(i3, this.J0), xrb.v0(i3, this.J0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void X0(defpackage.a77 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i20.X0(a77, boolean):void");
    }

    public final void Y0() {
        int i = qia.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232575);
                int i2 = xrb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(xrb.v0(i2, this.J0));
                xrb.F1(r7Var.getBackground(), xrb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(xd6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (qia.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232576);
            } else {
                r7Var.setIcon(2131232573);
            }
        } else if (qia.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232570);
            } else {
                r7Var.setIcon(2131232572);
            }
        } else {
            r7Var.setIcon(2131232574);
        }
        if (i == 0 && !qia.J0 && !qia.K0) {
            int i3 = xrb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(xrb.v0(i3, this.J0));
            xrb.F1(r7Var.getBackground(), xrb.v0(xrb.i6, this.J0), true);
            r7Var.setContentDescription(xd6.M0(2131754781, null));
            return;
        }
        int i4 = xrb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(xrb.v0(i4, this.J0));
        xrb.F1(r7Var.getBackground(), xrb.v0(i4, this.J0) & 436207615, true);
        if (i == 0) {
            if (qia.J0) {
                r7Var.setContentDescription(xd6.M0(2131745042, null));
                return;
            } else {
                r7Var.setContentDescription(xd6.M0(2131745746, null));
                return;
            }
        }
        r7Var.setContentDescription(xd6.M0(2131754782, null));
    }

    public final void Z0() {
        boolean z;
        O0(this.X1, qia.J0);
        O0(this.Y1, qia.K0);
        boolean z2 = false;
        if (qia.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        O0(this.W1, z);
        if (qia.O0 == 2) {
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
            i = xrb.a7;
        } else {
            i = xrb.h5;
        }
        int v02 = xrb.v0(i, this.J0);
        if (v02 != this.N2) {
            this.N2 = v02;
            t0(v02);
        }
        int v03 = xrb.v0(xrb.Nj, this.J0);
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
            a20Var.setOuterColor(xrb.v0(xrb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            if (!G0(f, 1.0f)) {
                i2 = xrb.Hi;
            } else {
                i2 = xrb.x7;
            }
            int v04 = xrb.v0(i2, this.J0);
            tsa tsaVar = this.P1;
            if (tsaVar != null) {
                tsaVar.a.u(v04);
                Paint paint = tsaVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            xrb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (G0(f, T2[i4])) {
                        i3 = xrb.Hi;
                    } else {
                        i3 = xrb.E8;
                    }
                    int v05 = xrb.v0(i3, this.J0);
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
            int v06 = xrb.v0(xrb.E8, this.J0);
            int v07 = xrb.v0(xrb.F8, this.J0);
            int i5 = xrb.Fi;
            a8Var.e(v06, v07, xrb.v0(i5, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o10Var != null && o10Var.b()) {
                v0 = xrb.p1(0.1f, xrb.v0(i5, this.J0));
            } else {
                v0 = xrb.v0(xrb.i6, this.J0);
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
        a77 messageObject;
        j20 j20Var2;
        a77 messageObject2;
        a77 a77Var;
        int i3 = lq7.h2;
        int i4 = lq7.f2;
        int i5 = lq7.g2;
        p10 p10Var = this.r1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == lq7.e2) {
                a77 a77Var2 = MediaController.z().v0;
                if (a77Var2 != null && a77Var2.I3()) {
                    X0(a77Var2, false);
                    return;
                }
                return;
            } else if (i == lq7.M4) {
                W0(true);
                return;
            } else {
                int i7 = lq7.K0;
                h20 h20Var = this.t1;
                if (i == i7) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h20Var.f();
                    return;
                } else if (i == lq7.L0) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h20Var.f();
                    if (qia.K0) {
                        p10Var.F0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        e76 e76Var = this.s1;
                        e76Var.K0();
                        int M0 = e76Var.M0();
                        if (M0 != -1) {
                            View m = e76Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            e76Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == lq7.Y1) {
                    if (((String) objArr[0]).equals(this.u2)) {
                        b1(false);
                        this.j2 = true;
                        return;
                    }
                    return;
                } else if (i == lq7.X1) {
                    if (((String) objArr[0]).equals(this.u2) && (a77Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.j2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = zc4.H(this.a).u(this.u2, a77Var.b0);
                                }
                                this.i2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            pta ptaVar = this.h2;
                            ptaVar.m.i = f * 1000.0f;
                            ptaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == lq7.W3) {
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
            if (((a77) objArr[0]).T == 0) {
                int childCount = p10Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = p10Var.getChildAt(i8);
                    if ((childAt instanceof j20) && (messageObject2 = (j20Var2 = (j20) childAt).getMessageObject()) != null && (a77.Q4(messageObject2.k) || messageObject2.I3())) {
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
                if ((childAt2 instanceof j20) && (messageObject = (j20Var = (j20) childAt2).getMessageObject()) != null && (a77.Q4(messageObject.k) || messageObject.I3())) {
                    j20Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
                    T0();
                } else if (this.A2 == 1 && this.B2 != -1.0f) {
                    p1 p1Var = this.H2;
                    hl.r(p1Var);
                    this.E2 = 0L;
                    p1Var.run();
                    this.B2 = -1.0f;
                }
            }
        }
        nh2 nh2Var = this.H1;
        if (nh2Var != null) {
            nh2Var.a(go.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        lq7.f(this.a).n(this, lq7.f2);
        lq7.f(this.a).n(this, lq7.g2);
        lq7.f(this.a).n(this, lq7.h2);
        lq7.f(this.a).n(this, lq7.e2);
        lq7.f(this.a).n(this, lq7.Y1);
        lq7.f(this.a).n(this, lq7.X1);
        lq7.f(this.a).n(this, lq7.K0);
        lq7.f(this.a).n(this, lq7.L0);
        lq7.f(this.a).n(this, lq7.W3);
        lq7.e().n(this, lq7.M4);
        yq3.q(this.a).v(this);
        if (S2 == this) {
            S2 = null;
        }
    }

    @Override
    public final int getObserverTag() {
        return this.y2;
    }

    @Override
    public final void h(long j, long j2) {
        this.L1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        k10 k10Var = this.b2;
        if (view != k10Var) {
            return false;
        }
        k10Var.layout(0, 0, k10Var.getMeasuredWidth(), k10Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final boolean j0(View view, int i, int i2) {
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
    public final void q0() {
        boolean z;
        super.q0();
        try {
            if (this.e2 != null && this.U1 != null && this.G1 != null && this.L1 != null) {
                F0();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                if (f <= 0.5f && fn2.h(xrb.v0(xrb.h5, this.J0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.F2) {
                    this.F2 = z;
                    hl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            ed4.g(e3, true);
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
                i = xrb.Hi;
            } else {
                i = xrb.x7;
            }
            int v02 = xrb.v0(i, this.J0);
            tsa tsaVar = this.P1;
            if (tsaVar != null) {
                tsaVar.a.u(v02);
                Paint paint = tsaVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(xrb.f0(v02 & 436207615, 1, hl.M(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            z = (o10Var == null || !o10Var.b()) ? false : false;
            int v03 = xrb.v0(xrb.E8, this.J0);
            int v04 = xrb.v0(xrb.F8, this.J0);
            int i2 = xrb.Fi;
            a8Var.e(v03, v04, xrb.v0(i2, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o10Var != null && o10Var.b()) {
                v0 = xrb.p1(0.1f, xrb.v0(i2, this.J0));
            } else {
                v0 = xrb.v0(xrb.i6, this.J0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.Ij));
        hashSet.add(Integer.valueOf(xrb.Mj));
        hashSet.add(Integer.valueOf(xrb.Lj));
        hashSet.add(Integer.valueOf(xrb.Zd));
        hashSet.add(Integer.valueOf(xrb.ae));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.md));
        hashSet.add(Integer.valueOf(xrb.ld));
        hashSet.add(Integer.valueOf(xrb.af));
        hashSet.add(Integer.valueOf(xrb.Ec));
        hashSet.add(Integer.valueOf(xrb.Ze));
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void M(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
