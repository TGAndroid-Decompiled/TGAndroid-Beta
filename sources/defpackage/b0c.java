package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b0c extends k01 implements r18 {
    public final jk R1;
    public final fk2 S1;
    public final FrameLayout T1;
    public Runnable U1;
    public int V1;
    public ksc W1;

    public b0c(Context context, f6c f6cVar, jk jkVar, Runnable runnable) {
        super(context, null, false, false, f6cVar);
        this.t1 = 0.2f;
        this.U1 = runnable;
        D();
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 21));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        n0(j6c.u0(j6c.b5, f6cVar));
        this.R1 = jkVar;
        fk2 fk2Var = new fk2(context, f6cVar, (byte) 7);
        this.S1 = fk2Var;
        ((TextView) fk2Var.c).setText(on6.a0(null, null, 2131743565, jk.j(jkVar.b - afb.v(this.a, true).p().b, kk.b).d()));
        ((TextView) fk2Var.d).setVisibility(8);
        this.n1.setTitle(E0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        f71 f71Var = new f71(this.K0, getContext(), true);
        f71Var.setRoundRadius(24);
        frameLayout.addView(f71Var, zdf.t(-1, 48, 17, 20, 24, 20, 20));
        f71Var.i(on6.M0(2131752000, null), false, true);
        f71Var.setOnClickListener(new wya(this, (byte) 21));
        ksc kscVar = this.W1;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new bhb(this, (byte) 6), this.K0);
        this.W1 = kscVar;
        return kscVar;
    }

    @Override
    public final void C() {
        super.C();
        v18.f(this.a).n(this, v18.y3);
        v18.f(this.a).n(this, v18.B3);
    }

    @Override
    public final CharSequence E0() {
        fk2 fk2Var = this.S1;
        if (fk2Var == null) {
            return null;
        }
        return ((TextView) fk2Var.c).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == v18.y3 || i == v18.B3) {
            ksc kscVar = this.W1;
            if (kscVar != null) {
                kscVar.O(true);
            }
            jk p = afb.v(this.a, true).p();
            jk jkVar = this.R1;
            ((TextView) this.S1.c).setText(on6.a0(null, null, 2131743565, jk.j(jkVar.b - p.b, kk.b).d()));
            g01 g01Var = this.n1;
            if (g01Var != null) {
                g01Var.setTitle(E0());
            }
            if (p.b >= jkVar.b && (runnable = this.U1) != null) {
                runnable.run();
                this.U1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        fk2 fk2Var = this.S1;
        if (fk2Var != null) {
            ((add) fk2Var.b).setPaused(true);
        }
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            int u0 = j6c.u0(j6c.b5, this.K0);
            if (u0 != this.V1) {
                this.V1 = u0;
                n0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void show() {
        ot1 ot1Var;
        if (afb.v(this.a, true).p().b >= this.R1.b) {
            Runnable runnable = this.U1;
            if (runnable != null) {
                runnable.run();
                this.U1 = null;
                return;
            }
            return;
        }
        e Q = LaunchActivity.Q();
        if (Q instanceof zw1) {
            zw1 zw1Var = (zw1) Q;
            if (zw1Var.b8() && (ot1Var = zw1Var.d0) != null) {
                ot1Var.V();
            }
        }
        super.show();
        v18.f(this.a).b(this, v18.y3);
        v18.f(this.a).b(this, v18.B3);
    }
}
