package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b02 extends ahc {
    public final int J1;
    public final y37 K1;
    public final sm4 L1;
    public final z7b M1;
    public final z7b N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final d02 R1;

    public b02(d02 d02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = d02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = ctb.a7;
        o0(ctb.v0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        y37 y37Var = new y37(this, eVar, this.c, j);
        this.K1 = y37Var;
        y37Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(ve6.M0(2131745478, null));
        c47 c47Var = y37Var.f;
        this.l1 = c47Var;
        this.k1 = c47Var;
        this.j1.setAdapter(c47Var);
        this.j1.x1();
        b1a b1aVar = this.j1;
        y37Var.p = b1aVar;
        b1aVar.setOnItemClickListener(new bj4(y37Var, (byte) 10));
        oc9 onScrollListener = b1aVar.getOnScrollListener();
        if (onScrollListener == null) {
            b1aVar.setOnScrollListener(y37Var.D);
        } else {
            b1aVar.setOnScrollListener(new pj1(y37Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        sm4 b = y37Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, uxe.c(-1.0f, -1));
        z7b a = y37Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, uxe.c(-1.0f, -1));
        z7b c = y37Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, uxe.c(-1.0f, -1));
        y37Var.e();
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
        b1a b1aVar = this.j1;
        if (b1aVar.getChildCount() <= 0) {
            if (b1aVar.getVisibility() == 0) {
                i = b1aVar.getPaddingTop() - gl.M(8.0f);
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
        d02 d02Var = this.R1;
        b02 b02Var = d02Var.i;
        if (b02Var != null && !b02Var.K1.b) {
            d02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int v0 = ctb.v0(ctb.a7, this.H0);
        if (v0 != this.Q1) {
            this.Q1 = v0;
            o0(v0);
        }
    }

    @Override
    public final void onBackPressed() {
        i47 i47Var = this.K1.s;
        if (i47Var != null) {
            i47Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        y37 y37Var = this.K1;
        if (y37Var.b && this.t1 == 0) {
            this.t1 = gl.M(8.0f);
        }
        super.show();
        y37Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        y37 y37Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            y37Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof ov1) {
                boolean da = ((ov1) eVar).da();
                this.P1 = true;
                tq6 tq6Var = new tq6(this, l7Var, (byte) 15);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(tq6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                l7Var.requestFocus();
                gl.d3(new ew5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        y37Var.i(true);
    }
}
