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
public final class i30 extends my0 implements kp7, qr3 {
    public static i30 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final hw5 A1;
    public int A2;
    public final y20 B1;
    public float B2;
    public final z20 C1;
    public int C2;
    public final m20 D1;
    public long D2;
    public final n20 E1;
    public long E2;
    public final z20 F1;
    public boolean F2;
    public final r7 G1;
    public float G2;
    public final li2 H1;
    public final p1 H2;
    public a8 I1;
    public t20 I2;
    public final o20 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final l66 L1;
    public final v20 L2;
    public final a30 M1;
    public ValueAnimator M2;
    public final yoa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final ura P1;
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
    public final xh8 a2;
    public final k20 b2;
    public final df0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final qsa h2;
    public long i2;
    public boolean j2;
    public boolean k2;
    public final View l1;
    public int l2;
    public final x20 m1;
    public int m2;
    public final View n1;
    public final boolean n2;
    public final View o1;
    public final boolean o2;
    public boolean p1;
    public te7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p20 r1;
    public s67 r2;
    public final v66 s1;
    public boolean s2;
    public final h30 t1;
    public int t2;
    public final LinearLayout u1;
    public String u2;
    public final TextView v1;
    public AnimatorSet v2;
    public final TextView w1;
    public int w2;
    public final k20 x1;
    public int x2;
    public final c61 y1;
    public final int y2;
    public final c61 z1;
    public final LaunchActivity z2;

    public i30(Activity activity, final wqb wqbVar) {
        super(1, wqbVar, (Context) activity, true);
        int i;
        boolean z;
        r6 r6Var;
        boolean z2;
        TLRPC.User Y1;
        int i2;
        int i3;
        int i4;
        int i5;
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
        this.L2 = new v20(this);
        this.r = true;
        J();
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            i = s67Var.K1;
            this.a = i;
        } else {
            i = aec.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = sr3.q(i).k();
        op7.f(this.a).b(this, op7.f2);
        op7.f(this.a).b(this, op7.g2);
        op7.f(this.a).b(this, op7.h2);
        op7.f(this.a).b(this, op7.e2);
        op7.f(this.a).b(this, op7.Y1);
        op7.f(this.a).b(this, op7.X1);
        op7.f(this.a).b(this, op7.K0);
        op7.f(this.a).b(this, op7.L0);
        op7.f(this.a).b(this, op7.W3);
        op7.e().b(this, op7.M4);
        w20 w20Var = new w20(this, activity);
        this.b = w20Var;
        w20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.u0;
        viewGroup.setPadding(i6, 0, i6, 0);
        x20 x20Var = new x20(this, activity, wqbVar, (byte) 0);
        this.m1 = x20Var;
        x20Var.setBackgroundColor(0);
        x20Var.setBackButtonImage(2131231244);
        int i7 = brb.Fj;
        asb.l(x20Var, 1, i7, wqbVar);
        asb.l(x20Var, 3, brb.Ej, wqbVar);
        asb.l(x20Var, 5, i7, wqbVar);
        asb.l(x20Var, 6, brb.Gj, wqbVar);
        x20Var.setOccupyStatusBar(true);
        r6 u = x20Var.u();
        u.setLayoutParams(dve.e(-1, -1, 119));
        View view = new View(activity);
        this.l1 = view;
        asb.h(brb.h5, wqbVar, view);
        x20Var.addView(view, 0, dve.e(-1, -1, 119));
        view.setAlpha(0.0f);
        x20Var.setAlpha(0.0f);
        x20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(2131231241);
        View view3 = new View(activity);
        this.o1 = view3;
        asb.h(brb.V5, wqbVar, view3);
        k20 k20Var = new k20(this, activity, (byte) 2);
        this.x1 = k20Var;
        y20 y20Var = new y20(this, activity);
        this.B1 = y20Var;
        k20Var.addView(y20Var, dve.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z20 z20Var = new z20(this, activity, activity, (byte) 0);
        this.C1 = z20Var;
        k20Var.addView(z20Var, dve.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z20 z20Var2 = new z20(this, activity, activity, (byte) 1);
        this.F1 = z20Var2;
        k20Var.addView(z20Var2, dve.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a30 a30Var = new a30(this, activity, wqbVar);
        this.M1 = a30Var;
        a30Var.setLineWidth(4);
        a30Var.setDelegate(new tp9(this, (byte) 8));
        a30Var.setReportChanges(true);
        k20Var.addView(a30Var, dve.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        qsa qsaVar = new qsa(new bm4(0.0f));
        rsa rsaVar = new rsa();
        rsaVar.b(750.0f);
        rsaVar.a(1.0f);
        qsaVar.m = rsaVar;
        qsaVar.b(new h20(this, (byte) 0));
        this.h2 = qsaVar;
        l66 l66Var = new l66(activity);
        this.L1 = l66Var;
        l66Var.setVisibility(4);
        asb.h(brb.Kj, wqbVar, l66Var);
        l66Var.setProgressColor(brb.v0(brb.Mj, this.J0));
        k20Var.addView(l66Var, dve.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.N1 = yoaVar;
        yoaVar.setTextSize(12);
        yoaVar.l("0:00", false);
        int i8 = brb.Jj;
        asb.W(yoaVar, i8, wqbVar);
        yoaVar.setImportantForAccessibility(2);
        k20Var.addView(yoaVar, dve.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        asb.X(textView, i8, wqbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k20Var.addView(textView, dve.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, brb.v0(i8, this.J0), false, wqbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-hm.L(224.0f));
        r7Var.setContentDescription(nd6.M0(2131754800, null));
        r7Var.setDelegate(new u10(this, (byte) 0));
        ura uraVar = new ura();
        this.P1 = uraVar;
        r7Var.setIcon(uraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wqbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v10(this, (byte) 0));
        a8VarArr[0] = r7Var.e(0, 2131232379, nd6.M0(2131744891, null));
        a8VarArr[1] = r7Var.e(1, 2131232378, nd6.M0(2131744892, null));
        a8VarArr[2] = r7Var.e(2, 2131232377, nd6.M0(2131744893, null));
        a8VarArr[3] = r7Var.e(3, 2131232376, nd6.M0(2131744895, null));
        a8VarArr[4] = r7Var.e(4, 2131232381, nd6.M0(2131744889, null));
        a8VarArr[5] = r7Var.e(5, 2131232380, nd6.M0(2131744890, null));
        if (hm.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(hm.L(8.0f));
        r7Var.setAdditionalYOffset(-hm.L(400.0f));
        r7Var.setShowedFromBottom(true);
        k20Var.addView(r7Var, dve.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, wqbVar, (byte) 1));
        W0(false);
        k20 k20Var2 = new k20(this, activity, (byte) 0);
        k20Var.addView(k20Var2, dve.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, wqbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-hm.L(166.0f));
        int i9 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(18.0f));
        wrb M = asb.M(i9);
        r7Var2.setBackground(f0);
        asb.j(r7Var2, f0, null, M, wqbVar);
        k20Var2.addView(r7Var2, dve.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                i30 i30Var = this.b;
                switch (b) {
                    case 0:
                        i30Var.Z0();
                        i30Var.U1.U(null, null);
                        return;
                    default:
                        o20 o20Var = i30Var.J1;
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null) {
                            boolean z3 = true;
                            bw5 H = bw5.H(i30Var.c, i30Var.J0, view4, true);
                            bw5 E0 = i30Var.E0(H, s67Var2);
                            if (!i30Var.J0()) {
                                H.k(2131232396, nd6.M0(2131753877, null), new b20(H, E0, (byte) 0), !i30Var.s2);
                                if (!i30Var.s2 && H.z() != null) {
                                    H.z().setRightIcon(2131232065);
                                }
                                H.j();
                            }
                            H.k(2131232171, nd6.M0(2131750515, null), new c20(i30Var, H, (byte) 0), !i30Var.s2);
                            H.k(2131232371, nd6.M0(2131745155, null), new c20(i30Var, H, (byte) 1), !i30Var.s2);
                            if (s67Var2.e1() <= 0) {
                                z3 = false;
                            }
                            H.k(2131232230, nd6.M0(2131745038, null), new c20(i30Var, H, (byte) 2), z3);
                            if (i30Var.K1) {
                                a8 a8Var = new a8(0, H.d, H.e, false, false);
                                H.c(a8Var);
                                i30Var.I1 = a8Var;
                                a8Var.j(nd6.M0(2131743212, null), 2131231917, null);
                                i30Var.I1.setOnClickListener(new t(i30Var, H, (byte) 20));
                                hm.B2(o20Var);
                                i30Var.I1.addView(o20Var, 0, dve.c(-1.0f, -1));
                                i30Var.updateColors();
                            }
                            H.l(2131232114, new c20(i30Var, H, (byte) 3), nd6.M0(2131746340, null), i30Var.J0(), true);
                            H.Y(hm.L(64.0f));
                            H.a0();
                            return;
                        }
                        return;
                }
            }
        });
        this.V1 = r7Var2.e(3, 2131232573, nd6.M0(2131745968, null));
        this.W1 = r7Var2.e(4, 2131232572, nd6.M0(2131745971, null));
        r7Var2.a(-1).getLayoutParams().height = hm.L(4.0f);
        this.X1 = r7Var2.e(2, 2131232574, nd6.M0(2131745018, null));
        r7Var2.a(-1).getLayoutParams().height = hm.L(4.0f);
        this.Y1 = r7Var2.e(1, 2131232568, nd6.M0(2131745722, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u10(this, (byte) 1));
        int i10 = brb.Nj;
        int v0 = brb.v0(i10, this.J0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        m20 m20Var = new m20(this, activity, scaledTouchSlop);
        this.D1 = m20Var;
        viewArr[1] = m20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m20Var.setScaleType(scaleType);
        m20Var.f(2131624137, 20, 20, null);
        m20Var.h(v0, "Triangle 3");
        m20Var.h(v0, "Triangle 4");
        m20Var.h(v0, "Rectangle 4");
        hg0 f02 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(22.0f));
        wrb M2 = asb.M(i9);
        m20Var.setBackground(f02);
        asb.j(m20Var, f02, null, M2, wqbVar);
        k20Var2.addView(m20Var, dve.e(48, 48, 51));
        m20Var.setContentDescription(nd6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        xh8 xh8Var = new xh8(28);
        this.a2 = xh8Var;
        imageView.setImageDrawable(xh8Var);
        xh8Var.a(!MediaController.z().G(), false);
        asb.s(imageView, i10, wqbVar, PorterDuff.Mode.MULTIPLY);
        hg0 f03 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(24.0f));
        wrb M3 = asb.M(i9);
        imageView.setBackground(f03);
        asb.j(imageView, f03, null, M3, wqbVar);
        k20Var2.addView(imageView, dve.e(48, 48, 51));
        imageView.setOnClickListener(new x10((byte) 0));
        n20 n20Var = new n20(this, activity, scaledTouchSlop);
        this.E1 = n20Var;
        viewArr[3] = n20Var;
        n20Var.setScaleType(scaleType);
        n20Var.f(2131624137, 20, 20, null);
        n20Var.h(v0, "Triangle 3");
        n20Var.h(v0, "Triangle 4");
        n20Var.h(v0, "Rectangle 4");
        n20Var.setRotation(180.0f);
        hg0 f04 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(22.0f));
        wrb M4 = asb.M(i9);
        n20Var.setBackground(f04);
        asb.j(n20Var, f04, null, M4, wqbVar);
        k20Var2.addView(n20Var, dve.e(48, 48, 51));
        n20Var.setContentDescription(nd6.M0(2131747949, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, wqbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        li2 li2Var = new li2(activity, 2131231248, wqbVar);
        this.H1 = li2Var;
        r7Var3.setIcon(li2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-hm.L(197.0f));
        hg0 f05 = brb.f0(brb.v0(i9, this.J0), 1, hm.L(18.0f));
        wrb M5 = asb.M(i9);
        r7Var3.setBackground(f05);
        asb.j(r7Var3, f05, null, M5, wqbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) {
            public final i30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r2;
                i30 i30Var = this.b;
                switch (b) {
                    case 0:
                        i30Var.Z0();
                        i30Var.U1.U(null, null);
                        return;
                    default:
                        o20 o20Var = i30Var.J1;
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null) {
                            boolean z3 = true;
                            bw5 H = bw5.H(i30Var.c, i30Var.J0, view4, true);
                            bw5 E0 = i30Var.E0(H, s67Var2);
                            if (!i30Var.J0()) {
                                H.k(2131232396, nd6.M0(2131753877, null), new b20(H, E0, (byte) 0), !i30Var.s2);
                                if (!i30Var.s2 && H.z() != null) {
                                    H.z().setRightIcon(2131232065);
                                }
                                H.j();
                            }
                            H.k(2131232171, nd6.M0(2131750515, null), new c20(i30Var, H, (byte) 0), !i30Var.s2);
                            H.k(2131232371, nd6.M0(2131745155, null), new c20(i30Var, H, (byte) 1), !i30Var.s2);
                            if (s67Var2.e1() <= 0) {
                                z3 = false;
                            }
                            H.k(2131232230, nd6.M0(2131745038, null), new c20(i30Var, H, (byte) 2), z3);
                            if (i30Var.K1) {
                                a8 a8Var = new a8(0, H.d, H.e, false, false);
                                H.c(a8Var);
                                i30Var.I1 = a8Var;
                                a8Var.j(nd6.M0(2131743212, null), 2131231917, null);
                                i30Var.I1.setOnClickListener(new t(i30Var, H, (byte) 20));
                                hm.B2(o20Var);
                                i30Var.I1.addView(o20Var, 0, dve.c(-1.0f, -1));
                                i30Var.updateColors();
                            }
                            H.l(2131232114, new c20(i30Var, H, (byte) 3), nd6.M0(2131746340, null), i30Var.J0(), true);
                            H.Y(hm.L(64.0f));
                            H.a0();
                            return;
                        }
                        return;
                }
            }
        });
        k20Var2.addView(r7Var3, dve.e(48, 48, 51));
        o20 o20Var = new o20(this, activity, (byte) 0);
        this.J1 = o20Var;
        this.K1 = true;
        try {
            o20Var.setRouteSelector(je1.c(activity).a());
        } catch (Exception e) {
            fd4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        li2 li2Var2 = this.H1;
        if (li2Var2 != null) {
            li2Var2.a(gp.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u10(this, (byte) 2));
        this.G1.setContentDescription(nd6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, dve.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232447);
        asb.s(imageView2, brb.W5, wqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, dve.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i11 = brb.X5;
        asb.X(textView2, i11, wqbVar);
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131747942, null));
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        linearLayout.addView(textView2, dve.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        asb.X(textView3, i11, wqbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        linearLayout.addView(textView3, dve.t(-2, -2, 17, 0, 6, 0, 0));
        p20 p20Var = new p20(this, activity);
        this.r1 = p20Var;
        p20Var.setClipToPadding(false);
        getContext();
        v66 v66Var = new v66(1, false);
        this.s1 = v66Var;
        p20Var.setLayoutManager(v66Var);
        p20Var.setHorizontalScrollBarEnabled(false);
        p20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p20Var, dve.e(-1, -1, 51));
        h30 h30Var = new h30(this, activity);
        this.t1 = h30Var;
        p20Var.setAdapter(h30Var);
        asb.l(p20Var, 21, brb.A5, wqbVar);
        p20Var.setOnItemClickListener(new m5((byte) 1));
        p20Var.setOnItemLongClickListener(new u10(this, (byte) 3));
        p20Var.setOnScrollListener(new y(this, (byte) 6));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        this.y1 = c61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        spannableStringBuilder.setSpan(new do2(2131231181, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131753886, null));
        c61Var.setText(spannableStringBuilder);
        c61Var.setOnClickListener(new View.OnClickListener(this) {
            public final i30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                wqb wqbVar2 = wqbVar;
                i30 i30Var = this.b;
                switch (b) {
                    case 0:
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var2, true, new kd((byte) 10), false);
                            i30Var.P0(true);
                            ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, wqbVar2), 2131624185, 36);
                            return;
                        }
                        return;
                    default:
                        s67 s67Var3 = MediaController.z().v0;
                        if (s67Var3 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var3, false, new kd((byte) 10), false);
                            i30Var.P0(false);
                            ht2.v(null, 2131753872, new d41((FrameLayout) i30Var.b, wqbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(c61Var, dve.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        c61 c61Var2 = new c61(wqbVar, activity, true);
        c61Var2.setRoundRadius(24);
        c61Var2.e();
        this.z1 = c61Var2;
        c61Var2.setText(nd6.M0(2131753878, null));
        c61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i30 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                byte b = r3;
                wqb wqbVar2 = wqbVar;
                i30 i30Var = this.b;
                switch (b) {
                    case 0:
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var2, true, new kd((byte) 10), false);
                            i30Var.P0(true);
                            ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, wqbVar2), 2131624185, 36);
                            return;
                        }
                        return;
                    default:
                        s67 s67Var3 = MediaController.z().v0;
                        if (s67Var3 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var3, false, new kd((byte) 10), false);
                            i30Var.P0(false);
                            ht2.v(null, 2131753872, new d41((FrameLayout) i30Var.b, wqbVar2), 2131624052, 36);
                            return;
                        }
                        return;
                }
            }
        });
        this.x1.addView(c61Var2, dve.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        te7 te7Var = MediaController.z().R0;
        this.p2 = te7Var;
        if (te7Var != null) {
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
            this.d2 = r6Var.a(8, 2131232048);
        } else {
            r6Var = u;
        }
        r7 a = r6Var.a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(nd6.M0(2131745532, null));
        int i12 = brb.Fj;
        asb.X(searchField, i12, wqbVar);
        asb.D(searchField, brb.Jj, wqbVar);
        asb.l(searchField, 30, i12, wqbVar);
        if (z) {
            p20Var.t1();
            t0(brb.v0(brb.a7, wqbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v20 v20Var = this.L2;
            x20 x20Var2 = this.m1;
            Float valueOf = Float.valueOf(0.0f);
            v20Var.getClass();
            v20Var.a(x20Var2, valueOf);
        }
        if (this.q2.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        h30Var.h = z2;
        if (z2) {
            p20Var.setVisibility(0);
            p20Var.setTranslationY(0.0f);
        } else {
            p20Var.setVisibility(8);
            p20Var.setTranslationY(hm.q.y);
        }
        h30Var.f();
        this.m1.setTitle(nd6.M0(2131753913, null));
        te7 te7Var2 = this.p2;
        if (te7Var2 != null) {
            int i13 = (te7Var2.b > aec.h(this.a).e() ? 1 : (te7Var2.b == aec.h(this.a).e() ? 0 : -1));
            x20 x20Var3 = this.m1;
            if (i13 == 0) {
                x20Var3.setTitle(nd6.M0(2131746338, null));
            } else {
                x20Var3.setTitle(nd6.a0(null, null, 2131746339, fh3.s(this.p2.b)));
            }
        } else if (s67Var != null && MediaController.z().D0 == null) {
            long B0 = s67.B0(s67Var.k);
            boolean B = fh3.B(B0);
            int i14 = this.a;
            if (B) {
                TLRPC.EncryptedChat b1 = ye7.t1(i14).b1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (b1 != null && (Y1 = ye7.t1(this.a).Y1(Long.valueOf(b1.user_id))) != null) {
                    this.m1.setTitle(rw2.m(0, Y1.first_name, Y1.last_name));
                }
            } else if (B0 == aec.h(i14).e()) {
                int i15 = (s67Var.P1() > 2666000L ? 1 : (s67Var.P1() == 2666000L ? 0 : -1));
                x20 x20Var4 = this.m1;
                if (i15 == 0) {
                    x20Var4.setTitle(nd6.M0(2131754213, null));
                } else {
                    x20Var4.setTitle(nd6.M0(2131745597, null));
                }
            } else {
                boolean D = fh3.D(B0);
                int i16 = this.a;
                if (D) {
                    TLRPC.User Y12 = ye7.t1(i16).Y1(Long.valueOf(B0));
                    if (Y12 != null) {
                        this.m1.setTitle(rw2.m(0, Y12.first_name, Y12.last_name));
                    }
                } else {
                    TLRPC.Chat N0 = ye7.t1(i16).N0(Long.valueOf(-B0));
                    if (N0 != null) {
                        this.m1.setTitle(N0.title);
                    }
                }
            }
        }
        if (J0()) {
            c61Var.setVisibility(8);
            c61Var2.setVisibility(8);
            hw5 hw5Var = new hw5(new r20(this, (byte) 0));
            this.A1 = hw5Var;
            hw5Var.h(p20Var);
        }
        ViewGroup viewGroup2 = this.b;
        k20 k20Var3 = this.x1;
        if (!J0() && !this.s2) {
            i2 = 52;
        } else {
            i2 = 0;
        }
        viewGroup2.addView(k20Var3, dve.e(-1, i2 + 179, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, hm.e1(), 83));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x1.getLayoutParams();
        if (!J0() && !this.s2) {
            i3 = 52;
        } else {
            i3 = 0;
        }
        layoutParams.height = hm.L(i3 + 179);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.o1.getLayoutParams();
        if (!J0() && !this.s2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        layoutParams2.bottomMargin = hm.L(179 + i4);
        this.b.addView(this.n1, dve.c(3.0f, -1));
        this.b.addView(this.m1);
        k20 k20Var4 = new k20(this, activity, (byte) 1);
        this.b2 = k20Var4;
        k20Var4.setAlpha(0.0f);
        k20Var4.setVisibility(4);
        this.c.addView(k20Var4);
        df0 df0Var = new df0(activity);
        this.c2 = df0Var;
        df0Var.setAspectFit(true);
        df0Var.setRoundRadius(hm.L(8.0f));
        df0Var.setScaleX(0.9f);
        df0Var.setScaleY(0.9f);
        k20Var4.addView(df0Var, dve.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        if (this.q1 && h30Var.b() == 0) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        linearLayout.setVisibility(i5);
        U0();
    }

    public static boolean G0(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static ep5 I0(s67 s67Var) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            photoSize = ad4.w(F0.thumbs, 360, false, null, false);
        } else {
            photoSize = null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoSize) && !(photoSize instanceof TLRPC.TL_photoSizeProgressive)) {
            photoSize = null;
        }
        if (photoSize != null) {
            return ep5.c(photoSize, F0);
        }
        String u0 = s67Var.u0(true);
        if (u0 == null) {
            return null;
        }
        return ep5.g(u0);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final bw5 E0(bw5 bw5Var, s67 s67Var) {
        long j;
        se7 H1 = ye7.t1(this.a).H1();
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            j = F0.id;
        } else {
            j = 0;
        }
        bw5 K = bw5Var.K();
        K.b(2131231244, nd6.M0(2131753717, null), new vo1(bw5Var, (byte) 0), false);
        K.j();
        K.k(2131231626, nd6.M0(2131753874, null), new d20(this, s67Var, bw5Var, (byte) 0), !H1.b.contains(Long.valueOf(j)));
        K.b(2131232357, nd6.M0(2131753871, null), new d20(this, s67Var, bw5Var, (byte) 1), false);
        K.b(2131231794, nd6.M0(2131753875, null), new d20(this, s67Var, bw5Var, (byte) 2), false);
        K.j();
        K.o(12, hm.L(200.0f), nd6.M0(2131753876, null));
        return K;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = brb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = brb.v0(brb.Nj, this.J0);
        int v03 = brb.v0(brb.i6, this.J0);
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
            brb.F1(r7Var.getBackground(), v03, true);
            brb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(brb.v0(brb.Mj, this.J0));
        Z0();
        int i = brb.G8;
        r7Var.I(brb.v0(i, this.J0));
        int i2 = brb.E8;
        r7Var2.O(brb.v0(i2, this.J0), false);
        r7Var2.O(brb.v0(i2, this.J0), true);
        r7Var2.I(brb.v0(i, this.J0));
    }

    public final void H0(s67 s67Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = aec.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        bl3 bl3Var = new bl3(j);
        if (s67Var.e1() < 0) {
            if (!(s67Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) s67Var.F0();
            t = null;
        } else {
            t = te4.t(s67Var);
            tL_document = null;
        }
        bl3Var.E2 = new ou(this, t, tL_document, s67Var, (byte) 1);
        launchActivity.t0(bl3Var);
        dismiss();
    }

    public final boolean J0() {
        te7 te7Var = this.p2;
        if (te7Var != null && te7Var.b == aec.h(this.a).e()) {
            return true;
        }
        return false;
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && (launchActivity = this.z2) != null) {
            if (i == 1) {
                H0(s67Var);
            } else if (i == 2) {
                Q0(s67Var);
            } else if (i == 4) {
                int i2 = aec.t0;
                int i3 = this.a;
                if (i2 != i3) {
                    launchActivity.N0(i3);
                }
                Bundle bundle = new Bundle();
                long B0 = s67.B0(s67Var.k);
                if (fh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (fh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-B0));
                    if (N0 != null && N0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -N0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", s67Var.e1());
                op7.f(this.a).k(op7.s, new Object[0]);
                launchActivity.u0(new zv1(bundle), false, false);
                dismiss();
            } else if (i == 5) {
                L0(s67Var);
            } else if (i == 6) {
                si2.C().R(MediaController.z().x());
                this.J1.performClick();
            } else if (i == 7) {
                M0(s67Var, false, new y10(this, s67Var, (byte) 0), false);
            } else if (i == 8) {
                k4a k4aVar = new k4a(getContext(), true, null, new a20(this, (byte) 0), null);
                k4aVar.c2 = true;
                k4aVar.U1 = false;
                k4aVar.j2.O(true);
                k4aVar.show();
            }
        }
    }

    public final void L0(s67 s67Var) {
        String str;
        if (Build.VERSION.SDK_INT <= 28 || f21.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String B = ad4.B(s67Var.F0());
        if (TextUtils.isEmpty(B)) {
            B = s67Var.S0();
        }
        String str2 = B;
        String str3 = s67Var.k.attachPath;
        if (str3 != null && str3.length() > 0 && !bq1.t(str3)) {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            ad4.G(this.a);
            str3 = ad4.M(s67Var.k, false, true).toString();
        }
        if (s67Var.F0() != null) {
            str = s67Var.F0().mime_type;
        } else {
            str = "";
        }
        String str4 = str;
        String str5 = str3;
        MediaController.g0(str5, this.z2, 3, str2, str4, new a20(this, (byte) 1));
    }

    public final void M0(s67 s67Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = s67Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e20(this, z2, s67Var, z, runnable, j, F0));
    }

    public final boolean N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.N0(boolean):boolean");
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = brb.Oj;
            a8Var.setTextColor(brb.v0(i, this.J0));
            a8Var.setIconColor(brb.v0(i, this.J0));
            return;
        }
        int i2 = brb.E8;
        a8Var.setTextColor(brb.v0(i2, this.J0));
        a8Var.setIconColor(brb.v0(i2, this.J0));
    }

    @Override
    public final int P() {
        k20 k20Var = this.x1;
        if (k20Var == null) {
            return 0;
        }
        if (this.q2.size() <= 1) {
            return k20Var.getMeasuredHeight() + this.t0;
        }
        int L = hm.L(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - L));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float L2 = hm.L(4.0f) + L;
            translationY -= (int) ((a.getCurrentActionBarHeight() - L2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / L2));
        }
        return this.c.getMeasuredHeight() - (translationY + hm.m);
    }

    public final void P0(final boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean J0 = J0();
        c61 c61Var = this.z1;
        c61 c61Var2 = this.y1;
        if (!J0 && !this.s2) {
            c61Var2.setVisibility(0);
            c61Var.setVisibility(0);
            ViewPropertyAnimator animate = c61Var2.animate();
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
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new Runnable(this) {
                public final i30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    i30 i30Var = this.b;
                    switch (b) {
                        case 0:
                            c61 c61Var3 = i30Var.y1;
                            if (!z2) {
                                i = 0;
                            }
                            c61Var3.setVisibility(i);
                            return;
                        default:
                            c61 c61Var4 = i30Var.z1;
                            if (z2) {
                                i = 0;
                            }
                            c61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = c61Var.animate();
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
            scaleX2.scaleY(f6).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) {
                public final i30 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    int i = 8;
                    boolean z2 = z;
                    i30 i30Var = this.b;
                    switch (b) {
                        case 0:
                            c61 c61Var3 = i30Var.y1;
                            if (!z2) {
                                i = 0;
                            }
                            c61Var3.setVisibility(i);
                            return;
                        default:
                            c61 c61Var4 = i30Var.z1;
                            if (z2) {
                                i = 0;
                            }
                            c61Var4.setVisibility(i);
                            return;
                    }
                }
            }).start();
            return;
        }
        c61Var2.setVisibility(8);
        c61Var.setVisibility(8);
    }

    public final void Q0(defpackage.s67 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.Q0(s67):void");
    }

    public final void R0(boolean z, boolean z2) {
        df0 df0Var = this.c2;
        k20 k20Var = this.b2;
        if (z) {
            if (k20Var.getVisibility() != 0 && !this.f2) {
                k20Var.setTag(1);
                y20 y20Var = this.B1;
                df0Var.setImageBitmap(y20Var.a[y20Var.b ? 1 : 0].getImageReceiver().n());
                this.f2 = true;
                ex9.d(new v10(this, (byte) 1));
                k20Var.setVisibility(0);
                k20Var.animate().alpha(1.0f).setDuration(180L).setListener(new u20(this, (byte) 0)).start();
                df0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            }
        } else if (k20Var.getVisibility() != 0) {
        } else {
            k20Var.setTag(null);
            if (z2) {
                this.f2 = true;
                k20Var.animate().alpha(0.0f).setDuration(180L).setListener(new u20(this, (byte) 1)).start();
                df0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
                return;
            }
            k20Var.setAlpha(0.0f);
            k20Var.setVisibility(4);
            df0Var.setImageBitmap(null);
            df0Var.setScaleX(0.9f);
            df0Var.setScaleY(0.9f);
        }
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 0);
        int i = brb.Fj;
        arrayList.add(new csb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.Jj;
        arrayList.add(new csb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (bsb) null, brb.h5));
        arrayList.add(new csb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mj));
        int i3 = brb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new csb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.x7));
        int i4 = brb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i4));
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Oj));
        int i5 = brb.E8;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i5));
        int i6 = brb.G8;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i4));
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i5));
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i6));
        m20 m20Var = this.D1;
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = brb.i6;
        arrayList.add(new csb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        arrayList.add(new csb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        n20 n20Var = this.E1;
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new csb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        int i8 = brb.X5;
        arrayList.add(new csb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i8));
        arrayList.add(new csb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i8));
        arrayList.add(new csb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        z20 z20Var = this.C1;
        arrayList.add(new csb(z20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(z20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        z20 z20Var2 = this.F1;
        arrayList.add(new csb(z20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(z20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.zj));
        return arrayList;
    }

    public final void S0(j30 j30Var, s67 s67Var) {
        boolean z;
        bw5 H = bw5.H(this.c, this.J0, j30Var, true);
        int i = 5;
        if (J0()) {
            H.k(2131232171, nd6.M0(2131750515, null), new d20(this, H, s67Var, (byte) 3), !this.s2);
            H.k(2131232371, nd6.M0(2131745155, null), new d20(this, H, s67Var, (byte) 4), !this.s2);
            H.b(2131232114, nd6.M0(2131751531, null), new d20(this, s67Var, H, (byte) 5), true);
        } else {
            H.k(2131232396, nd6.M0(2131753877, null), new b20(H, E0(H, s67Var), (byte) 1), !this.s2);
            if (!this.s2 && H.z() != null) {
                H.z().setRightIcon(2131232065);
            }
            H.j();
            H.k(2131232171, nd6.M0(2131750515, null), new d20(this, H, s67Var, (byte) 6), !this.s2);
            H.k(2131232369, nd6.M0(2131745155, null), new d20(this, H, s67Var, (byte) 7), !this.s2);
            if (s67Var.e1() > 0) {
                z = true;
            } else {
                z = false;
            }
            H.k(2131232426, nd6.M0(2131745038, null), new y10(this, s67Var, (byte) 1), z);
        }
        if (nd6.a0) {
            i = 3;
        }
        H.W(i);
        H.a0();
    }

    public final void T0() {
        if (this.A2 == 1) {
            this.D2 = System.currentTimeMillis();
            this.B2 = MediaController.z().v0.b0;
            p1 p1Var = this.H2;
            hm.r(p1Var);
            hm.c3(p1Var);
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
            i = hm.L(150.0f);
        } else {
            i = -hm.L(30.0f);
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - i) / 2);
    }

    public final void V0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.V0():void");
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
                        int i2 = brb.Hi;
                        a8Var.d(brb.v0(i2, this.J0), brb.v0(i2, this.J0));
                    } else {
                        a8 a8Var2 = a8VarArr[i];
                        int i3 = brb.E8;
                        a8Var2.d(brb.v0(i3, this.J0), brb.v0(i3, this.J0));
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void X0(defpackage.s67 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.X0(s67, boolean):void");
    }

    public final void Y0() {
        int i = rha.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(2131232573);
                int i2 = brb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(brb.v0(i2, this.J0));
                brb.F1(r7Var.getBackground(), brb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(nd6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (rha.J0) {
            if (i == 0) {
                r7Var.setIcon(2131232574);
            } else {
                r7Var.setIcon(2131232571);
            }
        } else if (rha.K0) {
            if (i == 0) {
                r7Var.setIcon(2131232568);
            } else {
                r7Var.setIcon(2131232570);
            }
        } else {
            r7Var.setIcon(2131232572);
        }
        if (i == 0 && !rha.J0 && !rha.K0) {
            int i3 = brb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(brb.v0(i3, this.J0));
            brb.F1(r7Var.getBackground(), brb.v0(brb.i6, this.J0), true);
            r7Var.setContentDescription(nd6.M0(2131754781, null));
            return;
        }
        int i4 = brb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(brb.v0(i4, this.J0));
        brb.F1(r7Var.getBackground(), brb.v0(i4, this.J0) & 436207615, true);
        if (i == 0) {
            if (rha.J0) {
                r7Var.setContentDescription(nd6.M0(2131745018, null));
                return;
            } else {
                r7Var.setContentDescription(nd6.M0(2131745722, null));
                return;
            }
        }
        r7Var.setContentDescription(nd6.M0(2131754782, null));
    }

    public final void Z0() {
        boolean z;
        O0(this.X1, rha.J0);
        O0(this.Y1, rha.K0);
        boolean z2 = false;
        if (rha.O0 == 1) {
            z = true;
        } else {
            z = false;
        }
        O0(this.W1, z);
        if (rha.O0 == 2) {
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
            i = brb.a7;
        } else {
            i = brb.h5;
        }
        int v02 = brb.v0(i, this.J0);
        if (v02 != this.N2) {
            this.N2 = v02;
            t0(v02);
        }
        int v03 = brb.v0(brb.Nj, this.J0);
        m20 m20Var = this.D1;
        if (m20Var != null) {
            m20Var.h(v03, "Triangle 3");
            m20Var.h(v03, "Triangle 4");
            m20Var.h(v03, "Rectangle 4");
        }
        n20 n20Var = this.E1;
        if (n20Var != null) {
            n20Var.h(v03, "Triangle 3");
            n20Var.h(v03, "Triangle 4");
            n20Var.h(v03, "Rectangle 4");
        }
        a30 a30Var = this.M1;
        if (a30Var != null) {
            a30Var.setOuterColor(brb.v0(brb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            if (!G0(f, 1.0f)) {
                i2 = brb.Hi;
            } else {
                i2 = brb.x7;
            }
            int v04 = brb.v0(i2, this.J0);
            ura uraVar = this.P1;
            if (uraVar != null) {
                uraVar.a.u(v04);
                Paint paint = uraVar.b;
                if (paint != null) {
                    paint.setColor(v04);
                }
            }
            brb.F1(r7Var.getBackground(), v04 & 436207615, true);
            int i4 = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i4 >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i4] != null) {
                    if (G0(f, T2[i4])) {
                        i3 = brb.Hi;
                    } else {
                        i3 = brb.E8;
                    }
                    int v05 = brb.v0(i3, this.J0);
                    a8VarArr[i4].d(v05, v05);
                }
                i4++;
            }
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o20 o20Var = this.J1;
            if (o20Var != null && o20Var.b()) {
                z = true;
            }
            int v06 = brb.v0(brb.E8, this.J0);
            int v07 = brb.v0(brb.F8, this.J0);
            int i5 = brb.Fi;
            a8Var.e(v06, v07, brb.v0(i5, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o20Var != null && o20Var.b()) {
                v0 = brb.p1(0.1f, brb.v0(i5, this.J0));
            } else {
                v0 = brb.v0(brb.i6, this.J0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    public final void b1(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.b1(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        j30 j30Var;
        s67 messageObject;
        j30 j30Var2;
        s67 messageObject2;
        s67 s67Var;
        int i3 = op7.h2;
        int i4 = op7.f2;
        int i5 = op7.g2;
        p20 p20Var = this.r1;
        int i6 = 0;
        if (i != i3 && i != i5 && i != i4) {
            if (i == op7.e2) {
                s67 s67Var2 = MediaController.z().v0;
                if (s67Var2 != null && s67Var2.I3()) {
                    X0(s67Var2, false);
                    return;
                }
                return;
            } else if (i == op7.M4) {
                W0(true);
                return;
            } else {
                int i7 = op7.K0;
                h30 h30Var = this.t1;
                if (i == i7) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h30Var.f();
                    return;
                } else if (i == op7.L0) {
                    this.p2 = MediaController.z().R0;
                    this.q2 = MediaController.z().S0;
                    h30Var.f();
                    if (rha.K0) {
                        p20Var.E0();
                        int intValue = ((Integer) objArr[0]).intValue();
                        v66 v66Var = this.s1;
                        v66Var.K0();
                        int M0 = v66Var.M0();
                        if (M0 != -1) {
                            View m = v66Var.m(M0);
                            if (m != null) {
                                i6 = m.getTop();
                            }
                            v66Var.g1(M0 + intValue, i6);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == op7.Y1) {
                    if (((String) objArr[0]).equals(this.u2)) {
                        b1(false);
                        this.j2 = true;
                        return;
                    }
                    return;
                } else if (i == op7.X1) {
                    if (((String) objArr[0]).equals(this.u2) && (s67Var = MediaController.z().v0) != null) {
                        Long l = (Long) objArr[1];
                        Long l2 = (Long) objArr[2];
                        float f = 1.0f;
                        if (!this.j2) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                                if (MediaController.z().m0) {
                                    f = ad4.G(this.a).t(this.u2, s67Var.b0);
                                }
                                this.i2 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        if (f != -1.0f) {
                            qsa qsaVar = this.h2;
                            qsaVar.m.i = f * 1000.0f;
                            qsaVar.h();
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == op7.W3) {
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
            if (((s67) objArr[0]).T == 0) {
                int childCount = p20Var.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = p20Var.getChildAt(i8);
                    if ((childAt instanceof j30) && (messageObject2 = (j30Var2 = (j30) childAt).getMessageObject()) != null && (s67.Q4(messageObject2.k) || messageObject2.I3())) {
                        j30Var2.b(false, true);
                    }
                }
            } else {
                return;
            }
        } else {
            int childCount2 = p20Var.getChildCount();
            for (int i9 = 0; i9 < childCount2; i9++) {
                View childAt2 = p20Var.getChildAt(i9);
                if ((childAt2 instanceof j30) && (messageObject = (j30Var = (j30) childAt2).getMessageObject()) != null && (s67.Q4(messageObject.k) || messageObject.I3())) {
                    j30Var.b(false, true);
                }
            }
            if (i == i5 && MediaController.z().v0 != null) {
                if (MediaController.z().G()) {
                    T0();
                } else if (this.A2 == 1 && this.B2 != -1.0f) {
                    p1 p1Var = this.H2;
                    hm.r(p1Var);
                    this.E2 = 0L;
                    p1Var.run();
                    this.B2 = -1.0f;
                }
            }
        }
        li2 li2Var = this.H1;
        if (li2Var != null) {
            li2Var.a(gp.w());
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        op7.f(this.a).n(this, op7.f2);
        op7.f(this.a).n(this, op7.g2);
        op7.f(this.a).n(this, op7.h2);
        op7.f(this.a).n(this, op7.e2);
        op7.f(this.a).n(this, op7.Y1);
        op7.f(this.a).n(this, op7.X1);
        op7.f(this.a).n(this, op7.K0);
        op7.f(this.a).n(this, op7.L0);
        op7.f(this.a).n(this, op7.W3);
        op7.e().n(this, op7.M4);
        sr3.q(this.a).v(this);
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
        k20 k20Var = this.b2;
        if (view != k20Var) {
            return false;
        }
        k20Var.layout(0, 0, k20Var.getMeasuredWidth(), k20Var.getMeasuredHeight());
        return true;
    }

    @Override
    public final boolean j0(View view, int i, int i2) {
        k20 k20Var = this.b2;
        if (view == k20Var) {
            dy0 dy0Var = this.c;
            k20Var.measure(View.MeasureSpec.makeMeasureSpec(dy0Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(dy0Var.getMeasuredHeight(), 1073741824));
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        x20 x20Var = this.m1;
        if (x20Var != null && x20Var.o0) {
            x20Var.p(true);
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
            fd4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                if (f <= 0.5f && co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.F2) {
                    this.F2 = z;
                    hm.l3(this, z);
                }
            }
        } catch (Exception e3) {
            fd4.g(e3, true);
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
                i = brb.Hi;
            } else {
                i = brb.x7;
            }
            int v02 = brb.v0(i, this.J0);
            ura uraVar = this.P1;
            if (uraVar != null) {
                uraVar.a.u(v02);
                Paint paint = uraVar.b;
                if (paint != null) {
                    paint.setColor(v02);
                }
            }
            r7Var.setBackground(brb.f0(v02 & 436207615, 1, hm.L(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o20 o20Var = this.J1;
            z = (o20Var == null || !o20Var.b()) ? false : false;
            int v03 = brb.v0(brb.E8, this.J0);
            int v04 = brb.v0(brb.F8, this.J0);
            int i2 = brb.Fi;
            a8Var.e(v03, v04, brb.v0(i2, this.J0), z);
            a8 a8Var2 = this.I1;
            if (o20Var != null && o20Var.b()) {
                v0 = brb.p1(0.1f, brb.v0(i2, this.J0));
            } else {
                v0 = brb.v0(brb.i6, this.J0);
            }
            a8Var2.setSelectorColor(v0);
        }
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.Ij));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Lj));
        hashSet.add(Integer.valueOf(brb.Zd));
        hashSet.add(Integer.valueOf(brb.ae));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.md));
        hashSet.add(Integer.valueOf(brb.ld));
        hashSet.add(Integer.valueOf(brb.af));
        hashSet.add(Integer.valueOf(brb.Ec));
        hashSet.add(Integer.valueOf(brb.Ze));
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void N(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
