package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ki4 extends ti4 {
    public final li4 F;

    public ki4(li4 li4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = li4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        mi4 mi4Var = this.F.d;
        mi4Var.Q1.remove(tL_exportedChatlistInvite);
        mi4Var.W0();
        mi4Var.X0(true);
    }

    @Override
    public final void c() {
        wz5 I = wz5.I(this.F.d.c, null, this);
        I.b(2131232113, kh6.M0(2131751720, null), new Runnable(this) {
            public final ki4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ki4 ki4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ki4Var.d();
                        return;
                    default:
                        ki4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232330, kh6.M0(2131750426, null), new Runnable(this) {
            public final ki4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ki4 ki4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ki4Var.d();
                        return;
                    default:
                        ki4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232118, kh6.M0(2131751492, null), new Runnable(this) {
            public final ki4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ki4 ki4Var = this.b;
                switch (b) {
                    case 0:
                        String str = ki4Var.y;
                        if (str != null && bm.g(str)) {
                            new m41(ki4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        ki4Var.d();
                        return;
                    default:
                        ki4Var.a();
                        return;
                }
            }
        }, true);
        if (kh6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
