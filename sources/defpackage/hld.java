package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hld extends e11 implements a38 {
    public final hl R1;
    public final zk2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public wde W1;

    public hld(Context context, krd krdVar, hl hlVar, Runnable runnable) {
        super(context, (e) null, false, false, krdVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 22));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        p0(ord.u0(ord.b5, krdVar));
        this.R1 = hlVar;
        zk2 zk2Var = new zk2(context, krdVar, (byte) 7);
        this.S1 = zk2Var;
        ((TextView) zk2Var.c).setText(qo6.a0(null, null, 2131743492, hl.j(hlVar.b - sgb.v(this.a, true).p().b, il.b).d()));
        ((TextView) zk2Var.d).setVisibility(8);
        this.n1.setTitle(F0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        z71 z71Var = new z71(this.K0, getContext(), true);
        z71Var.setRoundRadius(24);
        frameLayout.addView(z71Var, tzg.t(-1, 48, 17, 20, 24, 20, 20));
        z71Var.i(qo6.M0(2131751964, null), false, true);
        z71Var.setOnClickListener(new nta(this, (byte) 24));
        wde wdeVar = this.W1;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    @Override
    public final void C() {
        super.C();
        e38.f(this.a).n(this, e38.B3);
        e38.f(this.a).n(this, e38.E3);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new sib(this, (byte) 6), this.K0);
        this.W1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        zk2 zk2Var = this.S1;
        if (zk2Var == null) {
            return null;
        }
        return ((TextView) zk2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == e38.B3 || i == e38.E3) {
            wde wdeVar = this.W1;
            if (wdeVar != null) {
                wdeVar.O(true);
            }
            hl p = sgb.v(this.a, true).p();
            hl hlVar = this.R1;
            ((TextView) this.S1.c).setText(qo6.a0(null, null, 2131743492, hl.j(hlVar.b - p.b, il.b).d()));
            a11 a11Var = this.n1;
            if (a11Var != null) {
                a11Var.setTitle(F0());
            }
            if (p.b >= hlVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        zk2 zk2Var = this.S1;
        if (zk2Var != null) {
            ((vye) zk2Var.b).setPaused(true);
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int u0 = ord.u0(ord.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        eu1 eu1Var;
        if (sgb.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e R = LaunchActivity.R();
        if (R instanceof rx1) {
            rx1 rx1Var = (rx1) R;
            if (rx1Var.g8() && (eu1Var = rx1Var.e0) != null) {
                eu1Var.W();
            }
        }
        super.show();
        e38.f(this.a).b(this, e38.B3);
        e38.f(this.a).b(this, e38.E3);
    }
}
