package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qb implements RequestDelegate {
    public final byte a;
    public final cc b;
    public final pd c;

    public qb(cc ccVar, pd pdVar, byte b) {
        this.a = b;
        this.b = ccVar;
        this.c = pdVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cc ccVar = this.b;
                ccVar.getClass();
                final pd pdVar = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pd pdVar2 = pdVar;
                        cc ccVar2 = ccVar;
                        switch (b) {
                            case 0:
                                ccVar2.F0(pdVar2, tLObject2, tL_error2);
                                return;
                            default:
                                ccVar2.I0(pdVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final cc ccVar2 = this.b;
                final pd pdVar2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pd pdVar22 = pdVar2;
                        cc ccVar22 = ccVar2;
                        switch (b) {
                            case 0:
                                ccVar22.F0(pdVar22, tLObject2, tL_error2);
                                return;
                            default:
                                ccVar22.I0(pdVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
