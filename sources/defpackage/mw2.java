package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mw2 implements RequestDelegate {
    public final byte a;
    public final jx2 b;

    public mw2(jx2 jx2Var, byte b) {
        this.a = b;
        this.b = jx2Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jx2 jx2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jx2 jx2Var2 = jx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    jx2Var2.L = ((rrb) tLObject2).days;
                                    jx2Var2.K = (byte) 2;
                                } else {
                                    jx2Var2.K = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    jx2Var2.b0 = (o3c) tLObject2;
                                    jx2Var2.J = (byte) 2;
                                } else {
                                    jx2Var2.J = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    sbd sbdVar = (sbd) tLObject;
                    if (sbdVar.message.length() != 0) {
                        nm.h3(new pg2(jx2Var, sbdVar, (byte) 1));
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
                        jx2 jx2Var2 = jx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    jx2Var2.L = ((rrb) tLObject2).days;
                                    jx2Var2.K = (byte) 2;
                                } else {
                                    jx2Var2.K = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    jx2Var2.b0 = (o3c) tLObject2;
                                    jx2Var2.J = (byte) 2;
                                } else {
                                    jx2Var2.J = (byte) 0;
                                }
                                jx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
