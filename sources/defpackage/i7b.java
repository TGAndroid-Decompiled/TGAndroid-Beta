package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i7b extends wz0 implements nu7 {
    public final long O1;
    public final ms0 P1;
    public final FrameLayout Q1;
    public final an4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public rhc V1;
    public boolean W1;

    public i7b(android.content.Context r17, defpackage.ewb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7b.<init>(android.content.Context, ewb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new cq8(this, (byte) 28), this.H0);
        this.V1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final void E() {
        super.E();
        ru7.f(this.a).n(this, ru7.y3);
        ru7.f(this.a).n(this, ru7.B3);
    }

    @Override
    public final CharSequence E0() {
        ms0 ms0Var = this.P1;
        if (ms0Var == null) {
            return null;
        }
        return ((TextView) ms0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == ru7.y3 || i == ru7.B3) {
            rhc rhcVar = this.V1;
            if (rhcVar != null) {
                rhcVar.O(true);
            }
            long j = o5b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(jh6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            sz0 sz0Var = this.k1;
            if (sz0Var != null) {
                sz0Var.setTitle(E0());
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
        ms0 ms0Var = this.P1;
        if (ms0Var != null) {
            ((rw4) ms0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        if (!this.U1) {
            ku2.u(null, 2131747055, new m41(x21.a(getContext()), this.H0), 2131624224, 36);
        } else if (o5b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof hw1) {
                hw1 hw1Var = (hw1) Q;
                if (hw1Var.Y7() && (ws1Var = hw1Var.a0) != null) {
                    ws1Var.V();
                }
            }
            super.show();
            ru7.f(this.a).b(this, ru7.y3);
            ru7.f(this.a).b(this, ru7.B3);
        }
    }
}
