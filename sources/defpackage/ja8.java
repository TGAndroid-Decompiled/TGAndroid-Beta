package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;
public final class ja8 implements RequestDelegate {
    public final byte a;
    public final p b;

    public ja8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p pVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b2) {
                            case 0:
                                pVar2.r0(tLObject2);
                                return;
                            default:
                                pVar2.t0(tLObject2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new pa8(pVar, tL_error, tLObject, (byte) 0));
                return;
            case 2:
                bm.f3(new p48(pVar, tL_error, (byte) 12));
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b2) {
                            case 0:
                                pVar2.r0(tLObject2);
                                return;
                            default:
                                pVar2.t0(tLObject2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
