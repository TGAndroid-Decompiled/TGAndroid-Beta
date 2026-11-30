package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fbc implements RequestDelegate {
    public final byte a;
    public final nbc b;

    public fbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nbc nbcVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nbc nbcVar2 = nbcVar;
                        switch (b2) {
                            case 0:
                                nbcVar2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                nbcVar2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                hl.d3(new ibc(nbcVar, tL_error, (byte) 0));
                return;
            case 2:
                hl.d3(new ibc(nbcVar, tL_error, (byte) 1));
                return;
            case 3:
                hl.d3(new ibc(nbcVar, tL_error, (byte) 2));
                return;
            default:
                nbcVar.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nbc nbcVar2 = nbcVar;
                        switch (b2) {
                            case 0:
                                nbcVar2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                nbcVar2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
