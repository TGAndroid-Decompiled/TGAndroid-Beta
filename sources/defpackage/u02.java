package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u02 extends xlc {
    public final int J1;
    public final v67 K1;
    public final oo4 L1;
    public final tcb M1;
    public final tcb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final w02 R1;

    public u02(w02 w02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = w02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = vxb.U6;
        o0(vxb.u0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        v67 v67Var = new v67(this, eVar, this.c, j);
        this.K1 = v67Var;
        v67Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(fi6.M0(2131745398, null));
        z67 z67Var = v67Var.f;
        this.l1 = z67Var;
        this.k1 = z67Var;
        this.j1.setAdapter(z67Var);
        this.j1.y1();
        tc9 tc9Var = this.j1;
        v67Var.p = tc9Var;
        tc9Var.setOnItemClickListener(new xk4(v67Var, (byte) 11));
        rg9 onScrollListener = tc9Var.getOnScrollListener();
        if (onScrollListener == null) {
            tc9Var.setOnScrollListener(v67Var.D);
        } else {
            tc9Var.setOnScrollListener(new ok1(v67Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        oo4 b = v67Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, x2f.c(-1.0f, -1));
        tcb a = v67Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, x2f.c(-1.0f, -1));
        tcb c = v67Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, x2f.c(-1.0f, -1));
        v67Var.e();
    }

    @Override
    public final void B0(String str) {
        this.K1.j(str);
    }

    @Override
    public final void D0(int i) {
        super.D0(i);
        this.L1.setTranslationY(this.i1.getMeasuredHeight() + i);
        float f = i;
        this.M1.setTranslationY(f);
        this.N1.setTranslationY(f);
    }

    @Override
    public final void G0() {
        int i;
        tc9 tc9Var = this.j1;
        if (tc9Var.getChildCount() <= 0) {
            if (tc9Var.getVisibility() == 0) {
                i = tc9Var.getPaddingTop() - bm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.t1 != i) {
                this.t1 = i;
                D0(i);
                return;
            }
            return;
        }
        super.G0();
    }

    @Override
    public final void dismiss() {
        w02 w02Var = this.R1;
        u02 u02Var = w02Var.i;
        if (u02Var != null && !u02Var.K1.b) {
            w02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = vxb.u0(vxb.U6, this.H0);
        if (u0 != this.Q1) {
            this.Q1 = u0;
            o0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        f77 f77Var = this.K1.s;
        if (f77Var != null) {
            f77Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        v67 v67Var = this.K1;
        if (v67Var.b && this.t1 == 0) {
            this.t1 = bm.M(8.0f);
        }
        super.show();
        v67Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        v67 v67Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            v67Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof gw1) {
                boolean ba = ((gw1) eVar).ba();
                this.P1 = true;
                lo6 lo6Var = new lo6(this, n7Var, (byte) 19);
                if (ba) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(lo6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                bm.f3(new kz5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        v67Var.i(true);
    }
}
