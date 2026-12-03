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
public final class f30 extends ky0 implements zr7, ks3 {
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
    public final k86 H1;
    public final s20 H2;
    public final x20 I1;
    public ValueAnimator I2;
    public final tra J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final qua L1;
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
    public final rk8 W1;
    public final i20 X1;
    public final af0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final mva d2;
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
    public tg7 l2;
    public boolean m1;
    public ArrayList m2;
    public final n20 n1;
    public s87 n2;
    public final u86 o1;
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
    public final hy5 w1;
    public int w2;
    public final v20 x1;
    public float x2;
    public final w20 y1;
    public int y2;
    public final k20 z1;
    public long z2;

    public f30(Activity activity, final rtb rtbVar) {
        super(1, rtbVar, (Context) activity, true);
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
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            i = s87Var.K1;
            this.a = i;
        } else {
            i = xgc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ms3.q(i).k();
        ds7.f(this.a).b(this, ds7.f2);
        ds7.f(this.a).b(this, ds7.g2);
        ds7.f(this.a).b(this, ds7.h2);
        ds7.f(this.a).b(this, ds7.e2);
        ds7.f(this.a).b(this, ds7.Y1);
        ds7.f(this.a).b(this, ds7.X1);
        ds7.f(this.a).b(this, ds7.K0);
        ds7.f(this.a).b(this, ds7.L0);
        ds7.f(this.a).b(this, ds7.W3);
        ds7.e().b(this, ds7.M4);
        t20 t20Var = new t20(this, activity);
        this.b = t20Var;
        t20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i4 = this.s0;
        viewGroup.setPadding(i4, 0, i4, 0);
        u20 u20Var = new u20(this, activity, rtbVar, (byte) 0);
        this.i1 = u20Var;
        u20Var.setBackgroundColor(0);
        u20Var.setBackButtonImage(2131231246);
        int i5 = wtb.Fj;
        uub.l(u20Var, 1, i5, rtbVar);
        uub.l(u20Var, 3, wtb.Ej, rtbVar);
        uub.l(u20Var, 5, i5, rtbVar);
        uub.l(u20Var, 6, wtb.Gj, rtbVar);
        u20Var.setOccupyStatusBar(true);
        r6 w = u20Var.w();
        w.setLayoutParams(sye.e(-1, -1, 119));
        View view = new View(activity);
        this.h1 = view;
        uub.h(wtb.h5, rtbVar, view);
        u20Var.addView(view, 0, sye.e(-1, -1, 119));
        view.setAlpha(0.0f);
        u20Var.setAlpha(0.0f);
        u20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231243);
        View view3 = new View(activity);
        this.k1 = view3;
        uub.h(wtb.V5, rtbVar, view3);
        i20 i20Var = new i20(this, activity, (byte) 2);
        this.t1 = i20Var;
        v20 v20Var = new v20(this, activity);
        this.x1 = v20Var;
        i20Var.addView(v20Var, sye.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var = new w20(this, activity, activity, (byte) 0);
        this.y1 = w20Var;
        i20Var.addView(w20Var, sye.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var2 = new w20(this, activity, activity, (byte) 1);
        this.B1 = w20Var2;
        i20Var.addView(w20Var2, sye.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        x20 x20Var = new x20(this, activity, rtbVar);
        this.I1 = x20Var;
        x20Var.setLineWidth(4);
        x20Var.setDelegate(new ks9(this, (byte) 7));
        x20Var.setReportChanges(true);
        i20Var.addView(x20Var, sye.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        mva mvaVar = new mva(new on4(0.0f));
        nva nvaVar = new nva();
        nvaVar.b(750.0f);
        nvaVar.a(1.0f);
        mvaVar.m = nvaVar;
        mvaVar.b(new f20(this, (byte) 0));
        this.d2 = mvaVar;
        k86 k86Var = new k86(activity);
        this.H1 = k86Var;
        k86Var.setVisibility(4);
        uub.h(wtb.Kj, rtbVar, k86Var);
        k86Var.setProgressColor(wtb.v0(wtb.Mj, this.H0));
        i20Var.addView(k86Var, sye.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        tra traVar = new tra(activity);
        this.J1 = traVar;
        traVar.setTextSize(12);
        traVar.l("0:00", false);
        int i6 = wtb.Jj;
        uub.W(traVar, i6, rtbVar);
        traVar.setImportantForAccessibility(2);
        i20Var.addView(traVar, sye.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        uub.X(textView, i6, rtbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        i20Var.addView(textView, sye.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, wtb.v0(i6, this.H0), false, rtbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-ol.M(224.0f));
        r7Var.setContentDescription(of6.M0(2131754800, null));
        r7Var.setDelegate(new s10(this, (byte) 0));
        qua quaVar = new qua();
        this.L1 = quaVar;
        r7Var.setIcon(quaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), rtbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new t10(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232381, of6.M0(2131744909, null));
        a8VarArr[1] = r7Var.e(1, 2131232380, of6.M0(2131744910, null));
        a8VarArr[2] = r7Var.e(2, 2131232379, of6.M0(2131744911, null));
        a8VarArr[3] = r7Var.e(3, 2131232378, of6.M0(2131744913, null));
        a8VarArr[4] = r7Var.e(4, 2131232383, of6.M0(2131744907, null));
        a8VarArr[5] = r7Var.e(5, 2131232382, of6.M0(2131744908, null));
        if (ol.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(ol.M(8.0f));
        r7Var.setAdditionalYOffset(-ol.M(400.0f));
        r7Var.setShowedFromBottom(true);
        i20Var.addView(r7Var, sye.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, rtbVar, (byte) 1));
        Q0(false);
        i20 i20Var2 = new i20(this, activity, (byte) 0);
        i20Var.addView(i20Var2, sye.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, rtbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-ol.M(166.0f));
        int i7 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i7, this.H0), 1, ol.M(18.0f));
        qub M = uub.M(i7);
        r7Var2.setBackground(f0);
        uub.j(r7Var2, f0, null, M, rtbVar);
        i20Var2.addView(r7Var2, sye.e(48, 48, 51));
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
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null) {
                            boolean z3 = true;
                            by5 J = by5.J(f30Var.c, f30Var.H0, view4, true);
                            by5 y0 = f30Var.y0(J, s87Var2);
                            if (!f30Var.D0()) {
                                J.l(2131232398, of6.M0(2131753901, null), new z10(J, y0, (byte) 0), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, of6.M0(2131750539, null), new a20(f30Var, J, (byte) 0), !f30Var.o2);
                            J.l(2131232373, of6.M0(2131745174, null), new a20(f30Var, J, (byte) 1), !f30Var.o2);
                            if (s87Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, of6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), z3);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(of6.M0(2131743230, null), 2131231919, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, sye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(2131232116, new a20(f30Var, J, (byte) 3), of6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        this.R1 = r7Var2.e(3, 2131232576, of6.M0(2131745987, null));
        this.S1 = r7Var2.e(4, 2131232575, of6.M0(2131745990, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.T1 = r7Var2.e(2, 2131232577, of6.M0(2131745037, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.U1 = r7Var2.e(1, 2131232571, of6.M0(2131745741, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new s10(this, (byte) 1));
        int i8 = wtb.Nj;
        int v0 = wtb.v0(i8, this.H0);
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
        eg0 f02 = wtb.f0(wtb.v0(i7, this.H0), 1, ol.M(22.0f));
        qub M2 = uub.M(i7);
        k20Var.setBackground(f02);
        uub.j(k20Var, f02, null, M2, rtbVar);
        i20Var2.addView(k20Var, sye.e(48, 48, 51));
        k20Var.setContentDescription(of6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        rk8 rk8Var = new rk8(28);
        this.W1 = rk8Var;
        imageView.setImageDrawable(rk8Var);
        rk8Var.a(!MediaController.y().F(), false);
        uub.s(imageView, i8, rtbVar, PorterDuff.Mode.MULTIPLY);
        eg0 f03 = wtb.f0(wtb.v0(i7, this.H0), 1, ol.M(24.0f));
        qub M3 = uub.M(i7);
        imageView.setBackground(f03);
        uub.j(imageView, f03, null, M3, rtbVar);
        i20Var2.addView(imageView, sye.e(48, 48, 51));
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
        eg0 f04 = wtb.f0(wtb.v0(i7, this.H0), 1, ol.M(22.0f));
        qub M4 = uub.M(i7);
        l20Var.setBackground(f04);
        uub.j(l20Var, f04, null, M4, rtbVar);
        i20Var2.addView(l20Var, sye.e(48, 48, 51));
        l20Var.setContentDescription(of6.M0(2131747968, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, rtbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        ti2 ti2Var = new ti2(activity, 2131231250, rtbVar);
        this.D1 = ti2Var;
        r7Var3.setIcon(ti2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-ol.M(197.0f));
        eg0 f05 = wtb.f0(wtb.v0(i7, this.H0), 1, ol.M(18.0f));
        qub M5 = uub.M(i7);
        r7Var3.setBackground(f05);
        uub.j(r7Var3, f05, null, M5, rtbVar);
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
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null) {
                            boolean z3 = true;
                            by5 J = by5.J(f30Var.c, f30Var.H0, view4, true);
                            by5 y0 = f30Var.y0(J, s87Var2);
                            if (!f30Var.D0()) {
                                J.l(2131232398, of6.M0(2131753901, null), new z10(J, y0, (byte) 0), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(2131232067);
                                }
                                J.k();
                            }
                            J.l(2131232173, of6.M0(2131750539, null), new a20(f30Var, J, (byte) 0), !f30Var.o2);
                            J.l(2131232373, of6.M0(2131745174, null), new a20(f30Var, J, (byte) 1), !f30Var.o2);
                            if (s87Var2.e1() <= 0) {
                                z3 = false;
                            }
                            J.l(2131232232, of6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), z3);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(of6.M0(2131743230, null), 2131231919, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, sye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(2131232116, new a20(f30Var, J, (byte) 3), of6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            return;
                        }
                        return;
                }
            }
        });
        i20Var2.addView(r7Var3, sye.e(48, 48, 51));
        m20 m20Var = new m20(this, activity, (byte) 0);
        this.F1 = m20Var;
        this.G1 = true;
        try {
            m20Var.setRouteSelector(ie1.c(activity).a());
        } catch (Exception e) {
            ue4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        ti2 ti2Var2 = this.D1;
        if (ti2Var2 != null) {
            ti2Var2.a(so.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new s10(this, (byte) 2));
        this.C1.setContentDescription(of6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i9 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, sye.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232449);
        uub.s(imageView2, wtb.W5, rtbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, sye.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i10 = wtb.X5;
        uub.X(textView2, i10, rtbVar);
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131747961, null));
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView2, sye.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        uub.X(textView3, i10, rtbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView3, sye.t(-2, -2, 17, 0, 6, 0, 0));
        n20 n20Var = new n20(this, activity);
        this.n1 = n20Var;
        n20Var.setClipToPadding(false);
        getContext();
        u86 u86Var = new u86(1, false);
        this.o1 = u86Var;
        n20Var.setLayoutManager(u86Var);
        n20Var.setHorizontalScrollBarEnabled(false);
        n20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(n20Var, sye.e(-1, -1, 51));
        e30 e30Var = new e30(this, activity);
        this.p1 = e30Var;
        n20Var.setAdapter(e30Var);
        uub.l(n20Var, 21, wtb.A5, rtbVar);
        n20Var.setOnItemClickListener(new m5((byte) 1));
        n20Var.setOnItemLongClickListener(new s10(this, (byte) 3));
        n20Var.setOnScrollListener(new y(this, (byte) 5));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.u1 = a61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new mo2(2131231183, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131753910, null));
        a61Var.setText(spannableStringBuilder);
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                rtb rtbVar2 = rtbVar;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, rtbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        s87 s87Var3 = MediaController.y().v0;
                        if (s87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, rtbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(a61Var, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        a61 a61Var2 = new a61(rtbVar, activity, true);
        a61Var2.setRoundRadius(24);
        a61Var2.e();
        this.v1 = a61Var2;
        a61Var2.setText(of6.M0(2131753902, null));
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                rtb rtbVar2 = rtbVar;
                f30 f30Var = this.b;
                switch (b) {
                    case 0:
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, rtbVar2), 2131624187, 36);
                            return;
                        }
                        return;
                    default:
                        s87 s87Var3 = MediaController.y().v0;
                        if (s87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, rtbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.t1.addView(a61Var2, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        tg7 tg7Var = MediaController.y().R0;
        this.l2 = tg7Var;
        if (tg7Var != null) {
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
        a.setContentDescription(of6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(of6.M0(2131745551, null));
        int i11 = wtb.Fj;
        uub.X(searchField, i11, rtbVar);
        uub.D(searchField, wtb.Jj, rtbVar);
        uub.l(searchField, 30, i11, rtbVar);
        if (z) {
            n20Var.y1();
            o0(wtb.v0(wtb.a7, rtbVar));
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
        this.i1.setTitle(of6.M0(2131753937, null));
        tg7 tg7Var2 = this.l2;
        if (tg7Var2 != null) {
            int i12 = (tg7Var2.b > xgc.h(this.a).e() ? 1 : (tg7Var2.b == xgc.h(this.a).e() ? 0 : -1));
            u20 u20Var3 = this.i1;
            if (i12 == 0) {
                u20Var3.setTitle(of6.M0(2131746357, null));
            } else {
                u20Var3.setTitle(of6.a0(null, null, 2131746358, uh3.s(this.l2.b)));
            }
        } else if (s87Var != null && MediaController.y().D0 == null) {
            long B0 = s87.B0(s87Var.k);
            boolean B = uh3.B(B0);
            int i13 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = yg7.s1(i13).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = yg7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(ix2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == xgc.h(i13).e()) {
                int i14 = (s87Var.P1() > 2666000L ? 1 : (s87Var.P1() == 2666000L ? 0 : -1));
                u20 u20Var4 = this.i1;
                if (i14 == 0) {
                    u20Var4.setTitle(of6.M0(2131754237, null));
                } else {
                    u20Var4.setTitle(of6.M0(2131745616, null));
                }
            } else {
                boolean D = uh3.D(B0);
                int i15 = this.a;
                if (D) {
                    TLRPC.User X12 = yg7.s1(i15).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(ix2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = yg7.s1(i15).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            a61Var.setVisibility(8);
            a61Var2.setVisibility(8);
            hy5 hy5Var = new hy5(new p20(this, (byte) 0));
            this.w1 = hy5Var;
            hy5Var.h(n20Var);
        }
        ViewGroup viewGroup2 = this.b;
        i20 i20Var3 = this.t1;
        int i16 = 52;
        if (!D0() && !this.o2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(i20Var3, sye.e(-1, i2 + 179, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, ol.f1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t1.getLayoutParams();
        if (!D0() && !this.o2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = ol.M(i3 + 179);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = ol.M(179 + ((D0() || this.o2) ? 0 : 0));
        this.b.addView(this.j1, sye.c(3.0f, -1));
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
        i20Var4.addView(af0Var, sye.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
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

    public static cr5 C0(s87 s87Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = s87Var.F0();
        if (F0 != null) {
            photoSize = pe4.x(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return cr5.c(photoSize, F0);
        }
        String u0 = s87Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return cr5.g(u0);
    }

    public final void B0(s87 s87Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = xgc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = ig4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        rl3 rl3Var = new rl3(j);
        if (s87Var.e1() < 0) {
            if (!(s87Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) s87Var.F0();
            t = null;
        } else {
            t = ig4.t(s87Var);
            tL_document = null;
        }
        rl3Var.E2 = new au(this, t, tL_document, s87Var, (byte) 1);
        launchActivity.t0(rl3Var);
        dismiss();
    }

    public final boolean D0() {
        tg7 tg7Var = this.l2;
        if (tg7Var != null && tg7Var.b == xgc.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && (launchActivity = this.v2) != null) {
            if (i == 1) {
                B0(s87Var);
            } else if (i == 2) {
                K0(s87Var);
            } else if (i == 4) {
                int i2 = xgc.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = s87.B0(s87Var.k);
                if (uh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", s87Var.e1());
                ds7.f(this.a).k(ds7.s, new Object[0]);
                launchActivity.u0(new bw1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                F0(s87Var);
            } else if (i == 6) {
                aj2.z().P(MediaController.y().w());
                this.F1.performClick();
            } else if (i == 7) {
                G0(s87Var, false, new w10(this, s87Var, (byte) 0), false);
            } else if (i == 8) {
                b7a b7aVar = new b7a(getContext(), true, null, new y10(this, (byte) 0), null);
                b7aVar.Y1 = true;
                b7aVar.Q1 = false;
                b7aVar.f2.O(true);
                b7aVar.show();
            }
        }
    }

    public final void F0(s87 s87Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || d21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = pe4.C(s87Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = s87Var.S0();
        }
        String str2 = C;
        String str3 = s87Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !cq1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            pe4.H(this.a);
            str3 = pe4.O(s87Var.k, false, true).toString();
        }
        if (s87Var.F0() != null) {
            str = s87Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.f0(str5, this.v2, 3, str2, str4, new y10(this, (byte) 1));
    }

    public final void G0(s87 s87Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = s87Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new c20(this, z2, s87Var, z, runnable, j, F0));
    }

    public final boolean H0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.H0(boolean):boolean");
    }

    public final void I0(a8 a8Var, boolean z) {
        if (z) {
            int i = wtb.Oj;
            a8Var.setTextColor(wtb.v0(i, this.H0));
            a8Var.setIconColor(wtb.v0(i, this.H0));
            return;
        }
        int i2 = wtb.E8;
        a8Var.setTextColor(wtb.v0(i2, this.H0));
        a8Var.setIconColor(wtb.v0(i2, this.H0));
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

    public final void K0(defpackage.s87 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.K0(s87):void");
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
                vz9.d(new t10(this, (byte) 1));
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

    public final void M0(g30 g30Var, s87 s87Var) {
        boolean z;
        by5 J = by5.J(this.c, this.H0, g30Var, true);
        int i = 5;
        if (D0()) {
            J.l(2131232173, of6.M0(2131750539, null), new b20(this, J, s87Var, (byte) 3), !this.o2);
            J.l(2131232373, of6.M0(2131745174, null), new b20(this, J, s87Var, (byte) 4), !this.o2);
            J.b(2131232116, of6.M0(2131751555, null), new b20(this, s87Var, J, (byte) 5), true);
        } else {
            J.l(2131232398, of6.M0(2131753901, null), new z10(J, y0(J, s87Var), (byte) 1), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(2131232067);
            }
            J.k();
            J.l(2131232173, of6.M0(2131750539, null), new b20(this, J, s87Var, (byte) 6), !this.o2);
            J.l(2131232371, of6.M0(2131745174, null), new b20(this, J, s87Var, (byte) 7), !this.o2);
            if (s87Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            J.l(2131232428, of6.M0(2131745057, null), new w10(this, s87Var, (byte) 1), z);
        }
        if (of6.a0) {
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
        int i = wtb.Fj;
        arrayList.add(new wub(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.Jj;
        arrayList.add(new wub(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (vub) null, wtb.h5));
        arrayList.add(new wub(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mj));
        int i3 = wtb.w7;
        r7 r7Var = this.K1;
        arrayList.add(new wub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x7));
        int i4 = wtb.Nj;
        r7 r7Var2 = this.Q1;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.Oj));
        int i5 = wtb.E8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        int i6 = wtb.G8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        k20 k20Var = this.z1;
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = wtb.i6;
        arrayList.add(new wub(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        l20 l20Var = this.A1;
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new wub(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        int i8 = wtb.X5;
        arrayList.add(new wub(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        w20 w20Var = this.y1;
        arrayList.add(new wub(w20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(w20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        w20 w20Var2 = this.B1;
        arrayList.add(new wub(w20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(w20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.zj));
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
                        int i2 = wtb.Hi;
                        a8Var.d(wtb.v0(i2, this.H0), wtb.v0(i2, this.H0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = wtb.E8;
                        a8Var2.d(wtb.v0(i3, this.H0), wtb.v0(i3, this.H0));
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

    public final void R0(defpackage.s87 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.R0(s87, boolean):void");
    }

    public final void S0() {
        int i = lka.N0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232576);
                int i2 = wtb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(wtb.v0(i2, this.H0));
                wtb.F1(r7Var.getBackground(), wtb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(of6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (lka.I0) {
            if (i == 0) {
                r7Var.setIcon(2131232577);
            } else {
                r7Var.setIcon(2131232574);
            }
        } else if (lka.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232571);
            } else {
                r7Var.setIcon(2131232573);
            }
        } else {
            r7Var.setIcon(2131232575);
        }
        if (i == 0 && !lka.I0 && !lka.J0) {
            int i3 = wtb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(wtb.v0(i3, this.H0));
            wtb.F1(r7Var.getBackground(), wtb.v0(wtb.i6, this.H0), true);
            r7Var.setContentDescription(of6.M0(2131754781, null));
            return;
        }
        int i4 = wtb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(wtb.v0(i4, this.H0));
        wtb.F1(r7Var.getBackground(), wtb.v0(i4, this.H0) & 436207615, true);
        if (i == 0) {
            if (lka.I0) {
                r7Var.setContentDescription(of6.M0(2131745037, null));
                return;
            } else {
                r7Var.setContentDescription(of6.M0(2131745741, null));
                return;
            }
        }
        r7Var.setContentDescription(of6.M0(2131754782, null));
    }

    public final void T0() {
        boolean z;
        I0(this.T1, lka.I0);
        I0(this.U1, lka.J0);
        boolean z2 = false;
        if (lka.N0 == 1) {
            z = true;
        } else {
            z = false;
        }
        I0(this.S1, z);
        if (lka.N0 == 2) {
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
            i = wtb.a7;
        } else {
            i = wtb.h5;
        }
        int v02 = wtb.v0(i, this.H0);
        if (v02 != this.J2) {
            this.J2 = v02;
            o0(v02);
        }
        int v03 = wtb.v0(wtb.Nj, this.H0);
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
            x20Var.setOuterColor(wtb.v0(wtb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.y().r0;
            if (!A0(f, 1.0f)) {
                i2 = wtb.Hi;
            } else {
                i2 = wtb.x7;
            }
            int v04 = wtb.v0(i2, this.H0);
            qua quaVar = this.L1;
            if (quaVar != null) {
                quaVar.a.u(v04);
                Paint paint = quaVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            wtb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (A0(f, P2[i4])) {
                        i3 = wtb.Hi;
                    } else {
                        i3 = wtb.E8;
                    }
                    int v05 = wtb.v0(i3, this.H0);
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
            int v06 = wtb.v0(wtb.E8, this.H0);
            int v07 = wtb.v0(wtb.F8, this.H0);
            int i5 = wtb.Fi;
            a8Var.e(v06, v07, wtb.v0(i5, this.H0), z);
            a8 a8Var2 = this.E1;
            if (m20Var != null && m20Var.b()) {
                v0 = wtb.p1(0.1f, wtb.v0(i5, this.H0));
            } else {
                v0 = wtb.v0(wtb.i6, this.H0);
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
        s87 messageObject;
        g30 g30Var2;
        s87 messageObject2;
        s87 s87Var;
        int i3 = ds7.h2;
        int i4 = ds7.f2;
        int i5 = ds7.g2;
        n20 n20Var = this.n1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == ds7.e2) {
                s87 s87Var2 = MediaController.y().v0;
                if (s87Var2 != null && s87Var2.I3()) {
                    R0(s87Var2, false);
                    return;
                }
                return;
            } else if (i == ds7.M4) {
                Q0(true);
                return;
            } else {
                int i7 = ds7.K0;
                e30 e30Var = this.p1;
                if (i == i7) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    e30Var.f();
                    return;
                } else if (i == ds7.L0) {
                    this.l2 = MediaController.y().R0;
                    this.m2 = MediaController.y().S0;
                    e30Var.f();
                    if (lka.J0) {
                        n20Var.G0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        u86 u86Var = this.o1;
                        u86Var.K0();
                        int M0 = u86Var.M0();
                        if (M0 != -1) {
                            View m = u86Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            u86Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ds7.Y1) {
                    if (((String) objArr[0]).equals(this.q2)) {
                        V0(false);
                        this.f2 = true;
                        return;
                    }
                    return;
                } else if (i == ds7.X1) {
                    if (((String) objArr[0]).equals(this.q2) && (s87Var = MediaController.y().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.f2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                                if (MediaController.y().m0) {
                                    f = pe4.H(this.a).u(this.q2, s87Var.b0);
                                }
                                this.e2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            mva mvaVar = this.d2;
                            mvaVar.m.i = f * 1000.0f;
                            mvaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == ds7.W3) {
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
            if (((s87) objArr[0]).T == 0) {
                int childCount = n20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = n20Var.getChildAt(i8);
                    if ((childAt instanceof g30) && (messageObject2 = (g30Var2 = (g30) childAt).getMessageObject()) != null && (s87.Q4(messageObject2.k) || messageObject2.I3())) {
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
                if ((childAt2 instanceof g30) && (messageObject = (g30Var = (g30) childAt2).getMessageObject()) != null && (s87.Q4(messageObject.k) || messageObject.I3())) {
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
        ds7.f(this.a).n(this, ds7.f2);
        ds7.f(this.a).n(this, ds7.g2);
        ds7.f(this.a).n(this, ds7.h2);
        ds7.f(this.a).n(this, ds7.e2);
        ds7.f(this.a).n(this, ds7.Y1);
        ds7.f(this.a).n(this, ds7.X1);
        ds7.f(this.a).n(this, ds7.K0);
        ds7.f(this.a).n(this, ds7.L0);
        ds7.f(this.a).n(this, ds7.W3);
        ds7.e().n(this, ds7.M4);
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
            ue4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                if (f <= 0.5f && lo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d) {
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
            ue4.g(e3, true);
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
                i = wtb.Hi;
            } else {
                i = wtb.x7;
            }
            int v02 = wtb.v0(i, this.H0);
            qua quaVar = this.L1;
            if (quaVar != null) {
                quaVar.a.u(v02);
                Paint paint = quaVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(wtb.f0(v02 & 436207615, 1, ol.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            m20 m20Var = this.F1;
            z = (m20Var == null || !m20Var.b()) ? false : false;
            int v03 = wtb.v0(wtb.E8, this.H0);
            int v04 = wtb.v0(wtb.F8, this.H0);
            int i2 = wtb.Fi;
            a8Var.e(v03, v04, wtb.v0(i2, this.H0), z);
            a8 a8Var2 = this.E1;
            if (m20Var != null && m20Var.b()) {
                v0 = wtb.p1(0.1f, wtb.v0(i2, this.H0));
            } else {
                v0 = wtb.v0(wtb.i6, this.H0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.Ij));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.Lj));
        hashSet.add(Integer.valueOf(wtb.Zd));
        hashSet.add(Integer.valueOf(wtb.ae));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.md));
        hashSet.add(Integer.valueOf(wtb.ld));
        hashSet.add(Integer.valueOf(wtb.af));
        hashSet.add(Integer.valueOf(wtb.Ec));
        hashSet.add(Integer.valueOf(wtb.Ze));
    }

    public final by5 y0(by5 by5Var, s87 s87Var) {
        long j;
        sg7 G1 = yg7.s1(this.a).G1();
        TLRPC.Document F0 = s87Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        by5 M = by5Var.M();
        M.b(2131231246, of6.M0(2131753741, null), new wo1(by5Var, (byte) 0), false);
        M.k();
        M.l(2131231628, of6.M0(2131753898, null), new b20(this, s87Var, by5Var, (byte) 0), !G1.b.contains(Long.valueOf(j)));
        M.b(2131232359, of6.M0(2131753895, null), new b20(this, s87Var, by5Var, (byte) 1), false);
        M.b(2131231796, of6.M0(2131753899, null), new b20(this, s87Var, by5Var, (byte) 2), false);
        M.k();
        M.p(12, ol.M(200.0f), of6.M0(2131753900, null));
        return M;
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        r7 r7Var = this.Q1;
        int v0 = wtb.v0(((Integer) r7Var.getTag()).intValue(), this.H0);
        int v02 = wtb.v0(wtb.Nj, this.H0);
        int v03 = wtb.v0(wtb.i6, this.H0);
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
            wtb.F1(r7Var.getBackground(), v03, true);
            wtb.F1(r7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(wtb.v0(wtb.Mj, this.H0));
        T0();
        int i = wtb.G8;
        r7Var.I(wtb.v0(i, this.H0));
        int i2 = wtb.E8;
        r7Var2.O(wtb.v0(i2, this.H0), false);
        r7Var2.O(wtb.v0(i2, this.H0), true);
        r7Var2.I(wtb.v0(i, this.H0));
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
