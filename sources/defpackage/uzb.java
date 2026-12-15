package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uzb implements RequestDelegate {
    public final byte a;
    public final a1c b;

    public uzb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        a1c a1cVar2 = a1cVar;
                        switch (b2) {
                            case 0:
                                a1cVar2.b1(tLObject2);
                                return;
                            default:
                                a1cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        a1cVar2.Y0 = tL_wallPaper;
                                        a1cVar2.h1(false);
                                        a1cVar2.p1();
                                        a1cVar2.W0.add(0, a1cVar2.Y0);
                                        y0c y0cVar = a1cVar2.S0;
                                        if (y0cVar != null) {
                                            y0cVar.f();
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
                        a1c a1cVar2 = a1cVar;
                        switch (b2) {
                            case 0:
                                a1cVar2.b1(tLObject2);
                                return;
                            default:
                                a1cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        a1cVar2.Y0 = tL_wallPaper;
                                        a1cVar2.h1(false);
                                        a1cVar2.p1();
                                        a1cVar2.W0.add(0, a1cVar2.Y0);
                                        y0c y0cVar = a1cVar2.S0;
                                        if (y0cVar != null) {
                                            y0cVar.f();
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
