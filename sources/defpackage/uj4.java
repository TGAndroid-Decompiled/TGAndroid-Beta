package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class uj4 extends ck4 {
    public final vj4 I;

    public uj4(vj4 vj4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = vj4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        wj4 wj4Var = this.I.d;
        wj4Var.T1.remove(tL_exportedChatlistInvite);
        wj4Var.X0();
        wj4Var.Y0(true);
    }

    @Override
    public final void c() {
        h16 I = h16.I(this.I.d.c, null, this);
        I.b(2131232118, fj6.M0(2131751685, null), new Runnable(this) {
            public final uj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                uj4 uj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        uj4Var.d();
                        return;
                    default:
                        uj4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232335, fj6.M0(2131750352, null), new Runnable(this) {
            public final uj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                uj4 uj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        uj4Var.d();
                        return;
                    default:
                        uj4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232123, fj6.M0(2131751457, null), new Runnable(this) {
            public final uj4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                uj4 uj4Var = this.b;
                switch (b) {
                    case 0:
                        String str = uj4Var.y;
                        if (str != null && nm.g(str)) {
                            new v41(uj4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        uj4Var.d();
                        return;
                    default:
                        uj4Var.a();
                        return;
                }
            }
        }, true);
        if (fj6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
