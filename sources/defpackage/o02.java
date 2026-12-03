package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o02 extends xhc {
    public final int J1;
    public final q47 K1;
    public final kn4 L1;
    public final s8b M1;
    public final s8b N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final q02 R1;

    public o02(q02 q02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = q02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = wtb.a7;
        o0(wtb.v0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        I(i);
        this.w1 = false;
        this.x1 = false;
        q47 q47Var = new q47(this, eVar, this.c, j);
        this.K1 = q47Var;
        q47Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(of6.M0(2131745473, null));
        u47 u47Var = q47Var.f;
        this.l1 = u47Var;
        this.k1 = u47Var;
        this.j1.setAdapter(u47Var);
        this.j1.y1();
        r1a r1aVar = this.j1;
        q47Var.p = r1aVar;
        r1aVar.setOnItemClickListener(new uj4(q47Var, (byte) 10));
        ed9 onScrollListener = r1aVar.getOnScrollListener();
        if (onScrollListener == null) {
            r1aVar.setOnScrollListener(q47Var.D);
        } else {
            r1aVar.setOnScrollListener(new ck1(q47Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        kn4 b = q47Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, sye.c(-1.0f, -1));
        s8b a = q47Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, sye.c(-1.0f, -1));
        s8b c = q47Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, sye.c(-1.0f, -1));
        q47Var.e();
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
        r1a r1aVar = this.j1;
        if (r1aVar.getChildCount() <= 0) {
            if (r1aVar.getVisibility() == 0) {
                i = r1aVar.getPaddingTop() - ol.M(8.0f);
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
        int v0 = wtb.v0(wtb.a7, this.H0);
        if (v0 != this.Q1) {
            this.Q1 = v0;
            o0(v0);
        }
    }

    @Override
    public final void onBackPressed() {
        a57 a57Var = this.K1.s;
        if (a57Var != null) {
            a57Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        q47 q47Var = this.K1;
        if (q47Var.b && this.t1 == 0) {
            this.t1 = ol.M(8.0f);
        }
        super.show();
        q47Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        q47 q47Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            q47Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = ol.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof bw1) {
                boolean ea = ((bw1) eVar).ea();
                this.P1 = true;
                lr6 lr6Var = new lr6(this, l7Var, (byte) 15);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ol.e3(lr6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                l7Var.requestFocus();
                ol.d3(new xw5(l7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        q47Var.i(true);
    }
}
