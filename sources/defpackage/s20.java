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
public final class s20 extends yx0 implements gr7, qr3 {
    public static s20 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final y10 A1;
    public long A2;
    public final j20 B1;
    public boolean B2;
    public final r7 C1;
    public float C2;
    public final gi2 D1;
    public final p1 D2;
    public a8 E1;
    public d20 E2;
    public final z10 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final q76 H1;
    public final f20 H2;
    public final k20 I1;
    public ValueAnimator I2;
    public final ara J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final uta L1;
    public int L2;
    public final v7 M1;
    public int M2;
    public boolean N1;
    public int N2;
    public final a8[] O1;
    public final TextView P1;
    public final r7 Q1;
    public final a8 R1;
    public final a8 S1;
    public final a8 T1;
    public final a8 U1;
    public final ImageView V1;
    public final yj8 W1;
    public final v10 X1;
    public final ne0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final qua d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final h20 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public ag7 l2;
    public boolean m1;
    public ArrayList m2;
    public final a20 n1;
    public z77 n2;
    public final a86 o1;
    public boolean o2;
    public final r20 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final v10 t1;
    public int t2;
    public final o51 u1;
    public final int u2;
    public final o51 v1;
    public final LaunchActivity v2;
    public final nx5 w1;
    public int w2;
    public final i20 x1;
    public float x2;
    public final j20 y1;
    public int y2;
    public final x10 z1;
    public long z2;

    public s20(Activity activity, final vsb vsbVar) {
        super(1, vsbVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        TLRPC.User X1;
        int i2;
        int i3;
        a8[] a8VarArr = new a8[6];
        this.O1 = a8VarArr;
        View[] viewArr = new View[5];
        this.c2 = viewArr;
        this.g2 = true;
        this.h2 = -1;
        this.p2 = Integer.MAX_VALUE;
        this.x2 = -1.0f;
        this.C2 = -1.0f;
        this.D2 = new p1(this, (byte) 5);
        this.H2 = new f20(this);
        this.n = true;
        G();
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            i = z77Var.K1;
            this.a = i;
        } else {
            i = yfc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = sr3.q(i).k();
        kr7.f(this.a).b(this, kr7.f2);
        kr7.f(this.a).b(this, kr7.g2);
        kr7.f(this.a).b(this, kr7.h2);
        kr7.f(this.a).b(this, kr7.e2);
        kr7.f(this.a).b(this, kr7.Y1);
        kr7.f(this.a).b(this, kr7.X1);
        kr7.f(this.a).b(this, kr7.K0);
        kr7.f(this.a).b(this, kr7.L0);
        kr7.f(this.a).b(this, kr7.W3);
        kr7.e().b(this, kr7.M4);
        g20 g20Var = new g20(this, activity);
        this.b = g20Var;
        g20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        h20 h20Var = new h20(this, activity, vsbVar, (byte) 0);
        this.i1 = h20Var;
        h20Var.setBackgroundColor(0);
        h20Var.setBackButtonImage(2131231246);
        int i5 = zsb.Fj;
        xtb.l(h20Var, 1, i5, vsbVar);
        xtb.l(h20Var, 3, zsb.Ej, vsbVar);
        xtb.l(h20Var, 5, i5, vsbVar);
        xtb.l(h20Var, 6, zsb.Gj, vsbVar);
        h20Var.setOccupyStatusBar(true);
        r6 x = h20Var.x();
        x.setLayoutParams(rxe.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        xtb.h(zsb.h5, vsbVar, view);
        h20Var.addView(view, 0, rxe.e(-1, -1, 119));
        view.setAlpha(0.0f);
        h20Var.setAlpha(0.0f);
        h20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        xtb.h(zsb.V5, vsbVar, view3);
        v10 v10Var = new v10(this, activity, (byte) 2);
        this.t1 = v10Var;
        i20 i20Var = new i20(this, activity);
        this.x1 = i20Var;
        v10Var.addView(i20Var, rxe.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        j20 j20Var = new j20(this, activity, activity, (byte) 0);
        this.y1 = j20Var;
        v10Var.addView(j20Var, rxe.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        j20 j20Var2 = new j20(this, activity, activity, (byte) 1);
        this.B1 = j20Var2;
        v10Var.addView(j20Var2, rxe.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        k20 k20Var = new k20(this, activity, vsbVar);
        this.I1 = k20Var;
        k20Var.setLineWidth(4);
        k20Var.setDelegate(new qr9(this, (byte) 7));
        k20Var.setReportChanges(true);
        v10Var.addView(k20Var, rxe.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        qua quaVar = new qua(new vm4(0.0f));
        rua ruaVar = new rua();
        ruaVar.b(750.0f);
        ruaVar.a(1.0f);
        quaVar.m = ruaVar;
        quaVar.b(new s10(this, (byte) 0));
        this.d2 = quaVar;
        q76 q76Var = new q76(activity);
        this.H1 = q76Var;
        q76Var.setVisibility(4);
        xtb.h(zsb.Kj, vsbVar, q76Var);
        q76Var.setProgressColor(zsb.v0(zsb.Mj, this.H0));
        v10Var.addView(q76Var, rxe.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        ara araVar = new ara(activity);
        this.J1 = araVar;
        araVar.setTextSize(12);
        araVar.l("0:00", false);
        int i6 = zsb.Jj;
        xtb.W(araVar, i6, vsbVar);
        araVar.setImportantForAccessibility(2);
        v10Var.addView(araVar, rxe.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        xtb.X(textView, i6, vsbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        v10Var.addView(textView, rxe.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, zsb.v0(i6, this.H0), false, vsbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-gl.M(224.0f));
        r7Var.setContentDescription(ue6.M0(2131754800, null));
        r7Var.setDelegate(new f10(this, (byte) 0));
        uta utaVar = new uta();
        this.L1 = utaVar;
        r7Var.setIcon(utaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), vsbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new g10(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232381, ue6.M0(2131744915, null));
        a8VarArr[1] = r7Var.e(1, 2131232380, ue6.M0(2131744916, null));
        a8VarArr[2] = r7Var.e(2, 2131232379, ue6.M0(2131744917, null));
        a8VarArr[3] = r7Var.e(3, 2131232378, ue6.M0(2131744919, null));
        a8VarArr[4] = r7Var.e(4, 2131232383, ue6.M0(2131744913, null));
        a8VarArr[5] = r7Var.e(5, 2131232382, ue6.M0(2131744914, null));
        if (gl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(gl.M(8.0f));
        r7Var.setAdditionalYOffset(-gl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        v10Var.addView(r7Var, rxe.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, vsbVar, (byte) 1));
        Q0(false);
        v10 v10Var2 = new v10(this, activity, (byte) 0);
        v10Var.addView(v10Var2, rxe.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, vsbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-gl.M(166.0f));
        int i7 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i7, this.H0), 1, gl.M(18.0f));
        ttb M = xtb.M(i7);
        r7Var2.setBackground(f0);
        xtb.j(r7Var2, f0, null, M, vsbVar);
        v10Var2.addView(r7Var2, rxe.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                s20 s20Var = this.b;
                switch (b) {
                    case 0:
                        s20Var.T0();
                        s20Var.Q1.U(null, null);
                        return;
                    default:
                        z10 z10Var = s20Var.F1;
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null) {
                            boolean z3 = true;
                            hx5 J = hx5.J(s20Var.c, s20Var.H0, view4, true);
                            hx5 y0 = s20Var.y0(J, z77Var2);
                            if (!s20Var.D0()) {
                                J.l(2131232398, ue6.M0(2131753901, null), new m10(J, y0, (byte) 0), !s20Var.o2);
                                if (!s20Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, ue6.M0(2131750539, null), new n10(s20Var, J, (byte) 0), !s20Var.o2);
                            J.l(2131232373, ue6.M0(2131745179, null), new n10(s20Var, J, (byte) 1), !s20Var.o2);
                            if (z77Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, ue6.M0(2131745062, null), new n10(s20Var, J, (byte) 2), z3);
                            if (s20Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                s20Var.E1 = a8Var;
                                a8Var.j(ue6.M0(2131743236, null), 2131231919, null);
                                s20Var.E1.setOnClickListener(new t(s20Var, J, (byte) 20));
                                gl.C2(z10Var);
                                s20Var.E1.addView(z10Var, 0, rxe.c(-1.0f, -1));
                                s20Var.updateColors();
                            }
                            J.m(2131232116, new n10(s20Var, J, (byte) 3), ue6.M0(2131746364, null), s20Var.D0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = r7Var2.e(3, 2131232575, ue6.M0(2131745992, null));
        this.S1 = r7Var2.e(4, 2131232574, ue6.M0(2131745995, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.T1 = r7Var2.e(2, 2131232576, ue6.M0(2131745042, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.U1 = r7Var2.e(1, 2131232570, ue6.M0(2131745746, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new f10(this, (byte) 1));
        int i8 = zsb.Nj;
        int v0 = zsb.v0(i8, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        x10 x10Var = new x10(this, activity, scaledTouchSlop);
        this.z1 = x10Var;
        viewArr[1] = x10Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        x10Var.setScaleType(scaleType);
        x10Var.f(2131624139, 20, 20, null);
        x10Var.h(v0, "Triangle 3");
        x10Var.h(v0, "Triangle 4");
        x10Var.h(v0, "Rectangle 4");
        rf0 f02 = zsb.f0(zsb.v0(i7, this.H0), 1, gl.M(22.0f));
        ttb M2 = xtb.M(i7);
        x10Var.setBackground(f02);
        xtb.j(x10Var, f02, null, M2, vsbVar);
        v10Var2.addView(x10Var, rxe.e(48, 48, 51));
        x10Var.setContentDescription(ue6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        yj8 yj8Var = new yj8(28);
        this.W1 = yj8Var;
        imageView.setImageDrawable(yj8Var);
        yj8Var.a(!MediaController.z().G(), false);
        xtb.s(imageView, i8, vsbVar, PorterDuff.Mode.MULTIPLY);
        rf0 f03 = zsb.f0(zsb.v0(i7, this.H0), 1, gl.M(24.0f));
        ttb M3 = xtb.M(i7);
        imageView.setBackground(f03);
        xtb.j(imageView, f03, null, M3, vsbVar);
        v10Var2.addView(imageView, rxe.e(48, 48, 51));
        imageView.setOnClickListener(new i10((byte) 0));
        y10 y10Var = new y10(this, activity, scaledTouchSlop);
        this.A1 = y10Var;
        viewArr[3] = y10Var;
        y10Var.setScaleType(scaleType);
        y10Var.f(2131624139, 20, 20, null);
        y10Var.h(v0, "Triangle 3");
        y10Var.h(v0, "Triangle 4");
        y10Var.h(v0, "Rectangle 4");
        y10Var.setRotation(180.0f);
        rf0 f04 = zsb.f0(zsb.v0(i7, this.H0), 1, gl.M(22.0f));
        ttb M4 = xtb.M(i7);
        y10Var.setBackground(f04);
        xtb.j(y10Var, f04, null, M4, vsbVar);
        v10Var2.addView(y10Var, rxe.e(48, 48, 51));
        y10Var.setContentDescription(ue6.M0(2131747973, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, vsbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        gi2 gi2Var = new gi2(activity, 2131231250, vsbVar);
        this.D1 = gi2Var;
        r7Var3.setIcon(gi2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-gl.M(197.0f));
        rf0 f05 = zsb.f0(zsb.v0(i7, this.H0), 1, gl.M(18.0f));
        ttb M5 = xtb.M(i7);
        r7Var3.setBackground(f05);
        xtb.j(r7Var3, f05, null, M5, vsbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final s20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                s20 s20Var = this.b;
                switch (b) {
                    case 0:
                        s20Var.T0();
                        s20Var.Q1.U(null, null);
                        return;
                    default:
                        z10 z10Var = s20Var.F1;
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null) {
                            boolean z3 = true;
                            hx5 J = hx5.J(s20Var.c, s20Var.H0, view4, true);
                            hx5 y0 = s20Var.y0(J, z77Var2);
                            if (!s20Var.D0()) {
                                J.l(2131232398, ue6.M0(2131753901, null), new m10(J, y0, (byte) 0), !s20Var.o2);
                                if (!s20Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, ue6.M0(2131750539, null), new n10(s20Var, J, (byte) 0), !s20Var.o2);
                            J.l(2131232373, ue6.M0(2131745179, null), new n10(s20Var, J, (byte) 1), !s20Var.o2);
                            if (z77Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, ue6.M0(2131745062, null), new n10(s20Var, J, (byte) 2), z3);
                            if (s20Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                s20Var.E1 = a8Var;
                                a8Var.j(ue6.M0(2131743236, null), 2131231919, null);
                                s20Var.E1.setOnClickListener(new t(s20Var, J, (byte) 20));
                                gl.C2(z10Var);
                                s20Var.E1.addView(z10Var, 0, rxe.c(-1.0f, -1));
                                s20Var.updateColors();
                            }
                            J.m(2131232116, new n10(s20Var, J, (byte) 3), ue6.M0(2131746364, null), s20Var.D0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        v10Var2.addView(r7Var3, rxe.e(48, 48, 51));
        z10 z10Var = new z10(this, activity, (byte) 0);
        this.F1 = z10Var;
        this.G1 = true;
        try {
            z10Var.setRouteSelector(wd1.c(activity).a());
        } catch (Exception e) {
            zd4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        gi2 gi2Var2 = this.D1;
        if (gi2Var2 != null) {
            gi2Var2.a(fo.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new f10(this, (byte) 2));
        this.C1.setContentDescription(ue6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, rxe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        xtb.s(imageView2, zsb.W5, vsbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, rxe.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = zsb.X5;
        xtb.X(textView2, i10, vsbVar);
        textView2.setGravity(17);
        textView2.setText(ue6.M0(2131747966, null));
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView2, rxe.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        xtb.X(textView3, i10, vsbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView3, rxe.t(-2, -2, 17, 0, 6, 0, 0));
        a20 a20Var = new a20(this, activity);
        this.n1 = a20Var;
        a20Var.setClipToPadding(false);
        getContext();
        a86 a86Var = new a86(1, false);
        this.o1 = a86Var;
        a20Var.setLayoutManager(a86Var);
        a20Var.setHorizontalScrollBarEnabled(false);
        a20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(a20Var, rxe.e(-1, -1, 51));
        r20 r20Var = new r20(this, activity);
        this.p1 = r20Var;
        a20Var.setAdapter(r20Var);
        xtb.l(a20Var, 21, zsb.A5, vsbVar);
        a20Var.setOnItemClickListener(new m5((byte) 1));
        a20Var.setOnItemLongClickListener(new f10(this, (byte) 3));
        a20Var.setOnScrollListener(new y(this, (byte) 5));
        o51 o51Var = new o51(vsbVar, activity, true);
        o51Var.setRoundRadius(24);
        this.u1 = o51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new zn2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131753910, null));
        o51Var.setText(spannableStringBuilder);
        o51Var.setOnClickListener(new View.OnClickListener(this) {
            public final s20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                vsb vsbVar2 = vsbVar;
                s20 s20Var = this.b;
                switch (b) {
                    case 0:
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var2, true, new jc((byte) 10), false);
                            s20Var.J0(true);
                            et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, vsbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        z77 z77Var3 = MediaController.z().v0;
                        if (z77Var3 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var3, false, new jc((byte) 10), false);
                            s20Var.J0(false);
                            et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, vsbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(o51Var, rxe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        o51 o51Var2 = new o51(vsbVar, activity, true);
        o51Var2.setRoundRadius(24);
        o51Var2.e();
        this.v1 = o51Var2;
        o51Var2.setText(ue6.M0(2131753902, null));
        o51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s20 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                vsb vsbVar2 = vsbVar;
                s20 s20Var = this.b;
                switch (b) {
                    case 0:
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var2, true, new jc((byte) 10), false);
                            s20Var.J0(true);
                            et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, vsbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        z77 z77Var3 = MediaController.z().v0;
                        if (z77Var3 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var3, false, new jc((byte) 10), false);
                            s20Var.J0(false);
                            et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, vsbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(o51Var2, rxe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ag7 ag7Var = MediaController.z().R0;
        this.l2 = ag7Var;
        if (ag7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.z().S0;
        if (D0()) {
            r6Var = x;
            this.Z1 = r6Var.a(8, 2131232050);
        } else {
            r6Var = x;
        }
        r7 a = r6Var.a(0, 2131232505);
        a.N();
        a.I = new b20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(ue6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ue6.M0(2131745556, null));
        int i11 = zsb.Fj;
        xtb.X(searchField, i11, vsbVar);
        xtb.D(searchField, zsb.Jj, vsbVar);
        xtb.l(searchField, 30, i11, vsbVar);
        if (z) {
            a20Var.x1();
            o0(zsb.v0(zsb.a7, vsbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            f20 f20Var = this.H2;
            h20 h20Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            f20Var.getClass();
            f20Var.a(h20Var2, valueOf);
        }
        if (this.m2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        r20Var.h = z2;
        if (z2) {
            a20Var.setVisibility(0);
            a20Var.setTranslationY(0.0f);
        } else {
            a20Var.setVisibility(8);
            a20Var.setTranslationY(gl.q.y);
        }
        r20Var.f();
        this.i1.setTitle(ue6.M0(2131753937, null));
        ag7 ag7Var2 = this.l2;
        if (ag7Var2 != null) {
            int i12 = (ag7Var2.b > yfc.h(this.a).e() ? 1 : (ag7Var2.b == yfc.h(this.a).e() ? 0 : -1));
            h20 h20Var3 = this.i1;
            if (i12 == 0) {
                h20Var3.setTitle(ue6.M0(2131746362, null));
            } else {
                h20Var3.setTitle(ue6.a0(null, null, 2131746363, bh3.s(this.l2.b)));
            }
        } else if (z77Var != null && MediaController.z().D0 == null) {
            long B0 = z77.B0(z77Var.k);
            boolean B = bh3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = fg7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = fg7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(pw2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == yfc.h(i13).e()) {
                int i14 = (z77Var.P1() > 2666000L ? 1 : (z77Var.P1() == 2666000L ? 0 : -1));
                h20 h20Var4 = this.i1;
                if (i14 == 0) {
                    h20Var4.setTitle(ue6.M0(2131754237, null));
                } else {
                    h20Var4.setTitle(ue6.M0(2131745621, null));
                }
            } else {
                boolean D = bh3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = fg7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(pw2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = fg7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            o51Var.setVisibility(8);
            o51Var2.setVisibility(8);
            nx5 nx5Var = new nx5(new c20(this, (byte) 0));
            this.w1 = nx5Var;
            nx5Var.h(a20Var);
        }
        ViewGroup viewGroup2 = this.b;
        v10 v10Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(v10Var3, rxe.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = gl.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = gl.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, rxe.c(3.0f, -1));
        this.b.addView(this.i1);
        v10 v10Var4 = new v10(this, activity, (byte) 1);
        this.X1 = v10Var4;
        v10Var4.setAlpha(0.0f);
        v10Var4.setVisibility(4);
        this.c.addView(v10Var4);
        ne0 ne0Var = new ne0(activity);
        this.Y1 = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setRoundRadius(gl.M(8.0f));
        ne0Var.setScaleX(0.9f);
        ne0Var.setScaleY(0.9f);
        v10Var4.addView(ne0Var, rxe.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && r20Var.b() == 0) {
            i9 = 0;
        }
        linearLayout.setVisibility(i9);
        O0();
    }

    public static boolean A0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static iq5 C0(z77 z77Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = z77Var.F0();
        if (F0 != null) {
            photoSize = ud4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return iq5.c(photoSize, F0);
        }
        String u0 = z77Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return iq5.g(u0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void B0(z77 z77Var) {
        ArrayList u;
        TLRPC.TL_document tL_document;
        int i = yfc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        yk3 yk3Var = new yk3(j);
        if (z77Var.e1() < 0) {
            if (!(z77Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) z77Var.F0();
            u = null;
        } else {
            u = nf4.u(z77Var);
            tL_document = null;
        }
        yk3Var.E2 = new nt(this, u, tL_document, z77Var, (byte) 1);
        launchActivity.t0(yk3Var);
        dismiss();
    }

    public final boolean D0() {
        ag7 ag7Var = this.l2;
        if (ag7Var != null && ag7Var.b == yfc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(z77Var);
            } else if (i == 2) {
                K0(z77Var);
            } else if (i == 4) {
                int i2 = yfc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = z77.B0(z77Var.k);
                if (bh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (bh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", z77Var.e1());
                kr7.f(this.a).k(kr7.s, new Object[0]);
                launchActivity.u0(new ov1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(z77Var);
            } else if (i == 6) {
                ni2.u().N(MediaController.z().x());
                this.F1.performClick();
            } else if (i == 7) {
                G0(z77Var, false, new j10(this, z77Var, (byte) 0), false);
            } else if (i == 8) {
                i6a i6aVar = new i6a(getContext(), true, null, new l10(this, (byte) 0), null);
                i6aVar.Y1 = true;
                i6aVar.Q1 = false;
                i6aVar.f2.O(true);
                i6aVar.show();
            }
        }
    }

    public final void F0(z77 z77Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || r11.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = ud4.C(z77Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = z77Var.S0();
        }
        String str2 = C;
        String str3 = z77Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !pp1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            ud4.H(this.a);
            str3 = ud4.O(z77Var.k, false, true).toString();
        }
        if (z77Var.F0() != null) {
            str = z77Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.g0(str5, this.v2, 3, str2, str4, new l10(this, (byte) 1));
    }

    public final void G0(z77 z77Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = z77Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new p10(this, z2, z77Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.H0(boolean):boolean");
    }

    public final void I0(a8 a8Var, boolean z) {
        if (z) {
            int i = zsb.Oj;
            a8Var.setTextColor(zsb.v0(i, this.H0));
            a8Var.setIconColor(zsb.v0(i, this.H0));
            return;
        }
        int i2 = zsb.E8;
        a8Var.setTextColor(zsb.v0(i2, this.H0));
        a8Var.setIconColor(zsb.v0(i2, this.H0));
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        o51 o51Var = this.v1;
        o51 o51Var2 = this.u1;
        if (!D0 && !this.o2) {
            o51Var2.setVisibility(0);
            o51Var.setVisibility(0);
            ViewPropertyAnimator animate = o51Var2.animate();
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new Runnable(this) {
                public final s20 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    s20 s20Var = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var3 = s20Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            o51Var3.setVisibility(i);
                            return;
                        default:
                            o51 o51Var4 = s20Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            o51Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = o51Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) {
                public final s20 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    s20 s20Var = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var3 = s20Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            o51Var3.setVisibility(i);
                            return;
                        default:
                            o51 o51Var4 = s20Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            o51Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        o51Var2.setVisibility(8);
        o51Var.setVisibility(8);
    }

    public final void K0(defpackage.z77 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.K0(z77):void");
    }

    @Override
    public final int L() {
        v10 v10Var = this.t1;
        if (v10Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return v10Var.getMeasuredHeight() + this.r0;
        }
        int M = gl.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = gl.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + gl.m);
    }

    public final void L0(boolean z, boolean z2) {
        ne0 ne0Var = this.Y1;
        v10 v10Var = this.X1;
        if (z) {
            if (v10Var.getVisibility() != 0 && !this.b2) {
                v10Var.setTag(1);
                i20 i20Var = this.x1;
                ne0Var.setImageBitmap(i20Var.a[i20Var.b ? 1 : 0].getImageReceiver().n());
                this.b2 = true;
                cz9.d(new g10(this, (byte) 1));
                v10Var.setVisibility(0);
                v10Var.animate().alpha(1.0f).setDuration(180L).setListener(new e20(this, (byte) 0)).start();
                ne0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (v10Var.getVisibility() != 0) {
        } else {
            v10Var.setTag(null);
            if (z2) {
                this.b2 = true;
                v10Var.animate().alpha(0.0f).setDuration(180L).setListener(new e20(this, (byte) 1)).start();
                ne0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            v10Var.setAlpha(0.0f);
            v10Var.setVisibility(4);
            ne0Var.setImageBitmap(null);
            ne0Var.setScaleX(0.9f);
            ne0Var.setScaleY(0.9f);
        }
    }

    public final void M0(t20 t20Var, z77 z77Var) {
        boolean z;
        hx5 J = hx5.J(this.c, this.H0, t20Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232173, ue6.M0(2131750539, null), new o10(this, J, z77Var, (byte) 3), !this.o2);
            J.l(2131232373, ue6.M0(2131745179, null), new o10(this, J, z77Var, (byte) 4), !this.o2);
            J.b(2131232116, ue6.M0(2131751555, null), new o10(this, z77Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, ue6.M0(2131753901, null), new m10(J, y0(J, z77Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, ue6.M0(2131750539, null), new o10(this, J, z77Var, (byte) 6), !this.o2);
            J.l(2131232371, ue6.M0(2131745179, null), new o10(this, J, z77Var, (byte) 7), !this.o2);
            if (z77Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, ue6.M0(2131745062, null), new j10(this, z77Var, (byte) 1), z);
        }
        if (ue6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.z().v0.b0;
            p1 p1Var = this.D2;
            gl.r(p1Var);
            gl.d3(p1Var);
        }
    }

    public final void O0() {
        int i;
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.t1.getVisibility() == 0) {
            i = gl.M(150.0f);
        } else {
            i = -gl.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 0);
        int i = zsb.Fj;
        arrayList.add(new ztb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        int i2 = zsb.Jj;
        arrayList.add(new ztb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (ytb) null, zsb.h5));
        arrayList.add(new ztb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Mj));
        int i3 = zsb.w7;
        r7 r7Var = this.K1;
        arrayList.add(new ztb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.x7));
        int i4 = zsb.Nj;
        r7 r7Var2 = this.Q1;
        arrayList.add(new ztb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i4));
        arrayList.add(new ztb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Oj));
        int i5 = zsb.E8;
        arrayList.add(new ztb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i5));
        int i6 = zsb.G8;
        arrayList.add(new ztb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new ztb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i4));
        arrayList.add(new ztb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i5));
        arrayList.add(new ztb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i6));
        x10 x10Var = this.z1;
        arrayList.add(new ztb(x10Var, new o69[]{x10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new ztb(x10Var, new o69[]{x10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new ztb(x10Var, new o69[]{x10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = zsb.i6;
        arrayList.add(new ztb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i7));
        arrayList.add(new ztb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i7));
        y10 y10Var = this.A1;
        arrayList.add(new ztb(y10Var, new o69[]{y10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new ztb(y10Var, new o69[]{y10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new ztb(y10Var, new o69[]{y10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new ztb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i7));
        int i8 = zsb.X5;
        arrayList.add(new ztb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i8));
        arrayList.add(new ztb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i8));
        arrayList.add(new ztb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.c7));
        arrayList.add(new ztb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h6));
        j20 j20Var = this.y1;
        arrayList.add(new ztb(j20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(j20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        j20 j20Var2 = this.B1;
        arrayList.add(new ztb(j20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(j20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.zj));
        return arrayList;
    }

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.P0():void");
    }

    public final void Q0(boolean z) {
        if (this.K1 != null) {
            float f = MediaController.z().r0;
            this.L1.b(z, f);
            this.M1.e(z, f);
            updateColors();
            boolean z2 = this.N1;
            int i = 0;
            this.N1 = false;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i < a8VarArr.length) {
                    if (!z2 && A0(f, P2[i])) {
                        a8 a8Var = a8VarArr[i];
                        int i2 = zsb.Hi;
                        a8Var.d(zsb.v0(i2, this.H0), zsb.v0(i2, this.H0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = zsb.E8;
                        a8Var2.d(zsb.v0(i3, this.H0), zsb.v0(i3, this.H0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean R(float f, float f2) {
        int i;
        FrameLayout frameLayout = this.E;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.E.getChildAt(0);
            if (f2 >= childAt.getY() + this.E.getY()) {
                if (f2 <= childAt.getY() + this.E.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.E.getX()) {
                        if (f <= childAt.getX() + this.E.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.q0;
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

    public final void R0(defpackage.z77 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.R0(z77, boolean):void");
    }

    public final void S0() {
        int i = sja.O0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232575);
                int i2 = zsb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(zsb.v0(i2, this.H0));
                zsb.F1(r7Var.getBackground(), zsb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(ue6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (sja.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232576);
            } else {
                r7Var.setIcon(2131232573);
            }
        } else if (sja.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232570);
            } else {
                r7Var.setIcon(2131232572);
            }
        } else {
            r7Var.setIcon(2131232574);
        }
        if (i == 0 && !sja.J0 && !sja.K0) {
            int i3 = zsb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(zsb.v0(i3, this.H0));
            zsb.F1(r7Var.getBackground(), zsb.v0(zsb.i6, this.H0), true);
            r7Var.setContentDescription(ue6.M0(2131754781, null));
            return;
        }
        int i4 = zsb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(zsb.v0(i4, this.H0));
        zsb.F1(r7Var.getBackground(), zsb.v0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (sja.J0) {
                r7Var.setContentDescription(ue6.M0(2131745042, null));
                return;
            } else {
                r7Var.setContentDescription(ue6.M0(2131745746, null));
                return;
            }
        }
        r7Var.setContentDescription(ue6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, sja.J0);
        I0(this.U1, sja.K0);
        boolean z2 = false;
        if (sja.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (sja.O0 == 2) {
            z2 = true;
        }
        I0(this.R1, z2);
    }

    public final void U0() {
        int i;
        int v0;
        int i2;
        int i3;
        if (this.j2) {
            i = zsb.a7;
        } else {
            i = zsb.h5;
        }
        int v02 = zsb.v0(i, this.H0);
        if (v02 != this.J2) {
            this.J2 = v02;
            o0(v02);
        }
        int v03 = zsb.v0(zsb.Nj, this.H0);
        x10 x10Var = this.z1;
        if (x10Var != null) {
            x10Var.h(v03, "Triangle 3");
            x10Var.h(v03, "Triangle 4");
            x10Var.h(v03, "Rectangle 4");
        }
        y10 y10Var = this.A1;
        if (y10Var != null) {
            y10Var.h(v03, "Triangle 3");
            y10Var.h(v03, "Triangle 4");
            y10Var.h(v03, "Rectangle 4");
        }
        k20 k20Var = this.I1;
        if (k20Var != null) {
            k20Var.setOuterColor(zsb.v0(zsb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            if (!A0(f, 1.0f)) {
                i2 = zsb.Hi;
            } else {
                i2 = zsb.x7;
            }
            int v04 = zsb.v0(i2, this.H0);
            uta utaVar = this.L1;
            if (utaVar != null) {
                utaVar.a.u(v04);
                Paint paint = utaVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            zsb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = zsb.Hi;
                    } else {
                        i3 = zsb.E8;
                    }
                    int v05 = zsb.v0(i3, this.H0);
                    a8VarArr[i4].d(v05, v05);
                }
                i4++;
            }
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            z10 z10Var = this.F1;
            if (z10Var != null && z10Var.b()) {
                z = true;
            }
            int v06 = zsb.v0(zsb.E8, this.H0);
            int v07 = zsb.v0(zsb.F8, this.H0);
            int i5 = zsb.Fi;
            a8Var.e(v06, v07, zsb.v0(i5, this.H0), z);
            a8 a8Var2 = this.E1;
            if (z10Var != null && z10Var.b()) {
                v0 = zsb.p1(0.1f, zsb.v0(i5, this.H0));
            } else {
                v0 = zsb.v0(zsb.i6, this.H0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.V0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        v10 v10Var = this.X1;
        if (view != v10Var) {
            return false;
        }
        v10Var.layout(0, 0, v10Var.getMeasuredWidth(), v10Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        t20 t20Var;
        z77 messageObject;
        t20 t20Var2;
        z77 messageObject2;
        z77 z77Var;
        int i3 = kr7.h2;
        int i4 = kr7.f2;
        int i5 = kr7.g2;
        a20 a20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == kr7.e2) {
                z77 z77Var2 = MediaController.z().v0;
                if (z77Var2 != null && z77Var2.I3()) {
                    R0(z77Var2, false);
                    return;
                }
                return;
            } else if (i == kr7.M4) {
                Q0(true);
                return;
            } else {
                int i7 = kr7.K0;
                r20 r20Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    r20Var.f();
                    return;
                } else if (i == kr7.L0) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    r20Var.f();
                    if (sja.K0) {
                        a20Var.G0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        a86 a86Var = this.o1;
                        a86Var.K0();
                        int M0 = a86Var.M0();
                        if (M0 != -1) {
                            View m = a86Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            a86Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == kr7.Y1) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == kr7.X1) {
                    if (((String) objArr[0]).equals(this.q2) && (z77Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = ud4.H(this.a).u(this.q2, z77Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            qua quaVar = this.d2;
                            quaVar.m.i = f * 1000.0f;
                            quaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == kr7.W3) {
                    V0(false);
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
        V0(z);
        if (i != i4 && i != i5) {
            if (((z77) objArr[0]).T == 0) {
                int childCount = a20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = a20Var.getChildAt(i8);
                    if ((childAt instanceof t20) && (messageObject2 = (t20Var2 = (t20) childAt).getMessageObject()) != null && (z77.Q4(messageObject2.k) || messageObject2.I3())) {
                        t20Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = a20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = a20Var.getChildAt(i9);
                if ((childAt2 instanceof t20) && (messageObject = (t20Var = (t20) childAt2).getMessageObject()) != null && (z77.Q4(messageObject.k) || messageObject.I3())) {
                    t20Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
                    N0();
                } else if (this.w2 == 1 && this.x2 != -1.0f) {
                    p1 p1Var = this.D2;
                    gl.r(p1Var);
                    this.A2 = 0L;
                    p1Var.run();
                    this.x2 = -1.0f;
                }
            }
        }
        gi2 gi2Var = this.D1;
        if (gi2Var != null) {
            gi2Var.a(fo.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        kr7.f(this.a).n(this, kr7.f2);
        kr7.f(this.a).n(this, kr7.g2);
        kr7.f(this.a).n(this, kr7.h2);
        kr7.f(this.a).n(this, kr7.e2);
        kr7.f(this.a).n(this, kr7.Y1);
        kr7.f(this.a).n(this, kr7.X1);
        kr7.f(this.a).n(this, kr7.K0);
        kr7.f(this.a).n(this, kr7.L0);
        kr7.f(this.a).n(this, kr7.W3);
        kr7.e().n(this, kr7.M4);
        sr3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        v10 v10Var = this.X1;
        if (view == v10Var) {
            px0 px0Var = this.c;
            v10Var.measure(View.MeasureSpec.makeMeasureSpec(px0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(px0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.u2;
    }

    @Override
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void l0() {
        boolean z;
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && yn2.h(zsb.v0(zsb.h5, this.H0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.B2) {
                    this.B2 = z;
                    gl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        h20 h20Var = this.i1;
        if (h20Var != null && h20Var.o0) {
            h20Var.r(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        int v0;
        int i;
        boolean z = true;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            if (!A0(MediaController.z().r0, 1.0f)) {
                i = zsb.Hi;
            } else {
                i = zsb.x7;
            }
            int v02 = zsb.v0(i, this.H0);
            uta utaVar = this.L1;
            if (utaVar != null) {
                utaVar.a.u(v02);
                Paint paint = utaVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(zsb.f0(v02 & 436207615, 1, gl.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            z10 z10Var = this.F1;
            z = (z10Var == null || !z10Var.b()) ? false : false;
            int v03 = zsb.v0(zsb.E8, this.H0);
            int v04 = zsb.v0(zsb.F8, this.H0);
            int i2 = zsb.Fi;
            a8Var.e(v03, v04, zsb.v0(i2, this.H0), z);
            a8 a8Var2 = this.E1;
            if (z10Var != null && z10Var.b()) {
                v0 = zsb.p1(0.1f, zsb.v0(i2, this.H0));
            } else {
                v0 = zsb.v0(zsb.i6, this.H0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.Ij));
        hashSet.add(Integer.valueOf(zsb.Mj));
        hashSet.add(Integer.valueOf(zsb.Lj));
        hashSet.add(Integer.valueOf(zsb.Zd));
        hashSet.add(Integer.valueOf(zsb.ae));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.md));
        hashSet.add(Integer.valueOf(zsb.ld));
        hashSet.add(Integer.valueOf(zsb.af));
        hashSet.add(Integer.valueOf(zsb.Ec));
        hashSet.add(Integer.valueOf(zsb.Ze));
    }

    public final hx5 y0(hx5 hx5Var, z77 z77Var) {
        long j;
        zf7 G1 = fg7.s1(this.a).G1();
        TLRPC.Document F0 = z77Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        hx5 M = hx5Var.M();
        M.b(2131231246, ue6.M0(2131753741, null), new jo1(hx5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, ue6.M0(2131753898, null), new o10(this, z77Var, hx5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, ue6.M0(2131753895, null), new o10(this, z77Var, hx5Var, (byte) 1), false);
        M.b(2131231796, ue6.M0(2131753899, null), new o10(this, z77Var, hx5Var, (byte) 2), false);
        M.k();
        M.p(12, gl.M(200.0f), ue6.M0(2131753900, null));
        return M;
    }

    public final void z0() {
        r7 r7Var = this.Q1;
        int v0 = zsb.v0(((Integer) r7Var.getTag()).intValue(), this.H0);
        int v02 = zsb.v0(zsb.Nj, this.H0);
        int v03 = zsb.v0(zsb.i6, this.H0);
        if (!this.K2 || v0 != this.L2) {
            this.L2 = v0;
            r7Var.setIconColor(v0);
        }
        boolean z = this.K2;
        r7 r7Var2 = this.C1;
        if (!z || v02 != this.M2) {
            this.M2 = v02;
            r7Var2.setIconColor(v02);
        }
        if (!this.K2 || v03 != this.N2) {
            this.N2 = v03;
            zsb.F1(r7Var.getBackground(), v03, true);
            zsb.F1(r7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(zsb.v0(zsb.Mj, this.H0));
        T0();
        int i = zsb.G8;
        r7Var.I(zsb.v0(i, this.H0));
        int i2 = zsb.E8;
        r7Var2.O(zsb.v0(i2, this.H0), false);
        r7Var2.O(zsb.v0(i2, this.H0), true);
        r7Var2.I(zsb.v0(i, this.H0));
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void N(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
