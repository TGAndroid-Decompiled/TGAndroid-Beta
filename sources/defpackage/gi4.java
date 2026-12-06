package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class gi4 extends pi4 {
    public final hi4 F;

    public gi4(hi4 hi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = hi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ii4 ii4Var = this.F.d;
        ii4Var.Q1.remove(tL_exportedChatlistInvite);
        ii4Var.W0();
        ii4Var.X0(true);
    }

    @Override
    public final void c() {
        sy5 I = sy5.I(this.F.d.c, null, this);
        I.b(2131232111, fg6.M0(2131751720, null), new Runnable(this) {
            public final gi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gi4 gi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        gi4Var.d();
                        return;
                    default:
                        gi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, fg6.M0(2131750426, null), new Runnable(this) {
            public final gi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gi4 gi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        gi4Var.d();
                        return;
                    default:
                        gi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, fg6.M0(2131751492, null), new Runnable(this) {
            public final gi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                gi4 gi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = gi4Var.y;
                        if (str != null && ul.g(str)) {
                            new h41(gi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        gi4Var.d();
                        return;
                    default:
                        gi4Var.a();
                        return;
                }
            }
        }, true);
        if (fg6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
