package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class bg4 extends kg4 {
    public final cg4 F;

    public bg4(cg4 cg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = cg4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        dg4 dg4Var = this.F.d;
        dg4Var.U1.remove(tL_exportedChatlistInvite);
        dg4Var.c1();
        dg4Var.d1(true);
    }

    @Override
    public final void c() {
        jw5 I = jw5.I(this.F.d.c, null, this);
        I.b(2131232111, xd6.M0(2131751719, null), new Runnable(this) {
            public final bg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                bg4 bg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        bg4Var.d();
                        return;
                    default:
                        bg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, xd6.M0(2131750425, null), new Runnable(this) {
            public final bg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                bg4 bg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        bg4Var.d();
                        return;
                    default:
                        bg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, xd6.M0(2131751491, null), new Runnable(this) {
            public final bg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                bg4 bg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = bg4Var.y;
                        if (str != null && hl.g(str)) {
                            new e31(bg4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        bg4Var.d();
                        return;
                    default:
                        bg4Var.a();
                        return;
                }
            }
        }, true);
        if (xd6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
