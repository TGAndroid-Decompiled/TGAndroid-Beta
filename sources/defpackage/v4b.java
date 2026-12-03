package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v4b extends mz0 implements as7 {
    public final long O1;
    public final bs0 P1;
    public final FrameLayout Q1;
    public final mm4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public lfc V1;
    public boolean W1;

    public v4b(android.content.Context r17, defpackage.stb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.<init>(android.content.Context, stb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new rn8(this, (byte) 27), this.H0);
        this.V1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final void E() {
        super.E();
        es7.f(this.a).n(this, es7.w3);
        es7.f(this.a).n(this, es7.z3);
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
        if (i == es7.w3 || i == es7.z3) {
            lfc lfcVar = this.V1;
            if (lfcVar != null) {
                lfcVar.O(true);
            }
            long j = c3b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(qf6.H(',', "StarsNeededTitle", (int) (j2 - j)));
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
            ((bw4) bs0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        os1 os1Var;
        if (!this.U1) {
            zt2.v(null, 2131747111, new c41(n21.a(getContext()), this.H0), 2131624223, 36);
        } else if (c3b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof cw1) {
                cw1 cw1Var = (cw1) Q;
                if (cw1Var.X7() && (os1Var = cw1Var.a0) != null) {
                    os1Var.V();
                }
            }
            super.show();
            es7.f(this.a).b(this, es7.w3);
            es7.f(this.a).b(this, es7.z3);
        }
    }
}
