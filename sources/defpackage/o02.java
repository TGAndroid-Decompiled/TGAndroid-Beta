package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o02 extends njc {
    public final int J1;
    public final c57 K1;
    public final vn4 L1;
    public final gab M1;
    public final gab N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final q02 R1;

    public o02(q02 q02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = q02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = lvb.a7;
        o0(lvb.v0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        H(i);
        this.w1 = false;
        this.x1 = false;
        c57 c57Var = new c57(this, eVar, this.c, j);
        this.K1 = c57Var;
        c57Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(ag6.M0(2131745430, null));
        g57 g57Var = c57Var.f;
        this.l1 = g57Var;
        this.k1 = g57Var;
        this.j1.setAdapter(g57Var);
        this.j1.x1();
        y2a y2aVar = this.j1;
        c57Var.p = y2aVar;
        y2aVar.setOnItemClickListener(new fk4(c57Var, (byte) 10));
        ke9 onScrollListener = y2aVar.getOnScrollListener();
        if (onScrollListener == null) {
            y2aVar.setOnScrollListener(c57Var.D);
        } else {
            y2aVar.setOnScrollListener(new ck1(c57Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        vn4 b = c57Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, j0f.c(-1.0f, -1));
        gab a = c57Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, j0f.c(-1.0f, -1));
        gab c = c57Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, j0f.c(-1.0f, -1));
        c57Var.e();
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
        y2a y2aVar = this.j1;
        if (y2aVar.getChildCount() <= 0) {
            if (y2aVar.getVisibility() == 0) {
                i = y2aVar.getPaddingTop() - pl.M(8.0f);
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
        q02 q02Var = this.R1;
        o02 o02Var = q02Var.i;
        if (o02Var != null && !o02Var.K1.b) {
            q02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int v0 = lvb.v0(lvb.a7, this.H0);
        if (v0 != this.Q1) {
            this.Q1 = v0;
            o0(v0);
        }
    }

    @Override
    public final void onBackPressed() {
        m57 m57Var = this.K1.s;
        if (m57Var != null) {
            m57Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        c57 c57Var = this.K1;
        if (c57Var.b && this.t1 == 0) {
            this.t1 = pl.M(8.0f);
        }
        super.show();
        c57Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, m7 m7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        c57 c57Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            c57Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = pl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
                this.P1 = true;
                kq6 kq6Var = new kq6(this, m7Var, (byte) 17);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                pl.f3(kq6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                m7Var.requestFocus();
                pl.e3(new hx5(m7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        c57Var.i(true);
    }
}
