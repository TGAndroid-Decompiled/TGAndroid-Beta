package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ee7 implements RequestDelegate {
    public final byte a;
    public final je7 b;

    public ee7(je7 je7Var, byte b) {
        this.a = b;
        this.b = je7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final je7 je7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b2) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b2) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b2) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                return;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                return;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
