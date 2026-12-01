package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class vg4 extends fh4 {
    public final wg4 F;

    public vg4(wg4 wg4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wg4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xg4 xg4Var = this.F.d;
        xg4Var.Q1.remove(tL_exportedChatlistInvite);
        xg4Var.W0();
        xg4Var.X0(true);
    }

    @Override
    public final void c() {
        hx5 I = hx5.I(this.F.d.c, null, this);
        I.b(2131232111, ue6.M0(2131751719, null), new Runnable(this) {
            public final vg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vg4 vg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vg4Var.d();
                        return;
                    default:
                        vg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, ue6.M0(2131750425, null), new Runnable(this) {
            public final vg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vg4 vg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vg4Var.d();
                        return;
                    default:
                        vg4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, ue6.M0(2131751491, null), new Runnable(this) {
            public final vg4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vg4 vg4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vg4Var.y;
                        if (str != null && gl.g(str)) {
                            new p31(vg4Var.F.d.R1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vg4Var.d();
                        return;
                    default:
                        vg4Var.a();
                        return;
                }
            }
        }, true);
        if (ue6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
