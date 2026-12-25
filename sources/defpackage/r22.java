package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r22 extends jwc {
    public final int M1;
    public final pd7 N1;
    public final nt4 O1;
    public final plb P1;
    public final plb Q1;
    public float R1;
    public boolean S1;
    public int T1;
    public final t22 U1;

    public r22(t22 t22Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.U1 = t22Var;
        this.M1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = d7c.U6;
        o0(d7c.u0(i, this.K0));
        this.E1 = i;
        this.D1 = i;
        D0(0.0f);
        H(i);
        this.z1 = false;
        this.A1 = false;
        pd7 pd7Var = new pd7(this, eVar, this.c, j);
        this.N1 = pd7Var;
        pd7Var.B = false;
        this.r0 = (byte) 75;
        this.u1.O.setHint(uo6.M0(2131745320, null));
        ud7 ud7Var = pd7Var.f;
        this.o1 = ud7Var;
        this.n1 = ud7Var;
        this.m1.setAdapter(ud7Var);
        this.m1.z1();
        bda bdaVar = this.m1;
        pd7Var.p = bdaVar;
        bdaVar.setOnItemClickListener(new cp4(pd7Var, (byte) 12));
        lo9 onScrollListener = bdaVar.getOnScrollListener();
        if (onScrollListener == null) {
            bdaVar.setOnScrollListener(pd7Var.D);
        } else {
            bdaVar.setOnScrollListener(new gm1(pd7Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.m1.getParent()).indexOfChild(this.m1);
        nt4 b = pd7Var.b();
        this.O1 = b;
        this.b.addView(b, indexOfChild, eff.c(-1.0f, -1));
        plb a = pd7Var.a();
        this.P1 = a;
        this.b.addView(a, indexOfChild, eff.c(-1.0f, -1));
        plb c = pd7Var.c();
        this.Q1 = c;
        this.b.addView(c, indexOfChild, eff.c(-1.0f, -1));
        pd7Var.e();
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        pd7 pd7Var = this.N1;
        if (action == 0) {
            this.R1 = this.w1;
            pd7Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.w1 - this.R1) < this.M1 && !this.S1) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof wx1) {
                boolean ma = ((wx1) eVar).ma();
                this.S1 = true;
                ht6 ht6Var = new ht6(this, n7Var, (byte) 29);
                if (ma) {
                    j = 200;
                } else {
                    j = 0;
                }
                cn.h3(ht6Var, j);
            } else {
                this.S1 = true;
                r0(true);
                n7Var.requestFocus();
                cn.g3(new y56(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        pd7Var.i(true);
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
        bda bdaVar = this.m1;
        if (bdaVar.getChildCount() <= 0) {
            if (bdaVar.getVisibility() == 0) {
                i = bdaVar.getPaddingTop() - cn.M(8.0f);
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
        t22 t22Var = this.U1;
        r22 r22Var = t22Var.i;
        if (r22Var != null && !r22Var.N1.b) {
            t22Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = d7c.u0(d7c.U6, this.K0);
        if (u0 != this.T1) {
            this.T1 = u0;
            o0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        ae7 ae7Var = this.N1.s;
        if (ae7Var != null) {
            ae7Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        pd7 pd7Var = this.N1;
        if (pd7Var.b && this.w1 == 0) {
            this.w1 = cn.M(8.0f);
        }
        super.show();
        pd7Var.b = false;
    }
}
