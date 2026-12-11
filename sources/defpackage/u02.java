package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u02 extends ekc {
    public final int J1;
    public final a67 K1;
    public final ao4 L1;
    public final gbb M1;
    public final gbb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final w02 R1;

    public u02(w02 w02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = w02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = jwb.a7;
        o0(jwb.w0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        H(i);
        this.w1 = false;
        this.x1 = false;
        a67 a67Var = new a67(this, eVar, this.c, j);
        this.K1 = a67Var;
        a67Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(jh6.M0(2131745414, null));
        e67 e67Var = a67Var.f;
        this.l1 = e67Var;
        this.k1 = e67Var;
        this.j1.setAdapter(e67Var);
        this.j1.y1();
        k3a k3aVar = this.j1;
        a67Var.p = k3aVar;
        k3aVar.setOnItemClickListener(new lk4(a67Var, (byte) 11));
        pf9 onScrollListener = k3aVar.getOnScrollListener();
        if (onScrollListener == null) {
            k3aVar.setOnScrollListener(a67Var.D);
        } else {
            k3aVar.setOnScrollListener(new lk1(a67Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        ao4 b = a67Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, b1f.c(-1.0f, -1));
        gbb a = a67Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, b1f.c(-1.0f, -1));
        gbb c = a67Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, b1f.c(-1.0f, -1));
        a67Var.e();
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
        k3a k3aVar = this.j1;
        if (k3aVar.getChildCount() <= 0) {
            if (k3aVar.getVisibility() == 0) {
                i = k3aVar.getPaddingTop() - am.M(8.0f);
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
        int w0 = jwb.w0(jwb.a7, this.H0);
        if (w0 != this.Q1) {
            this.Q1 = w0;
            o0(w0);
        }
    }

    @Override
    public final void onBackPressed() {
        k67 k67Var = this.K1.s;
        if (k67Var != null) {
            k67Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        a67 a67Var = this.K1;
        if (a67Var.b && this.t1 == 0) {
            this.t1 = am.M(8.0f);
        }
        super.show();
        a67Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        a67 a67Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            a67Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = am.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof hw1) {
                boolean fa = ((hw1) eVar).fa();
                this.P1 = true;
                jn6 jn6Var = new jn6(this, n7Var, (byte) 20);
                if (fa) {
                    j = 200;
                } else {
                    j = 0;
                }
                am.g3(jn6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                am.f3(new oy5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        a67Var.i(true);
    }
}
