package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t02 extends ujc {
    public final int J1;
    public final i57 K1;
    public final wn4 L1;
    public final pab M1;
    public final pab N1;
    public float O1;
    public boolean P1;
    public int Q1;
    public final v02 R1;

    public t02(v02 v02Var, e eVar, long j) {
        super(eVar.getCurrentAccount(), eVar.getResourceProvider(), eVar.getParentActivity());
        this.R1 = v02Var;
        this.J1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        int i = svb.a7;
        o0(svb.w0(i, this.H0));
        this.B1 = i;
        this.A1 = i;
        C0(0.0f);
        H(i);
        this.w1 = false;
        this.x1 = false;
        i57 i57Var = new i57(this, eVar, this.c, j);
        this.K1 = i57Var;
        i57Var.B = false;
        this.o0 = (byte) 75;
        this.r1.L.setHint(fg6.M0(2131745431, null));
        m57 m57Var = i57Var.f;
        this.l1 = m57Var;
        this.k1 = m57Var;
        this.j1.setAdapter(m57Var);
        this.j1.y1();
        j3a j3aVar = this.j1;
        i57Var.p = j3aVar;
        j3aVar.setOnItemClickListener(new hk4(i57Var, (byte) 10));
        ue9 onScrollListener = j3aVar.getOnScrollListener();
        if (onScrollListener == null) {
            j3aVar.setOnScrollListener(i57Var.D);
        } else {
            j3aVar.setOnScrollListener(new ik1(i57Var, onScrollListener, (byte) 5));
        }
        int indexOfChild = ((ViewGroup) this.j1.getParent()).indexOfChild(this.j1);
        wn4 b = i57Var.b();
        this.L1 = b;
        this.b.addView(b, indexOfChild, n0f.c(-1.0f, -1));
        pab a = i57Var.a();
        this.M1 = a;
        this.b.addView(a, indexOfChild, n0f.c(-1.0f, -1));
        pab c = i57Var.c();
        this.N1 = c;
        this.b.addView(c, indexOfChild, n0f.c(-1.0f, -1));
        i57Var.e();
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
        j3a j3aVar = this.j1;
        if (j3aVar.getChildCount() <= 0) {
            if (j3aVar.getVisibility() == 0) {
                i = j3aVar.getPaddingTop() - ul.M(8.0f);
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
        v02 v02Var = this.R1;
        t02 t02Var = v02Var.i;
        if (t02Var != null && !t02Var.K1.b) {
            v02Var.i = null;
        }
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        int w0 = svb.w0(svb.a7, this.H0);
        if (w0 != this.Q1) {
            this.Q1 = w0;
            o0(w0);
        }
    }

    @Override
    public final void onBackPressed() {
        s57 s57Var = this.K1.s;
        if (s57Var != null) {
            s57Var.e(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void show() {
        i57 i57Var = this.K1;
        if (i57Var.b && this.t1 == 0) {
            this.t1 = ul.M(8.0f);
        }
        super.show();
        i57Var.b = false;
    }

    @Override
    public final void z0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        long j;
        int action = motionEvent.getAction();
        i57 i57Var = this.K1;
        if (action == 0) {
            this.O1 = this.t1;
            i57Var.i(false);
        } else if (motionEvent.getAction() == 1 && Math.abs(this.t1 - this.O1) < this.J1 && !this.P1) {
            Activity X = ul.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof gw1) {
                boolean ea = ((gw1) eVar).ea();
                this.P1 = true;
                qq6 qq6Var = new qq6(this, n7Var, (byte) 17);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                ul.f3(qq6Var, j);
            } else {
                this.P1 = true;
                r0(true);
                n7Var.requestFocus();
                ul.e3(new mx5(n7Var, (byte) 2));
            }
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return;
        }
        i57Var.i(true);
    }
}
