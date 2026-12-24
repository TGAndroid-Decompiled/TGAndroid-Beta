package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ie7 implements RequestDelegate {
    public final byte a;
    public final pe7 b;

    public ie7(pe7 pe7Var, byte b) {
        this.a = b;
        this.b = pe7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pe7 pe7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b2) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b2) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b2) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
