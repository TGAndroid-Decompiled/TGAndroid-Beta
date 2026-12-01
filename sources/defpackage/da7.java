package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class da7 implements RequestDelegate {
    public final byte a;
    public final ja7 b;

    public da7(ja7 ja7Var, byte b) {
        this.a = b;
        this.b = ja7Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ja7 ja7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b2) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b2) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b2) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                return;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                return;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
