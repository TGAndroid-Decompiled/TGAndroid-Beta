package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class szb implements RequestDelegate {
    public final byte a;
    public final y0c b;

    public szb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        y0c y0cVar2 = y0cVar;
                        switch (b2) {
                            case 0:
                                y0cVar2.b1(tLObject2);
                                return;
                            default:
                                y0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y0cVar2.Y0 = tL_wallPaper;
                                        y0cVar2.h1(false);
                                        y0cVar2.p1();
                                        y0cVar2.W0.add(0, y0cVar2.Y0);
                                        w0c w0cVar = y0cVar2.S0;
                                        if (w0cVar != null) {
                                            w0cVar.f();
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
                        y0c y0cVar2 = y0cVar;
                        switch (b2) {
                            case 0:
                                y0cVar2.b1(tLObject2);
                                return;
                            default:
                                y0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y0cVar2.Y0 = tL_wallPaper;
                                        y0cVar2.h1(false);
                                        y0cVar2.p1();
                                        y0cVar2.W0.add(0, y0cVar2.Y0);
                                        w0c w0cVar = y0cVar2.S0;
                                        if (w0cVar != null) {
                                            w0cVar.f();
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
