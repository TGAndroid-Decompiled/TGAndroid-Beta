package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ii4 extends si4 {
    public final ji4 F;

    public ii4(ji4 ji4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = ji4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ki4 ki4Var = this.F.d;
        ki4Var.Q1.remove(tL_exportedChatlistInvite);
        ki4Var.W0();
        ki4Var.X0(true);
    }

    @Override
    public final void c() {
        uz5 I = uz5.I(this.F.d.c, null, this);
        I.b(2131232113, jh6.M0(2131751721, null), new Runnable(this) {
            public final ii4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ii4 ii4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ii4Var.d();
                        return;
                    default:
                        ii4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232330, jh6.M0(2131750427, null), new Runnable(this) {
            public final ii4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ii4 ii4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ii4Var.d();
                        return;
                    default:
                        ii4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232118, jh6.M0(2131751493, null), new Runnable(this) {
            public final ii4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ii4 ii4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ii4Var.y;
                        if (str != null && am.g(str)) {
                            new m41(ii4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ii4Var.d();
                        return;
                    default:
                        ii4Var.a();
                        return;
                }
            }
        }, true);
        if (jh6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
