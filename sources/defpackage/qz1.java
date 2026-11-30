package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qz1 extends oec {
    public final int N1;
    public final x17 O1;
    public final pl4 P1;
    public final o5b Q1;
    public final o5b R1;
    public float S1;
    public boolean T1;
    public int U1;
    public final sz1 V1;

    public qz1(sz1 sz1Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.V1 = sz1Var;
        this.N1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = pqb.a7;
        s0(pqb.v0(i, this.J0));
        this.F1 = i;
        this.E1 = i;
        I0(0.0f);
        L(i);
        this.A1 = false;
        this.B1 = false;
        x17 x17Var = new x17(this, eVar, this.c, j);
        this.O1 = x17Var;
        x17Var.B = false;
        this.q0 = (byte) 75;
        this.v1.L.setHint(sc6.M0(2131745478, null));
        b27 b27Var = x17Var.f;
        this.p1 = b27Var;
        this.o1 = b27Var;
        this.n1.setAdapter(b27Var);
        this.n1.u1();
        ry9 ry9Var = this.n1;
        x17Var.p = ry9Var;
        ry9Var.setOnItemClickListener(new wh4(x17Var, (byte) 10));
        da9 onScrollListener = ry9Var.getOnScrollListener();
        if (onScrollListener == null) {
            ry9Var.setOnScrollListener(x17Var.D);
        } else {
            ry9Var.setOnScrollListener(new dj1(x17Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.n1.getParent()).indexOfChild(this.n1);
        pl4 b = x17Var.b();
        this.P1 = b;
        this.b.addView(b, indexOfChild, que.c(-1.0f, -1));
        o5b a = x17Var.a();
        this.Q1 = a;
        this.b.addView(a, indexOfChild, que.c(-1.0f, -1));
        o5b c = x17Var.c();
        this.R1 = c;
        this.b.addView(c, indexOfChild, que.c(-1.0f, -1));
        x17Var.e();
    }

    @Override
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        x17 x17Var = this.O1;
        if (action == 0) {
            this.S1 = this.x1;
            x17Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.x1 - this.S1) < this.N1 && !this.T1) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof cv1) {
                boolean ea = ((cv1) eVar).ea();
                this.T1 = true;
                ro6 ro6Var = new ro6(this, l7Var, (byte) 15);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(ro6Var, j);
            } else {
                this.T1 = true;
                w0(true);
                l7Var.requestFocus();
                gl.d3(new cu5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        x17Var.i(true);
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
        ry9 ry9Var = this.n1;
        if (ry9Var.getChildCount() <= 0) {
            if (ry9Var.getVisibility() == 0) {
                i = ry9Var.getPaddingTop() - gl.M(8.0f);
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
        h27 h27Var = this.O1.s;
        if (h27Var != null) {
            h27Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void p0() {
        super.p0();
        int v0 = pqb.v0(pqb.a7, this.J0);
        if (v0 != this.U1) {
            this.U1 = v0;
            s0(v0);
        }
    }

    @Override
    public final void show() {
        x17 x17Var = this.O1;
        if (x17Var.b && this.x1 == 0) {
            this.x1 = gl.M(8.0f);
        }
        super.show();
        x17Var.b = false;
    }
}
