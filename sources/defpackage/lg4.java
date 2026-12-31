package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class lg4 implements RequestDelegate {
    public final byte a;
    public final zg4 b;

    public lg4(zg4 zg4Var, byte b) {
        this.a = b;
        this.b = zg4Var;
    }

    @Override
    public final void run(TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final zg4 zg4Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jxb jxbVar2 = jxbVar;
                        zg4 zg4Var2 = zg4Var;
                        switch (b2) {
                            case 0:
                                zg4Var2.I = 0;
                                if (jxbVar2 == null) {
                                    os2.v(null, 2131750665, j41.b0(zg4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                zg4Var2.n0(jxbVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                zg4Var.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        jxb jxbVar2 = jxbVar;
                        zg4 zg4Var2 = zg4Var;
                        switch (b2) {
                            case 0:
                                zg4Var2.I = 0;
                                if (jxbVar2 == null) {
                                    os2.v(null, 2131750665, j41.b0(zg4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                zg4Var2.n0(jxbVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
