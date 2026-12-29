package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pi4 implements RequestDelegate {
    public final byte a;
    public final fj4 b;

    public pi4(fj4 fj4Var, byte b) {
        this.a = b;
        this.b = fj4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fj4 fj4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fj4 fj4Var2 = fj4Var;
                        switch (b2) {
                            case 0:
                                fj4Var2.I = 0;
                                if (tL_error2 == null) {
                                    eu2.v(null, 2131750665, v41.b0(fj4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                fj4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                fj4Var.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fj4 fj4Var2 = fj4Var;
                        switch (b2) {
                            case 0:
                                fj4Var2.I = 0;
                                if (tL_error2 == null) {
                                    eu2.v(null, 2131750665, v41.b0(fj4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                fj4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
