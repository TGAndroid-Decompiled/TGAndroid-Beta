package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q6b extends rz0 implements ut7 {
    public final long O1;
    public final gs0 P1;
    public final FrameLayout Q1;
    public final xm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public hhc V1;
    public boolean W1;

    public q6b(android.content.Context r17, defpackage.nvb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6b.<init>(android.content.Context, nvb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new hp8(this, (byte) 28), this.H0);
        this.V1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final void E() {
        super.E();
        yt7.f(this.a).n(this, yt7.y3);
        yt7.f(this.a).n(this, yt7.B3);
    }

    @Override
    public final CharSequence E0() {
        gs0 gs0Var = this.P1;
        if (gs0Var == null) {
            return null;
        }
        return ((TextView) gs0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == yt7.y3 || i == yt7.B3) {
            hhc hhcVar = this.V1;
            if (hhcVar != null) {
                hhcVar.O(true);
            }
            long j = x4b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(fg6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            nz0 nz0Var = this.k1;
            if (nz0Var != null) {
                nz0Var.setTitle(E0());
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
        gs0 gs0Var = this.P1;
        if (gs0Var != null) {
            ((ow4) gs0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ts1 ts1Var;
        if (!this.U1) {
            gu2.u(null, 2131747072, new h41(s21.a(getContext()), this.H0), 2131624224, 36);
        } else if (x4b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof gw1) {
                gw1 gw1Var = (gw1) Q;
                if (gw1Var.X7() && (ts1Var = gw1Var.a0) != null) {
                    ts1Var.V();
                }
            }
            super.show();
            yt7.f(this.a).b(this, yt7.y3);
            yt7.f(this.a).b(this, yt7.B3);
        }
    }
}
