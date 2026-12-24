package defpackage;

import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uab extends sz0 implements tw7 {
    public final long O1;
    public final is0 P1;
    public final FrameLayout Q1;
    public final on4 R1;
    public Runnable S1;
    public final TLRPC.InputPeer T1;
    public final boolean U1;
    public jmc V1;
    public boolean W1;

    public uab(android.content.Context r17, defpackage.k0c r18, long r19, int r21, java.lang.String r22, java.lang.Runnable r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uab.<init>(android.content.Context, k0c, long, int, java.lang.String, java.lang.Runnable, long):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new ys8(this, (byte) 28), this.H0);
        this.V1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final void E() {
        super.E();
        xw7.f(this.a).n(this, xw7.B3);
        xw7.f(this.a).n(this, xw7.E3);
    }

    @Override
    public final CharSequence F0() {
        is0 is0Var = this.P1;
        if (is0Var == null) {
            return null;
        }
        return ((TextView) is0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == xw7.B3 || i == xw7.E3) {
            jmc jmcVar = this.V1;
            if (jmcVar != null) {
                jmcVar.O(true);
            }
            long j = a9b.v(this.a, false).m().amount;
            long j2 = this.O1;
            ((TextView) this.P1.b).setText(wi6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            oz0 oz0Var = this.k1;
            if (oz0Var != null) {
                oz0Var.setTitle(F0());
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
        is0 is0Var = this.P1;
        if (is0Var != null) {
            ((ox4) is0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ps1 ps1Var;
        if (!this.U1) {
            xu2.u(null, 2131746990, new j41(u21.a(getContext()), this.H0), 2131624225, 36);
        } else if (a9b.v(this.a, false).m().amount >= this.O1) {
            Runnable runnable = this.S1;
            if (runnable != null) {
                runnable.run();
                this.S1 = null;
            }
        } else {
            e R = LaunchActivity.R();
            if (R instanceof zv1) {
                zv1 zv1Var = (zv1) R;
                if (zv1Var.V7() && (ps1Var = zv1Var.b0) != null) {
                    ps1Var.V();
                }
            }
            super.show();
            xw7.f(this.a).b(this, xw7.B3);
            xw7.f(this.a).b(this, xw7.E3);
        }
    }
}
