package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class tj4 extends bk4 {
    public final uj4 I;

    public tj4(uj4 uj4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = uj4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        vj4 vj4Var = this.I.d;
        vj4Var.T1.remove(tL_exportedChatlistInvite);
        vj4Var.X0();
        vj4Var.Y0(true);
    }

    @Override
    public final void c() {
        g16 I = g16.I(this.I.d.c, null, this);
        I.b(2131232118, ki6.M0(2131751685, null), new Runnable(this) {
            public final tj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tj4 tj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        tj4Var.d();
                        return;
                    default:
                        tj4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232335, ki6.M0(2131750352, null), new Runnable(this) {
            public final tj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tj4 tj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        tj4Var.d();
                        return;
                    default:
                        tj4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232123, ki6.M0(2131751457, null), new Runnable(this) {
            public final tj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tj4 tj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = tj4Var.y;
                        if (str != null && nm.g(str)) {
                            new u41(tj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        tj4Var.d();
                        return;
                    default:
                        tj4Var.a();
                        return;
                }
            }
        }, true);
        if (ki6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
