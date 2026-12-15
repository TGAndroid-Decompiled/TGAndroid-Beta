package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qzb implements RequestDelegate {
    public final byte a;
    public final w0c b;

    public qzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w0c w0cVar = this.b;
        switch (b) {
            case 0:
                w0cVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        w0c w0cVar2 = w0cVar;
                        switch (b2) {
                            case 0:
                                w0cVar2.b1(tLObject2);
                                return;
                            default:
                                w0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        w0cVar2.Y0 = tL_wallPaper;
                                        w0cVar2.h1(false);
                                        w0cVar2.p1();
                                        w0cVar2.W0.add(0, w0cVar2.Y0);
                                        u0c u0cVar = w0cVar2.S0;
                                        if (u0cVar != null) {
                                            u0cVar.f();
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
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        w0c w0cVar2 = w0cVar;
                        switch (b2) {
                            case 0:
                                w0cVar2.b1(tLObject2);
                                return;
                            default:
                                w0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        w0cVar2.Y0 = tL_wallPaper;
                                        w0cVar2.h1(false);
                                        w0cVar2.p1();
                                        w0cVar2.W0.add(0, w0cVar2.Y0);
                                        u0c u0cVar = w0cVar2.S0;
                                        if (u0cVar != null) {
                                            u0cVar.f();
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
