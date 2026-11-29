package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class cg4 extends lg4 {
    public final dg4 F;

    public cg4(dg4 dg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = dg4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        eg4 eg4Var = this.F.d;
        eg4Var.U1.remove(tL_exportedChatlistInvite);
        eg4Var.c1();
        eg4Var.d1(true);
    }

    @Override
    public final void c() {
        bw5 G = bw5.G(this.F.d.c, null, this);
        G.b(2131232109, nd6.M0(2131751695, null), new Runnable(this) {
            public final cg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cg4 cg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        cg4Var.d();
                        return;
                    default:
                        cg4Var.a();
                        return;
                }
            }
        }, false);
        G.b(2131232326, nd6.M0(2131750401, null), new Runnable(this) {
            public final cg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cg4 cg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        cg4Var.d();
                        return;
                    default:
                        cg4Var.a();
                        return;
                }
            }
        }, false);
        G.b(2131232114, nd6.M0(2131751467, null), new Runnable(this) {
            public final cg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                cg4 cg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = cg4Var.y;
                        if (str != null && hm.g(str)) {
                            new d41(cg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        cg4Var.d();
                        return;
                    default:
                        cg4Var.a();
                        return;
                }
            }
        }, true);
        if (nd6.a0) {
            G.i = (byte) 3;
        }
        G.a0();
    }
}
