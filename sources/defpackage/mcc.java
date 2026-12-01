package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mcc implements RequestDelegate {
    public final byte a;
    public final ucc b;

    public mcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ucc uccVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ucc uccVar2 = uccVar;
                        switch (b2) {
                            case 0:
                                uccVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                uccVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new pcc(uccVar, tL_error, (byte) 0));
                return;
            case 2:
                gl.d3(new pcc(uccVar, tL_error, (byte) 1));
                return;
            case 3:
                gl.d3(new pcc(uccVar, tL_error, (byte) 2));
                return;
            default:
                uccVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ucc uccVar2 = uccVar;
                        switch (b2) {
                            case 0:
                                uccVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                uccVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
