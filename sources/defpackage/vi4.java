package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class vi4 extends ej4 {
    public final wi4 F;

    public vi4(wi4 wi4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wi4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xi4 xi4Var = this.F.d;
        xi4Var.Q1.remove(tL_exportedChatlistInvite);
        xi4Var.W0();
        xi4Var.X0(true);
    }

    @Override
    public final void c() {
        q06 I = q06.I(this.F.d.c, null, this);
        I.b(2131232113, fi6.M0(2131751721, null), new Runnable(this) {
            public final vi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vi4 vi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vi4Var.d();
                        return;
                    default:
                        vi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232330, fi6.M0(2131750423, null), new Runnable(this) {
            public final vi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vi4 vi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vi4Var.d();
                        return;
                    default:
                        vi4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232118, fi6.M0(2131751493, null), new Runnable(this) {
            public final vi4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vi4 vi4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vi4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(vi4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vi4Var.d();
                        return;
                    default:
                        vi4Var.a();
                        return;
                }
            }
        }, true);
        if (fi6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
