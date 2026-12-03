package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hdc implements RequestDelegate {
    public final byte a;
    public final pdc b;

    public hdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pdc pdcVar2 = pdcVar;
                        switch (b2) {
                            case 0:
                                pdcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                pdcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new kdc(pdcVar, tL_error, (byte) 0));
                return;
            case 2:
                pl.e3(new kdc(pdcVar, tL_error, (byte) 1));
                return;
            case 3:
                pl.e3(new kdc(pdcVar, tL_error, (byte) 2));
                return;
            default:
                pdcVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pdc pdcVar2 = pdcVar;
                        switch (b2) {
                            case 0:
                                pdcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                pdcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
