package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v8b extends wz0 implements kv7 {
    public final long O1;
    public final ms0 P1;
    public final FrameLayout Q1;
    public final on4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public kjc V1;
    public boolean W1;

    public v8b(android.content.Context r17, defpackage.rxb r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v8b.<init>(android.content.Context, rxb, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new cr8(this, (byte) 28), this.H0);
        this.V1 = kjcVar;
        return kjcVar;
    }

    @Override
    public final void E() {
        super.E();
        ov7.f(this.a).n(this, ov7.y3);
        ov7.f(this.a).n(this, ov7.B3);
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
        if (i == ov7.y3 || i == ov7.B3) {
            kjc kjcVar = this.V1;
            if (kjcVar != null) {
                kjcVar.O(true);
            }
            long j = a7b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(fi6.H(',', "StarsNeededTitle", (int) (j2 - j)));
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
            ((ex4) ms0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        if (!this.U1) {
            zu2.u(null, 2131747039, new m41(x21.a(getContext()), this.H0), 2131624224, 36);
        } else if (a7b.v(this.a, false).m().amount >= this.O1) {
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
            ov7.f(this.a).b(this, ov7.y3);
            ov7.f(this.a).b(this, ov7.B3);
        }
    }
}
