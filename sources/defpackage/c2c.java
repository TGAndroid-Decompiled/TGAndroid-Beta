package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c2c extends k11 implements f38 {
    public final jl R1;
    public final il2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public suc W1;

    public c2c(Context context, h8c h8cVar, jl jlVar, Runnable runnable) {
        super(context, (e) null, false, false, h8cVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        E();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 22));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        o0(l8c.u0(l8c.b5, h8cVar));
        this.R1 = jlVar;
        il2 il2Var = new il2(context, h8cVar, (byte) 7);
        this.S1 = il2Var;
        ((TextView) il2Var.c).setText(xo6.a0(null, null, 2131743489, jl.j(jlVar.b - ygb.v(this.a, true).p().b, kl.b).d()));
        ((TextView) il2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        f81 f81Var = new f81(this.K0, getContext(), true);
        f81Var.setRoundRadius(24);
        frameLayout.addView(f81Var, mgf.t(-1, 48, 17, 20, 24, 20, 20));
        f81Var.i(xo6.M0(2131751964, null), false, true);
        f81Var.setOnClickListener(new rxa(this, (byte) 23));
        suc sucVar = this.W1;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new zib(this, (byte) 6), this.K0);
        this.W1 = sucVar;
        return sucVar;
    }

    @Override
    public final void D() {
        super.D();
        j38.f(this.a).n(this, j38.B3);
        j38.f(this.a).n(this, j38.E3);
    }

    @Override
    public final CharSequence F0() {
        il2 il2Var = this.S1;
        if (il2Var == null) {
            return null;
        }
        return ((TextView) il2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == j38.B3 || i == j38.E3) {
            suc sucVar = this.W1;
            if (sucVar != null) {
                sucVar.O(true);
            }
            jl p = ygb.v(this.a, true).p();
            jl jlVar = this.R1;
            ((TextView) this.S1.c).setText(xo6.a0(null, null, 2131743489, jl.j(jlVar.b - p.b, kl.b).d()));
            g11 g11Var = this.n1;
            if (g11Var != null) {
                g11Var.setTitle(F0());
            }
            if (p.b >= jlVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        il2 il2Var = this.S1;
        if (il2Var != null) {
            ((ofd) il2Var.b).setPaused(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int u0 = l8c.u0(l8c.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        lu1 lu1Var;
        if (ygb.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof yx1) {
            yx1 yx1Var = (yx1) R;
            if (yx1Var.c8() && (lu1Var = yx1Var.e0) != null) {
                lu1Var.W();
            }
        }
        super.show();
        j38.f(this.a).b(this, j38.B3);
        j38.f(this.a).b(this, j38.E3);
    }
}
