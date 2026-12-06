package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dfc implements RequestDelegate {
    public final byte a;
    public final lfc b;

    public dfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final lfc lfcVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lfc lfcVar2 = lfcVar;
                        switch (b2) {
                            case 0:
                                lfcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                lfcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ul.e3(new gfc(lfcVar, tL_error, (byte) 0));
                return;
            case 2:
                ul.e3(new gfc(lfcVar, tL_error, (byte) 1));
                return;
            case 3:
                ul.e3(new gfc(lfcVar, tL_error, (byte) 2));
                return;
            default:
                lfcVar.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lfc lfcVar2 = lfcVar;
                        switch (b2) {
                            case 0:
                                lfcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                lfcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
