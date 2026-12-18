package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gqc implements RequestDelegate {
    public final byte a;
    public final mqc b;

    public gqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mqc mqcVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mqc mqcVar2 = mqcVar;
                        switch (b2) {
                            case 0:
                                mqcVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                mqcVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new iqc(mqcVar, tL_error, (byte) 1));
                return;
            case 2:
                cm.f3(new iqc(mqcVar, tL_error, (byte) 0));
                return;
            case 3:
                cm.f3(new iqc(mqcVar, tL_error, (byte) 3));
                return;
            default:
                mqcVar.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mqc mqcVar2 = mqcVar;
                        switch (b2) {
                            case 0:
                                mqcVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                mqcVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
