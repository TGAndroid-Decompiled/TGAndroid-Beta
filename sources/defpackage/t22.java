package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t22 extends rxc {
    public final int M1;
    public final ee7 N1;
    public final pt4 O1;
    public final omb P1;
    public final omb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final v22 U1;

    public t22(v22 v22Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = v22Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = l8c.U6;
        o0(l8c.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        H(i);
        this.z1 = false;
        this.A1 = false;
        ee7 ee7Var = new ee7(this, eVar, this.c, j);
        this.N1 = ee7Var;
        ee7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(xo6.M0(2131745317, null));
        je7 je7Var = ee7Var.f;
        this.o1 = je7Var;
        this.n1 = je7Var;
        this.m1.setAdapter(je7Var);
        this.m1.z1();
        bea beaVar = this.m1;
        ee7Var.p = beaVar;
        beaVar.setOnItemClickListener(new ep4(ee7Var, (byte) 12));
        lp9 onScrollListener = beaVar.getOnScrollListener();
        if (onScrollListener == null) {
            beaVar.setOnScrollListener(ee7Var.D);
        } else {
            beaVar.setOnScrollListener(new im1(ee7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        pt4 b = ee7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, mgf.c(-1.0f, -1));
        omb a = ee7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, mgf.c(-1.0f, -1));
        omb c = ee7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, mgf.c(-1.0f, -1));
        ee7Var.e();
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        ee7 ee7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            ee7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof yx1) {
                boolean la = ((yx1) eVar).la();
                this.S1 = true;
                fe7 fe7Var = new fe7(this, n7Var, (byte) 0);
                if (la) {
                    j = 200;
                } else {
                    j = 0;
                }
                cn.h3(fe7Var, j);
            } else {
                this.S1 = true;
                r0(true);
                n7Var.requestFocus();
                cn.g3(new b66(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        ee7Var.i(true);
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
        bea beaVar = this.m1;
        if (beaVar.getChildCount() <= 0) {
            if (beaVar.getVisibility() == 0) {
                i = beaVar.getPaddingTop() - cn.M(8.0f);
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
        v22 v22Var = this.U1;
        t22 t22Var = v22Var.i;
        if (t22Var != null && !t22Var.N1.b) {
            v22Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = l8c.u0(l8c.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            o0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        pe7 pe7Var = this.N1.s;
        if (pe7Var != null) {
            pe7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        ee7 ee7Var = this.N1;
        if (ee7Var.b && this.w1 == 0) {
            this.w1 = cn.M(8.0f);
        }
        super.show();
        ee7Var.b = false;
    }
}
