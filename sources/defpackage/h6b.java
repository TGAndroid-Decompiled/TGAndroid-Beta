package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h6b extends mz0 implements nt7 {
    public final long O1;
    public final bs0 P1;
    public final FrameLayout Q1;
    public final vm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public ahc V1;
    public boolean W1;

    public h6b(android.content.Context r17, defpackage.hvb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6b.<init>(android.content.Context, hvb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new zo8(this, (byte) 28), this.H0);
        this.V1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final void E() {
        super.E();
        rt7.f(this.a).n(this, rt7.y3);
        rt7.f(this.a).n(this, rt7.B3);
    }

    @Override
    public final CharSequence E0() {
        bs0 bs0Var = this.P1;
        if (bs0Var == null) {
            return null;
        }
        return ((TextView) bs0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == rt7.y3 || i == rt7.B3) {
            ahc ahcVar = this.V1;
            if (ahcVar != null) {
                ahcVar.O(true);
            }
            long j = o4b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(ag6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            iz0 iz0Var = this.k1;
            if (iz0Var != null) {
                iz0Var.setTitle(E0());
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
        bs0 bs0Var = this.P1;
        if (bs0Var != null) {
            ((jw4) bs0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (!this.U1) {
            zt2.u(null, 2131747071, new c41(n21.a(getContext()), this.H0), 2131624223, 36);
        } else if (o4b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof bw1) {
                bw1 bw1Var = (bw1) Q;
                if (bw1Var.X7() && (ns1Var = bw1Var.a0) != null) {
                    ns1Var.V();
                }
            }
            super.show();
            rt7.f(this.a).b(this, rt7.y3);
            rt7.f(this.a).b(this, rt7.B3);
        }
    }
}
