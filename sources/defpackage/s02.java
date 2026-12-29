package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s02 extends cbf {
    public final int M1;
    public final g87 N1;
    public final lp4 O1;
    public final scb P1;
    public final scb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final u02 U1;

    public s02(u02 u02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = u02Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = yle.U6;
        p0(yle.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        F(i);
        this.z1 = false;
        this.A1 = false;
        g87 g87Var = new g87(this, eVar, this.c, j);
        this.N1 = g87Var;
        g87Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(fj6.M0(2131745287, null));
        vc vcVar = g87Var.f;
        this.o1 = vcVar;
        this.n1 = vcVar;
        this.m1.setAdapter(vcVar);
        this.m1.z1();
        le8 le8Var = this.m1;
        g87Var.p = le8Var;
        le8Var.setOnItemClickListener(new el4(g87Var, (byte) 12));
        sh9 onScrollListener = le8Var.getOnScrollListener();
        if (onScrollListener == null) {
            le8Var.setOnScrollListener(g87Var.D);
        } else {
            le8Var.setOnScrollListener(new sk1(g87Var, onScrollListener, (byte) 6));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        lp4 b = g87Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, euh.c(-1.0f, -1));
        scb a = g87Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, euh.c(-1.0f, -1));
        scb c = g87Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, euh.c(-1.0f, -1));
        g87Var.e();
    }

    @Override
    public final void A0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        g87 g87Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            g87Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = nm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yv1) {
                boolean pa = ((yv1) eVar).pa();
                this.S1 = true;
                y57 y57Var = new y57(this, l7Var, (byte) 2);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                nm.i3(y57Var, j);
            } else {
                this.S1 = true;
                s0(true);
                l7Var.requestFocus();
                nm.h3(new d06(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        g87Var.i(true);
    }

    @Override
    public final void C0(String str) {
        this.N1.j(str);
    }

    @Override
    public final void E0(int i) {
        super.E0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override
    public final void H0() {
        int i;
        le8 le8Var = this.m1;
        if (le8Var.getChildCount() <= 0) {
            if (le8Var.getVisibility() == 0) {
                i = le8Var.getPaddingTop() - nm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.w1 != i) {
                this.w1 = i;
                E0(i);
                return;
            }
            return;
        }
        super.H0();
    }

    @Override
    public final void dismiss() {
        u02 u02Var = this.U1;
        s02 s02Var = (s02) u02Var.k;
        if (s02Var != null && !s02Var.N1.b) {
            u02Var.k = null;
        }
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        int u0 = yle.u0(yle.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            p0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        p87 p87Var = this.N1.s;
        if (p87Var != null) {
            p87Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        g87 g87Var = this.N1;
        if (g87Var.b && this.w1 == 0) {
            this.w1 = nm.M(8.0f);
        }
        super.show();
        g87Var.b = false;
    }
}
