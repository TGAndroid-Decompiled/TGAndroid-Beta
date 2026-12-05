package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hb7 implements RequestDelegate {
    public final byte a;
    public final nb7 b;

    public hb7(nb7 nb7Var, byte b) {
        this.a = b;
        this.b = nb7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nb7 nb7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nb7 nb7Var2 = nb7Var;
                        switch (b2) {
                            case 0:
                                nb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                nb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nb7 nb7Var2 = nb7Var;
                        switch (b2) {
                            case 0:
                                nb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                nb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nb7 nb7Var2 = nb7Var;
                        switch (b2) {
                            case 0:
                                nb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                nb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                nb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
