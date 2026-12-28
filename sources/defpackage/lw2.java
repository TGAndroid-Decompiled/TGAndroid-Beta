package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lw2 implements RequestDelegate {
    public final byte a;
    public final hx2 b;

    public lw2(hx2 hx2Var, byte b) {
        this.a = b;
        this.b = hx2Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hx2 hx2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx2 hx2Var2 = hx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    hx2Var2.L = ((kpb) tLObject2).days;
                                    hx2Var2.K = (byte) 2;
                                } else {
                                    hx2Var2.K = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    hx2Var2.b0 = (x0c) tLObject2;
                                    hx2Var2.J = (byte) 2;
                                } else {
                                    hx2Var2.J = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    y8d y8dVar = (y8d) tLObject;
                    if (y8dVar.message.length() != 0) {
                        nm.h3(new og2(hx2Var, y8dVar, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx2 hx2Var2 = hx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    hx2Var2.L = ((kpb) tLObject2).days;
                                    hx2Var2.K = (byte) 2;
                                } else {
                                    hx2Var2.K = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    hx2Var2.b0 = (x0c) tLObject2;
                                    hx2Var2.J = (byte) 2;
                                } else {
                                    hx2Var2.J = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
