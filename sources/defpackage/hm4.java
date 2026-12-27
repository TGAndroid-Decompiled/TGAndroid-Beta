package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hm4 implements RequestDelegate {
    public final byte a;
    public final wm4 b;

    public hm4(wm4 wm4Var, byte b) {
        this.a = b;
        this.b = wm4Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wm4 wm4Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wm4 wm4Var2 = wm4Var;
                        switch (b2) {
                            case 0:
                                wm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    sw2.v(null, 2131750665, x51.b0(wm4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                wm4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                wm4Var.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wm4 wm4Var2 = wm4Var;
                        switch (b2) {
                            case 0:
                                wm4Var2.I = 0;
                                if (tL_error2 == null) {
                                    sw2.v(null, 2131750665, x51.b0(wm4Var2), 2131623990, 36);
                                    return;
                                }
                                return;
                            default:
                                wm4Var2.o0(tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
