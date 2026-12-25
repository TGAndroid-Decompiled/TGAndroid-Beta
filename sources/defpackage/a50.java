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
public final class a50 extends h01 implements r28, ex3 {
    public static a50 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final q40 A1;
    public float A2;
    public final r40 B1;
    public int B2;
    public final f40 C1;
    public long C2;
    public final g40 D1;
    public long D2;
    public final r40 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final sl2 G1;
    public final o1 G2;
    public c8 H1;
    public l40 H2;
    public final h40 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final rh6 K1;
    public final n40 K2;
    public final s40 L1;
    public ValueAnimator L2;
    public final q4b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final k7b O1;
    public int O2;
    public final x7 P1;
    public int P2;
    public boolean Q1;
    public int Q2;
    public final c8[] R1;
    public final TextView S1;
    public final t7 T1;
    public final c8 U1;
    public final c8 V1;
    public final c8 W1;
    public final c8 X1;
    public final ImageView Y1;
    public final mv8 Z1;
    public final d40 a2;
    public final yg0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final h8b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final p40 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public xp7 o2;
    public boolean p1;
    public ArrayList p2;
    public final i40 q1;
    public qh7 q2;
    public final bi6 r1;
    public boolean r2;
    public final z40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final d40 w1;
    public int w2;
    public final d81 x1;
    public final int x2;
    public final d81 y1;
    public final LaunchActivity y2;
    public final j76 z1;
    public int z2;

    public a50(Activity activity, final z6c z6cVar) {
        super(1, z6cVar, (Context) activity, true);
        int i;
        boolean z;
        s6 s6Var;
        boolean z2;
        TLRPC.User b2;
        int i2;
        int i3;
        c8[] c8VarArr = new c8[6];
        this.R1 = c8VarArr;
        View[] viewArr = new View[5];
        this.f2 = viewArr;
        this.j2 = true;
        this.k2 = -1;
        this.s2 = Integer.MAX_VALUE;
        this.A2 = -1.0f;
        this.F2 = -1.0f;
        this.G2 = new o1(this, (byte) 5);
        this.K2 = new n40(this);
        this.n = true;
        E();
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            i = qh7Var.K1;
            this.a = i;
        } else {
            i = yuc.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = gx3.q(i).k();
        v28.f(this.a).b(this, v28.h2);
        v28.f(this.a).b(this, v28.i2);
        v28.f(this.a).b(this, v28.j2);
        v28.f(this.a).b(this, v28.g2);
        v28.f(this.a).b(this, v28.a2);
        v28.f(this.a).b(this, v28.Z1);
        v28.f(this.a).b(this, v28.M0);
        v28.f(this.a).b(this, v28.N0);
        v28.f(this.a).b(this, v28.b4);
        v28.e().b(this, v28.S4);
        o40 o40Var = new o40(this, activity);
        this.b = o40Var;
        o40Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.v0;
        viewGroup.setPadding(i4, 0, i4, 0);
        p40 p40Var = new p40(this, activity, z6cVar, (byte) 0);
        this.l1 = p40Var;
        p40Var.setBackgroundColor(0);
        p40Var.setBackButtonImage(2131231249);
        int i5 = d7c.xj;
        f8c.l(p40Var, 1, i5, z6cVar);
        f8c.l(p40Var, 3, d7c.wj, z6cVar);
        f8c.l(p40Var, 5, i5, z6cVar);
        f8c.l(p40Var, 6, d7c.yj, z6cVar);
        p40Var.setOccupyStatusBar(true);
        s6 z3 = p40Var.z();
        z3.setLayoutParams(eff.e(-1, -1, 119));
        View view = new View(activity);
        this.k1 = view;
        f8c.h(d7c.b5, z6cVar, view);
        p40Var.addView(view, 0, eff.e(-1, -1, 119));
        view.setAlpha(0.0f);
        p40Var.setAlpha(0.0f);
        p40Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231246);
        View view3 = new View(activity);
        this.n1 = view3;
        f8c.h(d7c.P5, z6cVar, view3);
        d40 d40Var = new d40(this, activity, (byte) 2);
        this.w1 = d40Var;
        q40 q40Var = new q40(this, activity);
        this.A1 = q40Var;
        d40Var.addView(q40Var, eff.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var = new r40(this, activity, activity, (byte) 0);
        this.B1 = r40Var;
        d40Var.addView(r40Var, eff.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var2 = new r40(this, activity, activity, (byte) 1);
        this.E1 = r40Var2;
        d40Var.addView(r40Var2, eff.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        s40 s40Var = new s40(this, activity, z6cVar);
        this.L1 = s40Var;
        s40Var.setLineWidth(4);
        s40Var.setDelegate(new m3a(this, (byte) 7));
        s40Var.setReportChanges(true);
        d40Var.addView(s40Var, eff.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        h8b h8bVar = new h8b(new rt4(0.0f));
        i8b i8bVar = new i8b();
        i8bVar.b(750.0f);
        i8bVar.a(1.0f);
        h8bVar.m = i8bVar;
        h8bVar.b(new a40(this, (byte) 0));
        this.g2 = h8bVar;
        rh6 rh6Var = new rh6(activity);
        this.K1 = rh6Var;
        rh6Var.setVisibility(4);
        f8c.h(d7c.Cj, z6cVar, rh6Var);
        rh6Var.setProgressColor(d7c.u0(d7c.Ej, this.K0));
        d40Var.addView(rh6Var, eff.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        this.M1 = q4bVar;
        q4bVar.setTextSize(12);
        q4bVar.l("0:00", false);
        int i6 = d7c.Bj;
        f8c.W(q4bVar, i6, z6cVar);
        q4bVar.setImportantForAccessibility(2);
        d40Var.addView(q4bVar, eff.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        f8c.X(textView, i6, z6cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        d40Var.addView(textView, eff.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, d7c.u0(i6, this.K0), false, z6cVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-cn.M(224.0f));
        t7Var.setContentDescription(uo6.M0(2131754800, null));
        t7Var.setDelegate(new n30(this, (byte) 0));
        k7b k7bVar = new k7b();
        this.O1 = k7bVar;
        t7Var.setIcon(k7bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), z6cVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new o30(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232388, uo6.M0(2131744719, null));
        c8VarArr[1] = t7Var.e(1, 2131232387, uo6.M0(2131744720, null));
        c8VarArr[2] = t7Var.e(2, 2131232386, uo6.M0(2131744721, null));
        c8VarArr[3] = t7Var.e(3, 2131232385, uo6.M0(2131744723, null));
        c8VarArr[4] = t7Var.e(4, 2131232390, uo6.M0(2131744717, null));
        c8VarArr[5] = t7Var.e(5, 2131232389, uo6.M0(2131744718, null));
        if (cn.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(cn.M(8.0f));
        t7Var.setAdditionalYOffset(-cn.M(400.0f));
        t7Var.setShowedFromBottom(true);
        d40Var.addView(t7Var, eff.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, z6cVar, (byte) 1));
        R0(false);
        d40 d40Var2 = new d40(this, activity, (byte) 0);
        d40Var.addView(d40Var2, eff.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, z6cVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-cn.M(166.0f));
        int i7 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i7, this.K0), 1, cn.M(18.0f));
        b8c M = f8c.M(i7);
        t7Var2.setBackground(d0);
        f8c.j(t7Var2, d0, null, M, z6cVar);
        d40Var2.addView(t7Var2, eff.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        return;
                    default:
                        h40 h40Var = a50Var.I1;
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null) {
                            boolean z4 = true;
                            d76 J = d76.J(a50Var.c, a50Var.K0, view4, true);
                            d76 z0 = a50Var.z0(J, qh7Var2);
                            if (!a50Var.E0()) {
                                J.l(2131232405, uo6.M0(2131753870, null), new u30(J, z0, (byte) 0), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, uo6.M0(2131750505, null), new v30(a50Var, J, (byte) 0), !a50Var.r2);
                            J.l(2131232380, uo6.M0(2131745015, null), new v30(a50Var, J, (byte) 1), !a50Var.r2);
                            if (qh7Var2.i1() <= 0) {
                                z4 = false;
                            }
                            J.l(2131232239, uo6.M0(2131744898, null), new v30(a50Var, J, (byte) 2), z4);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(uo6.M0(2131743038, null), 2131231925, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, eff.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(2131232123, new v30(a50Var, J, (byte) 3), uo6.M0(2131746209, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.U1 = t7Var2.e(3, 2131232587, uo6.M0(2131745835, null));
        this.V1 = t7Var2.e(4, 2131232586, uo6.M0(2131745838, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.W1 = t7Var2.e(2, 2131232588, uo6.M0(2131744878, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.X1 = t7Var2.e(1, 2131232582, uo6.M0(2131745588, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new n30(this, (byte) 1));
        int i8 = d7c.Fj;
        int u0 = d7c.u0(i8, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        f40 f40Var = new f40(this, activity, scaledTouchSlop);
        this.C1 = f40Var;
        viewArr[1] = f40Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        f40Var.setScaleType(scaleType);
        f40Var.f(2131624157, 20, 20, null);
        f40Var.h(u0, "Triangle 3");
        f40Var.h(u0, "Triangle 4");
        f40Var.h(u0, "Rectangle 4");
        k3a d02 = d7c.d0(d7c.u0(i7, this.K0), 1, cn.M(22.0f));
        b8c M2 = f8c.M(i7);
        f40Var.setBackground(d02);
        f8c.j(f40Var, d02, null, M2, z6cVar);
        d40Var2.addView(f40Var, eff.e(48, 48, 51));
        f40Var.setContentDescription(uo6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        mv8 mv8Var = new mv8(28);
        this.Z1 = mv8Var;
        imageView.setImageDrawable(mv8Var);
        mv8Var.a(!MediaController.x().G(), false);
        f8c.s(imageView, i8, z6cVar, PorterDuff.Mode.MULTIPLY);
        k3a d03 = d7c.d0(d7c.u0(i7, this.K0), 1, cn.M(24.0f));
        b8c M3 = f8c.M(i7);
        imageView.setBackground(d03);
        f8c.j(imageView, d03, null, M3, z6cVar);
        d40Var2.addView(imageView, eff.e(48, 48, 51));
        imageView.setOnClickListener(new q30((byte) 0));
        g40 g40Var = new g40(this, activity, scaledTouchSlop);
        this.D1 = g40Var;
        viewArr[3] = g40Var;
        g40Var.setScaleType(scaleType);
        g40Var.f(2131624157, 20, 20, null);
        g40Var.h(u0, "Triangle 3");
        g40Var.h(u0, "Triangle 4");
        g40Var.h(u0, "Rectangle 4");
        g40Var.setRotation(180.0f);
        k3a d04 = d7c.d0(d7c.u0(i7, this.K0), 1, cn.M(22.0f));
        b8c M4 = f8c.M(i7);
        g40Var.setBackground(d04);
        f8c.j(g40Var, d04, null, M4, z6cVar);
        d40Var2.addView(g40Var, eff.e(48, 48, 51));
        g40Var.setContentDescription(uo6.M0(2131747819, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, z6cVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        sl2 sl2Var = new sl2(activity, 2131231253, z6cVar);
        this.G1 = sl2Var;
        t7Var3.setIcon(sl2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-cn.M(197.0f));
        k3a d05 = d7c.d0(d7c.u0(i7, this.K0), 1, cn.M(18.0f));
        b8c M5 = f8c.M(i7);
        t7Var3.setBackground(d05);
        f8c.j(t7Var3, d05, null, M5, z6cVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        return;
                    default:
                        h40 h40Var = a50Var.I1;
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null) {
                            boolean z4 = true;
                            d76 J = d76.J(a50Var.c, a50Var.K0, view4, true);
                            d76 z0 = a50Var.z0(J, qh7Var2);
                            if (!a50Var.E0()) {
                                J.l(2131232405, uo6.M0(2131753870, null), new u30(J, z0, (byte) 0), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(2131232074);
                                }
                                J.k();
                            }
                            J.l(2131232180, uo6.M0(2131750505, null), new v30(a50Var, J, (byte) 0), !a50Var.r2);
                            J.l(2131232380, uo6.M0(2131745015, null), new v30(a50Var, J, (byte) 1), !a50Var.r2);
                            if (qh7Var2.i1() <= 0) {
                                z4 = false;
                            }
                            J.l(2131232239, uo6.M0(2131744898, null), new v30(a50Var, J, (byte) 2), z4);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(uo6.M0(2131743038, null), 2131231925, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, eff.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(2131232123, new v30(a50Var, J, (byte) 3), uo6.M0(2131746209, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        d40Var2.addView(t7Var3, eff.e(48, 48, 51));
        h40 h40Var = new h40(this, activity, (byte) 0);
        this.I1 = h40Var;
        this.J1 = true;
        try {
            h40Var.setRouteSelector(lg1.c(activity).a());
        } catch (Exception e) {
            rk4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        sl2 sl2Var2 = this.G1;
        if (sl2Var2 != null) {
            sl2Var2.a(hq.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new n30(this, (byte) 2));
        this.F1.setContentDescription(uo6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, eff.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232456);
        f8c.s(imageView2, d7c.Q5, z6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, eff.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i10 = d7c.R5;
        f8c.X(textView2, i10, z6cVar);
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131747812, null));
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView2, eff.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        f8c.X(textView3, i10, z6cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView3, eff.t(-2, -2, 17, 0, 6, 0, 0));
        i40 i40Var = new i40(this, activity);
        this.q1 = i40Var;
        i40Var.setClipToPadding(false);
        getContext();
        bi6 bi6Var = new bi6(1, false);
        this.r1 = bi6Var;
        i40Var.setLayoutManager(bi6Var);
        i40Var.setHorizontalScrollBarEnabled(false);
        i40Var.setVerticalScrollBarEnabled(false);
        this.b.addView(i40Var, eff.e(-1, -1, 51));
        z40 z40Var = new z40(this, activity);
        this.s1 = z40Var;
        i40Var.setAdapter(z40Var);
        f8c.l(i40Var, 21, d7c.u5, z6cVar);
        i40Var.setOnItemClickListener(new m5((byte) 1));
        i40Var.setOnItemLongClickListener(new n30(this, (byte) 3));
        i40Var.setOnScrollListener(new x(this, (byte) 6));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.x1 = d81Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new nr2(2131231184, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131753878, null));
        d81Var.setText(spannableStringBuilder);
        d81Var.setOnClickListener(new View.OnClickListener(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                z6c z6cVar2 = z6cVar;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, z6cVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        qh7 qh7Var3 = MediaController.x().y0;
                        if (qh7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            yw2.v(null, 2131753865, new b61((FrameLayout) a50Var.b, z6cVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(d81Var, eff.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        d81 d81Var2 = new d81(z6cVar, activity, true);
        d81Var2.setRoundRadius(24);
        d81Var2.e();
        this.y1 = d81Var2;
        d81Var2.setText(uo6.M0(2131753871, null));
        d81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                z6c z6cVar2 = z6cVar;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, z6cVar2), 2131624202, 36);
                            return;
                        }
                        return;
                    default:
                        qh7 qh7Var3 = MediaController.x().y0;
                        if (qh7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            yw2.v(null, 2131753865, new b61((FrameLayout) a50Var.b, z6cVar2), 2131624068, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.w1.addView(d81Var2, eff.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        xp7 xp7Var = MediaController.x().U0;
        this.o2 = xp7Var;
        if (xp7Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            s6Var = z3;
            this.c2 = s6Var.a(8, 2131232057);
        } else {
            s6Var = z3;
        }
        t7 a = s6Var.a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(uo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(uo6.M0(2131745398, null));
        int i11 = d7c.xj;
        f8c.X(searchField, i11, z6cVar);
        f8c.D(searchField, d7c.Bj, z6cVar);
        f8c.l(searchField, 30, i11, z6cVar);
        if (z) {
            i40Var.z1();
            o0(d7c.u0(d7c.U6, z6cVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            n40 n40Var = this.K2;
            p40 p40Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            n40Var.getClass();
            n40Var.a(p40Var2, valueOf);
        }
        if (this.p2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        z40Var.h = z2;
        if (z2) {
            i40Var.setVisibility(0);
            i40Var.setTranslationY(0.0f);
        } else {
            i40Var.setVisibility(8);
            i40Var.setTranslationY(cn.q.y);
        }
        z40Var.f();
        this.l1.setTitle(uo6.M0(2131753905, null));
        xp7 xp7Var2 = this.o2;
        if (xp7Var2 != null) {
            int i12 = (xp7Var2.b > yuc.h(this.a).e() ? 1 : (xp7Var2.b == yuc.h(this.a).e() ? 0 : -1));
            p40 p40Var3 = this.l1;
            if (i12 == 0) {
                p40Var3.setTitle(uo6.M0(2131746207, null));
            } else {
                p40Var3.setTitle(uo6.a0(null, null, 2131746208, im3.s(this.o2.b)));
            }
        } else if (qh7Var != null && MediaController.x().G0 == null) {
            long E0 = qh7.E0(qh7Var.k);
            boolean B = im3.B(E0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = cq7.w1(i13).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = cq7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(h03.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == yuc.h(i13).e()) {
                int i14 = (qh7Var.W1() > 2666000L ? 1 : (qh7Var.W1() == 2666000L ? 0 : -1));
                p40 p40Var4 = this.l1;
                if (i14 == 0) {
                    p40Var4.setTitle(uo6.M0(2131754205, null));
                } else {
                    p40Var4.setTitle(uo6.M0(2131745463, null));
                }
            } else {
                boolean D = im3.D(E0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User b22 = cq7.w1(i15).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(h03.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    TLRPC.Chat O0 = cq7.w1(i15).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            d81Var.setVisibility(8);
            d81Var2.setVisibility(8);
            j76 j76Var = new j76(new k40(this, (byte) 0));
            this.z1 = j76Var;
            j76Var.h(i40Var);
        }
        ViewGroup viewGroup2 = this.b;
        d40 d40Var3 = this.w1;
        int i16 = 52;
        if (!E0() && !this.r2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(d40Var3, eff.e(-1, i2 + 179, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, cn.i1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.w1.getLayoutParams();
        if (!E0() && !this.r2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = cn.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = cn.M(179 + ((E0() || this.r2) ? 0 : 0));
        this.b.addView(this.m1, eff.c(3.0f, -1));
        this.b.addView(this.l1);
        d40 d40Var4 = new d40(this, activity, (byte) 1);
        this.a2 = d40Var4;
        d40Var4.setAlpha(0.0f);
        d40Var4.setVisibility(4);
        this.c.addView(d40Var4);
        yg0 yg0Var = new yg0(activity);
        this.b2 = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setRoundRadius(cn.M(8.0f));
        yg0Var.setScaleX(0.9f);
        yg0Var.setScaleY(0.9f);
        d40Var4.addView(yg0Var, eff.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && z40Var.b() == 0) {
            i9 = 0;
        }
        linearLayout.setVisibility(i9);
        P0();
    }

    public static boolean B0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static tz5 D0(qh7 qh7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            photoSize = mk4.y(I0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return tz5.c(photoSize, I0);
        }
        String v0 = qh7Var.v0(true);
        if (v0 == null) {
            return null;
        }
        return tz5.g(v0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = d7c.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = d7c.u0(d7c.Fj, this.K0);
        int u03 = d7c.u0(d7c.c6, this.K0);
        if (!this.N2 || u0 != this.O2) {
            this.O2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.N2;
        t7 t7Var2 = this.F1;
        if (!z || u02 != this.P2) {
            this.P2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.N2 || u03 != this.Q2) {
            this.Q2 = u03;
            d7c.G1(t7Var.getBackground(), u03, true);
            d7c.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(d7c.u0(d7c.Ej, this.K0));
        U0();
        int i = d7c.A8;
        t7Var.I(d7c.u0(i, this.K0));
        int i2 = d7c.y8;
        t7Var2.O(d7c.u0(i2, this.K0), false);
        t7Var2.O(d7c.u0(i2, this.K0), true);
        t7Var2.I(d7c.u0(i, this.K0));
    }

    public final void C0(qh7 qh7Var) {
        ArrayList s;
        TLRPC.TL_document tL_document;
        int i = yuc.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        eq3 eq3Var = new eq3(k);
        if (qh7Var.i1() < 0) {
            if (!(qh7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) qh7Var.I0();
            s = null;
        } else {
            s = jz6.s(qh7Var);
            tL_document = null;
        }
        eq3Var.H2 = new ov(this, s, tL_document, qh7Var, (byte) 1);
        launchActivity.u0(eq3Var);
        dismiss();
    }

    public final boolean E0() {
        xp7 xp7Var = this.o2;
        if (xp7Var != null && xp7Var.b == yuc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && (launchActivity = this.y2) != null) {
            if (i == 1) {
                C0(qh7Var);
            } else if (i == 2) {
                L0(qh7Var);
            } else if (i == 4) {
                int i2 = yuc.w0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.P0(i3);
                }
                Bundle bundle = new Bundle();
                long E0 = qh7.E0(qh7Var.k);
                if (im3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (im3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", qh7Var.i1());
                v28.f(this.a).k(v28.s, new Object[0]);
                launchActivity.v0(new wx1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                G0(qh7Var);
            } else if (i == 6) {
                zl2.Q().a0(MediaController.x().v());
                this.I1.performClick();
            } else if (i == 7) {
                H0(qh7Var, false, new r30(this, qh7Var, (byte) 0), false);
            } else if (i == 8) {
                cja cjaVar = new cja(getContext(), true, null, new t30(this, (byte) 0), null);
                cjaVar.b2 = true;
                cjaVar.T1 = false;
                cjaVar.i2.O(true);
                cjaVar.show();
            }
        }
    }

    public final void G0(qh7 qh7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || e41.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = mk4.D(qh7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = qh7Var.W0();
        }
        String str2 = D;
        String str3 = qh7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !bs1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            mk4.I(this.a);
            str3 = mk4.P(qh7Var.k, false, true).toString();
        }
        if (qh7Var.I0() != null) {
            str = qh7Var.I0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.b0(str5, this.y2, 3, str2, str4, new t30(this, (byte) 1));
    }

    public final void H0(qh7 qh7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = qh7Var.I0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, new x30(this, z2, qh7Var, z, runnable, j, I0));
    }

    public final boolean I0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a50.I0(boolean):boolean");
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = d7c.Gj;
            c8Var.setTextColor(d7c.u0(i, this.K0));
            c8Var.setIconColor(d7c.u0(i, this.K0));
            return;
        }
        int i2 = d7c.y8;
        c8Var.setTextColor(d7c.u0(i2, this.K0));
        c8Var.setIconColor(d7c.u0(i2, this.K0));
    }

    public final void K0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean E0 = E0();
        d81 d81Var = this.y1;
        d81 d81Var2 = this.x1;
        if (!E0 && !this.r2) {
            d81Var2.setVisibility(0);
            d81Var.setVisibility(0);
            ViewPropertyAnimator animate = d81Var2.animate();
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
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).withEndAction(new Runnable(this) {
                public final a50 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    a50 a50Var = this.b;
                    switch (b) {
                        case 0:
                            d81 d81Var3 = a50Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            d81Var3.setVisibility(i);
                            return;
                        default:
                            d81 d81Var4 = a50Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            d81Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = d81Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) {
                public final a50 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    a50 a50Var = this.b;
                    switch (b) {
                        case 0:
                            d81 d81Var3 = a50Var.x1;
                            if (!z2) {
                                i = 0;
                            }
                            d81Var3.setVisibility(i);
                            return;
                        default:
                            d81 d81Var4 = a50Var.y1;
                            if (z2) {
                                i = 0;
                            }
                            d81Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        d81Var2.setVisibility(8);
        d81Var.setVisibility(8);
    }

    @Override
    public final int L() {
        d40 d40Var = this.w1;
        if (d40Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return d40Var.getMeasuredHeight() + this.u0;
        }
        int M = cn.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = cn.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + cn.m);
    }

    public final void L0(defpackage.qh7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a50.L0(qh7):void");
    }

    public final void M0(boolean z, boolean z2) {
        yg0 yg0Var = this.b2;
        d40 d40Var = this.a2;
        if (z) {
            if (d40Var.getVisibility() != 0 && !this.e2) {
                d40Var.setTag(1);
                q40 q40Var = this.A1;
                yg0Var.setImageBitmap(q40Var.a[q40Var.b ? 1 : 0].getImageReceiver().m());
                this.e2 = true;
                qba.d(new o30(this, (byte) 1));
                d40Var.setVisibility(0);
                d40Var.animate().alpha(1.0f).setDuration(180L).setListener(new m40(this, (byte) 0)).start();
                yg0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (d40Var.getVisibility() != 0) {
        } else {
            d40Var.setTag(null);
            if (z2) {
                this.e2 = true;
                d40Var.animate().alpha(0.0f).setDuration(180L).setListener(new m40(this, (byte) 1)).start();
                yg0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            d40Var.setAlpha(0.0f);
            d40Var.setVisibility(4);
            yg0Var.setImageBitmap(null);
            yg0Var.setScaleX(0.9f);
            yg0Var.setScaleY(0.9f);
        }
    }

    public final void N0(b50 b50Var, qh7 qh7Var) {
        boolean z;
        d76 J = d76.J(this.c, this.K0, b50Var, true);
        int i = 5;
        if (E0()) {
            J.l(2131232180, uo6.M0(2131750505, null), new w30(this, J, qh7Var, (byte) 3), !this.r2);
            J.l(2131232380, uo6.M0(2131745015, null), new w30(this, J, qh7Var, (byte) 4), !this.r2);
            J.b(2131232123, uo6.M0(2131751521, null), new w30(this, qh7Var, J, (byte) 5), true);
        } else {
            J.l(2131232405, uo6.M0(2131753870, null), new u30(J, z0(J, qh7Var), (byte) 1), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(2131232074);
            }
            J.k();
            J.l(2131232180, uo6.M0(2131750505, null), new w30(this, J, qh7Var, (byte) 6), !this.r2);
            J.l(2131232378, uo6.M0(2131745015, null), new w30(this, J, qh7Var, (byte) 7), !this.r2);
            if (qh7Var.i1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232435, uo6.M0(2131744898, null), new r30(this, qh7Var, (byte) 1), z);
        }
        if (uo6.a0) {
            i = 3;
        }
        J.Y(i);
        J.c0();
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 0);
        int i = d7c.xj;
        arrayList.add(new h8c(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.Bj;
        arrayList.add(new h8c(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (g8c) null, d7c.b5));
        arrayList.add(new h8c(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ej));
        int i3 = d7c.q7;
        t7 t7Var = this.N1;
        arrayList.add(new h8c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.r7));
        int i4 = d7c.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.Gj));
        int i5 = d7c.y8;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        int i6 = d7c.A8;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        f40 f40Var = this.C1;
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = d7c.c6;
        arrayList.add(new h8c(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        arrayList.add(new h8c(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        g40 g40Var = this.D1;
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new h8c(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        int i8 = d7c.R5;
        arrayList.add(new h8c(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i8));
        arrayList.add(new h8c(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i8));
        arrayList.add(new h8c(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        r40 r40Var = this.B1;
        arrayList.add(new h8c(r40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(r40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        r40 r40Var2 = this.E1;
        arrayList.add(new h8c(r40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(r40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.rj));
        return arrayList;
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            cn.r(o1Var);
            cn.g3(o1Var);
        }
    }

    public final void P0() {
        int i;
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        if (this.w1.getVisibility() == 0) {
            i = cn.M(150.0f);
        } else {
            i = -cn.M(30.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a50.Q0():void");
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
                c8[] c8VarArr = this.R1;
                if (i < c8VarArr.length) {
                    if (!z2 && B0(f, S2[i])) {
                        c8 c8Var = c8VarArr[i];
                        int i2 = d7c.zi;
                        c8Var.d(d7c.u0(i2, this.K0), d7c.u0(i2, this.K0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = d7c.y8;
                        c8Var2.d(d7c.u0(i3, this.K0), d7c.u0(i3, this.K0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S0(defpackage.qh7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a50.S0(qh7, boolean):void");
    }

    public final void T0() {
        int i = xwa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232587);
                int i2 = d7c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(d7c.u0(i2, this.K0));
                d7c.G1(t7Var.getBackground(), d7c.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(uo6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (xwa.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232588);
            } else {
                t7Var.setIcon(2131232585);
            }
        } else if (xwa.K0) {
            if (i == 0) {
                t7Var.setIcon(2131232582);
            } else {
                t7Var.setIcon(2131232584);
            }
        } else {
            t7Var.setIcon(2131232586);
        }
        if (i == 0 && !xwa.J0 && !xwa.K0) {
            int i3 = d7c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(d7c.u0(i3, this.K0));
            d7c.G1(t7Var.getBackground(), d7c.u0(d7c.c6, this.K0), true);
            t7Var.setContentDescription(uo6.M0(2131754781, null));
            return;
        }
        int i4 = d7c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(d7c.u0(i4, this.K0));
        d7c.G1(t7Var.getBackground(), d7c.u0(i4, this.K0) & 436207615, true);
        if (i == 0) {
            if (xwa.J0) {
                t7Var.setContentDescription(uo6.M0(2131744878, null));
                return;
            } else {
                t7Var.setContentDescription(uo6.M0(2131745588, null));
                return;
            }
        }
        t7Var.setContentDescription(uo6.M0(2131754782, null));
    }

    public final void U0() {
        boolean z;
        J0(this.W1, xwa.J0);
        J0(this.X1, xwa.K0);
        boolean z2 = false;
        if (xwa.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        J0(this.V1, z);
        if (xwa.O0 == 2) {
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
            i = d7c.U6;
        } else {
            i = d7c.b5;
        }
        int u02 = d7c.u0(i, this.K0);
        if (u02 != this.M2) {
            this.M2 = u02;
            o0(u02);
        }
        int u03 = d7c.u0(d7c.Fj, this.K0);
        f40 f40Var = this.C1;
        if (f40Var != null) {
            f40Var.h(u03, "Triangle 3");
            f40Var.h(u03, "Triangle 4");
            f40Var.h(u03, "Rectangle 4");
        }
        g40 g40Var = this.D1;
        if (g40Var != null) {
            g40Var.h(u03, "Triangle 3");
            g40Var.h(u03, "Triangle 4");
            g40Var.h(u03, "Rectangle 4");
        }
        s40 s40Var = this.L1;
        if (s40Var != null) {
            s40Var.setOuterColor(d7c.u0(d7c.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            if (!B0(f, 1.0f)) {
                i2 = d7c.zi;
            } else {
                i2 = d7c.r7;
            }
            int u04 = d7c.u0(i2, this.K0);
            k7b k7bVar = this.O1;
            if (k7bVar != null) {
                k7bVar.a.u(u04);
                Paint paint = k7bVar.b;
                if (paint != null) {
                    paint.setColor(u04);
                }
            }
            d7c.G1(t7Var.getBackground(), u04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (B0(f, S2[i4])) {
                        i3 = d7c.zi;
                    } else {
                        i3 = d7c.y8;
                    }
                    int u05 = d7c.u0(i3, this.K0);
                    c8VarArr[i4].d(u05, u05);
                }
                i4++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            h40 h40Var = this.I1;
            if (h40Var != null && h40Var.b()) {
                z = true;
            }
            int u06 = d7c.u0(d7c.y8, this.K0);
            int u07 = d7c.u0(d7c.z8, this.K0);
            int i5 = d7c.xi;
            c8Var.f(u06, u07, d7c.u0(i5, this.K0), z);
            c8 c8Var2 = this.H1;
            if (h40Var != null && h40Var.b()) {
                u0 = d7c.q1(0.1f, d7c.u0(i5, this.K0));
            } else {
                u0 = d7c.u0(d7c.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    public final void W0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a50.W0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        d40 d40Var = this.a2;
        if (view != d40Var) {
            return false;
        }
        d40Var.layout(0, 0, d40Var.getMeasuredWidth(), d40Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        b50 b50Var;
        qh7 messageObject;
        b50 b50Var2;
        qh7 messageObject2;
        qh7 qh7Var;
        int i3 = v28.j2;
        int i4 = v28.h2;
        int i5 = v28.i2;
        i40 i40Var = this.q1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == v28.g2) {
                qh7 qh7Var2 = MediaController.x().y0;
                if (qh7Var2 != null && qh7Var2.U3()) {
                    S0(qh7Var2, false);
                    return;
                }
                return;
            } else if (i == v28.S4) {
                R0(true);
                return;
            } else {
                int i7 = v28.M0;
                z40 z40Var = this.s1;
                if (i == i7) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    z40Var.f();
                    return;
                } else if (i == v28.N0) {
                    this.o2 = MediaController.x().U0;
                    this.p2 = MediaController.x().V0;
                    z40Var.f();
                    if (xwa.K0) {
                        i40Var.I0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        bi6 bi6Var = this.r1;
                        bi6Var.K0();
                        int M0 = bi6Var.M0();
                        if (M0 != -1) {
                            View m = bi6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            bi6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == v28.a2) {
                    if (((String) objArr[0]).equals(this.t2)) {
                        W0(false);
                        this.i2 = true;
                        return;
                    }
                    return;
                } else if (i == v28.Z1) {
                    if (((String) objArr[0]).equals(this.t2) && (qh7Var = MediaController.x().y0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.i2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                                if (MediaController.x().p0) {
                                    f = mk4.I(this.a).v(this.t2, qh7Var.b0);
                                }
                                this.h2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            h8b h8bVar = this.g2;
                            h8bVar.m.i = f * 1000.0f;
                            h8bVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == v28.b4) {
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
            if (((qh7) objArr[0]).T == 0) {
                int childCount = i40Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = i40Var.getChildAt(i8);
                    if ((childAt instanceof b50) && (messageObject2 = (b50Var2 = (b50) childAt).getMessageObject()) != null && (qh7.d5(messageObject2.k) || messageObject2.U3())) {
                        b50Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = i40Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = i40Var.getChildAt(i9);
                if ((childAt2 instanceof b50) && (messageObject = (b50Var = (b50) childAt2).getMessageObject()) != null && (qh7.d5(messageObject.k) || messageObject.U3())) {
                    b50Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.x().y0 != null) {
                if (MediaController.x().G()) {
                    O0();
                } else if (this.z2 == 1 && this.A2 != -1.0f) {
                    o1 o1Var = this.G2;
                    cn.r(o1Var);
                    this.D2 = 0L;
                    o1Var.run();
                    this.A2 = -1.0f;
                }
            }
        }
        sl2 sl2Var = this.G1;
        if (sl2Var != null) {
            sl2Var.a(hq.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v28.f(this.a).n(this, v28.h2);
        v28.f(this.a).n(this, v28.i2);
        v28.f(this.a).n(this, v28.j2);
        v28.f(this.a).n(this, v28.g2);
        v28.f(this.a).n(this, v28.a2);
        v28.f(this.a).n(this, v28.Z1);
        v28.f(this.a).n(this, v28.M0);
        v28.f(this.a).n(this, v28.N0);
        v28.f(this.a).n(this, v28.b4);
        v28.e().n(this, v28.S4);
        gx3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        d40 d40Var = this.a2;
        if (view == d40Var) {
            yz0 yz0Var = this.c;
            d40Var.measure(View.MeasureSpec.makeMeasureSpec(yz0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(yz0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final int getObserverTag() {
        return this.x2;
    }

    @Override
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void l0() {
        boolean z;
        super.l0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                if (f <= 0.5f && mr2.h(d7c.u0(d7c.b5, this.K0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.E2) {
                    this.E2 = z;
                    cn.p3(this, z);
                }
            }
        } catch (Exception e3) {
            rk4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        p40 p40Var = this.l1;
        if (p40Var != null && p40Var.r0) {
            p40Var.t(true);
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
        t7 t7Var = this.N1;
        if (t7Var != null) {
            if (!B0(MediaController.x().u0, 1.0f)) {
                i = d7c.zi;
            } else {
                i = d7c.r7;
            }
            int u02 = d7c.u0(i, this.K0);
            k7b k7bVar = this.O1;
            if (k7bVar != null) {
                k7bVar.a.u(u02);
                Paint paint = k7bVar.b;
                if (paint != null) {
                    paint.setColor(u02);
                }
            }
            t7Var.setBackground(d7c.d0(u02 & 436207615, 1, cn.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            h40 h40Var = this.I1;
            z = (h40Var == null || !h40Var.b()) ? false : false;
            int u03 = d7c.u0(d7c.y8, this.K0);
            int u04 = d7c.u0(d7c.z8, this.K0);
            int i2 = d7c.xi;
            c8Var.f(u03, u04, d7c.u0(i2, this.K0), z);
            c8 c8Var2 = this.H1;
            if (h40Var != null && h40Var.b()) {
                u0 = d7c.q1(0.1f, d7c.u0(i2, this.K0));
            } else {
                u0 = d7c.u0(d7c.c6, this.K0);
            }
            c8Var2.setSelectorColor(u0);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Aj));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.Dj));
        hashSet.add(Integer.valueOf(d7c.Td));
        hashSet.add(Integer.valueOf(d7c.Ud));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.gd));
        hashSet.add(Integer.valueOf(d7c.fd));
        hashSet.add(Integer.valueOf(d7c.Ue));
        hashSet.add(Integer.valueOf(d7c.yc));
        hashSet.add(Integer.valueOf(d7c.Te));
    }

    public final d76 z0(d76 d76Var, qh7 qh7Var) {
        long j;
        wp7 K1 = cq7.w1(this.a).K1();
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            j = I0.id;
        } else {
            j = 0;
        }
        d76 M = d76Var.M();
        M.b(2131231249, uo6.M0(2131753710, null), new wq1(d76Var, (byte) 0), false);
        M.k();
        M.l(2131231631, uo6.M0(2131753867, null), new w30(this, qh7Var, d76Var, (byte) 0), !K1.b.contains(Long.valueOf(j)));
        M.b(2131232366, uo6.M0(2131753864, null), new w30(this, qh7Var, d76Var, (byte) 1), false);
        M.b(2131231802, uo6.M0(2131753868, null), new w30(this, qh7Var, d76Var, (byte) 2), false);
        M.k();
        M.p(12, cn.M(200.0f), uo6.M0(2131753869, null));
        return M;
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
