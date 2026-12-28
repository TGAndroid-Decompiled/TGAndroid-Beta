package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oi4 implements RequestDelegate {
    public final byte a;
    public final ej4 b;

    public oi4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej4 ej4Var2 = ej4Var;
                        switch (b2) {
                            case 0:
                                ej4Var2.I = 0;
                                if (tL_error2 == null) {
                                    du2.v(null, 2131750665, u41.b0(ej4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ej4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ej4Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej4 ej4Var2 = ej4Var;
                        switch (b2) {
                            case 0:
                                ej4Var2.I = 0;
                                if (tL_error2 == null) {
                                    du2.v(null, 2131750665, u41.b0(ej4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                ej4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
