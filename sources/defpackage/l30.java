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
public final class l30 extends qy0 implements ut7, qs3 {
    public static l30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final r20 A1;
    public long A2;
    public final c30 B1;
    public boolean B2;
    public final t7 C1;
    public float C2;
    public final yi2 D1;
    public final p1 D2;
    public c8 E1;
    public w20 E2;
    public final s20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final b96 H1;
    public final y20 H2;
    public final d30 I1;
    public ValueAnimator I2;
    public final tta J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final mwa L1;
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
    public final gm8 W1;
    public final o20 X1;
    public final gf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final jxa d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final a30 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public lh7 l2;
    public boolean m1;
    public ArrayList m2;
    public final t20 n1;
    public k97 n2;
    public final l96 o1;
    public boolean o2;
    public final k30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final o20 t1;
    public int t2;
    public final g61 u1;
    public final int u2;
    public final g61 v1;
    public final LaunchActivity v2;
    public final yy5 w1;
    public int w2;
    public final b30 x1;
    public float x2;
    public final c30 y1;
    public int y2;
    public final q20 z1;
    public long z2;

    public l30(Activity activity, final nvb nvbVar) {
        super(1, nvbVar, (Context) activity, true);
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
        this.H2 = new y20(this);
        this.n = true;
        F();
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            i = k97Var.K1;
            this.a = i;
        } else {
            i = uic.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ss3.q(i).k();
        yt7.f(this.a).b(this, yt7.h2);
        yt7.f(this.a).b(this, yt7.i2);
        yt7.f(this.a).b(this, yt7.j2);
        yt7.f(this.a).b(this, yt7.g2);
        yt7.f(this.a).b(this, yt7.a2);
        yt7.f(this.a).b(this, yt7.Z1);
        yt7.f(this.a).b(this, yt7.M0);
        yt7.f(this.a).b(this, yt7.N0);
        yt7.f(this.a).b(this, yt7.Y3);
        yt7.e().b(this, yt7.O4);
        z20 z20Var = new z20(this, activity);
        this.b = z20Var;
        z20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        a30 a30Var = new a30(this, activity, nvbVar, (byte) 0);
        this.i1 = a30Var;
        a30Var.setBackgroundColor(0);
        a30Var.setBackButtonImage(2131231246);
        int i5 = svb.Dj;
        qwb.l(a30Var, 1, i5, nvbVar);
        qwb.l(a30Var, 3, svb.Cj, nvbVar);
        qwb.l(a30Var, 5, i5, nvbVar);
        qwb.l(a30Var, 6, svb.Ej, nvbVar);
        a30Var.setOccupyStatusBar(true);
        s6 x = a30Var.x();
        x.setLayoutParams(n0f.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        qwb.h(svb.h5, nvbVar, view);
        a30Var.addView(view, 0, n0f.e(-1, -1, 119));
        view.setAlpha(0.0f);
        a30Var.setAlpha(0.0f);
        a30Var.setActionBarMenuOnItemClick(new t8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        qwb.h(svb.V5, nvbVar, view3);
        o20 o20Var = new o20(this, activity, (byte) 2);
        this.t1 = o20Var;
        b30 b30Var = new b30(this, activity);
        this.x1 = b30Var;
        o20Var.addView(b30Var, n0f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        c30 c30Var = new c30(this, activity, activity, (byte) 0);
        this.y1 = c30Var;
        o20Var.addView(c30Var, n0f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        c30 c30Var2 = new c30(this, activity, activity, (byte) 1);
        this.B1 = c30Var2;
        o20Var.addView(c30Var2, n0f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        d30 d30Var = new d30(this, activity, nvbVar);
        this.I1 = d30Var;
        d30Var.setLineWidth(4);
        d30Var.setDelegate(new bu9(this, (byte) 7));
        d30Var.setReportChanges(true);
        o20Var.addView(d30Var, n0f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        jxa jxaVar = new jxa(new ao4(0.0f));
        kxa kxaVar = new kxa();
        kxaVar.b(750.0f);
        kxaVar.a(1.0f);
        jxaVar.m = kxaVar;
        jxaVar.b(new l20(this, (byte) 0));
        this.d2 = jxaVar;
        b96 b96Var = new b96(activity);
        this.H1 = b96Var;
        b96Var.setVisibility(4);
        qwb.h(svb.Ij, nvbVar, b96Var);
        b96Var.setProgressColor(svb.w0(svb.Kj, this.H0));
        o20Var.addView(b96Var, n0f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.J1 = ttaVar;
        ttaVar.setTextSize(12);
        ttaVar.l("0:00", false);
        int i6 = svb.Hj;
        qwb.W(ttaVar, i6, nvbVar);
        ttaVar.setImportantForAccessibility(2);
        o20Var.addView(ttaVar, n0f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        qwb.X(textView, i6, nvbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        o20Var.addView(textView, n0f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, svb.w0(i6, this.H0), false, nvbVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-ul.M(224.0f));
        t7Var.setContentDescription(fg6.M0(2131754800, null));
        t7Var.setDelegate(new y10(this, (byte) 0));
        mwa mwaVar = new mwa();
        this.L1 = mwaVar;
        t7Var.setIcon(mwaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), nvbVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new z10(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232381, fg6.M0(2131744865, null));
        c8VarArr[1] = t7Var.e(1, 2131232380, fg6.M0(2131744866, null));
        c8VarArr[2] = t7Var.e(2, 2131232379, fg6.M0(2131744867, null));
        c8VarArr[3] = t7Var.e(3, 2131232378, fg6.M0(2131744869, null));
        c8VarArr[4] = t7Var.e(4, 2131232383, fg6.M0(2131744863, null));
        c8VarArr[5] = t7Var.e(5, 2131232382, fg6.M0(2131744864, null));
        if (ul.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(ul.M(8.0f));
        t7Var.setAdditionalYOffset(-ul.M(400.0f));
        t7Var.setShowedFromBottom(true);
        o20Var.addView(t7Var, n0f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, nvbVar, (byte) 1));
        Q0(false);
        o20 o20Var2 = new o20(this, activity, (byte) 0);
        o20Var.addView(o20Var2, n0f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, nvbVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-ul.M(166.0f));
        int i7 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i7, this.H0), 1, ul.M(18.0f));
        mwb M = qwb.M(i7);
        t7Var2.setBackground(f0);
        qwb.j(t7Var2, f0, null, M, nvbVar);
        o20Var2.addView(t7Var2, n0f.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final l30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                l30 l30Var = this.b;
                switch (b) {
                    case 0:
                        l30Var.T0();
                        l30Var.Q1.U(null, null);
                        return;
                    default:
                        s20 s20Var = l30Var.F1;
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null) {
                            boolean z3 = true;
                            sy5 J = sy5.J(l30Var.c, l30Var.H0, view4, true);
                            sy5 y0 = l30Var.y0(J, k97Var2);
                            if (!l30Var.D0()) {
                                J.l(2131232398, fg6.M0(2131753901, null), new f20(J, y0, (byte) 0), !l30Var.o2);
                                if (!l30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, fg6.M0(2131750540, null), new g20(l30Var, J, (byte) 0), !l30Var.o2);
                            J.l(2131232373, fg6.M0(2131745132, null), new g20(l30Var, J, (byte) 1), !l30Var.o2);
                            if (k97Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, fg6.M0(2131745015, null), new g20(l30Var, J, (byte) 2), z3);
                            if (l30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                l30Var.E1 = c8Var;
                                c8Var.k(fg6.M0(2131743186, null), 2131231919, null);
                                l30Var.E1.setOnClickListener(new t(l30Var, J, (byte) 20));
                                ul.D2(s20Var);
                                l30Var.E1.addView(s20Var, 0, n0f.c(-1.0f, -1));
                                l30Var.updateColors();
                            }
                            J.m(2131232116, new g20(l30Var, J, (byte) 3), fg6.M0(2131746320, null), l30Var.D0(), true);
                            J.a0(ul.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = t7Var2.e(3, 2131232580, fg6.M0(2131745946, null));
        this.S1 = t7Var2.e(4, 2131232579, fg6.M0(2131745949, null));
        t7Var2.a(-1).getLayoutParams().height = ul.M(4.0f);
        this.T1 = t7Var2.e(2, 2131232581, fg6.M0(2131744995, null));
        t7Var2.a(-1).getLayoutParams().height = ul.M(4.0f);
        this.U1 = t7Var2.e(1, 2131232575, fg6.M0(2131745699, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new y10(this, (byte) 1));
        int i8 = svb.Lj;
        int w0 = svb.w0(i8, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        q20 q20Var = new q20(this, activity, scaledTouchSlop);
        this.z1 = q20Var;
        viewArr[1] = q20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        q20Var.setScaleType(scaleType);
        q20Var.f(2131624140, 20, 20, null);
        q20Var.h(w0, "Triangle 3");
        q20Var.h(w0, "Triangle 4");
        q20Var.h(w0, "Rectangle 4");
        kg0 f02 = svb.f0(svb.w0(i7, this.H0), 1, ul.M(22.0f));
        mwb M2 = qwb.M(i7);
        q20Var.setBackground(f02);
        qwb.j(q20Var, f02, null, M2, nvbVar);
        o20Var2.addView(q20Var, n0f.e(48, 48, 51));
        q20Var.setContentDescription(fg6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        gm8 gm8Var = new gm8(28);
        this.W1 = gm8Var;
        imageView.setImageDrawable(gm8Var);
        gm8Var.a(!MediaController.z().G(), false);
        qwb.s(imageView, i8, nvbVar, PorterDuff.Mode.MULTIPLY);
        kg0 f03 = svb.f0(svb.w0(i7, this.H0), 1, ul.M(24.0f));
        mwb M3 = qwb.M(i7);
        imageView.setBackground(f03);
        qwb.j(imageView, f03, null, M3, nvbVar);
        o20Var2.addView(imageView, n0f.e(48, 48, 51));
        imageView.setOnClickListener(new b20((byte) 0));
        r20 r20Var = new r20(this, activity, scaledTouchSlop);
        this.A1 = r20Var;
        viewArr[3] = r20Var;
        r20Var.setScaleType(scaleType);
        r20Var.f(2131624140, 20, 20, null);
        r20Var.h(w0, "Triangle 3");
        r20Var.h(w0, "Triangle 4");
        r20Var.h(w0, "Rectangle 4");
        r20Var.setRotation(180.0f);
        kg0 f04 = svb.f0(svb.w0(i7, this.H0), 1, ul.M(22.0f));
        mwb M4 = qwb.M(i7);
        r20Var.setBackground(f04);
        qwb.j(r20Var, f04, null, M4, nvbVar);
        o20Var2.addView(r20Var, n0f.e(48, 48, 51));
        r20Var.setContentDescription(fg6.M0(2131747929, null));
        t7 t7Var3 = new t7(activity, null, 0, w0, false, nvbVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        yi2 yi2Var = new yi2(activity, 2131231250, nvbVar);
        this.D1 = yi2Var;
        t7Var3.setIcon(yi2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-ul.M(197.0f));
        kg0 f05 = svb.f0(svb.w0(i7, this.H0), 1, ul.M(18.0f));
        mwb M5 = qwb.M(i7);
        t7Var3.setBackground(f05);
        qwb.j(t7Var3, f05, null, M5, nvbVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final l30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                l30 l30Var = this.b;
                switch (b) {
                    case 0:
                        l30Var.T0();
                        l30Var.Q1.U(null, null);
                        return;
                    default:
                        s20 s20Var = l30Var.F1;
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null) {
                            boolean z3 = true;
                            sy5 J = sy5.J(l30Var.c, l30Var.H0, view4, true);
                            sy5 y0 = l30Var.y0(J, k97Var2);
                            if (!l30Var.D0()) {
                                J.l(2131232398, fg6.M0(2131753901, null), new f20(J, y0, (byte) 0), !l30Var.o2);
                                if (!l30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, fg6.M0(2131750540, null), new g20(l30Var, J, (byte) 0), !l30Var.o2);
                            J.l(2131232373, fg6.M0(2131745132, null), new g20(l30Var, J, (byte) 1), !l30Var.o2);
                            if (k97Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, fg6.M0(2131745015, null), new g20(l30Var, J, (byte) 2), z3);
                            if (l30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                l30Var.E1 = c8Var;
                                c8Var.k(fg6.M0(2131743186, null), 2131231919, null);
                                l30Var.E1.setOnClickListener(new t(l30Var, J, (byte) 20));
                                ul.D2(s20Var);
                                l30Var.E1.addView(s20Var, 0, n0f.c(-1.0f, -1));
                                l30Var.updateColors();
                            }
                            J.m(2131232116, new g20(l30Var, J, (byte) 3), fg6.M0(2131746320, null), l30Var.D0(), true);
                            J.a0(ul.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        o20Var2.addView(t7Var3, n0f.e(48, 48, 51));
        s20 s20Var = new s20(this, activity, (byte) 0);
        this.F1 = s20Var;
        this.G1 = true;
        try {
            s20Var.setRouteSelector(oe1.c(activity).a());
        } catch (Exception e) {
            if4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        yi2 yi2Var2 = this.D1;
        if (yi2Var2 != null) {
            yi2Var2.a(yo.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new y10(this, (byte) 2));
        this.C1.setContentDescription(fg6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, n0f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new r8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        qwb.s(imageView2, svb.W5, nvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, n0f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = svb.X5;
        qwb.X(textView2, i10, nvbVar);
        textView2.setGravity(17);
        textView2.setText(fg6.M0(2131747922, null));
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        linearLayout.addView(textView2, n0f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        qwb.X(textView3, i10, nvbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        linearLayout.addView(textView3, n0f.t(-2, -2, 17, 0, 6, 0, 0));
        t20 t20Var = new t20(this, activity);
        this.n1 = t20Var;
        t20Var.setClipToPadding(false);
        getContext();
        l96 l96Var = new l96(1, false);
        this.o1 = l96Var;
        t20Var.setLayoutManager(l96Var);
        t20Var.setHorizontalScrollBarEnabled(false);
        t20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(t20Var, n0f.e(-1, -1, 51));
        k30 k30Var = new k30(this, activity);
        this.p1 = k30Var;
        t20Var.setAdapter(k30Var);
        qwb.l(t20Var, 21, svb.A5, nvbVar);
        t20Var.setOnItemClickListener(new m5((byte) 1));
        t20Var.setOnItemLongClickListener(new y10(this, (byte) 3));
        t20Var.setOnScrollListener(new y(this, (byte) 5));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        this.u1 = g61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new ro2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131753910, null));
        g61Var.setText(spannableStringBuilder);
        g61Var.setOnClickListener(new View.OnClickListener(this) {
            public final l30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                nvb nvbVar2 = nvbVar;
                l30 l30Var = this.b;
                switch (b) {
                    case 0:
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var2, true, new uc((byte) 10), false);
                            l30Var.J0(true);
                            gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, nvbVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        k97 k97Var3 = MediaController.z().v0;
                        if (k97Var3 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var3, false, new uc((byte) 10), false);
                            l30Var.J0(false);
                            gu2.u(null, 2131753896, new h41((FrameLayout) l30Var.b, nvbVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(g61Var, n0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        g61 g61Var2 = new g61(nvbVar, activity, true);
        g61Var2.setRoundRadius(24);
        g61Var2.e();
        this.v1 = g61Var2;
        g61Var2.setText(fg6.M0(2131753902, null));
        g61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final l30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                nvb nvbVar2 = nvbVar;
                l30 l30Var = this.b;
                switch (b) {
                    case 0:
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var2, true, new uc((byte) 10), false);
                            l30Var.J0(true);
                            gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, nvbVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        k97 k97Var3 = MediaController.z().v0;
                        if (k97Var3 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var3, false, new uc((byte) 10), false);
                            l30Var.J0(false);
                            gu2.u(null, 2131753896, new h41((FrameLayout) l30Var.b, nvbVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(g61Var2, n0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        lh7 lh7Var = MediaController.z().R0;
        this.l2 = lh7Var;
        if (lh7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.z().S0;
        if (D0()) {
            s6Var = x;
            this.Z1 = s6Var.a(8, 2131232050);
        } else {
            s6Var = x;
        }
        t7 a = s6Var.a(0, 2131232510);
        a.N();
        a.I = new u20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(fg6.M0(2131745509, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(fg6.M0(2131745509, null));
        int i11 = svb.Dj;
        qwb.X(searchField, i11, nvbVar);
        qwb.D(searchField, svb.Hj, nvbVar);
        qwb.l(searchField, 30, i11, nvbVar);
        if (z) {
            t20Var.y1();
            o0(svb.w0(svb.a7, nvbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            y20 y20Var = this.H2;
            a30 a30Var2 = this.i1;
            y20Var.getClass();
            y20Var.b(a30Var2, 0.0f);
        }
        if (this.m2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        k30Var.h = z2;
        if (z2) {
            t20Var.setVisibility(0);
            t20Var.setTranslationY(0.0f);
        } else {
            t20Var.setVisibility(8);
            t20Var.setTranslationY(ul.q.y);
        }
        k30Var.f();
        this.i1.setTitle(fg6.M0(2131753937, null));
        lh7 lh7Var2 = this.l2;
        if (lh7Var2 != null) {
            int i12 = (lh7Var2.b > uic.h(this.a).e() ? 1 : (lh7Var2.b == uic.h(this.a).e() ? 0 : -1));
            a30 a30Var3 = this.i1;
            if (i12 == 0) {
                a30Var3.setTitle(fg6.M0(2131746318, null));
            } else {
                a30Var3.setTitle(fg6.a0(null, null, 2131746319, ai3.s(this.l2.b)));
            }
        } else if (k97Var != null && MediaController.z().D0 == null) {
            long B0 = k97.B0(k97Var.k);
            boolean B = ai3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = qh7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = qh7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(nx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == uic.h(i13).e()) {
                int i14 = (k97Var.Q1() > 2666000L ? 1 : (k97Var.Q1() == 2666000L ? 0 : -1));
                a30 a30Var4 = this.i1;
                if (i14 == 0) {
                    a30Var4.setTitle(fg6.M0(2131754237, null));
                } else {
                    a30Var4.setTitle(fg6.M0(2131745574, null));
                }
            } else {
                boolean D = ai3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = qh7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(nx2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = qh7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            g61Var.setVisibility(8);
            g61Var2.setVisibility(8);
            yy5 yy5Var = new yy5(new v20(this, (byte) 0));
            this.w1 = yy5Var;
            yy5Var.h(t20Var);
        }
        ViewGroup viewGroup2 = this.b;
        o20 o20Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(o20Var3, n0f.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, ul.g1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = ul.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = ul.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, n0f.c(3.0f, -1));
        this.b.addView(this.i1);
        o20 o20Var4 = new o20(this, activity, (byte) 1);
        this.X1 = o20Var4;
        o20Var4.setAlpha(0.0f);
        o20Var4.setVisibility(4);
        this.c.addView(o20Var4);
        gf0 gf0Var = new gf0(activity);
        this.Y1 = gf0Var;
        gf0Var.setAspectFit(true);
        gf0Var.setRoundRadius(ul.M(8.0f));
        gf0Var.setScaleX(0.9f);
        gf0Var.setScaleY(0.9f);
        o20Var4.addView(gf0Var, n0f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && k30Var.b() == 0) {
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

    public static sr5 C0(k97 k97Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = k97Var.F0();
        if (F0 != null) {
            photoSize = df4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return sr5.c(photoSize, F0);
        }
        String u0 = k97Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return sr5.g(u0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void B0(k97 k97Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = uic.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        xl3 xl3Var = new xl3(j);
        if (k97Var.f1() < 0) {
            if (!(k97Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) k97Var.F0();
            t = null;
        } else {
            t = xg4.t(k97Var);
            tL_document = null;
        }
        xl3Var.E2 = new gu(this, t, tL_document, k97Var, (byte) 1);
        launchActivity.t0(xl3Var);
        dismiss();
    }

    public final boolean D0() {
        lh7 lh7Var = this.l2;
        if (lh7Var != null && lh7Var.b == uic.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(k97Var);
            } else if (i == 2) {
                K0(k97Var);
            } else if (i == 4) {
                int i2 = uic.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = k97.B0(k97Var.k);
                if (ai3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (ai3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", k97Var.f1());
                yt7.f(this.a).k(yt7.s, new Object[0]);
                launchActivity.u0(new gw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(k97Var);
            } else if (i == 6) {
                fj2.x().L(MediaController.z().x());
                this.F1.performClick();
            } else if (i == 7) {
                G0(k97Var, false, new c20(this, k97Var, (byte) 0), false);
            } else if (i == 8) {
                v8a v8aVar = new v8a(getContext(), true, null, new e20(this, (byte) 0), null);
                v8aVar.Y1 = true;
                v8aVar.Q1 = false;
                v8aVar.f2.O(true);
                v8aVar.show();
            }
        }
    }

    public final void F0(k97 k97Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || j21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = df4.C(k97Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = k97Var.T0();
        }
        String str2 = C;
        String str3 = k97Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !iq1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            df4.H(this.a);
            str3 = df4.O(k97Var.k, false, true).toString();
        }
        if (k97Var.F0() != null) {
            str = k97Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.g0(str5, this.v2, 3, str2, str4, new e20(this, (byte) 1));
    }

    public final void G0(k97 k97Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = k97Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new i20(this, z2, k97Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.H0(boolean):boolean");
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = svb.Mj;
            c8Var.setTextColor(svb.w0(i, this.H0));
            c8Var.setIconColor(svb.w0(i, this.H0));
            return;
        }
        int i2 = svb.E8;
        c8Var.setTextColor(svb.w0(i2, this.H0));
        c8Var.setIconColor(svb.w0(i2, this.H0));
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        g61 g61Var = this.v1;
        g61 g61Var2 = this.u1;
        if (!D0 && !this.o2) {
            g61Var2.setVisibility(0);
            g61Var.setVisibility(0);
            ViewPropertyAnimator animate = g61Var2.animate();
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
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new Runnable(this) {
                public final l30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    l30 l30Var = this.b;
                    switch (b) {
                        case 0:
                            g61 g61Var3 = l30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            g61Var3.setVisibility(i);
                            return;
                        default:
                            g61 g61Var4 = l30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            g61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = g61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) {
                public final l30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    l30 l30Var = this.b;
                    switch (b) {
                        case 0:
                            g61 g61Var3 = l30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            g61Var3.setVisibility(i);
                            return;
                        default:
                            g61 g61Var4 = l30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            g61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        g61Var2.setVisibility(8);
        g61Var.setVisibility(8);
    }

    public final void K0(defpackage.k97 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.K0(k97):void");
    }

    @Override
    public final int L() {
        o20 o20Var = this.t1;
        if (o20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return o20Var.getMeasuredHeight() + this.r0;
        }
        int M = ul.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = ul.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + ul.m);
    }

    public final void L0(boolean z, boolean z2) {
        gf0 gf0Var = this.Y1;
        o20 o20Var = this.X1;
        if (z) {
            if (o20Var.getVisibility() != 0 && !this.b2) {
                o20Var.setTag(1);
                b30 b30Var = this.x1;
                gf0Var.setImageBitmap(b30Var.a[b30Var.b ? 1 : 0].getImageReceiver().n());
                this.b2 = true;
                o1a.d(new z10(this, (byte) 1));
                o20Var.setVisibility(0);
                o20Var.animate().alpha(1.0f).setDuration(180L).setListener(new x20(this, (byte) 0)).start();
                gf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (o20Var.getVisibility() != 0) {
        } else {
            o20Var.setTag(null);
            if (z2) {
                this.b2 = true;
                o20Var.animate().alpha(0.0f).setDuration(180L).setListener(new x20(this, (byte) 1)).start();
                gf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            o20Var.setAlpha(0.0f);
            o20Var.setVisibility(4);
            gf0Var.setImageBitmap(null);
            gf0Var.setScaleX(0.9f);
            gf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(m30 m30Var, k97 k97Var) {
        boolean z;
        sy5 J = sy5.J(this.c, this.H0, m30Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232173, fg6.M0(2131750540, null), new h20(this, J, k97Var, (byte) 3), !this.o2);
            J.l(2131232373, fg6.M0(2131745132, null), new h20(this, J, k97Var, (byte) 4), !this.o2);
            J.b(2131232116, fg6.M0(2131751556, null), new h20(this, k97Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, fg6.M0(2131753901, null), new f20(J, y0(J, k97Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, fg6.M0(2131750540, null), new h20(this, J, k97Var, (byte) 6), !this.o2);
            J.l(2131232371, fg6.M0(2131745132, null), new h20(this, J, k97Var, (byte) 7), !this.o2);
            if (k97Var.f1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, fg6.M0(2131745015, null), new c20(this, k97Var, (byte) 1), z);
        }
        if (fg6.a0) {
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
            ul.r(p1Var);
            ul.e3(p1Var);
        }
    }

    public final void O0() {
        int i;
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.t1.getVisibility() == 0) {
            i = ul.M(150.0f);
        } else {
            i = -ul.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 0);
        int i = svb.Dj;
        arrayList.add(new swb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.Hj;
        arrayList.add(new swb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (rwb) null, svb.h5));
        arrayList.add(new swb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Kj));
        int i3 = svb.w7;
        t7 t7Var = this.K1;
        arrayList.add(new swb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.x7));
        int i4 = svb.Lj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i4));
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Mj));
        int i5 = svb.E8;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i5));
        int i6 = svb.G8;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i4));
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i5));
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i6));
        q20 q20Var = this.z1;
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = svb.i6;
        arrayList.add(new swb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        arrayList.add(new swb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        r20 r20Var = this.A1;
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new swb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        int i8 = svb.X5;
        arrayList.add(new swb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i8));
        arrayList.add(new swb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i8));
        arrayList.add(new swb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        c30 c30Var = this.y1;
        arrayList.add(new swb(c30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(c30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        c30 c30Var2 = this.B1;
        arrayList.add(new swb(c30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(c30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.xj));
        return arrayList;
    }

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.P0():void");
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
                c8[] c8VarArr = this.O1;
                if (i < c8VarArr.length) {
                    if (!z2 && A0(f, P2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = svb.Fi;
                        c8Var.d(svb.w0(i2, this.H0), svb.w0(i2, this.H0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = svb.E8;
                        c8Var2.d(svb.w0(i3, this.H0), svb.w0(i3, this.H0));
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

    public final void R0(defpackage.k97 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.R0(k97, boolean):void");
    }

    public final void S0() {
        int i = fma.N0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232580);
                int i2 = svb.Mj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(svb.w0(i2, this.H0));
                svb.H1(t7Var.getBackground(), svb.w0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(fg6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (fma.I0) {
            if (i == 0) {
                t7Var.setIcon(2131232581);
            } else {
                t7Var.setIcon(2131232578);
            }
        } else if (fma.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232575);
            } else {
                t7Var.setIcon(2131232577);
            }
        } else {
            t7Var.setIcon(2131232579);
        }
        if (i == 0 && !fma.I0 && !fma.J0) {
            int i3 = svb.Lj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(svb.w0(i3, this.H0));
            svb.H1(t7Var.getBackground(), svb.w0(svb.i6, this.H0), true);
            t7Var.setContentDescription(fg6.M0(2131754781, null));
            return;
        }
        int i4 = svb.Mj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(svb.w0(i4, this.H0));
        svb.H1(t7Var.getBackground(), svb.w0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (fma.I0) {
                t7Var.setContentDescription(fg6.M0(2131744995, null));
                return;
            } else {
                t7Var.setContentDescription(fg6.M0(2131745699, null));
                return;
            }
        }
        t7Var.setContentDescription(fg6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, fma.I0);
        I0(this.U1, fma.J0);
        boolean z2 = false;
        if (fma.N0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (fma.N0 == 2) {
            z2 = true;
        }
        I0(this.R1, z2);
    }

    public final void U0() {
        int i;
        int w0;
        int i2;
        int i3;
        if (this.j2) {
            i = svb.a7;
        } else {
            i = svb.h5;
        }
        int w02 = svb.w0(i, this.H0);
        if (w02 != this.J2) {
            this.J2 = w02;
            o0(w02);
        }
        int w03 = svb.w0(svb.Lj, this.H0);
        q20 q20Var = this.z1;
        if (q20Var != null) {
            q20Var.h(w03, "Triangle 3");
            q20Var.h(w03, "Triangle 4");
            q20Var.h(w03, "Rectangle 4");
        }
        r20 r20Var = this.A1;
        if (r20Var != null) {
            r20Var.h(w03, "Triangle 3");
            r20Var.h(w03, "Triangle 4");
            r20Var.h(w03, "Rectangle 4");
        }
        d30 d30Var = this.I1;
        if (d30Var != null) {
            d30Var.setOuterColor(svb.w0(svb.Kj, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.z().r0;
            if (!A0(f, 1.0f)) {
                i2 = svb.Fi;
            } else {
                i2 = svb.x7;
            }
            int w04 = svb.w0(i2, this.H0);
            mwa mwaVar = this.L1;
            if (mwaVar != null) {
                mwaVar.a.u(w04);
                Paint paint = mwaVar.b;
                if (paint != null) {
                    paint.setColor(w04);
                }
            }
            svb.H1(t7Var.getBackground(), w04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = svb.Fi;
                    } else {
                        i3 = svb.E8;
                    }
                    int w05 = svb.w0(i3, this.H0);
                    c8VarArr[i4].d(w05, w05);
                }
                i4++;
            }
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            s20 s20Var = this.F1;
            if (s20Var != null && s20Var.b()) {
                z = true;
            }
            int w06 = svb.w0(svb.E8, this.H0);
            int w07 = svb.w0(svb.F8, this.H0);
            int i5 = svb.Di;
            c8Var.f(w06, w07, svb.w0(i5, this.H0), z);
            c8 c8Var2 = this.E1;
            if (s20Var != null && s20Var.b()) {
                w0 = svb.r1(0.1f, svb.w0(i5, this.H0));
            } else {
                w0 = svb.w0(svb.i6, this.H0);
            }
            c8Var2.setSelectorColor(w0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.V0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        o20 o20Var = this.X1;
        if (view != o20Var) {
            return false;
        }
        o20Var.layout(0, 0, o20Var.getMeasuredWidth(), o20Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        m30 m30Var;
        k97 messageObject;
        m30 m30Var2;
        k97 messageObject2;
        k97 k97Var;
        int i3 = yt7.j2;
        int i4 = yt7.h2;
        int i5 = yt7.i2;
        t20 t20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == yt7.g2) {
                k97 k97Var2 = MediaController.z().v0;
                if (k97Var2 != null && k97Var2.J3()) {
                    R0(k97Var2, false);
                    return;
                }
                return;
            } else if (i == yt7.O4) {
                Q0(true);
                return;
            } else {
                int i7 = yt7.M0;
                k30 k30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    k30Var.f();
                    return;
                } else if (i == yt7.N0) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    k30Var.f();
                    if (fma.J0) {
                        t20Var.G0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        l96 l96Var = this.o1;
                        l96Var.K0();
                        int M0 = l96Var.M0();
                        if (M0 != -1) {
                            View m = l96Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            l96Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == yt7.a2) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == yt7.Z1) {
                    if (((String) objArr[0]).equals(this.q2) && (k97Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = df4.H(this.a).u(this.q2, k97Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            jxa jxaVar = this.d2;
                            jxaVar.m.i = f * 1000.0f;
                            jxaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == yt7.Y3) {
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
            if (((k97) objArr[0]).T == 0) {
                int childCount = t20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = t20Var.getChildAt(i8);
                    if ((childAt instanceof m30) && (messageObject2 = (m30Var2 = (m30) childAt).getMessageObject()) != null && (k97.R4(messageObject2.k) || messageObject2.J3())) {
                        m30Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = t20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = t20Var.getChildAt(i9);
                if ((childAt2 instanceof m30) && (messageObject = (m30Var = (m30) childAt2).getMessageObject()) != null && (k97.R4(messageObject.k) || messageObject.J3())) {
                    m30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
                    N0();
                } else if (this.w2 == 1 && this.x2 != -1.0f) {
                    p1 p1Var = this.D2;
                    ul.r(p1Var);
                    this.A2 = 0L;
                    p1Var.run();
                    this.x2 = -1.0f;
                }
            }
        }
        yi2 yi2Var = this.D1;
        if (yi2Var != null) {
            yi2Var.a(yo.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt7.f(this.a).n(this, yt7.h2);
        yt7.f(this.a).n(this, yt7.i2);
        yt7.f(this.a).n(this, yt7.j2);
        yt7.f(this.a).n(this, yt7.g2);
        yt7.f(this.a).n(this, yt7.a2);
        yt7.f(this.a).n(this, yt7.Z1);
        yt7.f(this.a).n(this, yt7.M0);
        yt7.f(this.a).n(this, yt7.N0);
        yt7.f(this.a).n(this, yt7.Y3);
        yt7.e().n(this, yt7.O4);
        ss3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        o20 o20Var = this.X1;
        if (view == o20Var) {
            hy0 hy0Var = this.c;
            o20Var.measure(View.MeasureSpec.makeMeasureSpec(hy0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hy0Var.getMeasuredHeight(), 1073741824));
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
            if4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && qo2.h(svb.w0(svb.h5, this.H0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.B2) {
                    this.B2 = z;
                    ul.n3(this, z);
                }
            }
        } catch (Exception e3) {
            if4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        a30 a30Var = this.i1;
        if (a30Var != null && a30Var.o0) {
            a30Var.s(true);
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
        int w0;
        int i;
        boolean z = true;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            if (!A0(MediaController.z().r0, 1.0f)) {
                i = svb.Fi;
            } else {
                i = svb.x7;
            }
            int w02 = svb.w0(i, this.H0);
            mwa mwaVar = this.L1;
            if (mwaVar != null) {
                mwaVar.a.u(w02);
                Paint paint = mwaVar.b;
                if (paint != null) {
                    paint.setColor(w02);
                }
            }
            t7Var.setBackground(svb.f0(w02 & 436207615, 1, ul.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            s20 s20Var = this.F1;
            z = (s20Var == null || !s20Var.b()) ? false : false;
            int w03 = svb.w0(svb.E8, this.H0);
            int w04 = svb.w0(svb.F8, this.H0);
            int i2 = svb.Di;
            c8Var.f(w03, w04, svb.w0(i2, this.H0), z);
            c8 c8Var2 = this.E1;
            if (s20Var != null && s20Var.b()) {
                w0 = svb.r1(0.1f, svb.w0(i2, this.H0));
            } else {
                w0 = svb.w0(svb.i6, this.H0);
            }
            c8Var2.setSelectorColor(w0);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.Gj));
        hashSet.add(Integer.valueOf(svb.Kj));
        hashSet.add(Integer.valueOf(svb.Jj));
        hashSet.add(Integer.valueOf(svb.Zd));
        hashSet.add(Integer.valueOf(svb.ae));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.md));
        hashSet.add(Integer.valueOf(svb.ld));
        hashSet.add(Integer.valueOf(svb.af));
        hashSet.add(Integer.valueOf(svb.Ec));
        hashSet.add(Integer.valueOf(svb.Ze));
    }

    public final sy5 y0(sy5 sy5Var, k97 k97Var) {
        long j;
        kh7 G1 = qh7.s1(this.a).G1();
        TLRPC.Document F0 = k97Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        sy5 M = sy5Var.M();
        M.b(2131231246, fg6.M0(2131753741, null), new uo1(sy5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, fg6.M0(2131753898, null), new h20(this, k97Var, sy5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, fg6.M0(2131753895, null), new h20(this, k97Var, sy5Var, (byte) 1), false);
        M.b(2131231796, fg6.M0(2131753899, null), new h20(this, k97Var, sy5Var, (byte) 2), false);
        M.k();
        M.p(12, ul.M(200.0f), fg6.M0(2131753900, null));
        return M;
    }

    public final void z0() {
        t7 t7Var = this.Q1;
        int w0 = svb.w0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int w02 = svb.w0(svb.Lj, this.H0);
        int w03 = svb.w0(svb.i6, this.H0);
        if (!this.K2 || w0 != this.L2) {
            this.L2 = w0;
            t7Var.setIconColor(w0);
        }
        boolean z = this.K2;
        t7 t7Var2 = this.C1;
        if (!z || w02 != this.M2) {
            this.M2 = w02;
            t7Var2.setIconColor(w02);
        }
        if (!this.K2 || w03 != this.N2) {
            this.N2 = w03;
            svb.H1(t7Var.getBackground(), w03, true);
            svb.H1(t7Var2.getBackground(), w03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(svb.w0(svb.Kj, this.H0));
        T0();
        int i = svb.G8;
        t7Var.I(svb.w0(i, this.H0));
        int i2 = svb.E8;
        t7Var2.O(svb.w0(i2, this.H0), false);
        t7Var2.O(svb.w0(i2, this.H0), true);
        t7Var2.I(svb.w0(i, this.H0));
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
