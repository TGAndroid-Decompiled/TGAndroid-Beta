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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class p30 extends ry0 implements tw7, mt3 {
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
    public final sb6 H1;
    public final c30 H2;
    public final h30 I1;
    public ValueAnimator I2;
    public final xxa J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final p0b L1;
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
    public final zp8 W1;
    public final s20 X1;
    public final mf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final l1b d2;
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
    public kk7 l2;
    public boolean m1;
    public ArrayList m2;
    public final x20 n1;
    public fc7 n2;
    public final cc6 o1;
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
    public final l61 u1;
    public final int u2;
    public final l61 v1;
    public final LaunchActivity v2;
    public final m16 w1;
    public int w2;
    public final f30 x1;
    public float x2;
    public final g30 y1;
    public int y2;
    public final u20 z1;
    public long z2;

    public p30(Activity activity, final k0c k0cVar) {
        super(1, k0cVar, (Context) activity, true);
        int i;
        boolean z;
        s6 s6Var;
        boolean z2;
        TLRPC.User Z1;
        int i2;
        int i3;
        int i4;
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
        F();
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            i = fc7Var.K1;
            this.a = i;
        } else {
            i = znc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ot3.q(i).k();
        xw7.f(this.a).b(this, xw7.h2);
        xw7.f(this.a).b(this, xw7.i2);
        xw7.f(this.a).b(this, xw7.j2);
        xw7.f(this.a).b(this, xw7.g2);
        xw7.f(this.a).b(this, xw7.a2);
        xw7.f(this.a).b(this, xw7.Z1);
        xw7.f(this.a).b(this, xw7.M0);
        xw7.f(this.a).b(this, xw7.N0);
        xw7.f(this.a).b(this, xw7.b4);
        xw7.e().b(this, xw7.R4);
        d30 d30Var = new d30(this, activity);
        this.b = d30Var;
        d30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        e30 e30Var = new e30(this, activity, k0cVar, (byte) 0);
        this.i1 = e30Var;
        e30Var.setBackgroundColor(0);
        e30Var.setBackButtonImage(2131231248);
        int i6 = p0c.xj;
        r1c.l(e30Var, 1, i6, k0cVar);
        r1c.l(e30Var, 3, p0c.wj, k0cVar);
        r1c.l(e30Var, 5, i6, k0cVar);
        r1c.l(e30Var, 6, p0c.yj, k0cVar);
        e30Var.setOccupyStatusBar(true);
        s6 w = e30Var.w();
        w.setLayoutParams(o6f.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        r1c.h(p0c.b5, k0cVar, view);
        e30Var.addView(view, 0, o6f.e(-1, -1, 119));
        view.setAlpha(0.0f);
        e30Var.setAlpha(0.0f);
        e30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231245);
        View view3 = new View(activity);
        this.k1 = view3;
        r1c.h(p0c.P5, k0cVar, view3);
        s20 s20Var = new s20(this, activity, (byte) 2);
        this.t1 = s20Var;
        f30 f30Var = new f30(this, activity);
        this.x1 = f30Var;
        s20Var.addView(f30Var, o6f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var = new g30(this, activity, activity, (byte) 0);
        this.y1 = g30Var;
        s20Var.addView(g30Var, o6f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var2 = new g30(this, activity, activity, (byte) 1);
        this.B1 = g30Var2;
        s20Var.addView(g30Var2, o6f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        h30 h30Var = new h30(this, activity, k0cVar);
        this.I1 = h30Var;
        h30Var.setLineWidth(4);
        h30Var.setDelegate(new vx9(this, (byte) 8));
        h30Var.setReportChanges(true);
        s20Var.addView(h30Var, o6f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        l1b l1bVar = new l1b(new to4(0.0f));
        m1b m1bVar = new m1b();
        m1bVar.b(750.0f);
        m1bVar.a(1.0f);
        l1bVar.m = m1bVar;
        l1bVar.b(new p20(this, (byte) 0));
        this.d2 = l1bVar;
        sb6 sb6Var = new sb6(activity);
        this.H1 = sb6Var;
        sb6Var.setVisibility(4);
        r1c.h(p0c.Cj, k0cVar, sb6Var);
        sb6Var.setProgressColor(p0c.u0(p0c.Ej, this.H0));
        s20Var.addView(sb6Var, o6f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        this.J1 = xxaVar;
        xxaVar.setTextSize(12);
        xxaVar.l("0:00", false);
        int i7 = p0c.Bj;
        r1c.W(xxaVar, i7, k0cVar);
        xxaVar.setImportantForAccessibility(2);
        s20Var.addView(xxaVar, o6f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        r1c.X(textView, i7, k0cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        s20Var.addView(textView, o6f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, p0c.u0(i7, this.H0), false, k0cVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-bm.M(224.0f));
        t7Var.setContentDescription(wi6.M0(2131754800, null));
        t7Var.setDelegate(new c20(this, (byte) 0));
        p0b p0bVar = new p0b();
        this.L1 = p0bVar;
        t7Var.setIcon(p0bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), k0cVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new d20(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232387, wi6.M0(2131744747, null));
        c8VarArr[1] = t7Var.e(1, 2131232386, wi6.M0(2131744748, null));
        c8VarArr[2] = t7Var.e(2, 2131232385, wi6.M0(2131744749, null));
        c8VarArr[3] = t7Var.e(3, 2131232384, wi6.M0(2131744751, null));
        c8VarArr[4] = t7Var.e(4, 2131232389, wi6.M0(2131744745, null));
        c8VarArr[5] = t7Var.e(5, 2131232388, wi6.M0(2131744746, null));
        if (bm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(bm.M(8.0f));
        t7Var.setAdditionalYOffset(-bm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        s20Var.addView(t7Var, o6f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, k0cVar, (byte) 1));
        R0(false);
        s20 s20Var2 = new s20(this, activity, (byte) 0);
        s20Var.addView(s20Var2, o6f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, k0cVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-bm.M(166.0f));
        int i8 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i8, this.H0), 1, bm.M(18.0f));
        n1c M = r1c.M(i8);
        t7Var2.setBackground(d0);
        r1c.j(t7Var2, d0, null, M, k0cVar);
        s20Var2.addView(t7Var2, o6f.e(48, 48, 51));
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
                        p30Var.U0();
                        p30Var.Q1.U(null, null);
                        return;
                    default:
                        w20 w20Var = p30Var.F1;
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null) {
                            boolean z3 = true;
                            g16 J = g16.J(p30Var.c, p30Var.H0, view4, true);
                            g16 z0 = p30Var.z0(J, fc7Var2);
                            if (!p30Var.E0()) {
                                J.l(2131232404, wi6.M0(2131753902, null), new j20(J, z0, (byte) 0), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232073);
                                }
                                J.k();
                            }
                            J.l(2131232179, wi6.M0(2131750538, null), new k20(p30Var, J, (byte) 0), !p30Var.o2);
                            J.l(2131232379, wi6.M0(2131745043, null), new k20(p30Var, J, (byte) 1), !p30Var.o2);
                            if (fc7Var2.i1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232238, wi6.M0(2131744926, null), new k20(p30Var, J, (byte) 2), z3);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(wi6.M0(2131743066, null), 2131231924, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.F2(w20Var);
                                p30Var.E1.addView(w20Var, 0, o6f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(2131232122, new k20(p30Var, J, (byte) 3), wi6.M0(2131746237, null), p30Var.E0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = t7Var2.e(3, 2131232586, wi6.M0(2131745863, null));
        this.S1 = t7Var2.e(4, 2131232585, wi6.M0(2131745866, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.T1 = t7Var2.e(2, 2131232587, wi6.M0(2131744906, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.U1 = t7Var2.e(1, 2131232581, wi6.M0(2131745616, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new c20(this, (byte) 1));
        int i9 = p0c.Fj;
        int u0 = p0c.u0(i9, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        u20 u20Var = new u20(this, activity, scaledTouchSlop);
        this.z1 = u20Var;
        viewArr[1] = u20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        u20Var.setScaleType(scaleType);
        u20Var.f(2131624141, 20, 20, null);
        u20Var.h(u0, "Triangle 3");
        u20Var.h(u0, "Triangle 4");
        u20Var.h(u0, "Rectangle 4");
        tx9 d02 = p0c.d0(p0c.u0(i8, this.H0), 1, bm.M(22.0f));
        n1c M2 = r1c.M(i8);
        u20Var.setBackground(d02);
        r1c.j(u20Var, d02, null, M2, k0cVar);
        s20Var2.addView(u20Var, o6f.e(48, 48, 51));
        u20Var.setContentDescription(wi6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        zp8 zp8Var = new zp8(28);
        this.W1 = zp8Var;
        imageView.setImageDrawable(zp8Var);
        zp8Var.a(!MediaController.y().G(), false);
        r1c.s(imageView, i9, k0cVar, PorterDuff.Mode.MULTIPLY);
        tx9 d03 = p0c.d0(p0c.u0(i8, this.H0), 1, bm.M(24.0f));
        n1c M3 = r1c.M(i8);
        imageView.setBackground(d03);
        r1c.j(imageView, d03, null, M3, k0cVar);
        s20Var2.addView(imageView, o6f.e(48, 48, 51));
        imageView.setOnClickListener(new f20((byte) 0));
        v20 v20Var = new v20(this, activity, scaledTouchSlop);
        this.A1 = v20Var;
        viewArr[3] = v20Var;
        v20Var.setScaleType(scaleType);
        v20Var.f(2131624141, 20, 20, null);
        v20Var.h(u0, "Triangle 3");
        v20Var.h(u0, "Triangle 4");
        v20Var.h(u0, "Rectangle 4");
        v20Var.setRotation(180.0f);
        tx9 d04 = p0c.d0(p0c.u0(i8, this.H0), 1, bm.M(22.0f));
        n1c M4 = r1c.M(i8);
        v20Var.setBackground(d04);
        r1c.j(v20Var, d04, null, M4, k0cVar);
        s20Var2.addView(v20Var, o6f.e(48, 48, 51));
        v20Var.setContentDescription(wi6.M0(2131747847, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, k0cVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        oj2 oj2Var = new oj2(activity, 2131231252, k0cVar);
        this.D1 = oj2Var;
        t7Var3.setIcon(oj2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-bm.M(197.0f));
        tx9 d05 = p0c.d0(p0c.u0(i8, this.H0), 1, bm.M(18.0f));
        n1c M5 = r1c.M(i8);
        t7Var3.setBackground(d05);
        r1c.j(t7Var3, d05, null, M5, k0cVar);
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
                        p30Var.U0();
                        p30Var.Q1.U(null, null);
                        return;
                    default:
                        w20 w20Var = p30Var.F1;
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null) {
                            boolean z3 = true;
                            g16 J = g16.J(p30Var.c, p30Var.H0, view4, true);
                            g16 z0 = p30Var.z0(J, fc7Var2);
                            if (!p30Var.E0()) {
                                J.l(2131232404, wi6.M0(2131753902, null), new j20(J, z0, (byte) 0), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232073);
                                }
                                J.k();
                            }
                            J.l(2131232179, wi6.M0(2131750538, null), new k20(p30Var, J, (byte) 0), !p30Var.o2);
                            J.l(2131232379, wi6.M0(2131745043, null), new k20(p30Var, J, (byte) 1), !p30Var.o2);
                            if (fc7Var2.i1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232238, wi6.M0(2131744926, null), new k20(p30Var, J, (byte) 2), z3);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(wi6.M0(2131743066, null), 2131231924, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.F2(w20Var);
                                p30Var.E1.addView(w20Var, 0, o6f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(2131232122, new k20(p30Var, J, (byte) 3), wi6.M0(2131746237, null), p30Var.E0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        s20Var2.addView(t7Var3, o6f.e(48, 48, 51));
        w20 w20Var = new w20(this, activity, (byte) 0);
        this.F1 = w20Var;
        this.G1 = true;
        try {
            w20Var.setRouteSelector(se1.c(activity).a());
        } catch (Exception e) {
            zf4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        oj2 oj2Var2 = this.D1;
        if (oj2Var2 != null) {
            oj2Var2.a(gp.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new c20(this, (byte) 2));
        this.C1.setContentDescription(wi6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, o6f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232455);
        r1c.s(imageView2, p0c.Q5, k0cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, o6f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = p0c.R5;
        r1c.X(textView2, i10, k0cVar);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131747840, null));
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView2, o6f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        r1c.X(textView3, i10, k0cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView3, o6f.t(-2, -2, 17, 0, 6, 0, 0));
        x20 x20Var = new x20(this, activity);
        this.n1 = x20Var;
        x20Var.setClipToPadding(false);
        getContext();
        cc6 cc6Var = new cc6(1, false);
        this.o1 = cc6Var;
        x20Var.setLayoutManager(cc6Var);
        x20Var.setHorizontalScrollBarEnabled(false);
        x20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(x20Var, o6f.e(-1, -1, 51));
        o30 o30Var = new o30(this, activity);
        this.p1 = o30Var;
        x20Var.setAdapter(o30Var);
        r1c.l(x20Var, 21, p0c.u5, k0cVar);
        x20Var.setOnItemClickListener(new m5((byte) 1));
        x20Var.setOnItemLongClickListener(new c20(this, (byte) 3));
        x20Var.setOnScrollListener(new y(this, (byte) 5));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        this.u1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new gp2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131753910, null));
        l61Var.setText(spannableStringBuilder);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                k0c k0cVar2 = k0cVar;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var2, true, new vc((byte) 10), false);
                            p30Var.K0(true);
                            xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, k0cVar2), 2131624189, 36);
                            return;
                        }
                        return;
                    default:
                        fc7 fc7Var3 = MediaController.y().v0;
                        if (fc7Var3 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var3, false, new vc((byte) 10), false);
                            p30Var.K0(false);
                            xu2.u(null, 2131753897, new j41((FrameLayout) p30Var.b, k0cVar2), 2131624054, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(l61Var, o6f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        l61 l61Var2 = new l61(k0cVar, activity, true);
        l61Var2.setRoundRadius(24);
        l61Var2.e();
        this.v1 = l61Var2;
        l61Var2.setText(wi6.M0(2131753903, null));
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                k0c k0cVar2 = k0cVar;
                p30 p30Var = this.b;
                switch (b) {
                    case 0:
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var2, true, new vc((byte) 10), false);
                            p30Var.K0(true);
                            xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, k0cVar2), 2131624189, 36);
                            return;
                        }
                        return;
                    default:
                        fc7 fc7Var3 = MediaController.y().v0;
                        if (fc7Var3 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var3, false, new vc((byte) 10), false);
                            p30Var.K0(false);
                            xu2.u(null, 2131753897, new j41((FrameLayout) p30Var.b, k0cVar2), 2131624054, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(l61Var2, o6f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        kk7 kk7Var = MediaController.y().R0;
        this.l2 = kk7Var;
        if (kk7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = E0();
        this.m2 = MediaController.y().S0;
        if (E0()) {
            s6Var = w;
            this.Z1 = s6Var.a(8, 2131232056);
        } else {
            s6Var = w;
        }
        t7 a = s6Var.a(0, 2131232516);
        a.N();
        a.I = new y20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(wi6.M0(2131745426, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(wi6.M0(2131745426, null));
        int i11 = p0c.xj;
        r1c.X(searchField, i11, k0cVar);
        r1c.D(searchField, p0c.Bj, k0cVar);
        r1c.l(searchField, 30, i11, k0cVar);
        if (z) {
            x20Var.z1();
            p0(p0c.u0(p0c.U6, k0cVar));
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
        this.i1.setTitle(wi6.M0(2131753937, null));
        kk7 kk7Var2 = this.l2;
        if (kk7Var2 != null) {
            int i12 = (kk7Var2.b > znc.h(this.a).e() ? 1 : (kk7Var2.b == znc.h(this.a).e() ? 0 : -1));
            e30 e30Var3 = this.i1;
            if (i12 == 0) {
                e30Var3.setTitle(wi6.M0(2131746235, null));
            } else {
                e30Var3.setTitle(wi6.a0(null, null, 2131746236, qi3.s(this.l2.b)));
            }
        } else if (fc7Var != null && MediaController.y().D0 == null) {
            long E0 = fc7.E0(fc7Var.k);
            boolean B = qi3.B(E0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = pk7.u1(i13).a1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (a1 != null && (Z1 = pk7.u1(this.a).Z1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(yx2.m(0, Z1.first_name, Z1.last_name));
                }
            } else if (E0 == znc.h(i13).e()) {
                int i14 = (fc7Var.T1() > 2666000L ? 1 : (fc7Var.T1() == 2666000L ? 0 : -1));
                e30 e30Var4 = this.i1;
                if (i14 == 0) {
                    e30Var4.setTitle(wi6.M0(2131754237, null));
                } else {
                    e30Var4.setTitle(wi6.M0(2131745491, null));
                }
            } else {
                boolean D = qi3.D(E0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User Z12 = pk7.u1(i15).Z1(Long.valueOf(E0));
                    if (Z12 != null) {
                        this.i1.setTitle(yx2.m(0, Z12.first_name, Z12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = pk7.u1(i15).M0(Long.valueOf(-E0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (E0()) {
            l61Var.setVisibility(8);
            l61Var2.setVisibility(8);
            m16 m16Var = new m16(new z20(this, (byte) 0));
            this.w1 = m16Var;
            m16Var.h(x20Var);
        }
        ViewGroup viewGroup2 = this.b;
        s20 s20Var3 = this.t1;
        int i16 = 52;
        if (!E0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(s20Var3, o6f.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, bm.i1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!E0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = bm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = bm.M(179 + ((E0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, o6f.c(3.0f, -1));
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
        s20Var4.addView(mf0Var, o6f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.m1 && o30Var.b() == 0) {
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

    public static gu5 D0(fc7 fc7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null) {
            photoSize = uf4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return gu5.c(photoSize, I0);
        }
        String v0 = fc7Var.v0(true);
        if (v0 == null) {
            return null;
        }
        return gu5.g(v0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        t7 t7Var = this.Q1;
        int u0 = p0c.u0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int u02 = p0c.u0(p0c.Fj, this.H0);
        int u03 = p0c.u0(p0c.c6, this.H0);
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
            p0c.F1(t7Var.getBackground(), u03, true);
            p0c.F1(t7Var2.getBackground(), u03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(p0c.u0(p0c.Ej, this.H0));
        U0();
        int i = p0c.A8;
        t7Var.I(p0c.u0(i, this.H0));
        int i2 = p0c.y8;
        t7Var2.O(p0c.u0(i2, this.H0), false);
        t7Var2.O(p0c.u0(i2, this.H0), true);
        t7Var2.I(p0c.u0(i, this.H0));
    }

    public final void C0(fc7 fc7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = znc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        om3 om3Var = new om3(j);
        if (fc7Var.i1() < 0) {
            if (!(fc7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) fc7Var.I0();
            t = null;
        } else {
            t = ho4.t(fc7Var);
            tL_document = null;
        }
        om3Var.E2 = new mu(this, t, tL_document, fc7Var, (byte) 1);
        launchActivity.u0(om3Var);
        dismiss();
    }

    public final boolean E0() {
        kk7 kk7Var = this.l2;
        if (kk7Var != null && kk7Var.b == znc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                C0(fc7Var);
            } else if (i == 2) {
                L0(fc7Var);
            } else if (i == 4) {
                int i2 = znc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.P0(i3);
                }
                Bundle bundle = new Bundle();
                long E0 = fc7.E0(fc7Var.k);
                if (qi3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (qi3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-E0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", fc7Var.i1());
                xw7.f(this.a).k(xw7.s, new Object[0]);
                launchActivity.v0(new zv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                G0(fc7Var);
            } else if (i == 6) {
                vj2.K().a0(MediaController.y().w());
                this.F1.performClick();
            } else if (i == 7) {
                H0(fc7Var, false, new g20(this, fc7Var, (byte) 0), false);
            } else if (i == 8) {
                oca ocaVar = new oca(getContext(), true, null, new i20(this, (byte) 0), null);
                ocaVar.Y1 = true;
                ocaVar.Q1 = false;
                ocaVar.f2.O(true);
                ocaVar.show();
            }
        }
    }

    public final void G0(fc7 fc7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || l21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = uf4.D(fc7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = fc7Var.W0();
        }
        String str2 = D;
        String str3 = fc7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !xr1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            uf4.I(this.a);
            str3 = uf4.P(fc7Var.k, false, true).toString();
        }
        if (fc7Var.I0() != null) {
            str = fc7Var.I0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.v2, 3, str2, str4, new i20(this, (byte) 1));
    }

    public final void H0(fc7 fc7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
        tLMethod_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, new m20(this, z2, fc7Var, z, runnable, j, I0));
    }

    public final boolean I0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.I0(boolean):boolean");
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = p0c.Gj;
            c8Var.setTextColor(p0c.u0(i, this.H0));
            c8Var.setIconColor(p0c.u0(i, this.H0));
            return;
        }
        int i2 = p0c.y8;
        c8Var.setTextColor(p0c.u0(i2, this.H0));
        c8Var.setIconColor(p0c.u0(i2, this.H0));
    }

    public final void K0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean E0 = E0();
        l61 l61Var = this.v1;
        l61 l61Var2 = this.u1;
        if (!E0 && !this.o2) {
            l61Var2.setVisibility(0);
            l61Var.setVisibility(0);
            ViewPropertyAnimator animate = l61Var2.animate();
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
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new Runnable(this) {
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
                            l61 l61Var3 = p30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            l61Var3.setVisibility(i);
                            return;
                        default:
                            l61 l61Var4 = p30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            l61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = l61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) {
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
                            l61 l61Var3 = p30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            l61Var3.setVisibility(i);
                            return;
                        default:
                            l61 l61Var4 = p30Var.v1;
                            if (z2) {
                                i = 0;
                            }
                            l61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        l61Var2.setVisibility(8);
        l61Var.setVisibility(8);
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

    public final void L0(defpackage.fc7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.L0(fc7):void");
    }

    public final void M0(boolean z, boolean z2) {
        mf0 mf0Var = this.Y1;
        s20 s20Var = this.X1;
        if (z) {
            if (s20Var.getVisibility() != 0 && !this.b2) {
                s20Var.setTag(1);
                f30 f30Var = this.x1;
                mf0Var.setImageBitmap(f30Var.a[f30Var.b ? 1 : 0].getImageReceiver().m());
                this.b2 = true;
                g5a.d(new d20(this, (byte) 1));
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

    public final void N0(q30 q30Var, fc7 fc7Var) {
        boolean z;
        g16 J = g16.J(this.c, this.H0, q30Var, true);
        int i = 5;
        if (E0()) {
            J.l(2131232179, wi6.M0(2131750538, null), new l20(this, J, fc7Var, (byte) 3), !this.o2);
            J.l(2131232379, wi6.M0(2131745043, null), new l20(this, J, fc7Var, (byte) 4), !this.o2);
            J.b(2131232122, wi6.M0(2131751554, null), new l20(this, fc7Var, J, (byte) 5), true);
        } else {
            J.l(2131232404, wi6.M0(2131753902, null), new j20(J, z0(J, fc7Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232073);
            }
            J.k();
            J.l(2131232179, wi6.M0(2131750538, null), new l20(this, J, fc7Var, (byte) 6), !this.o2);
            J.l(2131232377, wi6.M0(2131745043, null), new l20(this, J, fc7Var, (byte) 7), !this.o2);
            if (fc7Var.i1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232434, wi6.M0(2131744926, null), new g20(this, fc7Var, (byte) 1), z);
        }
        if (wi6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    public final void O0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.y().v0.b0;
            p1 p1Var = this.D2;
            bm.r(p1Var);
            bm.g3(p1Var);
        }
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 0);
        int i = p0c.xj;
        e30 e30Var = this.i1;
        arrayList.add(new t1c(e30Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.Bj;
        arrayList.add(new t1c(e30Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (s1c) null, p0c.b5));
        arrayList.add(new t1c(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ej));
        int i3 = p0c.q7;
        t7 t7Var = this.K1;
        arrayList.add(new t1c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.r7));
        int i4 = p0c.Fj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.Gj));
        int i5 = p0c.y8;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        int i6 = p0c.A8;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        u20 u20Var = this.z1;
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = p0c.c6;
        arrayList.add(new t1c(u20Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        arrayList.add(new t1c(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        v20 v20Var = this.A1;
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new t1c(v20Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        int i8 = p0c.R5;
        arrayList.add(new t1c(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i8));
        arrayList.add(new t1c(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i8));
        arrayList.add(new t1c(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        g30 g30Var = this.y1;
        arrayList.add(new t1c(g30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(g30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        g30 g30Var2 = this.B1;
        arrayList.add(new t1c(g30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(g30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.rj));
        return arrayList;
    }

    public final void P0() {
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

    public final void Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.Q0():void");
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

    public final void R0(boolean z) {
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
                    if (!z2 && B0(f, P2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = p0c.zi;
                        c8Var.d(p0c.u0(i2, this.H0), p0c.u0(i2, this.H0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = p0c.y8;
                        c8Var2.d(p0c.u0(i3, this.H0), p0c.u0(i3, this.H0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S0(defpackage.fc7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.S0(fc7, boolean):void");
    }

    public final void T0() {
        int i = hqa.P0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232586);
                int i2 = p0c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(p0c.u0(i2, this.H0));
                p0c.F1(t7Var.getBackground(), p0c.u0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(wi6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (hqa.K0) {
            if (i == 0) {
                t7Var.setIcon(2131232587);
            } else {
                t7Var.setIcon(2131232584);
            }
        } else if (hqa.L0) {
            if (i == 0) {
                t7Var.setIcon(2131232581);
            } else {
                t7Var.setIcon(2131232583);
            }
        } else {
            t7Var.setIcon(2131232585);
        }
        if (i == 0 && !hqa.K0 && !hqa.L0) {
            int i3 = p0c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(p0c.u0(i3, this.H0));
            p0c.F1(t7Var.getBackground(), p0c.u0(p0c.c6, this.H0), true);
            t7Var.setContentDescription(wi6.M0(2131754781, null));
            return;
        }
        int i4 = p0c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(p0c.u0(i4, this.H0));
        p0c.F1(t7Var.getBackground(), p0c.u0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (hqa.K0) {
                t7Var.setContentDescription(wi6.M0(2131744906, null));
                return;
            } else {
                t7Var.setContentDescription(wi6.M0(2131745616, null));
                return;
            }
        }
        t7Var.setContentDescription(wi6.M0(2131754782, null));
    }

    public final void U0() {
        boolean z;
        J0(this.T1, hqa.K0);
        J0(this.U1, hqa.L0);
        boolean z2 = false;
        if (hqa.P0 == 1) {
            z = true;
        } else {
            z = false;
        }
        J0(this.S1, z);
        if (hqa.P0 == 2) {
            z2 = true;
        }
        J0(this.R1, z2);
    }

    public final void V0() {
        int i;
        int u0;
        int i2;
        int i3;
        if (this.j2) {
            i = p0c.U6;
        } else {
            i = p0c.b5;
        }
        int u02 = p0c.u0(i, this.H0);
        if (u02 != this.J2) {
            this.J2 = u02;
            p0(u02);
        }
        int u03 = p0c.u0(p0c.Fj, this.H0);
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
            h30Var.setOuterColor(p0c.u0(p0c.Ej, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.y().r0;
            if (!B0(f, 1.0f)) {
                i2 = p0c.zi;
            } else {
                i2 = p0c.r7;
            }
            int u04 = p0c.u0(i2, this.H0);
            p0b p0bVar = this.L1;
            if (p0bVar != null) {
                p0bVar.a.u(u04);
                Paint paint = p0bVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            p0c.F1(t7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (B0(f, P2[i4])) {
                        i3 = p0c.zi;
                    } else {
                        i3 = p0c.y8;
                    }
                    int u05 = p0c.u0(i3, this.H0);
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
            int u06 = p0c.u0(p0c.y8, this.H0);
            int u07 = p0c.u0(p0c.z8, this.H0);
            int i5 = p0c.xi;
            c8Var.f(u06, u07, p0c.u0(i5, this.H0), z);
            c8 c8Var2 = this.E1;
            if (w20Var != null && w20Var.b()) {
                u0 = p0c.p1(0.1f, p0c.u0(i5, this.H0));
            } else {
                u0 = p0c.u0(p0c.c6, this.H0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    public final void W0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.W0(boolean):void");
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
        fc7 messageObject;
        q30 q30Var2;
        fc7 messageObject2;
        fc7 fc7Var;
        int i3 = xw7.j2;
        int i4 = xw7.h2;
        int i5 = xw7.i2;
        x20 x20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == xw7.g2) {
                fc7 fc7Var2 = MediaController.y().v0;
                if (fc7Var2 != null && fc7Var2.S3()) {
                    S0(fc7Var2, false);
                    return;
                }
                return;
            } else if (i == xw7.R4) {
                R0(true);
                return;
            } else {
                int i7 = xw7.M0;
                o30 o30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    o30Var.f();
                    return;
                } else if (i == xw7.N0) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    o30Var.f();
                    if (hqa.L0) {
                        x20Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        cc6 cc6Var = this.o1;
                        cc6Var.K0();
                        int M0 = cc6Var.M0();
                        if (M0 != -1) {
                            View m = cc6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            cc6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == xw7.a2) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        W0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == xw7.Z1) {
                    if (((String) objArr[0]).equals(this.q2) && (fc7Var = MediaController.y().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.y().m0) {
                                    f = uf4.I(this.a).v(this.q2, fc7Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            l1b l1bVar = this.d2;
                            l1bVar.m.i = f * 1000.0f;
                            l1bVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == xw7.b4) {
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
            if (((fc7) objArr[0]).T == 0) {
                int childCount = x20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = x20Var.getChildAt(i8);
                    if ((childAt instanceof q30) && (messageObject2 = (q30Var2 = (q30) childAt).getMessageObject()) != null && (fc7.b5(messageObject2.k) || messageObject2.S3())) {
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
                if ((childAt2 instanceof q30) && (messageObject = (q30Var = (q30) childAt2).getMessageObject()) != null && (fc7.b5(messageObject.k) || messageObject.S3())) {
                    q30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.y().v0 != null) {
                if (MediaController.y().G()) {
                    O0();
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
        xw7.f(this.a).n(this, xw7.h2);
        xw7.f(this.a).n(this, xw7.i2);
        xw7.f(this.a).n(this, xw7.j2);
        xw7.f(this.a).n(this, xw7.g2);
        xw7.f(this.a).n(this, xw7.a2);
        xw7.f(this.a).n(this, xw7.Z1);
        xw7.f(this.a).n(this, xw7.M0);
        xw7.f(this.a).n(this, xw7.N0);
        xw7.f(this.a).n(this, xw7.b4);
        xw7.e().n(this, xw7.R4);
        ot3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        s20 s20Var = this.X1;
        if (view == s20Var) {
            iy0 iy0Var = this.c;
            s20Var.measure(View.MeasureSpec.makeMeasureSpec(iy0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iy0Var.getMeasuredHeight(), 1073741824));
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
                A0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.B2) {
                    this.B2 = z;
                    bm.p3(this, z);
                }
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        e30 e30Var = this.i1;
        if (e30Var != null && e30Var.o0) {
            e30Var.r(true);
        } else if (this.X1.getTag() != null) {
            M0(false, true);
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
            if (!B0(MediaController.y().r0, 1.0f)) {
                i = p0c.zi;
            } else {
                i = p0c.r7;
            }
            int u02 = p0c.u0(i, this.H0);
            p0b p0bVar = this.L1;
            if (p0bVar != null) {
                p0bVar.a.u(u02);
                Paint paint = p0bVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            t7Var.setBackground(p0c.d0(u02 & 436207615, 1, bm.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            z = (w20Var == null || !w20Var.b()) ? false : false;
            int u03 = p0c.u0(p0c.y8, this.H0);
            int u04 = p0c.u0(p0c.z8, this.H0);
            int i2 = p0c.xi;
            c8Var.f(u03, u04, p0c.u0(i2, this.H0), z);
            c8 c8Var2 = this.E1;
            if (w20Var != null && w20Var.b()) {
                u0 = p0c.p1(0.1f, p0c.u0(i2, this.H0));
            } else {
                u0 = p0c.u0(p0c.c6, this.H0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Aj));
        hashSet.add(Integer.valueOf(p0c.Ej));
        hashSet.add(Integer.valueOf(p0c.Dj));
        hashSet.add(Integer.valueOf(p0c.Td));
        hashSet.add(Integer.valueOf(p0c.Ud));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.gd));
        hashSet.add(Integer.valueOf(p0c.fd));
        hashSet.add(Integer.valueOf(p0c.Ue));
        hashSet.add(Integer.valueOf(p0c.yc));
        hashSet.add(Integer.valueOf(p0c.Te));
    }

    public final g16 z0(g16 g16Var, fc7 fc7Var) {
        long j;
        jk7 I1 = pk7.u1(this.a).I1();
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null) {
            j = I0.id;
        } else {
            j = 0;
        }
        g16 M = g16Var.M();
        M.b(2131231248, wi6.M0(2131753742, null), new mo1(g16Var, (byte) 0), false);
        M.k();
        M.l(2131231630, wi6.M0(2131753899, null), new l20(this, fc7Var, g16Var, (byte) 0), !I1.b.contains(Long.valueOf(j)));
        M.b(2131232365, wi6.M0(2131753896, null), new l20(this, fc7Var, g16Var, (byte) 1), false);
        M.b(2131231801, wi6.M0(2131753900, null), new l20(this, fc7Var, g16Var, (byte) 2), false);
        M.k();
        M.p(12, bm.M(200.0f), wi6.M0(2131753901, null));
        return M;
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void N(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
