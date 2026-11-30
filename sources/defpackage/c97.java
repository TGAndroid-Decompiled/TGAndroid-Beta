package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c97 implements RequestDelegate {
    public final byte a;
    public final i97 b;

    public c97(i97 i97Var, byte b) {
        this.a = b;
        this.b = i97Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i97 i97Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b2) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b2) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b2) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
