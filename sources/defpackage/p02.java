package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p02 extends yhc {
    public final int J1;
    public final s47 K1;
    public final mn4 L1;
    public final t8b M1;
    public final t8b N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final r02 R1;

    public p02(r02 r02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = r02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = wtb.a7;
        o0(wtb.v0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        s47 s47Var = new s47(this, eVar, this.c, j);
        this.K1 = s47Var;
        s47Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(qf6.M0(2131745470, null));
        w47 w47Var = s47Var.f;
        this.l1 = w47Var;
        this.k1 = w47Var;
        this.j1.setAdapter(w47Var);
        this.j1.y1();
        s1a s1aVar = this.j1;
        s47Var.p = s1aVar;
        s1aVar.setOnItemClickListener(new vj4(s47Var, (byte) 10));
        fd9 onScrollListener = s1aVar.getOnScrollListener();
        if (onScrollListener == null) {
            s1aVar.setOnScrollListener(s47Var.D);
        } else {
            s1aVar.setOnScrollListener(new dk1(s47Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        mn4 b = s47Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, sye.c(-1.0f, -1));
        t8b a = s47Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, sye.c(-1.0f, -1));
        t8b c = s47Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, sye.c(-1.0f, -1));
        s47Var.e();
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
        s1a s1aVar = this.j1;
        if (s1aVar.getChildCount() <= 0) {
            if (s1aVar.getVisibility() == 0) {
                i = s1aVar.getPaddingTop() - pl.M(8.0f);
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
        r02 r02Var = this.R1;
        p02 p02Var = r02Var.i;
        if (p02Var != null && !p02Var.K1.b) {
            r02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int v0 = wtb.v0(wtb.a7, this.H0);
        if (v0 != this.Q1) {
            this.Q1 = v0;
            o0(v0);
        }
    }

    @Override
    public final void onBackPressed() {
        c57 c57Var = this.K1.s;
        if (c57Var != null) {
            c57Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        s47 s47Var = this.K1;
        if (s47Var.b && this.t1 == 0) {
            this.t1 = pl.M(8.0f);
        }
        super.show();
        s47Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        s47 s47Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            s47Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = pl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof cw1) {
                boolean ea = ((cw1) eVar).ea();
                this.P1 = true;
                nr6 nr6Var = new nr6(this, l7Var, (byte) 15);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                pl.f3(nr6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                l7Var.requestFocus();
                pl.e3(new zw5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        s47Var.i(true);
    }
}
