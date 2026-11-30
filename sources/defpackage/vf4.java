package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_chatlists;
public final class vf4 extends eg4 {
    public final wf4 F;

    public vf4(wf4 wf4Var, Context context, int i, int i2) {
        super(context, null, i, i2);
        this.F = wf4Var;
    }

    @Override
    public final void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        xf4 xf4Var = this.F.d;
        xf4Var.U1.remove(tL_exportedChatlistInvite);
        xf4Var.c1();
        xf4Var.d1(true);
    }

    @Override
    public final void c() {
        gv5 I = gv5.I(this.F.d.c, null, this);
        I.b(2131232111, sc6.M0(2131751719, null), new Runnable(this) {
            public final vf4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vf4 vf4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vf4Var.d();
                        return;
                    default:
                        vf4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232328, sc6.M0(2131750425, null), new Runnable(this) {
            public final vf4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vf4 vf4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vf4Var.d();
                        return;
                    default:
                        vf4Var.a();
                        return;
                }
            }
        }, false);
        I.b(2131232116, sc6.M0(2131751491, null), new Runnable(this) {
            public final vf4 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                vf4 vf4Var = this.b;
                switch (b) {
                    case 0:
                        String str = vf4Var.y;
                        if (str != null && gl.g(str)) {
                            new e31(vf4Var.F.d.V1, null).k(false).j();
                            return;
                        }
                        return;
                    case 1:
                        vf4Var.d();
                        return;
                    default:
                        vf4Var.a();
                        return;
                }
            }
        }, true);
        if (sc6.a0) {
            I.i = (byte) 3;
        }
        I.c0();
    }
}
