package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class rh4 extends bi4 {
    public final sh4 F;

    public rh4(sh4 sh4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = sh4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        th4 th4Var = this.F.d;
        th4Var.Q1.remove(tL_exportedChatlistInvite);
        th4Var.W0();
        th4Var.X0(true);
    }

    @Override
    public final void c() {
        dy5 I = dy5.I(this.F.d.c, null, this);
        I.b(2131232111, qf6.M0(2131751719, null), new Runnable(this) {
            public final rh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rh4 rh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(rh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        rh4Var.d();
                        return;
                    default:
                        rh4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, qf6.M0(2131750425, null), new Runnable(this) {
            public final rh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rh4 rh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(rh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        rh4Var.d();
                        return;
                    default:
                        rh4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, qf6.M0(2131751491, null), new Runnable(this) {
            public final rh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                rh4 rh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = rh4Var.y;
                        if (str != null && pl.g(str)) {
                            new c41(rh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        rh4Var.d();
                        return;
                    default:
                        rh4Var.a();
                        return;
                }
            }
        }, true);
        if (qf6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
