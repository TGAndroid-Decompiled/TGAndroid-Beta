package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u87 implements RequestDelegate {
    public final byte a;
    public final a97 b;

    public u87(a97 a97Var, byte b) {
        this.a = b;
        this.b = a97Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a97 a97Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b2) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b2) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b2) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
