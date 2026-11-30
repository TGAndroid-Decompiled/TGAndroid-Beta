package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qz1 extends vfc {
    public final int N1;
    public final z27 O1;
    public final ul4 P1;
    public final u6b Q1;
    public final u6b R1;
    public float S1;
    public boolean T1;
    public int U1;
    public final sz1 V1;

    public qz1(sz1 sz1Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.V1 = sz1Var;
        this.N1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = xrb.a7;
        t0(xrb.v0(i, this.J0));
        this.F1 = i;
        this.E1 = i;
        I0(0.0f);
        L(i);
        this.A1 = false;
        this.B1 = false;
        z27 z27Var = new z27(this, eVar, this.c, j);
        this.O1 = z27Var;
        z27Var.B = false;
        this.q0 = (byte) 75;
        this.v1.L.setHint(xd6.M0(2131745478, null));
        d37 d37Var = z27Var.f;
        this.p1 = d37Var;
        this.o1 = d37Var;
        this.n1.setAdapter(d37Var);
        this.n1.u1();
        yz9 yz9Var = this.n1;
        z27Var.p = yz9Var;
        yz9Var.setOnItemClickListener(new di4(z27Var, (byte) 10));
        kb9 onScrollListener = yz9Var.getOnScrollListener();
        if (onScrollListener == null) {
            yz9Var.setOnScrollListener(z27Var.D);
        } else {
            yz9Var.setOnScrollListener(new dj1(z27Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.n1.getParent()).indexOfChild(this.n1);
        ul4 b = z27Var.b();
        this.P1 = b;
        this.b.addView(b, indexOfChild, rwe.c(-1.0f, -1));
        u6b a = z27Var.a();
        this.Q1 = a;
        this.b.addView(a, indexOfChild, rwe.c(-1.0f, -1));
        u6b c = z27Var.c();
        this.R1 = c;
        this.b.addView(c, indexOfChild, rwe.c(-1.0f, -1));
        z27Var.e();
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        z27 z27Var = this.O1;
        if (action == 0) {
            this.S1 = this.x1;
            z27Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.x1 - this.S1) < this.N1 && !this.T1) {
            Activity X = hl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof cv1) {
                boolean da = ((cv1) eVar).da();
                this.T1 = true;
                vp6 vp6Var = new vp6(this, l7Var, (byte) 16);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                hl.e3(vp6Var, j);
            } else {
                this.T1 = true;
                w0(true);
                l7Var.requestFocus();
                hl.d3(new fv5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        z27Var.i(true);
    }

    @Override
    public final void H0(String str) {
        this.O1.j(str);
    }

    @Override
    public final void J0(int i) {
        super.J0(i);
        this.P1.setTranslationY(this.m1.getMeasuredHeight() + i);
        float f = i;
        this.Q1.setTranslationY(f);
        this.R1.setTranslationY(f);
    }

    @Override
    public final void M0() {
        int i;
        yz9 yz9Var = this.n1;
        if (yz9Var.getChildCount() <= 0) {
            if (yz9Var.getVisibility() == 0) {
                i = yz9Var.getPaddingTop() - hl.M(8.0f);
            } else {
                i = 0;
            }
            if (this.x1 != i) {
                this.x1 = i;
                J0(i);
                return;
            }
            return;
        }
        super.M0();
    }

    @Override
    public final void dismiss() {
        sz1 sz1Var = this.V1;
        qz1 qz1Var = sz1Var.i;
        if (qz1Var != null && !qz1Var.O1.b) {
            sz1Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        j37 j37Var = this.O1.s;
        if (j37Var != null) {
            j37Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        super.q0();
        int v0 = xrb.v0(xrb.a7, this.J0);
        if (v0 != this.U1) {
            this.U1 = v0;
            t0(v0);
        }
    }

    @Override
    public final void show() {
        z27 z27Var = this.O1;
        if (z27Var.b && this.x1 == 0) {
            this.x1 = hl.M(8.0f);
        }
        super.show();
        z27Var.b = false;
    }
}
