package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fd7 implements RequestDelegate {
    public final byte a;
    public final md7 b;

    public fd7(md7 md7Var, byte b) {
        this.a = b;
        this.b = md7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final md7 md7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        md7 md7Var2 = md7Var;
                        switch (b2) {
                            case 0:
                                md7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                md7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                md7Var2.g0(tLObject2, tL_error2);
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
                        md7 md7Var2 = md7Var;
                        switch (b2) {
                            case 0:
                                md7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                md7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                md7Var2.g0(tLObject2, tL_error2);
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
                        md7 md7Var2 = md7Var;
                        switch (b2) {
                            case 0:
                                md7Var2.h0(tLObject2, tL_error2);
                                return;
                            case 1:
                                md7Var2.f0(tLObject2, tL_error2);
                                return;
                            default:
                                md7Var2.g0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
