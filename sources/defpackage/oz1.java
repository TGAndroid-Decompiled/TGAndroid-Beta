package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oz1 extends fjf {
    public final int M1;
    public final i47 N1;
    public final zm4 O1;
    public final r5b P1;
    public final r5b Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final qz1 U1;

    public oz1(qz1 qz1Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = qz1Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = ave.U6;
        o0(ave.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        C0(0.0f);
        F(i);
        this.z1 = false;
        this.A1 = false;
        i47 i47Var = new i47(this, eVar, this.c, j);
        this.N1 = i47Var;
        i47Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(rf6.M0(2131745287, null));
        xc xcVar = i47Var.f;
        this.o1 = xcVar;
        this.n1 = xcVar;
        this.m1.setAdapter(xcVar);
        this.m1.z1();
        u98 u98Var = this.m1;
        i47Var.p = u98Var;
        u98Var.setOnItemClickListener(new si4(i47Var, (byte) 12));
        hc9 onScrollListener = u98Var.getOnScrollListener();
        if (onScrollListener == null) {
            u98Var.setOnScrollListener(i47Var.D);
        } else {
            u98Var.setOnScrollListener(new ak1(i47Var, onScrollListener, (byte) 6));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        zm4 b = i47Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, g2i.c(-1.0f, -1));
        r5b a = i47Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, g2i.c(-1.0f, -1));
        r5b c = i47Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, g2i.c(-1.0f, -1));
        i47Var.e();
    }

    @Override
    public final void B0(String str) {
        this.N1.k(str);
    }

    @Override
    public final void D0(int i) {
        super.D0(i);
        this.O1.setTranslationY(this.l1.getMeasuredHeight() + i);
        float f = i;
        this.P1.setTranslationY(f);
        this.Q1.setTranslationY(f);
    }

    @Override
    public final void H0() {
        int i;
        u98 u98Var = this.m1;
        if (u98Var.getChildCount() <= 0) {
            if (u98Var.getVisibility() == 0) {
                i = u98Var.getPaddingTop() - pm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.w1 != i) {
                this.w1 = i;
                D0(i);
                return;
            }
            return;
        }
        super.H0();
    }

    @Override
    public final void dismiss() {
        qz1 qz1Var = this.U1;
        oz1 oz1Var = (oz1) qz1Var.k;
        if (oz1Var != null && !oz1Var.N1.b) {
            qz1Var.k = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = ave.u0(ave.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            o0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        r47 r47Var = this.N1.s;
        if (r47Var != null) {
            r47Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        i47 i47Var = this.N1;
        if (i47Var.b && this.w1 == 0) {
            this.w1 = pm.M(8.0f);
        }
        super.show();
        i47Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        i47 i47Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            i47Var.j(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = pm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof wu1) {
                boolean pa = ((wu1) eVar).pa();
                this.S1 = true;
                a27 a27Var = new a27(this, n7Var, (byte) 2);
                if (pa) {
                    j = 200;
                } else {
                    j = 0;
                }
                pm.i3(a27Var, j);
            } else {
                this.S1 = true;
                r0(true);
                n7Var.requestFocus();
                pm.h3(new rw5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        i47Var.j(true);
    }
}
