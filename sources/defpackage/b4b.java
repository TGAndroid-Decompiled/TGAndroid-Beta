package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b4b extends zy0 implements jr7 {
    public final long O1;
    public final or0 P1;
    public final FrameLayout Q1;
    public final sl4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public oec V1;
    public boolean W1;

    public b4b(android.content.Context r17, defpackage.ysb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4b.<init>(android.content.Context, ysb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new bn8(this, (byte) 27), this.H0);
        this.V1 = oecVar;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        or0 or0Var = this.P1;
        if (or0Var == null) {
            return null;
        }
        return ((TextView) or0Var.b).getText();
    }

    @Override
    public final void F() {
        super.F();
        nr7.f(this.a).n(this, nr7.w3);
        nr7.f(this.a).n(this, nr7.z3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == nr7.w3 || i == nr7.z3) {
            oec oecVar = this.V1;
            if (oecVar != null) {
                oecVar.O(true);
            }
            long j = i2b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(ve6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            vy0 vy0Var = this.k1;
            if (vy0Var != null) {
                vy0Var.setTitle(E0());
            }
            if (j >= j2 && (runnable = this.S1) != null) {
                runnable.run();
                this.S1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        or0 or0Var = this.P1;
        if (or0Var != null) {
            ((hv4) or0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        as1 as1Var;
        if (!this.U1) {
            et2.u(null, 2131747116, new p31(a21.a(getContext()), this.H0), 2131624223, 36);
        } else if (i2b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof ov1) {
                ov1 ov1Var = (ov1) Q;
                if (ov1Var.W7() && (as1Var = ov1Var.a0) != null) {
                    as1Var.V();
                }
            }
            super.show();
            nr7.f(this.a).b(this, nr7.w3);
            nr7.f(this.a).b(this, nr7.z3);
        }
    }
}
