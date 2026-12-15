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
public final class p30 extends vy0 implements qv7, jt3 {
    public static p30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final v20 A1;
    public long A2;
    public final g30 B1;
    public boolean B2;
    public final t7 C1;
    public float C2;
    public final oj2 D1;
    public final p1 D2;
    public c8 E1;
    public a30 E2;
    public final w20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final gb6 H1;
    public final c30 H2;
    public final h30 I1;
    public ValueAnimator I2;
    public final yva J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final rya L1;
    public int L2;
    public final x7 M1;
    public int M2;
    public boolean N1;
    public int N2;
    public final c8[] O1;
    public final TextView P1;
    public final t7 Q1;
    public final c8 R1;
    public final c8 S1;
    public final c8 T1;
    public final c8 U1;
    public final ImageView V1;
    public final jo8 W1;
    public final s20 X1;
    public final mf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final pza d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final e30 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public jj7 l2;
    public boolean m1;
    public ArrayList m2;
    public final x20 n1;
    public db7 n2;
    public final qb6 o1;
    public boolean o2;
    public final o30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final s20 t1;
    public int t2;
    public final o61 u1;
    public final int u2;
    public final o61 v1;
    public final LaunchActivity v2;
    public final b16 w1;
    public int w2;
    public final f30 x1;
    public float x2;
    public final g30 y1;
    public int y2;
    public final u20 z1;
    public long z2;

    public p30(Activity activity, final cyb cybVar) {
        super(1, cybVar, (Context) activity, true);
        int i;
        boolean z;
        s6 s6Var;
        boolean z2;
        TLRPC.User X1;
        int i2;
        int i3;
        c8[] c8VarArr = new c8[6];
        this.O1 = c8VarArr;
        View[] viewArr = new View[5];
        this.c2 = viewArr;
        this.g2 = true;
        this.h2 = -1;
        this.p2 = Integer.MAX_VALUE;
        this.x2 = -1.0f;
        this.C2 = -1.0f;
        this.D2 = new p1(this, (byte) 5);
        this.H2 = new c30(this);
        this.n = true;
        G();
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null) {
            i = db7Var.K1;
            this.a = i;
        } else {
            i = ilc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = lt3.q(i).k();
        uv7.f(this.a).b(this, uv7.h2);
        uv7.f(this.a).b(this, uv7.i2);
        uv7.f(this.a).b(this, uv7.j2);
        uv7.f(this.a).b(this, uv7.g2);
        uv7.f(this.a).b(this, uv7.a2);
        uv7.f(this.a).b(this, uv7.Z1);
        uv7.f(this.a).b(this, uv7.M0);
        uv7.f(this.a).b(this, uv7.N0);
        uv7.f(this.a).b(this, uv7.Y3);
        uv7.e().b(this, uv7.O4);
        d30 d30Var = new d30(this, activity);
        this.b = d30Var;
        d30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        e30 e30Var = new e30(this, activity, cybVar, (byte) 0);
        this.i1 = e30Var;
        e30Var.setBackgroundColor(0);
        e30Var.setBackButtonImage(2131231246);
        int i5 = gyb.xj;
        izb.l(e30Var, 1, i5, cybVar);
        izb.l(e30Var, 3, gyb.wj, cybVar);
        izb.l(e30Var, 5, i5, cybVar);
        izb.l(e30Var, 6, gyb.yj, cybVar);
        e30Var.setOccupyStatusBar(true);
        s6 x = e30Var.x();
        x.setLayoutParams(l3f.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        izb.h(gyb.b5, cybVar, view);
        e30Var.addView(view, 0, l3f.e(-1, -1, 119));
        view.setAlpha(0.0f);
        e30Var.setAlpha(0.0f);
        e30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        izb.h(gyb.P5, cybVar, view3);
        s20 s20Var = new s20(this, activity, (byte) 2);
        this.t1 = s20Var;
        f30 f30Var = new f30(this, activity);
        this.x1 = f30Var;
        s20Var.addView(f30Var, l3f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var = new g30(this, activity, activity, (byte) 0);
        this.y1 = g30Var;
        s20Var.addView(g30Var, l3f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var2 = new g30(this, activity, activity, (byte) 1);
        this.B1 = g30Var2;
        s20Var.addView(g30Var2, l3f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        h30 h30Var = new h30(this, activity, cybVar);
        this.I1 = h30Var;
        h30Var.setLineWidth(4);
        h30Var.setDelegate(new bw9(this, (byte) 7));
        h30Var.setReportChanges(true);
        s20Var.addView(h30Var, l3f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        pza pzaVar = new pza(new vo4(0.0f));
        qza qzaVar = new qza();
        qzaVar.b(750.0f);
        qzaVar.a(1.0f);
        pzaVar.m = qzaVar;
        pzaVar.b(new p20(this, (byte) 0));
        this.d2 = pzaVar;
        gb6 gb6Var = new gb6(activity);
        this.H1 = gb6Var;
        gb6Var.setVisibility(4);
        izb.h(gyb.Cj, cybVar, gb6Var);
        gb6Var.setProgressColor(gyb.u0(gyb.Ej, this.H0));
        s20Var.addView(gb6Var, l3f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        yva yvaVar = new yva(activity);
        this.J1 = yvaVar;
        yvaVar.setTextSize(12);
        yvaVar.l("0:00", false);
        int i6 = gyb.Bj;
        izb.W(yvaVar, i6, cybVar);
        yvaVar.setImportantForAccessibility(2);
        s20Var.addView(yvaVar, l3f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        izb.X(textView, i6, cybVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        s20Var.addView(textView, l3f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, gyb.u0(i6, this.H0), false, cybVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-bm.M(224.0f));
        t7Var.setContentDescription(ki6.M0(2131754800, null));
        t7Var.setDelegate(new c20(this, (byte) 0));
        rya ryaVar = new rya();
        this.L1 = ryaVar;
        t7Var.setIcon(ryaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), cybVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new d20(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232383, ki6.M0(2131744826, null));
        c8VarArr[1] = t7Var.e(1, 2131232382, ki6.M0(2131744827, null));
        c8VarArr[2] = t7Var.e(2, 2131232381, ki6.M0(2131744828, null));
        c8VarArr[3] = t7Var.e(3, 2131232380, ki6.M0(2131744830, null));
        c8VarArr[4] = t7Var.e(4, 2131232385, ki6.M0(2131744824, null));
        c8VarArr[5] = t7Var.e(5, 2131232384, ki6.M0(2131744825, null));
        if (bm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(bm.M(8.0f));
        t7Var.setAdditionalYOffset(-bm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        s20Var.addView(t7Var, l3f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, cybVar, (byte) 1));
        Q0(false);
        s20 s20Var2 = new s20(this, activity, (byte) 0);
        s20Var.addView(s20Var2, l3f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, cybVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-bm.M(166.0f));
        int i7 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i7, this.H0), 1, bm.M(18.0f));
        ezb M = izb.M(i7);
        t7Var2.setBackground(c0);
        izb.j(t7Var2, c0, null, M, cybVar);
        s20Var2.addView(t7Var2, l3f.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        p30Var.T0();
                        p30Var.Q1.U(null, null);
                        return;
                    default:
                        w20 w20Var = p30Var.F1;
                        db7 db7Var2 = MediaController.y().v0;
                        if (db7Var2 != null) {
                            boolean z3 = true;
                            v06 J = v06.J(p30Var.c, p30Var.H0, view4, true);
                            v06 y0 = p30Var.y0(J, db7Var2);
                            if (!p30Var.D0()) {
                                J.l(2131232400, ki6.M0(2131753902, null), new j20(J, y0, (byte) 0), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232069);
                                }
                                J.k();
                            }
                            J.l(2131232175, ki6.M0(2131750541, null), new k20(p30Var, J, (byte) 0), !p30Var.o2);
                            J.l(2131232375, ki6.M0(2131745093, null), new k20(p30Var, J, (byte) 1), !p30Var.o2);
                            if (db7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232234, ki6.M0(2131744976, null), new k20(p30Var, J, (byte) 2), z3);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(ki6.M0(2131743147, null), 2131231920, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.E2(w20Var);
                                p30Var.E1.addView(w20Var, 0, l3f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(2131232118, new k20(p30Var, J, (byte) 3), ki6.M0(2131746287, null), p30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = t7Var2.e(3, 2131232582, ki6.M0(2131745913, null));
        this.S1 = t7Var2.e(4, 2131232581, ki6.M0(2131745916, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.T1 = t7Var2.e(2, 2131232583, ki6.M0(2131744956, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.U1 = t7Var2.e(1, 2131232577, ki6.M0(2131745666, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new c20(this, (byte) 1));
        int i8 = gyb.Fj;
        int u0 = gyb.u0(i8, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        u20 u20Var = new u20(this, activity, scaledTouchSlop);
        this.z1 = u20Var;
        viewArr[1] = u20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        u20Var.setScaleType(scaleType);
        u20Var.f(2131624140, 20, 20, null);
        u20Var.h(u0, "Triangle 3");
        u20Var.h(u0, "Triangle 4");
        u20Var.h(u0, "Rectangle 4");
        zv9 c02 = gyb.c0(gyb.u0(i7, this.H0), 1, bm.M(22.0f));
        ezb M2 = izb.M(i7);
        u20Var.setBackground(c02);
        izb.j(u20Var, c02, null, M2, cybVar);
        s20Var2.addView(u20Var, l3f.e(48, 48, 51));
        u20Var.setContentDescription(ki6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        jo8 jo8Var = new jo8(28);
        this.W1 = jo8Var;
        imageView.setImageDrawable(jo8Var);
        jo8Var.a(!MediaController.y().G(), false);
        izb.s(imageView, i8, cybVar, PorterDuff.Mode.MULTIPLY);
        zv9 c03 = gyb.c0(gyb.u0(i7, this.H0), 1, bm.M(24.0f));
        ezb M3 = izb.M(i7);
        imageView.setBackground(c03);
        izb.j(imageView, c03, null, M3, cybVar);
        s20Var2.addView(imageView, l3f.e(48, 48, 51));
        imageView.setOnClickListener(new f20((byte) 0));
        v20 v20Var = new v20(this, activity, scaledTouchSlop);
        this.A1 = v20Var;
        viewArr[3] = v20Var;
        v20Var.setScaleType(scaleType);
        v20Var.f(2131624140, 20, 20, null);
        v20Var.h(u0, "Triangle 3");
        v20Var.h(u0, "Triangle 4");
        v20Var.h(u0, "Rectangle 4");
        v20Var.setRotation(180.0f);
        zv9 c04 = gyb.c0(gyb.u0(i7, this.H0), 1, bm.M(22.0f));
        ezb M4 = izb.M(i7);
        v20Var.setBackground(c04);
        izb.j(v20Var, c04, null, M4, cybVar);
        s20Var2.addView(v20Var, l3f.e(48, 48, 51));
        v20Var.setContentDescription(ki6.M0(2131747896, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, cybVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        oj2 oj2Var = new oj2(activity, 2131231250, cybVar);
        this.D1 = oj2Var;
        t7Var3.setIcon(oj2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-bm.M(197.0f));
        zv9 c05 = gyb.c0(gyb.u0(i7, this.H0), 1, bm.M(18.0f));
        ezb M5 = izb.M(i7);
        t7Var3.setBackground(c05);
        izb.j(t7Var3, c05, null, M5, cybVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        p30Var.T0();
                        p30Var.Q1.U(null, null);
                        return;
                    default:
                        w20 w20Var = p30Var.F1;
                        db7 db7Var2 = MediaController.y().v0;
                        if (db7Var2 != null) {
                            boolean z3 = true;
                            v06 J = v06.J(p30Var.c, p30Var.H0, view4, true);
                            v06 y0 = p30Var.y0(J, db7Var2);
                            if (!p30Var.D0()) {
                                J.l(2131232400, ki6.M0(2131753902, null), new j20(J, y0, (byte) 0), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232069);
                                }
                                J.k();
                            }
                            J.l(2131232175, ki6.M0(2131750541, null), new k20(p30Var, J, (byte) 0), !p30Var.o2);
                            J.l(2131232375, ki6.M0(2131745093, null), new k20(p30Var, J, (byte) 1), !p30Var.o2);
                            if (db7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232234, ki6.M0(2131744976, null), new k20(p30Var, J, (byte) 2), z3);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(ki6.M0(2131743147, null), 2131231920, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.E2(w20Var);
                                p30Var.E1.addView(w20Var, 0, l3f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(2131232118, new k20(p30Var, J, (byte) 3), ki6.M0(2131746287, null), p30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        s20Var2.addView(t7Var3, l3f.e(48, 48, 51));
        w20 w20Var = new w20(this, activity, (byte) 0);
        this.F1 = w20Var;
        this.G1 = true;
        try {
            w20Var.setRouteSelector(we1.c(activity).a());
        } catch (Exception e) {
            cg4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        oj2 oj2Var2 = this.D1;
        if (oj2Var2 != null) {
            oj2Var2.a(gp.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new c20(this, (byte) 2));
        this.C1.setContentDescription(ki6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, l3f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232451);
        izb.s(imageView2, gyb.Q5, cybVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, l3f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = gyb.R5;
        izb.X(textView2, i10, cybVar);
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131747889, null));
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView2, l3f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        izb.X(textView3, i10, cybVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView3, l3f.t(-2, -2, 17, 0, 6, 0, 0));
        x20 x20Var = new x20(this, activity);
        this.n1 = x20Var;
        x20Var.setClipToPadding(false);
        getContext();
        qb6 qb6Var = new qb6(1, false);
        this.o1 = qb6Var;
        x20Var.setLayoutManager(qb6Var);
        x20Var.setHorizontalScrollBarEnabled(false);
        x20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(x20Var, l3f.e(-1, -1, 51));
        o30 o30Var = new o30(this, activity);
        this.p1 = o30Var;
        x20Var.setAdapter(o30Var);
        izb.l(x20Var, 21, gyb.u5, cybVar);
        x20Var.setOnItemClickListener(new m5((byte) 1));
        x20Var.setOnItemLongClickListener(new c20(this, (byte) 3));
        x20Var.setOnScrollListener(new y(this, (byte) 5));
        o61 o61Var = new o61(cybVar, activity, true);
        o61Var.setRoundRadius(24);
        this.u1 = o61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new ip2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131753910, null));
        o61Var.setText(spannableStringBuilder);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                cyb cybVar2 = cybVar;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        db7 db7Var2 = MediaController.y().v0;
                        if (db7Var2 != null && p30Var.v2 != null) {
                            p30Var.G0(db7Var2, true, new vc((byte) 10), false);
                            p30Var.J0(true);
                            zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, cybVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        db7 db7Var3 = MediaController.y().v0;
                        if (db7Var3 != null && p30Var.v2 != null) {
                            p30Var.G0(db7Var3, false, new vc((byte) 10), false);
                            p30Var.J0(false);
                            zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, cybVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(o61Var, l3f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        o61 o61Var2 = new o61(cybVar, activity, true);
        o61Var2.setRoundRadius(24);
        o61Var2.e();
        this.v1 = o61Var2;
        o61Var2.setText(ki6.M0(2131753903, null));
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                cyb cybVar2 = cybVar;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        db7 db7Var2 = MediaController.y().v0;
                        if (db7Var2 != null && p30Var.v2 != null) {
                            p30Var.G0(db7Var2, true, new vc((byte) 10), false);
                            p30Var.J0(true);
                            zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, cybVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        db7 db7Var3 = MediaController.y().v0;
                        if (db7Var3 != null && p30Var.v2 != null) {
                            p30Var.G0(db7Var3, false, new vc((byte) 10), false);
                            p30Var.J0(false);
                            zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, cybVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(o61Var2, l3f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        jj7 jj7Var = MediaController.y().R0;
        this.l2 = jj7Var;
        if (jj7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.y().S0;
        if (D0()) {
            s6Var = x;
            this.Z1 = s6Var.a(8, 2131232052);
        } else {
            s6Var = x;
        }
        t7 a = s6Var.a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(ki6.M0(2131745476, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ki6.M0(2131745476, null));
        int i11 = gyb.xj;
        izb.X(searchField, i11, cybVar);
        izb.D(searchField, gyb.Bj, cybVar);
        izb.l(searchField, 30, i11, cybVar);
        if (z) {
            x20Var.y1();
            o0(gyb.u0(gyb.U6, cybVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            c30 c30Var = this.H2;
            e30 e30Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            c30Var.getClass();
            c30Var.a(e30Var2, valueOf);
        }
        if (this.m2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        o30Var.h = z2;
        if (z2) {
            x20Var.setVisibility(0);
            x20Var.setTranslationY(0.0f);
        } else {
            x20Var.setVisibility(8);
            x20Var.setTranslationY(bm.q.y);
        }
        o30Var.f();
        this.i1.setTitle(ki6.M0(2131753937, null));
        jj7 jj7Var2 = this.l2;
        if (jj7Var2 != null) {
            int i12 = (jj7Var2.b > ilc.h(this.a).e() ? 1 : (jj7Var2.b == ilc.h(this.a).e() ? 0 : -1));
            e30 e30Var3 = this.i1;
            if (i12 == 0) {
                e30Var3.setTitle(ki6.M0(2131746285, null));
            } else {
                e30Var3.setTitle(ki6.a0(null, null, 2131746286, si3.s(this.l2.b)));
            }
        } else if (db7Var != null && MediaController.y().D0 == null) {
            long B0 = db7.B0(db7Var.k);
            boolean B = si3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = oj7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = oj7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(by2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == ilc.h(i13).e()) {
                int i14 = (db7Var.Q1() > 2666000L ? 1 : (db7Var.Q1() == 2666000L ? 0 : -1));
                e30 e30Var4 = this.i1;
                if (i14 == 0) {
                    e30Var4.setTitle(ki6.M0(2131754237, null));
                } else {
                    e30Var4.setTitle(ki6.M0(2131745541, null));
                }
            } else {
                boolean D = si3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = oj7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(by2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = oj7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            o61Var.setVisibility(8);
            o61Var2.setVisibility(8);
            b16 b16Var = new b16(new z20(this, (byte) 0));
            this.w1 = b16Var;
            b16Var.h(x20Var);
        }
        ViewGroup viewGroup2 = this.b;
        s20 s20Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(s20Var3, l3f.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = bm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = bm.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, l3f.c(3.0f, -1));
        this.b.addView(this.i1);
        s20 s20Var4 = new s20(this, activity, (byte) 1);
        this.X1 = s20Var4;
        s20Var4.setAlpha(0.0f);
        s20Var4.setVisibility(4);
        this.c.addView(s20Var4);
        mf0 mf0Var = new mf0(activity);
        this.Y1 = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setRoundRadius(bm.M(8.0f));
        mf0Var.setScaleX(0.9f);
        mf0Var.setScaleY(0.9f);
        s20Var4.addView(mf0Var, l3f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && o30Var.b() == 0) {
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

    public static vt5 C0(db7 db7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = db7Var.F0();
        if (F0 != null) {
            photoSize = xf4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return vt5.c(photoSize, F0);
        }
        String u0 = db7Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return vt5.g(u0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void B0(db7 db7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = ilc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        om3 om3Var = new om3(j);
        if (db7Var.f1() < 0) {
            if (!(db7Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) db7Var.F0();
            t = null;
        } else {
            t = jo4.t(db7Var);
            tL_document = null;
        }
        om3Var.E2 = new mu(this, t, tL_document, db7Var, (byte) 1);
        launchActivity.t0(om3Var);
        dismiss();
    }

    public final boolean D0() {
        jj7 jj7Var = this.l2;
        if (jj7Var != null && jj7Var.b == ilc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(db7Var);
            } else if (i == 2) {
                K0(db7Var);
            } else if (i == 4) {
                int i2 = ilc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = db7.B0(db7Var.k);
                if (si3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (si3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = oj7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", db7Var.f1());
                uv7.f(this.a).k(uv7.s, new Object[0]);
                launchActivity.u0(new gw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(db7Var);
            } else if (i == 6) {
                vj2.s().M(MediaController.y().w());
                this.F1.performClick();
            } else if (i == 7) {
                G0(db7Var, false, new g20(this, db7Var, (byte) 0), false);
            } else if (i == 8) {
                taa taaVar = new taa(getContext(), true, null, new i20(this, (byte) 0), null);
                taaVar.Y1 = true;
                taaVar.Q1 = false;
                taaVar.f2.O(true);
                taaVar.show();
            }
        }
    }

    public final void F0(db7 db7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || o21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = xf4.C(db7Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = db7Var.T0();
        }
        String str2 = C;
        String str3 = db7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !ds1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            xf4.H(this.a);
            str3 = xf4.O(db7Var.k, false, true).toString();
        }
        if (db7Var.F0() != null) {
            str = db7Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.v2, 3, str2, str4, new i20(this, (byte) 1));
    }

    public final void G0(db7 db7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = db7Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new m20(this, z2, db7Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.H0(boolean):boolean");
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = gyb.Gj;
            c8Var.setTextColor(gyb.u0(i, this.H0));
            c8Var.setIconColor(gyb.u0(i, this.H0));
            return;
        }
        int i2 = gyb.y8;
        c8Var.setTextColor(gyb.u0(i2, this.H0));
        c8Var.setIconColor(gyb.u0(i2, this.H0));
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        o61 o61Var = this.v1;
        o61 o61Var2 = this.u1;
        if (!D0 && !this.o2) {
            o61Var2.setVisibility(0);
            o61Var.setVisibility(0);
            ViewPropertyAnimator animate = o61Var2.animate();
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
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new Runnable(this) {
                public final p30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    p30 p30Var = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var3 = p30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            o61Var3.setVisibility(i);
                            return;
                        default:
                            o61 o61Var4 = p30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            o61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = o61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) {
                public final p30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    p30 p30Var = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var3 = p30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            o61Var3.setVisibility(i);
                            return;
                        default:
                            o61 o61Var4 = p30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            o61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        o61Var2.setVisibility(8);
        o61Var.setVisibility(8);
    }

    public final void K0(defpackage.db7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.K0(db7):void");
    }

    @Override
    public final int L() {
        s20 s20Var = this.t1;
        if (s20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return s20Var.getMeasuredHeight() + this.r0;
        }
        int M = bm.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = bm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + bm.m);
    }

    public final void L0(boolean z, boolean z2) {
        mf0 mf0Var = this.Y1;
        s20 s20Var = this.X1;
        if (z) {
            if (s20Var.getVisibility() != 0 && !this.b2) {
                s20Var.setTag(1);
                f30 f30Var = this.x1;
                mf0Var.setImageBitmap(f30Var.a[f30Var.b ? 1 : 0].getImageReceiver().n());
                this.b2 = true;
                m3a.d(new d20(this, (byte) 1));
                s20Var.setVisibility(0);
                s20Var.animate().alpha(1.0f).setDuration(180L).setListener(new b30(this, (byte) 0)).start();
                mf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (s20Var.getVisibility() != 0) {
        } else {
            s20Var.setTag(null);
            if (z2) {
                this.b2 = true;
                s20Var.animate().alpha(0.0f).setDuration(180L).setListener(new b30(this, (byte) 1)).start();
                mf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            s20Var.setAlpha(0.0f);
            s20Var.setVisibility(4);
            mf0Var.setImageBitmap(null);
            mf0Var.setScaleX(0.9f);
            mf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(q30 q30Var, db7 db7Var) {
        boolean z;
        v06 J = v06.J(this.c, this.H0, q30Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232175, ki6.M0(2131750541, null), new l20(this, J, db7Var, (byte) 3), !this.o2);
            J.l(2131232375, ki6.M0(2131745093, null), new l20(this, J, db7Var, (byte) 4), !this.o2);
            J.b(2131232118, ki6.M0(2131751557, null), new l20(this, db7Var, J, (byte) 5), true);
        } else {
            J.l(2131232400, ki6.M0(2131753902, null), new j20(J, y0(J, db7Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232069);
            }
            J.k();
            J.l(2131232175, ki6.M0(2131750541, null), new l20(this, J, db7Var, (byte) 6), !this.o2);
            J.l(2131232373, ki6.M0(2131745093, null), new l20(this, J, db7Var, (byte) 7), !this.o2);
            if (db7Var.f1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232430, ki6.M0(2131744976, null), new g20(this, db7Var, (byte) 1), z);
        }
        if (ki6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.y().v0.b0;
            p1 p1Var = this.D2;
            bm.r(p1Var);
            bm.f3(p1Var);
        }
    }

    public final void O0() {
        int i;
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.t1.getVisibility() == 0) {
            i = bm.M(150.0f);
        } else {
            i = -bm.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 0);
        int i = gyb.xj;
        arrayList.add(new kzb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        int i2 = gyb.Bj;
        arrayList.add(new kzb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (jzb) null, gyb.b5));
        arrayList.add(new kzb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ej));
        int i3 = gyb.q7;
        t7 t7Var = this.K1;
        arrayList.add(new kzb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.r7));
        int i4 = gyb.Fj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new kzb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new kzb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.Gj));
        int i5 = gyb.y8;
        arrayList.add(new kzb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        int i6 = gyb.A8;
        arrayList.add(new kzb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new kzb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new kzb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        arrayList.add(new kzb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        u20 u20Var = this.z1;
        arrayList.add(new kzb(u20Var, new gb9[]{u20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new kzb(u20Var, new gb9[]{u20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new kzb(u20Var, new gb9[]{u20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = gyb.c6;
        arrayList.add(new kzb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i7));
        arrayList.add(new kzb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i7));
        v20 v20Var = this.A1;
        arrayList.add(new kzb(v20Var, new gb9[]{v20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new kzb(v20Var, new gb9[]{v20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new kzb(v20Var, new gb9[]{v20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new kzb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i7));
        int i8 = gyb.R5;
        arrayList.add(new kzb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i8));
        arrayList.add(new kzb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i8));
        arrayList.add(new kzb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        g30 g30Var = this.y1;
        arrayList.add(new kzb(g30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(g30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        g30 g30Var2 = this.B1;
        arrayList.add(new kzb(g30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(g30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.rj));
        return arrayList;
    }

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.P0():void");
    }

    public final void Q0(boolean z) {
        if (this.K1 != null) {
            float f = MediaController.y().r0;
            this.L1.b(z, f);
            this.M1.e(z, f);
            updateColors();
            boolean z2 = this.N1;
            int i = 0;
            this.N1 = false;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i < c8VarArr.length) {
                    if (!z2 && A0(f, P2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = gyb.zi;
                        c8Var.d(gyb.u0(i2, this.H0), gyb.u0(i2, this.H0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = gyb.y8;
                        c8Var2.d(gyb.u0(i3, this.H0), gyb.u0(i3, this.H0));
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

    public final void R0(defpackage.db7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.R0(db7, boolean):void");
    }

    public final void S0() {
        int i = joa.O0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232582);
                int i2 = gyb.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(gyb.u0(i2, this.H0));
                gyb.F1(t7Var.getBackground(), gyb.u0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(ki6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (joa.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232583);
            } else {
                t7Var.setIcon(2131232580);
            }
        } else if (joa.K0) {
            if (i == 0) {
                t7Var.setIcon(2131232577);
            } else {
                t7Var.setIcon(2131232579);
            }
        } else {
            t7Var.setIcon(2131232581);
        }
        if (i == 0 && !joa.J0 && !joa.K0) {
            int i3 = gyb.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(gyb.u0(i3, this.H0));
            gyb.F1(t7Var.getBackground(), gyb.u0(gyb.c6, this.H0), true);
            t7Var.setContentDescription(ki6.M0(2131754781, null));
            return;
        }
        int i4 = gyb.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(gyb.u0(i4, this.H0));
        gyb.F1(t7Var.getBackground(), gyb.u0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (joa.J0) {
                t7Var.setContentDescription(ki6.M0(2131744956, null));
                return;
            } else {
                t7Var.setContentDescription(ki6.M0(2131745666, null));
                return;
            }
        }
        t7Var.setContentDescription(ki6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, joa.J0);
        I0(this.U1, joa.K0);
        boolean z2 = false;
        if (joa.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (joa.O0 == 2) {
            z2 = true;
        }
        I0(this.R1, z2);
    }

    public final void U0() {
        int i;
        int u0;
        int i2;
        int i3;
        if (this.j2) {
            i = gyb.U6;
        } else {
            i = gyb.b5;
        }
        int u02 = gyb.u0(i, this.H0);
        if (u02 != this.J2) {
            this.J2 = u02;
            o0(u02);
        }
        int u03 = gyb.u0(gyb.Fj, this.H0);
        u20 u20Var = this.z1;
        if (u20Var != null) {
            u20Var.h(u03, "Triangle 3");
            u20Var.h(u03, "Triangle 4");
            u20Var.h(u03, "Rectangle 4");
        }
        v20 v20Var = this.A1;
        if (v20Var != null) {
            v20Var.h(u03, "Triangle 3");
            v20Var.h(u03, "Triangle 4");
            v20Var.h(u03, "Rectangle 4");
        }
        h30 h30Var = this.I1;
        if (h30Var != null) {
            h30Var.setOuterColor(gyb.u0(gyb.Ej, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.y().r0;
            if (!A0(f, 1.0f)) {
                i2 = gyb.zi;
            } else {
                i2 = gyb.r7;
            }
            int u04 = gyb.u0(i2, this.H0);
            rya ryaVar = this.L1;
            if (ryaVar != null) {
                ryaVar.a.u(u04);
                Paint paint = ryaVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            gyb.F1(t7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = gyb.zi;
                    } else {
                        i3 = gyb.y8;
                    }
                    int u05 = gyb.u0(i3, this.H0);
                    c8VarArr[i4].d(u05, u05);
                }
                i4++;
            }
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            if (w20Var != null && w20Var.b()) {
                z = true;
            }
            int u06 = gyb.u0(gyb.y8, this.H0);
            int u07 = gyb.u0(gyb.z8, this.H0);
            int i5 = gyb.xi;
            c8Var.f(u06, u07, gyb.u0(i5, this.H0), z);
            c8 c8Var2 = this.E1;
            if (w20Var != null && w20Var.b()) {
                u0 = gyb.p1(0.1f, gyb.u0(i5, this.H0));
            } else {
                u0 = gyb.u0(gyb.c6, this.H0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.V0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        s20 s20Var = this.X1;
        if (view != s20Var) {
            return false;
        }
        s20Var.layout(0, 0, s20Var.getMeasuredWidth(), s20Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        q30 q30Var;
        db7 messageObject;
        q30 q30Var2;
        db7 messageObject2;
        db7 db7Var;
        int i3 = uv7.j2;
        int i4 = uv7.h2;
        int i5 = uv7.i2;
        x20 x20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == uv7.g2) {
                db7 db7Var2 = MediaController.y().v0;
                if (db7Var2 != null && db7Var2.K3()) {
                    R0(db7Var2, false);
                    return;
                }
                return;
            } else if (i == uv7.O4) {
                Q0(true);
                return;
            } else {
                int i7 = uv7.M0;
                o30 o30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    o30Var.f();
                    return;
                } else if (i == uv7.N0) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    o30Var.f();
                    if (joa.K0) {
                        x20Var.H0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        qb6 qb6Var = this.o1;
                        qb6Var.K0();
                        int M0 = qb6Var.M0();
                        if (M0 != -1) {
                            View m = qb6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            qb6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == uv7.a2) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == uv7.Z1) {
                    if (((String) objArr[0]).equals(this.q2) && (db7Var = MediaController.y().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.y().m0) {
                                    f = xf4.H(this.a).u(this.q2, db7Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            pza pzaVar = this.d2;
                            pzaVar.m.i = f * 1000.0f;
                            pzaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == uv7.Y3) {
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
            if (((db7) objArr[0]).T == 0) {
                int childCount = x20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = x20Var.getChildAt(i8);
                    if ((childAt instanceof q30) && (messageObject2 = (q30Var2 = (q30) childAt).getMessageObject()) != null && (db7.T4(messageObject2.k) || messageObject2.K3())) {
                        q30Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = x20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = x20Var.getChildAt(i9);
                if ((childAt2 instanceof q30) && (messageObject = (q30Var = (q30) childAt2).getMessageObject()) != null && (db7.T4(messageObject.k) || messageObject.K3())) {
                    q30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.y().v0 != null) {
                if (MediaController.y().G()) {
                    N0();
                } else if (this.w2 == 1 && this.x2 != -1.0f) {
                    p1 p1Var = this.D2;
                    bm.r(p1Var);
                    this.A2 = 0L;
                    p1Var.run();
                    this.x2 = -1.0f;
                }
            }
        }
        oj2 oj2Var = this.D1;
        if (oj2Var != null) {
            oj2Var.a(gp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        uv7.f(this.a).n(this, uv7.h2);
        uv7.f(this.a).n(this, uv7.i2);
        uv7.f(this.a).n(this, uv7.j2);
        uv7.f(this.a).n(this, uv7.g2);
        uv7.f(this.a).n(this, uv7.a2);
        uv7.f(this.a).n(this, uv7.Z1);
        uv7.f(this.a).n(this, uv7.M0);
        uv7.f(this.a).n(this, uv7.N0);
        uv7.f(this.a).n(this, uv7.Y3);
        uv7.e().n(this, uv7.O4);
        lt3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        s20 s20Var = this.X1;
        if (view == s20Var) {
            my0 my0Var = this.c;
            s20Var.measure(View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.u2;
    }

    @Override
    public final void i(long j, long j2) {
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
            cg4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && hp2.h(gyb.u0(gyb.b5, this.H0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.B2) {
                    this.B2 = z;
                    bm.o3(this, z);
                }
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        e30 e30Var = this.i1;
        if (e30Var != null && e30Var.o0) {
            e30Var.r(true);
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
        int u0;
        int i;
        boolean z = true;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            if (!A0(MediaController.y().r0, 1.0f)) {
                i = gyb.zi;
            } else {
                i = gyb.r7;
            }
            int u02 = gyb.u0(i, this.H0);
            rya ryaVar = this.L1;
            if (ryaVar != null) {
                ryaVar.a.u(u02);
                Paint paint = ryaVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            t7Var.setBackground(gyb.c0(u02 & 436207615, 1, bm.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            z = (w20Var == null || !w20Var.b()) ? false : false;
            int u03 = gyb.u0(gyb.y8, this.H0);
            int u04 = gyb.u0(gyb.z8, this.H0);
            int i2 = gyb.xi;
            c8Var.f(u03, u04, gyb.u0(i2, this.H0), z);
            c8 c8Var2 = this.E1;
            if (w20Var != null && w20Var.b()) {
                u0 = gyb.p1(0.1f, gyb.u0(i2, this.H0));
            } else {
                u0 = gyb.u0(gyb.c6, this.H0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.Aj));
        hashSet.add(Integer.valueOf(gyb.Ej));
        hashSet.add(Integer.valueOf(gyb.Dj));
        hashSet.add(Integer.valueOf(gyb.Td));
        hashSet.add(Integer.valueOf(gyb.Ud));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.gd));
        hashSet.add(Integer.valueOf(gyb.fd));
        hashSet.add(Integer.valueOf(gyb.Ue));
        hashSet.add(Integer.valueOf(gyb.yc));
        hashSet.add(Integer.valueOf(gyb.Te));
    }

    public final v06 y0(v06 v06Var, db7 db7Var) {
        long j;
        hj7 G1 = oj7.s1(this.a).G1();
        TLRPC.Document F0 = db7Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        v06 M = v06Var.M();
        M.b(2131231246, ki6.M0(2131753742, null), new uo1(v06Var, (byte) 0), false);
        M.k();
        M.l(2131231628, ki6.M0(2131753899, null), new l20(this, db7Var, v06Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232361, ki6.M0(2131753896, null), new l20(this, db7Var, v06Var, (byte) 1), false);
        M.b(2131231797, ki6.M0(2131753900, null), new l20(this, db7Var, v06Var, (byte) 2), false);
        M.k();
        M.p(12, bm.M(200.0f), ki6.M0(2131753901, null));
        return M;
    }

    public final void z0() {
        t7 t7Var = this.Q1;
        int u0 = gyb.u0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int u02 = gyb.u0(gyb.Fj, this.H0);
        int u03 = gyb.u0(gyb.c6, this.H0);
        if (!this.K2 || u0 != this.L2) {
            this.L2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.K2;
        t7 t7Var2 = this.C1;
        if (!z || u02 != this.M2) {
            this.M2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.K2 || u03 != this.N2) {
            this.N2 = u03;
            gyb.F1(t7Var.getBackground(), u03, true);
            gyb.F1(t7Var2.getBackground(), u03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(gyb.u0(gyb.Ej, this.H0));
        T0();
        int i = gyb.A8;
        t7Var.I(gyb.u0(i, this.H0));
        int i2 = gyb.y8;
        t7Var2.O(gyb.u0(i2, this.H0), false);
        t7Var2.O(gyb.u0(i2, this.H0), true);
        t7Var2.I(gyb.u0(i, this.H0));
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void O(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
