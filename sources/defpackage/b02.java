package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b02 extends dhc {
    public final int J1;
    public final x37 K1;
    public final rm4 L1;
    public final a8b M1;
    public final a8b N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final d02 R1;

    public b02(d02 d02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = d02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = etb.a7;
        o0(etb.v0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        x37 x37Var = new x37(this, eVar, this.c, j);
        this.K1 = x37Var;
        x37Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(ue6.M0(2131745476, null));
        b47 b47Var = x37Var.f;
        this.l1 = b47Var;
        this.k1 = b47Var;
        this.j1.setAdapter(b47Var);
        this.j1.x1();
        c1a c1aVar = this.j1;
        x37Var.p = c1aVar;
        c1aVar.setOnItemClickListener(new aj4(x37Var, (byte) 10));
        pc9 onScrollListener = c1aVar.getOnScrollListener();
        if (onScrollListener == null) {
            c1aVar.setOnScrollListener(x37Var.D);
        } else {
            c1aVar.setOnScrollListener(new pj1(x37Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        rm4 b = x37Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, vxe.c(-1.0f, -1));
        a8b a = x37Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, vxe.c(-1.0f, -1));
        a8b c = x37Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, vxe.c(-1.0f, -1));
        x37Var.e();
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
        c1a c1aVar = this.j1;
        if (c1aVar.getChildCount() <= 0) {
            if (c1aVar.getVisibility() == 0) {
                i = c1aVar.getPaddingTop() - gl.M(8.0f);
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
        int v0 = etb.v0(etb.a7, this.H0);
        if (v0 != this.Q1) {
            this.Q1 = v0;
            o0(v0);
        }
    }

    @Override
    public final void onBackPressed() {
        h47 h47Var = this.K1.s;
        if (h47Var != null) {
            h47Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        x37 x37Var = this.K1;
        if (x37Var.b && this.t1 == 0) {
            this.t1 = gl.M(8.0f);
        }
        super.show();
        x37Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        x37 x37Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            x37Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof ov1) {
                boolean ea = ((ov1) eVar).ea();
                this.P1 = true;
                sq6 sq6Var = new sq6(this, l7Var, (byte) 15);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                gl.e3(sq6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                l7Var.requestFocus();
                gl.d3(new dw5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        x37Var.i(true);
    }
}
