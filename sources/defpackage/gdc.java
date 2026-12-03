package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gdc implements RequestDelegate {
    public final byte a;
    public final odc b;

    public gdc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final odc odcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        odc odcVar2 = odcVar;
                        switch (b2) {
                            case 0:
                                odcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                odcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new jdc(odcVar, tL_error, (byte) 0));
                return;
            case 2:
                ol.d3(new jdc(odcVar, tL_error, (byte) 1));
                return;
            case 3:
                ol.d3(new jdc(odcVar, tL_error, (byte) 2));
                return;
            default:
                odcVar.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        odc odcVar2 = odcVar;
                        switch (b2) {
                            case 0:
                                odcVar2.p0(tLObject2, tL_error2);
                                return;
                            default:
                                odcVar2.q0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
