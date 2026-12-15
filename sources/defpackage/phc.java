package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class phc implements RequestDelegate {
    public final byte a;
    public final vhc b;

    public phc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vhc vhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vhc vhcVar2 = vhcVar;
                        switch (b2) {
                            case 0:
                                vhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                vhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new rhc(vhcVar, tL_error, (byte) 1));
                return;
            case 2:
                bm.f3(new rhc(vhcVar, tL_error, (byte) 0));
                return;
            case 3:
                bm.f3(new rhc(vhcVar, tL_error, (byte) 3));
                return;
            default:
                vhcVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vhc vhcVar2 = vhcVar;
                        switch (b2) {
                            case 0:
                                vhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                vhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
