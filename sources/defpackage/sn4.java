package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class sn4 extends ao4 {
    public final tn4 I;

    public sn4(tn4 tn4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = tn4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        un4 un4Var = this.I.d;
        un4Var.T1.remove(tL_exportedChatlistInvite);
        un4Var.X0();
        un4Var.Y0(true);
    }

    @Override
    public final void c() {
        g76 I = g76.I(this.I.d.c, null, this);
        I.b(2131232118, xo6.M0(2131751685, null), new Runnable(this) {
            public final sn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sn4 sn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        sn4Var.d();
                        return;
                    default:
                        sn4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232335, xo6.M0(2131750353, null), new Runnable(this) {
            public final sn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sn4 sn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        sn4Var.d();
                        return;
                    default:
                        sn4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232123, xo6.M0(2131751457, null), new Runnable(this) {
            public final sn4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                sn4 sn4Var = this.b;
                switch (b) {
                    case 0:
                        String str = sn4Var.y;
                        if (str != null && cn.g(str)) {
                            new d61(sn4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        sn4Var.d();
                        return;
                    default:
                        sn4Var.a();
                        return;
                }
            }
        }, true);
        if (xo6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
