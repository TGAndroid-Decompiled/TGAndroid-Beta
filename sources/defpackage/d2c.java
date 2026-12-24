package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d2c implements RequestDelegate {
    public final byte a;
    public final k3c b;

    public d2c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final k3c k3cVar = this.b;
        switch (b) {
            case 0:
                k3cVar.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        k3c k3cVar2 = k3cVar;
                        switch (b2) {
                            case 0:
                                k3cVar2.b1(tLObject2);
                                return;
                            default:
                                k3cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        k3cVar2.Y0 = tL_wallPaper;
                                        k3cVar2.h1(false);
                                        k3cVar2.p1();
                                        k3cVar2.W0.add(0, k3cVar2.Y0);
                                        i3c i3cVar = k3cVar2.S0;
                                        if (i3cVar != null) {
                                            i3cVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        k3c k3cVar2 = k3cVar;
                        switch (b2) {
                            case 0:
                                k3cVar2.b1(tLObject2);
                                return;
                            default:
                                k3cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        k3cVar2.Y0 = tL_wallPaper;
                                        k3cVar2.h1(false);
                                        k3cVar2.p1();
                                        k3cVar2.W0.add(0, k3cVar2.Y0);
                                        i3c i3cVar = k3cVar2.S0;
                                        if (i3cVar != null) {
                                            i3cVar.f();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
