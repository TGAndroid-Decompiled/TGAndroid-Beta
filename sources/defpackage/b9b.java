package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b9b extends wz0 implements qv7 {
    public final long O1;
    public final ms0 P1;
    public final FrameLayout Q1;
    public final rn4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public vjc V1;
    public boolean W1;

    public b9b(android.content.Context r17, defpackage.cyb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9b.<init>(android.content.Context, cyb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new ir8(this, (byte) 28), this.H0);
        this.V1 = vjcVar;
        return vjcVar;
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
    public final void F() {
        super.F();
        uv7.f(this.a).n(this, uv7.y3);
        uv7.f(this.a).n(this, uv7.B3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == uv7.y3 || i == uv7.B3) {
            vjc vjcVar = this.V1;
            if (vjcVar != null) {
                vjcVar.O(true);
            }
            long j = g7b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(ki6.H(',', "StarsNeededTitle", (int) (j2 - j)));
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
            ((jx4) ms0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        if (!this.U1) {
            zu2.u(null, 2131747039, new m41(x21.a(getContext()), this.H0), 2131624224, 36);
        } else if (g7b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof gw1) {
                gw1 gw1Var = (gw1) Q;
                if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                    ws1Var.V();
                }
            }
            super.show();
            uv7.f(this.a).b(this, uv7.y3);
            uv7.f(this.a).b(this, uv7.B3);
        }
    }
}
