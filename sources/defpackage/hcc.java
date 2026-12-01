package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hcc implements RequestDelegate {
    public final byte a;
    public final pcc b;

    public hcc(pcc pccVar, byte b) {
        this.a = b;
        this.b = pccVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pcc pccVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pcc pccVar2 = pccVar;
                        switch (b2) {
                            case 0:
                                pccVar2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                pccVar2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new kcc(pccVar, tL_error, (byte) 0));
                return;
            case 2:
                gl.d3(new kcc(pccVar, tL_error, (byte) 1));
                return;
            case 3:
                gl.d3(new kcc(pccVar, tL_error, (byte) 2));
                return;
            default:
                pccVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pcc pccVar2 = pccVar;
                        switch (b2) {
                            case 0:
                                pccVar2.o0(tLObject2, tL_error2);
                                return;
                            default:
                                pccVar2.p0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
