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
public final class f30 extends ky0 implements as7, ks3 {
    public static f30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final l20 A1;
    public long A2;
    public final w20 B1;
    public boolean B2;
    public final r7 C1;
    public float C2;
    public final ti2 D1;
    public final p1 D2;
    public a8 E1;
    public q20 E2;
    public final m20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final l86 H1;
    public final s20 H2;
    public final x20 I1;
    public ValueAnimator I2;
    public final ura J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final rua L1;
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
    public final sk8 W1;
    public final i20 X1;
    public final af0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final nva d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final u20 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public ug7 l2;
    public boolean m1;
    public ArrayList m2;
    public final n20 n1;
    public t87 n2;
    public final v86 o1;
    public boolean o2;
    public final e30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final i20 t1;
    public int t2;
    public final a61 u1;
    public final int u2;
    public final a61 v1;
    public final LaunchActivity v2;
    public final iy5 w1;
    public int w2;
    public final v20 x1;
    public float x2;
    public final w20 y1;
    public int y2;
    public final k20 z1;
    public long z2;

    public f30(Activity activity, final stb stbVar) {
        super(1, stbVar, (Context) activity, true);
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
        this.H2 = new s20(this);
        this.n = true;
        F();
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null) {
            i = t87Var.K1;
            this.a = i;
        } else {
            i = ygc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ms3.q(i).k();
        es7.f(this.a).b(this, es7.f2);
        es7.f(this.a).b(this, es7.g2);
        es7.f(this.a).b(this, es7.h2);
        es7.f(this.a).b(this, es7.e2);
        es7.f(this.a).b(this, es7.Y1);
        es7.f(this.a).b(this, es7.X1);
        es7.f(this.a).b(this, es7.K0);
        es7.f(this.a).b(this, es7.L0);
        es7.f(this.a).b(this, es7.W3);
        es7.e().b(this, es7.M4);
        t20 t20Var = new t20(this, activity);
        this.b = t20Var;
        t20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        u20 u20Var = new u20(this, activity, stbVar, (byte) 0);
        this.i1 = u20Var;
        u20Var.setBackgroundColor(0);
        u20Var.setBackButtonImage(2131231246);
        int i5 = xtb.Fj;
        vub.l(u20Var, 1, i5, stbVar);
        vub.l(u20Var, 3, xtb.Ej, stbVar);
        vub.l(u20Var, 5, i5, stbVar);
        vub.l(u20Var, 6, xtb.Gj, stbVar);
        u20Var.setOccupyStatusBar(true);
        r6 w = u20Var.w();
        w.setLayoutParams(tye.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        vub.h(xtb.h5, stbVar, view);
        u20Var.addView(view, 0, tye.e(-1, -1, 119));
        view.setAlpha(0.0f);
        u20Var.setAlpha(0.0f);
        u20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        vub.h(xtb.V5, stbVar, view3);
        i20 i20Var = new i20(this, activity, (byte) 2);
        this.t1 = i20Var;
        v20 v20Var = new v20(this, activity);
        this.x1 = v20Var;
        i20Var.addView(v20Var, tye.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var = new w20(this, activity, activity, (byte) 0);
        this.y1 = w20Var;
        i20Var.addView(w20Var, tye.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var2 = new w20(this, activity, activity, (byte) 1);
        this.B1 = w20Var2;
        i20Var.addView(w20Var2, tye.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        x20 x20Var = new x20(this, activity, stbVar);
        this.I1 = x20Var;
        x20Var.setLineWidth(4);
        x20Var.setDelegate(new ls9(this, (byte) 7));
        x20Var.setReportChanges(true);
        i20Var.addView(x20Var, tye.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        nva nvaVar = new nva(new pn4(0.0f));
        ova ovaVar = new ova();
        ovaVar.b(750.0f);
        ovaVar.a(1.0f);
        nvaVar.m = ovaVar;
        nvaVar.b(new f20(this, (byte) 0));
        this.d2 = nvaVar;
        l86 l86Var = new l86(activity);
        this.H1 = l86Var;
        l86Var.setVisibility(4);
        vub.h(xtb.Kj, stbVar, l86Var);
        l86Var.setProgressColor(xtb.v0(xtb.Mj, this.H0));
        i20Var.addView(l86Var, tye.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        ura uraVar = new ura(activity);
        this.J1 = uraVar;
        uraVar.setTextSize(12);
        uraVar.l("0:00", false);
        int i6 = xtb.Jj;
        vub.W(uraVar, i6, stbVar);
        uraVar.setImportantForAccessibility(2);
        i20Var.addView(uraVar, tye.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        vub.X(textView, i6, stbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        i20Var.addView(textView, tye.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, xtb.v0(i6, this.H0), false, stbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-ol.M(224.0f));
        r7Var.setContentDescription(pf6.M0(2131754800, null));
        r7Var.setDelegate(new s10(this, (byte) 0));
        rua ruaVar = new rua();
        this.L1 = ruaVar;
        r7Var.setIcon(ruaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), stbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new t10(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232381, pf6.M0(2131744909, null));
        a8VarArr[1] = r7Var.e(1, 2131232380, pf6.M0(2131744910, null));
        a8VarArr[2] = r7Var.e(2, 2131232379, pf6.M0(2131744911, null));
        a8VarArr[3] = r7Var.e(3, 2131232378, pf6.M0(2131744913, null));
        a8VarArr[4] = r7Var.e(4, 2131232383, pf6.M0(2131744907, null));
        a8VarArr[5] = r7Var.e(5, 2131232382, pf6.M0(2131744908, null));
        if (ol.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(ol.M(8.0f));
        r7Var.setAdditionalYOffset(-ol.M(400.0f));
        r7Var.setShowedFromBottom(true);
        i20Var.addView(r7Var, tye.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, stbVar, (byte) 1));
        Q0(false);
        i20 i20Var2 = new i20(this, activity, (byte) 0);
        i20Var.addView(i20Var2, tye.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, stbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-ol.M(166.0f));
        int i7 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i7, this.H0), 1, ol.M(18.0f));
        rub M = vub.M(i7);
        r7Var2.setBackground(f0);
        vub.j(r7Var2, f0, null, M, stbVar);
        i20Var2.addView(r7Var2, tye.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        f30Var.T0();
                        f30Var.Q1.U(null, null);
                        return;
                    default:
                        m20 m20Var = f30Var.F1;
                        t87 t87Var2 = MediaController.y().v0;
                        if (t87Var2 != null) {
                            boolean z3 = true;
                            cy5 J = cy5.J(f30Var.c, f30Var.H0, view4, true);
                            cy5 y0 = f30Var.y0(J, t87Var2);
                            if (!f30Var.D0()) {
                                J.l(2131232398, pf6.M0(2131753901, null), new z10(J, y0, (byte) 0), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, pf6.M0(2131750539, null), new a20(f30Var, J, (byte) 0), !f30Var.o2);
                            J.l(2131232373, pf6.M0(2131745174, null), new a20(f30Var, J, (byte) 1), !f30Var.o2);
                            if (t87Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, pf6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), z3);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(pf6.M0(2131743230, null), 2131231919, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, tye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(2131232116, new a20(f30Var, J, (byte) 3), pf6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = r7Var2.e(3, 2131232576, pf6.M0(2131745987, null));
        this.S1 = r7Var2.e(4, 2131232575, pf6.M0(2131745990, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.T1 = r7Var2.e(2, 2131232577, pf6.M0(2131745037, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.U1 = r7Var2.e(1, 2131232571, pf6.M0(2131745741, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new s10(this, (byte) 1));
        int i8 = xtb.Nj;
        int v0 = xtb.v0(i8, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        k20 k20Var = new k20(this, activity, scaledTouchSlop);
        this.z1 = k20Var;
        viewArr[1] = k20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k20Var.setScaleType(scaleType);
        k20Var.f(2131624139, 20, 20, null);
        k20Var.h(v0, "Triangle 3");
        k20Var.h(v0, "Triangle 4");
        k20Var.h(v0, "Rectangle 4");
        eg0 f02 = xtb.f0(xtb.v0(i7, this.H0), 1, ol.M(22.0f));
        rub M2 = vub.M(i7);
        k20Var.setBackground(f02);
        vub.j(k20Var, f02, null, M2, stbVar);
        i20Var2.addView(k20Var, tye.e(48, 48, 51));
        k20Var.setContentDescription(pf6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        sk8 sk8Var = new sk8(28);
        this.W1 = sk8Var;
        imageView.setImageDrawable(sk8Var);
        sk8Var.a(!MediaController.y().F(), false);
        vub.s(imageView, i8, stbVar, PorterDuff.Mode.MULTIPLY);
        eg0 f03 = xtb.f0(xtb.v0(i7, this.H0), 1, ol.M(24.0f));
        rub M3 = vub.M(i7);
        imageView.setBackground(f03);
        vub.j(imageView, f03, null, M3, stbVar);
        i20Var2.addView(imageView, tye.e(48, 48, 51));
        imageView.setOnClickListener(new v10((byte) 0));
        l20 l20Var = new l20(this, activity, scaledTouchSlop);
        this.A1 = l20Var;
        viewArr[3] = l20Var;
        l20Var.setScaleType(scaleType);
        l20Var.f(2131624139, 20, 20, null);
        l20Var.h(v0, "Triangle 3");
        l20Var.h(v0, "Triangle 4");
        l20Var.h(v0, "Rectangle 4");
        l20Var.setRotation(180.0f);
        eg0 f04 = xtb.f0(xtb.v0(i7, this.H0), 1, ol.M(22.0f));
        rub M4 = vub.M(i7);
        l20Var.setBackground(f04);
        vub.j(l20Var, f04, null, M4, stbVar);
        i20Var2.addView(l20Var, tye.e(48, 48, 51));
        l20Var.setContentDescription(pf6.M0(2131747968, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, stbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        ti2 ti2Var = new ti2(activity, 2131231250, stbVar);
        this.D1 = ti2Var;
        r7Var3.setIcon(ti2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-ol.M(197.0f));
        eg0 f05 = xtb.f0(xtb.v0(i7, this.H0), 1, ol.M(18.0f));
        rub M5 = vub.M(i7);
        r7Var3.setBackground(f05);
        vub.j(r7Var3, f05, null, M5, stbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        f30Var.T0();
                        f30Var.Q1.U(null, null);
                        return;
                    default:
                        m20 m20Var = f30Var.F1;
                        t87 t87Var2 = MediaController.y().v0;
                        if (t87Var2 != null) {
                            boolean z3 = true;
                            cy5 J = cy5.J(f30Var.c, f30Var.H0, view4, true);
                            cy5 y0 = f30Var.y0(J, t87Var2);
                            if (!f30Var.D0()) {
                                J.l(2131232398, pf6.M0(2131753901, null), new z10(J, y0, (byte) 0), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, pf6.M0(2131750539, null), new a20(f30Var, J, (byte) 0), !f30Var.o2);
                            J.l(2131232373, pf6.M0(2131745174, null), new a20(f30Var, J, (byte) 1), !f30Var.o2);
                            if (t87Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, pf6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), z3);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(pf6.M0(2131743230, null), 2131231919, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, tye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(2131232116, new a20(f30Var, J, (byte) 3), pf6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        i20Var2.addView(r7Var3, tye.e(48, 48, 51));
        m20 m20Var = new m20(this, activity, (byte) 0);
        this.F1 = m20Var;
        this.G1 = true;
        try {
            m20Var.setRouteSelector(ie1.c(activity).a());
        } catch (Exception e) {
            ve4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        ti2 ti2Var2 = this.D1;
        if (ti2Var2 != null) {
            ti2Var2.a(so.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new s10(this, (byte) 2));
        this.C1.setContentDescription(pf6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, tye.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        vub.s(imageView2, xtb.W5, stbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, tye.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = xtb.X5;
        vub.X(textView2, i10, stbVar);
        textView2.setGravity(17);
        textView2.setText(pf6.M0(2131747961, null));
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView2, tye.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        vub.X(textView3, i10, stbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView3, tye.t(-2, -2, 17, 0, 6, 0, 0));
        n20 n20Var = new n20(this, activity);
        this.n1 = n20Var;
        n20Var.setClipToPadding(false);
        getContext();
        v86 v86Var = new v86(1, false);
        this.o1 = v86Var;
        n20Var.setLayoutManager(v86Var);
        n20Var.setHorizontalScrollBarEnabled(false);
        n20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(n20Var, tye.e(-1, -1, 51));
        e30 e30Var = new e30(this, activity);
        this.p1 = e30Var;
        n20Var.setAdapter(e30Var);
        vub.l(n20Var, 21, xtb.A5, stbVar);
        n20Var.setOnItemClickListener(new m5((byte) 1));
        n20Var.setOnItemLongClickListener(new s10(this, (byte) 3));
        n20Var.setOnScrollListener(new y(this, (byte) 5));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.u1 = a61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new mo2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) pf6.M0(2131753910, null));
        a61Var.setText(spannableStringBuilder);
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                stb stbVar2 = stbVar;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        t87 t87Var2 = MediaController.y().v0;
                        if (t87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(t87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, stbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        t87 t87Var3 = MediaController.y().v0;
                        if (t87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(t87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, stbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(a61Var, tye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        a61 a61Var2 = new a61(stbVar, activity, true);
        a61Var2.setRoundRadius(24);
        a61Var2.e();
        this.v1 = a61Var2;
        a61Var2.setText(pf6.M0(2131753902, null));
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                stb stbVar2 = stbVar;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        t87 t87Var2 = MediaController.y().v0;
                        if (t87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(t87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, stbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        t87 t87Var3 = MediaController.y().v0;
                        if (t87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(t87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, stbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(a61Var2, tye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ug7 ug7Var = MediaController.y().R0;
        this.l2 = ug7Var;
        if (ug7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.y().S0;
        if (D0()) {
            r6Var = w;
            this.Z1 = r6Var.a(8, 2131232050);
        } else {
            r6Var = w;
        }
        r7 a = r6Var.a(0, 2131232506);
        a.N();
        a.I = new o20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(pf6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(pf6.M0(2131745551, null));
        int i11 = xtb.Fj;
        vub.X(searchField, i11, stbVar);
        vub.D(searchField, xtb.Jj, stbVar);
        vub.l(searchField, 30, i11, stbVar);
        if (z) {
            n20Var.y1();
            o0(xtb.v0(xtb.a7, stbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            s20 s20Var = this.H2;
            u20 u20Var2 = this.i1;
            s20Var.getClass();
            s20Var.b(u20Var2, 0.0f);
        }
        if (this.m2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        e30Var.h = z2;
        if (z2) {
            n20Var.setVisibility(0);
            n20Var.setTranslationY(0.0f);
        } else {
            n20Var.setVisibility(8);
            n20Var.setTranslationY(ol.q.y);
        }
        e30Var.f();
        this.i1.setTitle(pf6.M0(2131753937, null));
        ug7 ug7Var2 = this.l2;
        if (ug7Var2 != null) {
            int i12 = (ug7Var2.b > ygc.h(this.a).e() ? 1 : (ug7Var2.b == ygc.h(this.a).e() ? 0 : -1));
            u20 u20Var3 = this.i1;
            if (i12 == 0) {
                u20Var3.setTitle(pf6.M0(2131746357, null));
            } else {
                u20Var3.setTitle(pf6.a0(null, null, 2131746358, uh3.s(this.l2.b)));
            }
        } else if (t87Var != null && MediaController.y().D0 == null) {
            long B0 = t87.B0(t87Var.k);
            boolean B = uh3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = zg7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = zg7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(ix2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == ygc.h(i13).e()) {
                int i14 = (t87Var.P1() > 2666000L ? 1 : (t87Var.P1() == 2666000L ? 0 : -1));
                u20 u20Var4 = this.i1;
                if (i14 == 0) {
                    u20Var4.setTitle(pf6.M0(2131754237, null));
                } else {
                    u20Var4.setTitle(pf6.M0(2131745616, null));
                }
            } else {
                boolean D = uh3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = zg7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(ix2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = zg7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            a61Var.setVisibility(8);
            a61Var2.setVisibility(8);
            iy5 iy5Var = new iy5(new p20(this, (byte) 0));
            this.w1 = iy5Var;
            iy5Var.h(n20Var);
        }
        ViewGroup viewGroup2 = this.b;
        i20 i20Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(i20Var3, tye.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, ol.f1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = ol.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = ol.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, tye.c(3.0f, -1));
        this.b.addView(this.i1);
        i20 i20Var4 = new i20(this, activity, (byte) 1);
        this.X1 = i20Var4;
        i20Var4.setAlpha(0.0f);
        i20Var4.setVisibility(4);
        this.c.addView(i20Var4);
        af0 af0Var = new af0(activity);
        this.Y1 = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setRoundRadius(ol.M(8.0f));
        af0Var.setScaleX(0.9f);
        af0Var.setScaleY(0.9f);
        i20Var4.addView(af0Var, tye.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && e30Var.b() == 0) {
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

    public static dr5 C0(t87 t87Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = t87Var.F0();
        if (F0 != null) {
            photoSize = qe4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return dr5.c(photoSize, F0);
        }
        String u0 = t87Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return dr5.g(u0);
    }

    public final void B0(t87 t87Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = ygc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = jg4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        rl3 rl3Var = new rl3(j);
        if (t87Var.e1() < 0) {
            if (!(t87Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) t87Var.F0();
            t = null;
        } else {
            t = jg4.t(t87Var);
            tL_document = null;
        }
        rl3Var.E2 = new au(this, t, tL_document, t87Var, (byte) 1);
        launchActivity.t0(rl3Var);
        dismiss();
    }

    public final boolean D0() {
        ug7 ug7Var = this.l2;
        if (ug7Var != null && ug7Var.b == ygc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(t87Var);
            } else if (i == 2) {
                K0(t87Var);
            } else if (i == 4) {
                int i2 = ygc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = t87.B0(t87Var.k);
                if (uh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", t87Var.e1());
                es7.f(this.a).k(es7.s, new Object[0]);
                launchActivity.u0(new bw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(t87Var);
            } else if (i == 6) {
                aj2.z().P(MediaController.y().w());
                this.F1.performClick();
            } else if (i == 7) {
                G0(t87Var, false, new w10(this, t87Var, (byte) 0), false);
            } else if (i == 8) {
                c7a c7aVar = new c7a(getContext(), true, null, new y10(this, (byte) 0), null);
                c7aVar.Y1 = true;
                c7aVar.Q1 = false;
                c7aVar.f2.O(true);
                c7aVar.show();
            }
        }
    }

    public final void F0(t87 t87Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || d21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = qe4.C(t87Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = t87Var.S0();
        }
        String str2 = C;
        String str3 = t87Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !cq1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            qe4.H(this.a);
            str3 = qe4.O(t87Var.k, false, true).toString();
        }
        if (t87Var.F0() != null) {
            str = t87Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.f0(str5, this.v2, 3, str2, str4, new y10(this, (byte) 1));
    }

    public final void G0(t87 t87Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = t87Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new c20(this, z2, t87Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.H0(boolean):boolean");
    }

    public final void I0(a8 a8Var, boolean z) {
        if (z) {
            int i = xtb.Oj;
            a8Var.setTextColor(xtb.v0(i, this.H0));
            a8Var.setIconColor(xtb.v0(i, this.H0));
            return;
        }
        int i2 = xtb.E8;
        a8Var.setTextColor(xtb.v0(i2, this.H0));
        a8Var.setIconColor(xtb.v0(i2, this.H0));
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        a61 a61Var = this.v1;
        a61 a61Var2 = this.u1;
        if (!D0 && !this.o2) {
            a61Var2.setVisibility(0);
            a61Var.setVisibility(0);
            ViewPropertyAnimator animate = a61Var2.animate();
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
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final f30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    f30 f30Var = this.b;
                    switch (b) {
                        case 0:
                            a61 a61Var3 = f30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            a61Var3.setVisibility(i);
                            return;
                        default:
                            a61 a61Var4 = f30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            a61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = a61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final f30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    f30 f30Var = this.b;
                    switch (b) {
                        case 0:
                            a61 a61Var3 = f30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            a61Var3.setVisibility(i);
                            return;
                        default:
                            a61 a61Var4 = f30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            a61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        a61Var2.setVisibility(8);
        a61Var.setVisibility(8);
    }

    public final void K0(defpackage.t87 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.K0(t87):void");
    }

    @Override
    public final int L() {
        i20 i20Var = this.t1;
        if (i20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return i20Var.getMeasuredHeight() + this.r0;
        }
        int M = ol.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = ol.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + ol.m);
    }

    public final void L0(boolean z, boolean z2) {
        af0 af0Var = this.Y1;
        i20 i20Var = this.X1;
        if (z) {
            if (i20Var.getVisibility() != 0 && !this.b2) {
                i20Var.setTag(1);
                v20 v20Var = this.x1;
                af0Var.setImageBitmap(v20Var.a[v20Var.b ? 1 : 0].getImageReceiver().n());
                this.b2 = true;
                wz9.d(new t10(this, (byte) 1));
                i20Var.setVisibility(0);
                i20Var.animate().alpha(1.0f).setDuration(180L).setListener(new r20(this, (byte) 0)).start();
                af0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (i20Var.getVisibility() != 0) {
        } else {
            i20Var.setTag(null);
            if (z2) {
                this.b2 = true;
                i20Var.animate().alpha(0.0f).setDuration(180L).setListener(new r20(this, (byte) 1)).start();
                af0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            i20Var.setAlpha(0.0f);
            i20Var.setVisibility(4);
            af0Var.setImageBitmap(null);
            af0Var.setScaleX(0.9f);
            af0Var.setScaleY(0.9f);
        }
    }

    public final void M0(g30 g30Var, t87 t87Var) {
        boolean z;
        cy5 J = cy5.J(this.c, this.H0, g30Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232173, pf6.M0(2131750539, null), new b20(this, J, t87Var, (byte) 3), !this.o2);
            J.l(2131232373, pf6.M0(2131745174, null), new b20(this, J, t87Var, (byte) 4), !this.o2);
            J.b(2131232116, pf6.M0(2131751555, null), new b20(this, t87Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, pf6.M0(2131753901, null), new z10(J, y0(J, t87Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, pf6.M0(2131750539, null), new b20(this, J, t87Var, (byte) 6), !this.o2);
            J.l(2131232371, pf6.M0(2131745174, null), new b20(this, J, t87Var, (byte) 7), !this.o2);
            if (t87Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, pf6.M0(2131745057, null), new w10(this, t87Var, (byte) 1), z);
        }
        if (pf6.a0) {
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
            ol.r(p1Var);
            ol.d3(p1Var);
        }
    }

    public final void O0() {
        int i;
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.t1.getVisibility() == 0) {
            i = ol.M(150.0f);
        } else {
            i = -ol.M(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        r10 r10Var = new r10(this, (byte) 0);
        int i = xtb.Fj;
        arrayList.add(new xub(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        int i2 = xtb.Jj;
        arrayList.add(new xub(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (wub) null, xtb.h5));
        arrayList.add(new xub(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Mj));
        int i3 = xtb.w7;
        r7 r7Var = this.K1;
        arrayList.add(new xub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.x7));
        int i4 = xtb.Nj;
        r7 r7Var2 = this.Q1;
        arrayList.add(new xub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new xub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Oj));
        int i5 = xtb.E8;
        arrayList.add(new xub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        int i6 = xtb.G8;
        arrayList.add(new xub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new xub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new xub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        arrayList.add(new xub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        k20 k20Var = this.z1;
        arrayList.add(new xub(k20Var, new l79[]{k20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xub(k20Var, new l79[]{k20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xub(k20Var, new l79[]{k20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = xtb.i6;
        arrayList.add(new xub(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i7));
        arrayList.add(new xub(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i7));
        l20 l20Var = this.A1;
        arrayList.add(new xub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new xub(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i7));
        int i8 = xtb.X5;
        arrayList.add(new xub(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i8));
        arrayList.add(new xub(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i8));
        arrayList.add(new xub(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        w20 w20Var = this.y1;
        arrayList.add(new xub(w20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(w20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        w20 w20Var2 = this.B1;
        arrayList.add(new xub(w20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(w20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.zj));
        return arrayList;
    }

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.P0():void");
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
                a8[] a8VarArr = this.O1;
                if (i < a8VarArr.length) {
                    if (!z2 && A0(f, P2[i])) {
                        a8 a8Var = a8VarArr[i];
                        int i2 = xtb.Hi;
                        a8Var.d(xtb.v0(i2, this.H0), xtb.v0(i2, this.H0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = xtb.E8;
                        a8Var2.d(xtb.v0(i3, this.H0), xtb.v0(i3, this.H0));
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

    public final void R0(defpackage.t87 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.R0(t87, boolean):void");
    }

    public final void S0() {
        int i = mka.N0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232576);
                int i2 = xtb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(xtb.v0(i2, this.H0));
                xtb.F1(r7Var.getBackground(), xtb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(pf6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (mka.I0) {
            if (i == 0) {
                r7Var.setIcon(2131232577);
            } else {
                r7Var.setIcon(2131232574);
            }
        } else if (mka.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232571);
            } else {
                r7Var.setIcon(2131232573);
            }
        } else {
            r7Var.setIcon(2131232575);
        }
        if (i == 0 && !mka.I0 && !mka.J0) {
            int i3 = xtb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(xtb.v0(i3, this.H0));
            xtb.F1(r7Var.getBackground(), xtb.v0(xtb.i6, this.H0), true);
            r7Var.setContentDescription(pf6.M0(2131754781, null));
            return;
        }
        int i4 = xtb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(xtb.v0(i4, this.H0));
        xtb.F1(r7Var.getBackground(), xtb.v0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (mka.I0) {
                r7Var.setContentDescription(pf6.M0(2131745037, null));
                return;
            } else {
                r7Var.setContentDescription(pf6.M0(2131745741, null));
                return;
            }
        }
        r7Var.setContentDescription(pf6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, mka.I0);
        I0(this.U1, mka.J0);
        boolean z2 = false;
        if (mka.N0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (mka.N0 == 2) {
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
            i = xtb.a7;
        } else {
            i = xtb.h5;
        }
        int v02 = xtb.v0(i, this.H0);
        if (v02 != this.J2) {
            this.J2 = v02;
            o0(v02);
        }
        int v03 = xtb.v0(xtb.Nj, this.H0);
        k20 k20Var = this.z1;
        if (k20Var != null) {
            k20Var.h(v03, "Triangle 3");
            k20Var.h(v03, "Triangle 4");
            k20Var.h(v03, "Rectangle 4");
        }
        l20 l20Var = this.A1;
        if (l20Var != null) {
            l20Var.h(v03, "Triangle 3");
            l20Var.h(v03, "Triangle 4");
            l20Var.h(v03, "Rectangle 4");
        }
        x20 x20Var = this.I1;
        if (x20Var != null) {
            x20Var.setOuterColor(xtb.v0(xtb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.y().r0;
            if (!A0(f, 1.0f)) {
                i2 = xtb.Hi;
            } else {
                i2 = xtb.x7;
            }
            int v04 = xtb.v0(i2, this.H0);
            rua ruaVar = this.L1;
            if (ruaVar != null) {
                ruaVar.a.u(v04);
                Paint paint = ruaVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            xtb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = xtb.Hi;
                    } else {
                        i3 = xtb.E8;
                    }
                    int v05 = xtb.v0(i3, this.H0);
                    a8VarArr[i4].d(v05, v05);
                }
                i4++;
            }
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            m20 m20Var = this.F1;
            if (m20Var != null && m20Var.b()) {
                z = true;
            }
            int v06 = xtb.v0(xtb.E8, this.H0);
            int v07 = xtb.v0(xtb.F8, this.H0);
            int i5 = xtb.Fi;
            a8Var.e(v06, v07, xtb.v0(i5, this.H0), z);
            a8 a8Var2 = this.E1;
            if (m20Var != null && m20Var.b()) {
                v0 = xtb.p1(0.1f, xtb.v0(i5, this.H0));
            } else {
                v0 = xtb.v0(xtb.i6, this.H0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.V0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        i20 i20Var = this.X1;
        if (view != i20Var) {
            return false;
        }
        i20Var.layout(0, 0, i20Var.getMeasuredWidth(), i20Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        g30 g30Var;
        t87 messageObject;
        g30 g30Var2;
        t87 messageObject2;
        t87 t87Var;
        int i3 = es7.h2;
        int i4 = es7.f2;
        int i5 = es7.g2;
        n20 n20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == es7.e2) {
                t87 t87Var2 = MediaController.y().v0;
                if (t87Var2 != null && t87Var2.I3()) {
                    R0(t87Var2, false);
                    return;
                }
                return;
            } else if (i == es7.M4) {
                Q0(true);
                return;
            } else {
                int i7 = es7.K0;
                e30 e30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    e30Var.f();
                    return;
                } else if (i == es7.L0) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    e30Var.f();
                    if (mka.J0) {
                        n20Var.G0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        v86 v86Var = this.o1;
                        v86Var.K0();
                        int M0 = v86Var.M0();
                        if (M0 != -1) {
                            View m = v86Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            v86Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == es7.Y1) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == es7.X1) {
                    if (((String) objArr[0]).equals(this.q2) && (t87Var = MediaController.y().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.y().m0) {
                                    f = qe4.H(this.a).u(this.q2, t87Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            nva nvaVar = this.d2;
                            nvaVar.m.i = f * 1000.0f;
                            nvaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == es7.W3) {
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
            if (((t87) objArr[0]).T == 0) {
                int childCount = n20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = n20Var.getChildAt(i8);
                    if ((childAt instanceof g30) && (messageObject2 = (g30Var2 = (g30) childAt).getMessageObject()) != null && (t87.Q4(messageObject2.k) || messageObject2.I3())) {
                        g30Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = n20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = n20Var.getChildAt(i9);
                if ((childAt2 instanceof g30) && (messageObject = (g30Var = (g30) childAt2).getMessageObject()) != null && (t87.Q4(messageObject.k) || messageObject.I3())) {
                    g30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.y().v0 != null) {
                if (MediaController.y().F()) {
                    N0();
                } else if (this.w2 == 1 && this.x2 != -1.0f) {
                    p1 p1Var = this.D2;
                    ol.r(p1Var);
                    this.A2 = 0L;
                    p1Var.run();
                    this.x2 = -1.0f;
                }
            }
        }
        ti2 ti2Var = this.D1;
        if (ti2Var != null) {
            ti2Var.a(so.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        es7.f(this.a).n(this, es7.f2);
        es7.f(this.a).n(this, es7.g2);
        es7.f(this.a).n(this, es7.h2);
        es7.f(this.a).n(this, es7.e2);
        es7.f(this.a).n(this, es7.Y1);
        es7.f(this.a).n(this, es7.X1);
        es7.f(this.a).n(this, es7.K0);
        es7.f(this.a).n(this, es7.L0);
        es7.f(this.a).n(this, es7.W3);
        es7.e().n(this, es7.M4);
        ms3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        i20 i20Var = this.X1;
        if (view == i20Var) {
            by0 by0Var = this.c;
            i20Var.measure(View.MeasureSpec.makeMeasureSpec(by0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(by0Var.getMeasuredHeight(), 1073741824));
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
            ve4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && lo2.h(xtb.v0(xtb.h5, this.H0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.B2) {
                    this.B2 = z;
                    ol.m3(this, z);
                }
            }
        } catch (Exception e3) {
            ve4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        u20 u20Var = this.i1;
        if (u20Var != null && u20Var.o0) {
            u20Var.r(true);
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
            if (!A0(MediaController.y().r0, 1.0f)) {
                i = xtb.Hi;
            } else {
                i = xtb.x7;
            }
            int v02 = xtb.v0(i, this.H0);
            rua ruaVar = this.L1;
            if (ruaVar != null) {
                ruaVar.a.u(v02);
                Paint paint = ruaVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(xtb.f0(v02 & 436207615, 1, ol.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            m20 m20Var = this.F1;
            z = (m20Var == null || !m20Var.b()) ? false : false;
            int v03 = xtb.v0(xtb.E8, this.H0);
            int v04 = xtb.v0(xtb.F8, this.H0);
            int i2 = xtb.Fi;
            a8Var.e(v03, v04, xtb.v0(i2, this.H0), z);
            a8 a8Var2 = this.E1;
            if (m20Var != null && m20Var.b()) {
                v0 = xtb.p1(0.1f, xtb.v0(i2, this.H0));
            } else {
                v0 = xtb.v0(xtb.i6, this.H0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.Ij));
        hashSet.add(Integer.valueOf(xtb.Mj));
        hashSet.add(Integer.valueOf(xtb.Lj));
        hashSet.add(Integer.valueOf(xtb.Zd));
        hashSet.add(Integer.valueOf(xtb.ae));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.md));
        hashSet.add(Integer.valueOf(xtb.ld));
        hashSet.add(Integer.valueOf(xtb.af));
        hashSet.add(Integer.valueOf(xtb.Ec));
        hashSet.add(Integer.valueOf(xtb.Ze));
    }

    public final cy5 y0(cy5 cy5Var, t87 t87Var) {
        long j;
        tg7 G1 = zg7.s1(this.a).G1();
        TLRPC.Document F0 = t87Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        cy5 M = cy5Var.M();
        M.b(2131231246, pf6.M0(2131753741, null), new wo1(cy5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, pf6.M0(2131753898, null), new b20(this, t87Var, cy5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, pf6.M0(2131753895, null), new b20(this, t87Var, cy5Var, (byte) 1), false);
        M.b(2131231796, pf6.M0(2131753899, null), new b20(this, t87Var, cy5Var, (byte) 2), false);
        M.k();
        M.p(12, ol.M(200.0f), pf6.M0(2131753900, null));
        return M;
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        r7 r7Var = this.Q1;
        int v0 = xtb.v0(((Integer) r7Var.getTag()).intValue(), this.H0);
        int v02 = xtb.v0(xtb.Nj, this.H0);
        int v03 = xtb.v0(xtb.i6, this.H0);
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
            xtb.F1(r7Var.getBackground(), v03, true);
            xtb.F1(r7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(xtb.v0(xtb.Mj, this.H0));
        T0();
        int i = xtb.G8;
        r7Var.I(xtb.v0(i, this.H0));
        int i2 = xtb.E8;
        r7Var2.O(xtb.v0(i2, this.H0), false);
        r7Var2.O(xtb.v0(i2, this.H0), true);
        r7Var2.I(xtb.v0(i, this.H0));
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void O(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
