package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n02 extends jpc {
    public final int J1;
    public final e87 K1;
    public final po4 L1;
    public final teb M1;
    public final teb N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final p02 R1;

    public n02(p02 p02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = p02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = p0c.U6;
        p0(p0c.u0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        D0(0.0f);
        H(i);
        this.w1 = false;
        this.x1 = false;
        e87 e87Var = new e87(this, eVar, this.c, j);
        this.K1 = e87Var;
        e87Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(wi6.M0(2131745348, null));
        i87 i87Var = e87Var.f;
        this.l1 = i87Var;
        this.k1 = i87Var;
        this.j1.setAdapter(i87Var);
        this.j1.z1();
        r6a r6aVar = this.j1;
        e87Var.p = r6aVar;
        r6aVar.setOnItemClickListener(new wk4(e87Var, (byte) 11));
        si9 onScrollListener = r6aVar.getOnScrollListener();
        if (onScrollListener == null) {
            r6aVar.setOnScrollListener(e87Var.D);
        } else {
            r6aVar.setOnScrollListener(new lk1(e87Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        po4 b = e87Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, n6f.c(-1.0f, -1));
        teb a = e87Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, n6f.c(-1.0f, -1));
        teb c = e87Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, n6f.c(-1.0f, -1));
        e87Var.e();
    }

    @Override
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        e87 e87Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            e87Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = bm.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof zv1) {
                boolean da = ((zv1) eVar).da();
                this.P1 = true;
                xo6 xo6Var = new xo6(this, n7Var, (byte) 21);
                if (da) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.h3(xo6Var, j);
            } else {
                this.P1 = true;
                s0(true);
                n7Var.requestFocus();
                bm.g3(new b06(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        e87Var.i(true);
    }

    @Override
    public final void C0(String str) {
        this.K1.j(str);
    }

    @Override
    public final void E0(int i) {
        super.E0(i);
        this.L1.setTranslationY(this.i1.getMeasuredHeight() + i);
        float f = i;
        this.M1.setTranslationY(f);
        this.N1.setTranslationY(f);
    }

    @Override
    public final void H0() {
        int i;
        r6a r6aVar = this.j1;
        if (r6aVar.getChildCount() <= 0) {
            if (r6aVar.getVisibility() == 0) {
                i = r6aVar.getPaddingTop() - bm.M(8.0f);
            } else {
                i = 0;
            }
            if (this.t1 != i) {
                this.t1 = i;
                E0(i);
                return;
            }
            return;
        }
        super.H0();
    }

    @Override
    public final void dismiss() {
        p02 p02Var = this.R1;
        n02 n02Var = p02Var.i;
        if (n02Var != null && !n02Var.K1.b) {
            p02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int u0 = p0c.u0(p0c.U6, this.H0);
        if (u0 != this.Q1) {
            this.Q1 = u0;
            p0(u0);
        }
    }

    @Override
    public final void onBackPressed() {
        o87 o87Var = this.K1.s;
        if (o87Var != null) {
            o87Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        e87 e87Var = this.K1;
        if (e87Var.b && this.t1 == 0) {
            this.t1 = bm.M(8.0f);
        }
        super.show();
        e87Var.b = false;
    }
}
