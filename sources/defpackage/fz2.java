package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fz2 implements RequestDelegate {
    public final byte a;
    public final b03 b;

    public fz2(b03 b03Var, byte b) {
        this.a = b;
        this.b = b03Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final b03 b03Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        b03 b03Var2 = b03Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    b03Var2.L = ((i1c) tLObject2).days;
                                    b03Var2.K = (byte) 2;
                                } else {
                                    b03Var2.K = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    b03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    b03Var2.J = (byte) 2;
                                } else {
                                    b03Var2.J = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    ekc ekcVar = (ekc) tLObject;
                    if (ekcVar.message.length() != 0) {
                        an.h3(new aj2(b03Var, ekcVar, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        b03 b03Var2 = b03Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    b03Var2.L = ((i1c) tLObject2).days;
                                    b03Var2.K = (byte) 2;
                                } else {
                                    b03Var2.K = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    b03Var2.b0 = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    b03Var2.J = (byte) 2;
                                } else {
                                    b03Var2.J = (byte) 0;
                                }
                                b03Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
