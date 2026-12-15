package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u02 extends jmc {
    public final int J1;
    public final b77 K1;
    public final ro4 L1;
    public final zcb M1;
    public final zcb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final w02 R1;

    public u02(w02 w02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = w02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = gyb.U6;
        o0(gyb.u0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        b77 b77Var = new b77(this, eVar, this.c, j);
        this.K1 = b77Var;
        b77Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(ki6.M0(2131745398, null));
        f77 f77Var = b77Var.f;
        this.l1 = f77Var;
        this.k1 = f77Var;
        this.j1.setAdapter(f77Var);
        this.j1.y1();
        zc9 zc9Var = this.j1;
        b77Var.p = zc9Var;
        zc9Var.setOnItemClickListener(new al4(b77Var, (byte) 11));
        xg9 onScrollListener = zc9Var.getOnScrollListener();
        if (onScrollListener == null) {
            zc9Var.setOnScrollListener(b77Var.D);
        } else {
            zc9Var.setOnScrollListener(new ok1(b77Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        ro4 b = b77Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, l3f.c(-1.0f, -1));
        zcb a = b77Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, l3f.c(-1.0f, -1));
        zcb c = b77Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, l3f.c(-1.0f, -1));
        b77Var.e();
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
        zc9 zc9Var = this.j1;
        if (zc9Var.getChildCount() <= 0) {
            if (zc9Var.getVisibility() == 0) {
                i = zc9Var.getPaddingTop() - bm.M(8.0f);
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
        int u0 = gyb.u0(gyb.U6, this.H0);
        if (u0 != this.Q1) {
            this.Q1 = u0;
            o0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        l77 l77Var = this.K1.s;
        if (l77Var != null) {
            l77Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        b77 b77Var = this.K1;
        if (b77Var.b && this.t1 == 0) {
            this.t1 = bm.M(8.0f);
        }
        super.show();
        b77Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        b77 b77Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            b77Var.i(false);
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
                qo6 qo6Var = new qo6(this, n7Var, (byte) 19);
                if (ba) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(qo6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                bm.f3(new pz5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        b77Var.i(true);
    }
}
