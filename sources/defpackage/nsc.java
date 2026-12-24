package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nsc implements RequestDelegate {
    public final byte a;
    public final usc b;

    public nsc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final usc uscVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        usc uscVar2 = uscVar;
                        switch (b2) {
                            case 0:
                                uscVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                uscVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new psc(uscVar, tL_error, (byte) 1));
                return;
            case 2:
                cn.g3(new psc(uscVar, tL_error, (byte) 0));
                return;
            case 3:
                cn.g3(new psc(uscVar, tL_error, (byte) 3));
                return;
            default:
                uscVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        usc uscVar2 = uscVar;
                        switch (b2) {
                            case 0:
                                uscVar2.q0(tLObject2, tL_error2);
                                return;
                            default:
                                uscVar2.r0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
