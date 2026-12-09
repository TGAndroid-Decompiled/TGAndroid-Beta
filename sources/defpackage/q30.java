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
public final class q30 extends vy0 implements zu7, us3 {
    public static q30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final w20 A1;
    public long A2;
    public final h30 B1;
    public boolean B2;
    public final t7 C1;
    public float C2;
    public final cj2 D1;
    public final p1 D2;
    public c8 E1;
    public b30 E2;
    public final x20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final ha6 H1;
    public final d30 H2;
    public final i30 I1;
    public ValueAnimator I2;
    public final qua J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final ixa L1;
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
    public final nn8 W1;
    public final t20 X1;
    public final lf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final fya d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final f30 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public si7 l2;
    public boolean m1;
    public ArrayList m2;
    public final y20 n1;
    public pa7 n2;
    public final ra6 o1;
    public boolean o2;
    public final p30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final t20 t1;
    public int t2;
    public final l61 u1;
    public final int u2;
    public final l61 v1;
    public final LaunchActivity v2;
    public final c06 w1;
    public int w2;
    public final g30 x1;
    public float x2;
    public final h30 y1;
    public int y2;
    public final v20 z1;
    public long z2;

    public q30(Activity activity, final iwb iwbVar) {
        super(1, iwbVar, (Context) activity, true);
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
        this.H2 = new d30(this);
        this.n = true;
        G();
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            i = pa7Var.K1;
            this.a = i;
        } else {
            i = njc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ws3.q(i).k();
        dv7.f(this.a).b(this, dv7.h2);
        dv7.f(this.a).b(this, dv7.i2);
        dv7.f(this.a).b(this, dv7.j2);
        dv7.f(this.a).b(this, dv7.g2);
        dv7.f(this.a).b(this, dv7.a2);
        dv7.f(this.a).b(this, dv7.Z1);
        dv7.f(this.a).b(this, dv7.M0);
        dv7.f(this.a).b(this, dv7.N0);
        dv7.f(this.a).b(this, dv7.Y3);
        dv7.e().b(this, dv7.O4);
        e30 e30Var = new e30(this, activity);
        this.b = e30Var;
        e30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        f30 f30Var = new f30(this, activity, iwbVar, (byte) 0);
        this.i1 = f30Var;
        f30Var.setBackgroundColor(0);
        f30Var.setBackButtonImage(2131231246);
        int i5 = nwb.Dj;
        lxb.l(f30Var, 1, i5, iwbVar);
        lxb.l(f30Var, 3, nwb.Cj, iwbVar);
        lxb.l(f30Var, 5, i5, iwbVar);
        lxb.l(f30Var, 6, nwb.Ej, iwbVar);
        f30Var.setOccupyStatusBar(true);
        s6 x = f30Var.x();
        x.setLayoutParams(k1f.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        lxb.h(nwb.h5, iwbVar, view);
        f30Var.addView(view, 0, k1f.e(-1, -1, 119));
        view.setAlpha(0.0f);
        f30Var.setAlpha(0.0f);
        f30Var.setActionBarMenuOnItemClick(new t8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        lxb.h(nwb.V5, iwbVar, view3);
        t20 t20Var = new t20(this, activity, (byte) 2);
        this.t1 = t20Var;
        g30 g30Var = new g30(this, activity);
        this.x1 = g30Var;
        t20Var.addView(g30Var, k1f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        h30 h30Var = new h30(this, activity, activity, (byte) 0);
        this.y1 = h30Var;
        t20Var.addView(h30Var, k1f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        h30 h30Var2 = new h30(this, activity, activity, (byte) 1);
        this.B1 = h30Var2;
        t20Var.addView(h30Var2, k1f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        i30 i30Var = new i30(this, activity, iwbVar);
        this.I1 = i30Var;
        i30Var.setLineWidth(4);
        i30Var.setDelegate(new xu9(this, (byte) 7));
        i30Var.setReportChanges(true);
        t20Var.addView(i30Var, k1f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        fya fyaVar = new fya(new fo4(0.0f));
        gya gyaVar = new gya();
        gyaVar.b(750.0f);
        gyaVar.a(1.0f);
        fyaVar.m = gyaVar;
        fyaVar.b(new q20(this, (byte) 0));
        this.d2 = fyaVar;
        ha6 ha6Var = new ha6(activity);
        this.H1 = ha6Var;
        ha6Var.setVisibility(4);
        lxb.h(nwb.Ij, iwbVar, ha6Var);
        ha6Var.setProgressColor(nwb.w0(nwb.Kj, this.H0));
        t20Var.addView(ha6Var, k1f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        qua quaVar = new qua(activity);
        this.J1 = quaVar;
        quaVar.setTextSize(12);
        quaVar.l("0:00", false);
        int i6 = nwb.Hj;
        lxb.W(quaVar, i6, iwbVar);
        quaVar.setImportantForAccessibility(2);
        t20Var.addView(quaVar, k1f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        lxb.X(textView, i6, iwbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        t20Var.addView(textView, k1f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, nwb.w0(i6, this.H0), false, iwbVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-bm.M(224.0f));
        t7Var.setContentDescription(kh6.M0(2131754800, null));
        t7Var.setDelegate(new d20(this, (byte) 0));
        ixa ixaVar = new ixa();
        this.L1 = ixaVar;
        t7Var.setIcon(ixaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), iwbVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new e20(this, (byte) 0));
        c8VarArr[0] = t7Var.e(0, 2131232383, kh6.M0(2131744856, null));
        c8VarArr[1] = t7Var.e(1, 2131232382, kh6.M0(2131744857, null));
        c8VarArr[2] = t7Var.e(2, 2131232381, kh6.M0(2131744858, null));
        c8VarArr[3] = t7Var.e(3, 2131232380, kh6.M0(2131744860, null));
        c8VarArr[4] = t7Var.e(4, 2131232385, kh6.M0(2131744854, null));
        c8VarArr[5] = t7Var.e(5, 2131232384, kh6.M0(2131744855, null));
        if (bm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(bm.M(8.0f));
        t7Var.setAdditionalYOffset(-bm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        t20Var.addView(t7Var, k1f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, iwbVar, (byte) 1));
        Q0(false);
        t20 t20Var2 = new t20(this, activity, (byte) 0);
        t20Var.addView(t20Var2, k1f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, iwbVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-bm.M(166.0f));
        int i7 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i7, this.H0), 1, bm.M(18.0f));
        hxb M = lxb.M(i7);
        t7Var2.setBackground(f0);
        lxb.j(t7Var2, f0, null, M, iwbVar);
        t20Var2.addView(t7Var2, k1f.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final q30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                q30 q30Var = this.b;
                switch (b) {
                    case 0:
                        q30Var.T0();
                        q30Var.Q1.U(null, null);
                        return;
                    default:
                        x20 x20Var = q30Var.F1;
                        pa7 pa7Var2 = MediaController.z().v0;
                        if (pa7Var2 != null) {
                            boolean z3 = true;
                            wz5 J = wz5.J(q30Var.c, q30Var.H0, view4, true);
                            wz5 y0 = q30Var.y0(J, pa7Var2);
                            if (!q30Var.D0()) {
                                J.l(2131232400, kh6.M0(2131753901, null), new k20(J, y0, (byte) 0), !q30Var.o2);
                                if (!q30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232069);
                                }
                                J.k();
                            }
                            J.l(2131232175, kh6.M0(2131750540, null), new l20(q30Var, J, (byte) 0), !q30Var.o2);
                            J.l(2131232375, kh6.M0(2131745123, null), new l20(q30Var, J, (byte) 1), !q30Var.o2);
                            if (pa7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232234, kh6.M0(2131745006, null), new l20(q30Var, J, (byte) 2), z3);
                            if (q30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                q30Var.E1 = c8Var;
                                c8Var.k(kh6.M0(2131743177, null), 2131231920, null);
                                q30Var.E1.setOnClickListener(new t(q30Var, J, (byte) 20));
                                bm.E2(x20Var);
                                q30Var.E1.addView(x20Var, 0, k1f.c(-1.0f, -1));
                                q30Var.updateColors();
                            }
                            J.m(2131232118, new l20(q30Var, J, (byte) 3), kh6.M0(2131746311, null), q30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = t7Var2.e(3, 2131232582, kh6.M0(2131745937, null));
        this.S1 = t7Var2.e(4, 2131232581, kh6.M0(2131745940, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.T1 = t7Var2.e(2, 2131232583, kh6.M0(2131744986, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.U1 = t7Var2.e(1, 2131232577, kh6.M0(2131745690, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new d20(this, (byte) 1));
        int i8 = nwb.Lj;
        int w0 = nwb.w0(i8, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        v20 v20Var = new v20(this, activity, scaledTouchSlop);
        this.z1 = v20Var;
        viewArr[1] = v20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        v20Var.setScaleType(scaleType);
        v20Var.f(2131624140, 20, 20, null);
        v20Var.h(w0, "Triangle 3");
        v20Var.h(w0, "Triangle 4");
        v20Var.h(w0, "Rectangle 4");
        pg0 f02 = nwb.f0(nwb.w0(i7, this.H0), 1, bm.M(22.0f));
        hxb M2 = lxb.M(i7);
        v20Var.setBackground(f02);
        lxb.j(v20Var, f02, null, M2, iwbVar);
        t20Var2.addView(v20Var, k1f.e(48, 48, 51));
        v20Var.setContentDescription(kh6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        nn8 nn8Var = new nn8(28);
        this.W1 = nn8Var;
        imageView.setImageDrawable(nn8Var);
        nn8Var.a(!MediaController.z().G(), false);
        lxb.s(imageView, i8, iwbVar, PorterDuff.Mode.MULTIPLY);
        pg0 f03 = nwb.f0(nwb.w0(i7, this.H0), 1, bm.M(24.0f));
        hxb M3 = lxb.M(i7);
        imageView.setBackground(f03);
        lxb.j(imageView, f03, null, M3, iwbVar);
        t20Var2.addView(imageView, k1f.e(48, 48, 51));
        imageView.setOnClickListener(new g20((byte) 0));
        w20 w20Var = new w20(this, activity, scaledTouchSlop);
        this.A1 = w20Var;
        viewArr[3] = w20Var;
        w20Var.setScaleType(scaleType);
        w20Var.f(2131624140, 20, 20, null);
        w20Var.h(w0, "Triangle 3");
        w20Var.h(w0, "Triangle 4");
        w20Var.h(w0, "Rectangle 4");
        w20Var.setRotation(180.0f);
        pg0 f04 = nwb.f0(nwb.w0(i7, this.H0), 1, bm.M(22.0f));
        hxb M4 = lxb.M(i7);
        w20Var.setBackground(f04);
        lxb.j(w20Var, f04, null, M4, iwbVar);
        t20Var2.addView(w20Var, k1f.e(48, 48, 51));
        w20Var.setContentDescription(kh6.M0(2131747920, null));
        t7 t7Var3 = new t7(activity, null, 0, w0, false, iwbVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        cj2 cj2Var = new cj2(activity, 2131231250, iwbVar);
        this.D1 = cj2Var;
        t7Var3.setIcon(cj2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-bm.M(197.0f));
        pg0 f05 = nwb.f0(nwb.w0(i7, this.H0), 1, bm.M(18.0f));
        hxb M5 = lxb.M(i7);
        t7Var3.setBackground(f05);
        lxb.j(t7Var3, f05, null, M5, iwbVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final q30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                q30 q30Var = this.b;
                switch (b) {
                    case 0:
                        q30Var.T0();
                        q30Var.Q1.U(null, null);
                        return;
                    default:
                        x20 x20Var = q30Var.F1;
                        pa7 pa7Var2 = MediaController.z().v0;
                        if (pa7Var2 != null) {
                            boolean z3 = true;
                            wz5 J = wz5.J(q30Var.c, q30Var.H0, view4, true);
                            wz5 y0 = q30Var.y0(J, pa7Var2);
                            if (!q30Var.D0()) {
                                J.l(2131232400, kh6.M0(2131753901, null), new k20(J, y0, (byte) 0), !q30Var.o2);
                                if (!q30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232069);
                                }
                                J.k();
                            }
                            J.l(2131232175, kh6.M0(2131750540, null), new l20(q30Var, J, (byte) 0), !q30Var.o2);
                            J.l(2131232375, kh6.M0(2131745123, null), new l20(q30Var, J, (byte) 1), !q30Var.o2);
                            if (pa7Var2.f1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232234, kh6.M0(2131745006, null), new l20(q30Var, J, (byte) 2), z3);
                            if (q30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                q30Var.E1 = c8Var;
                                c8Var.k(kh6.M0(2131743177, null), 2131231920, null);
                                q30Var.E1.setOnClickListener(new t(q30Var, J, (byte) 20));
                                bm.E2(x20Var);
                                q30Var.E1.addView(x20Var, 0, k1f.c(-1.0f, -1));
                                q30Var.updateColors();
                            }
                            J.m(2131232118, new l20(q30Var, J, (byte) 3), kh6.M0(2131746311, null), q30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        t20Var2.addView(t7Var3, k1f.e(48, 48, 51));
        x20 x20Var = new x20(this, activity, (byte) 0);
        this.F1 = x20Var;
        this.G1 = true;
        try {
            x20Var.setRouteSelector(te1.c(activity).a());
        } catch (Exception e) {
            mf4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        cj2 cj2Var2 = this.D1;
        if (cj2Var2 != null) {
            cj2Var2.a(fp.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new d20(this, (byte) 2));
        this.C1.setContentDescription(kh6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, k1f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new r8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232451);
        lxb.s(imageView2, nwb.W5, iwbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, k1f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = nwb.X5;
        lxb.X(textView2, i10, iwbVar);
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131747913, null));
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView2, k1f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        lxb.X(textView3, i10, iwbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView3, k1f.t(-2, -2, 17, 0, 6, 0, 0));
        y20 y20Var = new y20(this, activity);
        this.n1 = y20Var;
        y20Var.setClipToPadding(false);
        getContext();
        ra6 ra6Var = new ra6(1, false);
        this.o1 = ra6Var;
        y20Var.setLayoutManager(ra6Var);
        y20Var.setHorizontalScrollBarEnabled(false);
        y20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(y20Var, k1f.e(-1, -1, 51));
        p30 p30Var = new p30(this, activity);
        this.p1 = p30Var;
        y20Var.setAdapter(p30Var);
        lxb.l(y20Var, 21, nwb.A5, iwbVar);
        y20Var.setOnItemClickListener(new m5((byte) 1));
        y20Var.setOnItemLongClickListener(new d20(this, (byte) 3));
        y20Var.setOnScrollListener(new y(this, (byte) 5));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        this.u1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new wo2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131753910, null));
        l61Var.setText(spannableStringBuilder);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final q30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                iwb iwbVar2 = iwbVar;
                q30 q30Var = this.b;
                switch (b) {
                    case 0:
                        pa7 pa7Var2 = MediaController.z().v0;
                        if (pa7Var2 != null && q30Var.v2 != null) {
                            q30Var.G0(pa7Var2, true, new vc((byte) 10), false);
                            q30Var.J0(true);
                            lu2.u(null, 2131753897, new m41((FrameLayout) q30Var.b, iwbVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        pa7 pa7Var3 = MediaController.z().v0;
                        if (pa7Var3 != null && q30Var.v2 != null) {
                            q30Var.G0(pa7Var3, false, new vc((byte) 10), false);
                            q30Var.J0(false);
                            lu2.u(null, 2131753896, new m41((FrameLayout) q30Var.b, iwbVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(l61Var, k1f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        l61 l61Var2 = new l61(iwbVar, activity, true);
        l61Var2.setRoundRadius(24);
        l61Var2.e();
        this.v1 = l61Var2;
        l61Var2.setText(kh6.M0(2131753902, null));
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final q30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                iwb iwbVar2 = iwbVar;
                q30 q30Var = this.b;
                switch (b) {
                    case 0:
                        pa7 pa7Var2 = MediaController.z().v0;
                        if (pa7Var2 != null && q30Var.v2 != null) {
                            q30Var.G0(pa7Var2, true, new vc((byte) 10), false);
                            q30Var.J0(true);
                            lu2.u(null, 2131753897, new m41((FrameLayout) q30Var.b, iwbVar2), 2131624188, 36);
                            return;
                        }
                        return;
                    default:
                        pa7 pa7Var3 = MediaController.z().v0;
                        if (pa7Var3 != null && q30Var.v2 != null) {
                            q30Var.G0(pa7Var3, false, new vc((byte) 10), false);
                            q30Var.J0(false);
                            lu2.u(null, 2131753896, new m41((FrameLayout) q30Var.b, iwbVar2), 2131624053, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(l61Var2, k1f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        si7 si7Var = MediaController.z().R0;
        this.l2 = si7Var;
        if (si7Var != null) {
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
            this.Z1 = s6Var.a(8, 2131232052);
        } else {
            s6Var = x;
        }
        t7 a = s6Var.a(0, 2131232512);
        a.N();
        a.I = new z20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(kh6.M0(2131745500, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(kh6.M0(2131745500, null));
        int i11 = nwb.Dj;
        lxb.X(searchField, i11, iwbVar);
        lxb.D(searchField, nwb.Hj, iwbVar);
        lxb.l(searchField, 30, i11, iwbVar);
        if (z) {
            y20Var.y1();
            o0(nwb.w0(nwb.a7, iwbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            d30 d30Var = this.H2;
            f30 f30Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            d30Var.getClass();
            d30Var.a(f30Var2, valueOf);
        }
        if (this.m2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        p30Var.h = z2;
        if (z2) {
            y20Var.setVisibility(0);
            y20Var.setTranslationY(0.0f);
        } else {
            y20Var.setVisibility(8);
            y20Var.setTranslationY(bm.q.y);
        }
        p30Var.f();
        this.i1.setTitle(kh6.M0(2131753937, null));
        si7 si7Var2 = this.l2;
        if (si7Var2 != null) {
            int i12 = (si7Var2.b > njc.h(this.a).e() ? 1 : (si7Var2.b == njc.h(this.a).e() ? 0 : -1));
            f30 f30Var3 = this.i1;
            if (i12 == 0) {
                f30Var3.setTitle(kh6.M0(2131746309, null));
            } else {
                f30Var3.setTitle(kh6.a0(null, null, 2131746310, gi3.s(this.l2.b)));
            }
        } else if (pa7Var != null && MediaController.z().D0 == null) {
            long B0 = pa7.B0(pa7Var.k);
            boolean B = gi3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = xi7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = xi7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(sx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == njc.h(i13).e()) {
                int i14 = (pa7Var.Q1() > 2666000L ? 1 : (pa7Var.Q1() == 2666000L ? 0 : -1));
                f30 f30Var4 = this.i1;
                if (i14 == 0) {
                    f30Var4.setTitle(kh6.M0(2131754237, null));
                } else {
                    f30Var4.setTitle(kh6.M0(2131745565, null));
                }
            } else {
                boolean D = gi3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = xi7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(sx2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = xi7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            l61Var.setVisibility(8);
            l61Var2.setVisibility(8);
            c06 c06Var = new c06(new a30(this, (byte) 0));
            this.w1 = c06Var;
            c06Var.h(y20Var);
        }
        ViewGroup viewGroup2 = this.b;
        t20 t20Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(t20Var3, k1f.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = bm.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = bm.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, k1f.c(3.0f, -1));
        this.b.addView(this.i1);
        t20 t20Var4 = new t20(this, activity, (byte) 1);
        this.X1 = t20Var4;
        t20Var4.setAlpha(0.0f);
        t20Var4.setVisibility(4);
        this.c.addView(t20Var4);
        lf0 lf0Var = new lf0(activity);
        this.Y1 = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setRoundRadius(bm.M(8.0f));
        lf0Var.setScaleX(0.9f);
        lf0Var.setScaleY(0.9f);
        t20Var4.addView(lf0Var, k1f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && p30Var.b() == 0) {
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

    public static ws5 C0(pa7 pa7Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = pa7Var.F0();
        if (F0 != null) {
            photoSize = hf4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return ws5.c(photoSize, F0);
        }
        String u0 = pa7Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return ws5.g(u0);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void B0(pa7 pa7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = njc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        bm3 bm3Var = new bm3(j);
        if (pa7Var.f1() < 0) {
            if (!(pa7Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) pa7Var.F0();
            t = null;
        } else {
            t = bh4.t(pa7Var);
            tL_document = null;
        }
        bm3Var.E2 = new lu(this, t, tL_document, pa7Var, (byte) 1);
        launchActivity.t0(bm3Var);
        dismiss();
    }

    public final boolean D0() {
        si7 si7Var = this.l2;
        if (si7Var != null && si7Var.b == njc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(pa7Var);
            } else if (i == 2) {
                K0(pa7Var);
            } else if (i == 4) {
                int i2 = njc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = pa7.B0(pa7Var.k);
                if (gi3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (gi3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", pa7Var.f1());
                dv7.f(this.a).k(dv7.s, new Object[0]);
                launchActivity.u0(new kw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(pa7Var);
            } else if (i == 6) {
                jj2.r().I(MediaController.z().x());
                this.F1.performClick();
            } else if (i == 7) {
                G0(pa7Var, false, new h20(this, pa7Var, (byte) 0), false);
            } else if (i == 8) {
                q9a q9aVar = new q9a(getContext(), true, null, new j20(this, (byte) 0), null);
                q9aVar.Y1 = true;
                q9aVar.Q1 = false;
                q9aVar.f2.O(true);
                q9aVar.show();
            }
        }
    }

    public final void F0(pa7 pa7Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || o21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = hf4.C(pa7Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = pa7Var.T0();
        }
        String str2 = C;
        String str3 = pa7Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !nq1.u(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            hf4.H(this.a);
            str3 = hf4.O(pa7Var.k, false, true).toString();
        }
        if (pa7Var.F0() != null) {
            str = pa7Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.g0(str5, this.v2, 3, str2, str4, new j20(this, (byte) 1));
    }

    public final void G0(pa7 pa7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = pa7Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new n20(this, z2, pa7Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.H0(boolean):boolean");
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = nwb.Mj;
            c8Var.setTextColor(nwb.w0(i, this.H0));
            c8Var.setIconColor(nwb.w0(i, this.H0));
            return;
        }
        int i2 = nwb.E8;
        c8Var.setTextColor(nwb.w0(i2, this.H0));
        c8Var.setIconColor(nwb.w0(i2, this.H0));
    }

    public final void J0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean D0 = D0();
        l61 l61Var = this.v1;
        l61 l61Var2 = this.u1;
        if (!D0 && !this.o2) {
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
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).withEndAction(new Runnable(this) {
                public final q30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    q30 q30Var = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var3 = q30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            l61Var3.setVisibility(i);
                            return;
                        default:
                            l61 l61Var4 = q30Var.v1;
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(t63Var).withEndAction(new Runnable(this) {
                public final q30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    q30 q30Var = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var3 = q30Var.u1;
                            if (!z2) {
                                i = 0;
                            }
                            l61Var3.setVisibility(i);
                            return;
                        default:
                            l61 l61Var4 = q30Var.v1;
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

    public final void K0(defpackage.pa7 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.K0(pa7):void");
    }

    @Override
    public final int L() {
        t20 t20Var = this.t1;
        if (t20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return t20Var.getMeasuredHeight() + this.r0;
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
        lf0 lf0Var = this.Y1;
        t20 t20Var = this.X1;
        if (z) {
            if (t20Var.getVisibility() != 0 && !this.b2) {
                t20Var.setTag(1);
                g30 g30Var = this.x1;
                lf0Var.setImageBitmap(g30Var.a[g30Var.b ? 1 : 0].getImageReceiver().n());
                this.b2 = true;
                j2a.d(new e20(this, (byte) 1));
                t20Var.setVisibility(0);
                t20Var.animate().alpha(1.0f).setDuration(180L).setListener(new c30(this, (byte) 0)).start();
                lf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (t20Var.getVisibility() != 0) {
        } else {
            t20Var.setTag(null);
            if (z2) {
                this.b2 = true;
                t20Var.animate().alpha(0.0f).setDuration(180L).setListener(new c30(this, (byte) 1)).start();
                lf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            t20Var.setAlpha(0.0f);
            t20Var.setVisibility(4);
            lf0Var.setImageBitmap(null);
            lf0Var.setScaleX(0.9f);
            lf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(r30 r30Var, pa7 pa7Var) {
        boolean z;
        wz5 J = wz5.J(this.c, this.H0, r30Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232175, kh6.M0(2131750540, null), new m20(this, J, pa7Var, (byte) 3), !this.o2);
            J.l(2131232375, kh6.M0(2131745123, null), new m20(this, J, pa7Var, (byte) 4), !this.o2);
            J.b(2131232118, kh6.M0(2131751556, null), new m20(this, pa7Var, J, (byte) 5), true);
        } else {
            J.l(2131232400, kh6.M0(2131753901, null), new k20(J, y0(J, pa7Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232069);
            }
            J.k();
            J.l(2131232175, kh6.M0(2131750540, null), new m20(this, J, pa7Var, (byte) 6), !this.o2);
            J.l(2131232373, kh6.M0(2131745123, null), new m20(this, J, pa7Var, (byte) 7), !this.o2);
            if (pa7Var.f1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232430, kh6.M0(2131745006, null), new h20(this, pa7Var, (byte) 1), z);
        }
        if (kh6.a0) {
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
        c20 c20Var = new c20(this, (byte) 0);
        int i = nwb.Dj;
        arrayList.add(new nxb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.Hj;
        arrayList.add(new nxb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (mxb) null, nwb.h5));
        arrayList.add(new nxb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Kj));
        int i3 = nwb.w7;
        t7 t7Var = this.K1;
        arrayList.add(new nxb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.x7));
        int i4 = nwb.Lj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new nxb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i4));
        arrayList.add(new nxb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Mj));
        int i5 = nwb.E8;
        arrayList.add(new nxb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i5));
        int i6 = nwb.G8;
        arrayList.add(new nxb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new nxb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i4));
        arrayList.add(new nxb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i5));
        arrayList.add(new nxb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i6));
        v20 v20Var = this.z1;
        arrayList.add(new nxb(v20Var, new ia9[]{v20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new nxb(v20Var, new ia9[]{v20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new nxb(v20Var, new ia9[]{v20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = nwb.i6;
        arrayList.add(new nxb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
        arrayList.add(new nxb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
        w20 w20Var = this.A1;
        arrayList.add(new nxb(w20Var, new ia9[]{w20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new nxb(w20Var, new ia9[]{w20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new nxb(w20Var, new ia9[]{w20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new nxb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
        int i8 = nwb.X5;
        arrayList.add(new nxb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i8));
        arrayList.add(new nxb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i8));
        arrayList.add(new nxb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        h30 h30Var = this.y1;
        arrayList.add(new nxb(h30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(h30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        h30 h30Var2 = this.B1;
        arrayList.add(new nxb(h30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(h30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.xj));
        return arrayList;
    }

    public final void P0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.P0():void");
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
                        int i2 = nwb.Fi;
                        c8Var.d(nwb.w0(i2, this.H0), nwb.w0(i2, this.H0));
                    } else {
                        c8 c8Var2 = c8VarArr[i];
                        int i3 = nwb.E8;
                        c8Var2.d(nwb.w0(i3, this.H0), nwb.w0(i3, this.H0));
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

    public final void R0(defpackage.pa7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.R0(pa7, boolean):void");
    }

    public final void S0() {
        int i = bna.N0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(2131232582);
                int i2 = nwb.Mj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(nwb.w0(i2, this.H0));
                nwb.H1(t7Var.getBackground(), nwb.w0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(kh6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (bna.I0) {
            if (i == 0) {
                t7Var.setIcon(2131232583);
            } else {
                t7Var.setIcon(2131232580);
            }
        } else if (bna.J0) {
            if (i == 0) {
                t7Var.setIcon(2131232577);
            } else {
                t7Var.setIcon(2131232579);
            }
        } else {
            t7Var.setIcon(2131232581);
        }
        if (i == 0 && !bna.I0 && !bna.J0) {
            int i3 = nwb.Lj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(nwb.w0(i3, this.H0));
            nwb.H1(t7Var.getBackground(), nwb.w0(nwb.i6, this.H0), true);
            t7Var.setContentDescription(kh6.M0(2131754781, null));
            return;
        }
        int i4 = nwb.Mj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(nwb.w0(i4, this.H0));
        nwb.H1(t7Var.getBackground(), nwb.w0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (bna.I0) {
                t7Var.setContentDescription(kh6.M0(2131744986, null));
                return;
            } else {
                t7Var.setContentDescription(kh6.M0(2131745690, null));
                return;
            }
        }
        t7Var.setContentDescription(kh6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, bna.I0);
        I0(this.U1, bna.J0);
        boolean z2 = false;
        if (bna.N0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (bna.N0 == 2) {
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
            i = nwb.a7;
        } else {
            i = nwb.h5;
        }
        int w02 = nwb.w0(i, this.H0);
        if (w02 != this.J2) {
            this.J2 = w02;
            o0(w02);
        }
        int w03 = nwb.w0(nwb.Lj, this.H0);
        v20 v20Var = this.z1;
        if (v20Var != null) {
            v20Var.h(w03, "Triangle 3");
            v20Var.h(w03, "Triangle 4");
            v20Var.h(w03, "Rectangle 4");
        }
        w20 w20Var = this.A1;
        if (w20Var != null) {
            w20Var.h(w03, "Triangle 3");
            w20Var.h(w03, "Triangle 4");
            w20Var.h(w03, "Rectangle 4");
        }
        i30 i30Var = this.I1;
        if (i30Var != null) {
            i30Var.setOuterColor(nwb.w0(nwb.Kj, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.z().r0;
            if (!A0(f, 1.0f)) {
                i2 = nwb.Fi;
            } else {
                i2 = nwb.x7;
            }
            int w04 = nwb.w0(i2, this.H0);
            ixa ixaVar = this.L1;
            if (ixaVar != null) {
                ixaVar.a.u(w04);
                Paint paint = ixaVar.b;
                if (paint != null) {
                    paint.setColor(w04);
                }
            }
            nwb.H1(t7Var.getBackground(), w04 & 436207615, true);
            int i4 = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i4 >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = nwb.Fi;
                    } else {
                        i3 = nwb.E8;
                    }
                    int w05 = nwb.w0(i3, this.H0);
                    c8VarArr[i4].d(w05, w05);
                }
                i4++;
            }
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            x20 x20Var = this.F1;
            if (x20Var != null && x20Var.b()) {
                z = true;
            }
            int w06 = nwb.w0(nwb.E8, this.H0);
            int w07 = nwb.w0(nwb.F8, this.H0);
            int i5 = nwb.Di;
            c8Var.f(w06, w07, nwb.w0(i5, this.H0), z);
            c8 c8Var2 = this.E1;
            if (x20Var != null && x20Var.b()) {
                w0 = nwb.r1(0.1f, nwb.w0(i5, this.H0));
            } else {
                w0 = nwb.w0(nwb.i6, this.H0);
            }
            c8Var2.setSelectorColor(w0);
        }
    }

    public final void V0(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.V0(boolean):void");
    }

    @Override
    public final boolean d0(View view) {
        t20 t20Var = this.X1;
        if (view != t20Var) {
            return false;
        }
        t20Var.layout(0, 0, t20Var.getMeasuredWidth(), t20Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        r30 r30Var;
        pa7 messageObject;
        r30 r30Var2;
        pa7 messageObject2;
        pa7 pa7Var;
        int i3 = dv7.j2;
        int i4 = dv7.h2;
        int i5 = dv7.i2;
        y20 y20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == dv7.g2) {
                pa7 pa7Var2 = MediaController.z().v0;
                if (pa7Var2 != null && pa7Var2.J3()) {
                    R0(pa7Var2, false);
                    return;
                }
                return;
            } else if (i == dv7.O4) {
                Q0(true);
                return;
            } else {
                int i7 = dv7.M0;
                p30 p30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    p30Var.f();
                    return;
                } else if (i == dv7.N0) {
                    this.l2 = MediaController.z().R0;
                    this.m2 = MediaController.z().S0;
                    p30Var.f();
                    if (bna.J0) {
                        y20Var.G0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        ra6 ra6Var = this.o1;
                        ra6Var.K0();
                        int M0 = ra6Var.M0();
                        if (M0 != -1) {
                            View m = ra6Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            ra6Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == dv7.a2) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == dv7.Z1) {
                    if (((String) objArr[0]).equals(this.q2) && (pa7Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = hf4.H(this.a).u(this.q2, pa7Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            fya fyaVar = this.d2;
                            fyaVar.m.i = f * 1000.0f;
                            fyaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == dv7.Y3) {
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
            if (((pa7) objArr[0]).T == 0) {
                int childCount = y20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = y20Var.getChildAt(i8);
                    if ((childAt instanceof r30) && (messageObject2 = (r30Var2 = (r30) childAt).getMessageObject()) != null && (pa7.R4(messageObject2.k) || messageObject2.J3())) {
                        r30Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = y20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = y20Var.getChildAt(i9);
                if ((childAt2 instanceof r30) && (messageObject = (r30Var = (r30) childAt2).getMessageObject()) != null && (pa7.R4(messageObject.k) || messageObject.J3())) {
                    r30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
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
        cj2 cj2Var = this.D1;
        if (cj2Var != null) {
            cj2Var.a(fp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dv7.f(this.a).n(this, dv7.h2);
        dv7.f(this.a).n(this, dv7.i2);
        dv7.f(this.a).n(this, dv7.j2);
        dv7.f(this.a).n(this, dv7.g2);
        dv7.f(this.a).n(this, dv7.a2);
        dv7.f(this.a).n(this, dv7.Z1);
        dv7.f(this.a).n(this, dv7.M0);
        dv7.f(this.a).n(this, dv7.N0);
        dv7.f(this.a).n(this, dv7.Y3);
        dv7.e().n(this, dv7.O4);
        ws3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override
    public final boolean e0(View view) {
        t20 t20Var = this.X1;
        if (view == t20Var) {
            my0 my0Var = this.c;
            t20Var.measure(View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredHeight(), 1073741824));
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
            mf4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && vo2.h(nwb.w0(nwb.h5, this.H0)) > 0.699999988079071d) {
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
            mf4.g(e3, true);
        }
    }

    @Override
    public final void onBackPressed() {
        f30 f30Var = this.i1;
        if (f30Var != null && f30Var.o0) {
            f30Var.r(true);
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
                i = nwb.Fi;
            } else {
                i = nwb.x7;
            }
            int w02 = nwb.w0(i, this.H0);
            ixa ixaVar = this.L1;
            if (ixaVar != null) {
                ixaVar.a.u(w02);
                Paint paint = ixaVar.b;
                if (paint != null) {
                    paint.setColor(w02);
                }
            }
            t7Var.setBackground(nwb.f0(w02 & 436207615, 1, bm.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            x20 x20Var = this.F1;
            z = (x20Var == null || !x20Var.b()) ? false : false;
            int w03 = nwb.w0(nwb.E8, this.H0);
            int w04 = nwb.w0(nwb.F8, this.H0);
            int i2 = nwb.Di;
            c8Var.f(w03, w04, nwb.w0(i2, this.H0), z);
            c8 c8Var2 = this.E1;
            if (x20Var != null && x20Var.b()) {
                w0 = nwb.r1(0.1f, nwb.w0(i2, this.H0));
            } else {
                w0 = nwb.w0(nwb.i6, this.H0);
            }
            c8Var2.setSelectorColor(w0);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.Gj));
        hashSet.add(Integer.valueOf(nwb.Kj));
        hashSet.add(Integer.valueOf(nwb.Jj));
        hashSet.add(Integer.valueOf(nwb.Zd));
        hashSet.add(Integer.valueOf(nwb.ae));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.md));
        hashSet.add(Integer.valueOf(nwb.ld));
        hashSet.add(Integer.valueOf(nwb.af));
        hashSet.add(Integer.valueOf(nwb.Ec));
        hashSet.add(Integer.valueOf(nwb.Ze));
    }

    public final wz5 y0(wz5 wz5Var, pa7 pa7Var) {
        long j;
        ri7 G1 = xi7.s1(this.a).G1();
        TLRPC.Document F0 = pa7Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        wz5 M = wz5Var.M();
        M.b(2131231246, kh6.M0(2131753741, null), new zo1(wz5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, kh6.M0(2131753898, null), new m20(this, pa7Var, wz5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232361, kh6.M0(2131753895, null), new m20(this, pa7Var, wz5Var, (byte) 1), false);
        M.b(2131231797, kh6.M0(2131753899, null), new m20(this, pa7Var, wz5Var, (byte) 2), false);
        M.k();
        M.p(12, bm.M(200.0f), kh6.M0(2131753900, null));
        return M;
    }

    public final void z0() {
        t7 t7Var = this.Q1;
        int w0 = nwb.w0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int w02 = nwb.w0(nwb.Lj, this.H0);
        int w03 = nwb.w0(nwb.i6, this.H0);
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
            nwb.H1(t7Var.getBackground(), w03, true);
            nwb.H1(t7Var2.getBackground(), w03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(nwb.w0(nwb.Kj, this.H0));
        T0();
        int i = nwb.G8;
        t7Var.I(nwb.w0(i, this.H0));
        int i2 = nwb.E8;
        t7Var2.O(nwb.w0(i2, this.H0), false);
        t7Var2.O(nwb.w0(i2, this.H0), true);
        t7Var2.I(nwb.w0(i, this.H0));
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
