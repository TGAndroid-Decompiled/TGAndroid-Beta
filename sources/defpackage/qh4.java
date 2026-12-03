package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class qh4 extends ai4 {
    public final rh4 F;

    public qh4(rh4 rh4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = rh4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        sh4 sh4Var = this.F.d;
        sh4Var.Q1.remove(tL_exportedChatlistInvite);
        sh4Var.W0();
        sh4Var.X0(true);
    }

    @Override
    public final void c() {
        by5 I = by5.I(this.F.d.c, null, this);
        I.b(2131232111, of6.M0(2131751719, null), new Runnable(this) {
            public final qh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qh4 qh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qh4Var.d();
                        return;
                    default:
                        qh4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, of6.M0(2131750425, null), new Runnable(this) {
            public final qh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qh4 qh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qh4Var.d();
                        return;
                    default:
                        qh4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, of6.M0(2131751491, null), new Runnable(this) {
            public final qh4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qh4 qh4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qh4Var.y;
                        if (str != null && ol.g(str)) {
                            new b41(qh4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qh4Var.d();
                        return;
                    default:
                        qh4Var.a();
                        return;
                }
            }
        }, true);
        if (of6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
