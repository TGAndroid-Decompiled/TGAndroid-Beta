package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class nm4 extends vm4 {
    public final om4 I;

    public nm4(om4 om4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.I = om4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        pm4 pm4Var = this.I.d;
        pm4Var.T1.remove(tL_exportedChatlistInvite);
        pm4Var.W0();
        pm4Var.X0(true);
    }

    @Override
    public final void c() {
        y56 I = y56.I(this.I.d.c, null, this);
        I.b(2131232117, on6.M0(2131751721, null), new Runnable(this) {
            public final nm4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nm4 nm4Var = this.b;
                switch (b) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        nm4Var.d();
                        return;
                    default:
                        nm4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232334, on6.M0(2131750399, null), new Runnable(this) {
            public final nm4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nm4 nm4Var = this.b;
                switch (b) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        nm4Var.d();
                        return;
                    default:
                        nm4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232122, on6.M0(2131751493, null), new Runnable(this) {
            public final nm4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                nm4 nm4Var = this.b;
                switch (b) {
                    case 0:
                        String str = nm4Var.y;
                        if (str != null && cm.g(str)) {
                            new d51(nm4Var.I.d.U1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        nm4Var.d();
                        return;
                    default:
                        nm4Var.a();
                        return;
                }
            }
        }, true);
        if (on6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
