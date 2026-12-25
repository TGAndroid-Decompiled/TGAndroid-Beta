package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class qn4 extends yn4 {
    public final rn4 I;

    public qn4(rn4 rn4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = rn4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        sn4 sn4Var = this.I.d;
        sn4Var.T1.remove(tL_exportedChatlistInvite);
        sn4Var.X0();
        sn4Var.Y0(true);
    }

    @Override
    public final void c() {
        d76 I = d76.I(this.I.d.c, null, this);
        I.b(2131232118, uo6.M0(2131751685, null), new Runnable(this) {
            public final qn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qn4 qn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qn4Var.d();
                        return;
                    default:
                        qn4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232335, uo6.M0(2131750352, null), new Runnable(this) {
            public final qn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qn4 qn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qn4Var.d();
                        return;
                    default:
                        qn4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232123, uo6.M0(2131751457, null), new Runnable(this) {
            public final qn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                qn4 qn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = qn4Var.y;
                        if (str != null && cn.g(str)) {
                            new b61(qn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        qn4Var.d();
                        return;
                    default:
                        qn4Var.a();
                        return;
                }
            }
        }, true);
        if (uo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
