package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gc7 implements RequestDelegate {
    public final byte a;
    public final nc7 b;

    public gc7(nc7 nc7Var, byte b) {
        this.a = b;
        this.b = nc7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nc7 nc7Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b2) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b2) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b2) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
