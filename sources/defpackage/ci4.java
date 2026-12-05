package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ci4 extends li4 {
    public final di4 F;

    public ci4(di4 di4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = di4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ei4 ei4Var = this.F.d;
        ei4Var.Q1.remove(tL_exportedChatlistInvite);
        ei4Var.W0();
        ei4Var.X0(true);
    }

    @Override
    public final void c() {
        ny5 I = ny5.I(this.F.d.c, null, this);
        I.b(2131232111, ag6.M0(2131751719, null), new Runnable(this) {
            public final ci4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ci4 ci4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ci4Var.d();
                        return;
                    default:
                        ci4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, ag6.M0(2131750425, null), new Runnable(this) {
            public final ci4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ci4 ci4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ci4Var.d();
                        return;
                    default:
                        ci4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, ag6.M0(2131751491, null), new Runnable(this) {
            public final ci4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ci4 ci4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ci4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(ci4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ci4Var.d();
                        return;
                    default:
                        ci4Var.a();
                        return;
                }
            }
        }, true);
        if (ag6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
