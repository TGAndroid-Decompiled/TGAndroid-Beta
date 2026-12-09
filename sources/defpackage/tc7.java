package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tc7 implements RequestDelegate {
    public final byte a;
    public final zc7 b;

    public tc7(zc7 zc7Var, byte b) {
        this.a = b;
        this.b = zc7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zc7 zc7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b2) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b2) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b2) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
