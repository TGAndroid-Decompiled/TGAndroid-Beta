package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nb7 implements RequestDelegate {
    public final byte a;
    public final tb7 b;

    public nb7(tb7 tb7Var, byte b) {
        this.a = b;
        this.b = tb7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tb7 tb7Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b2) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b2) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tb7 tb7Var2 = tb7Var;
                        switch (b2) {
                            case 0:
                                tb7Var2.g0(tLObject2, tL_error2);
                                return;
                            case 1:
                                tb7Var2.e0(tLObject2, tL_error2);
                                return;
                            default:
                                tb7Var2.f0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
