package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jzb implements RequestDelegate {
    public final byte a;
    public final p0c b;

    public jzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p0c p0cVar = this.b;
        switch (b) {
            case 0:
                p0cVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        p0c p0cVar2 = p0cVar;
                        switch (b2) {
                            case 0:
                                p0cVar2.b1(tLObject2);
                                return;
                            default:
                                p0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        p0cVar2.Y0 = tL_wallPaper;
                                        p0cVar2.h1(false);
                                        p0cVar2.p1();
                                        p0cVar2.W0.add(0, p0cVar2.Y0);
                                        n0c n0cVar = p0cVar2.S0;
                                        if (n0cVar != null) {
                                            n0cVar.f();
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
                        p0c p0cVar2 = p0cVar;
                        switch (b2) {
                            case 0:
                                p0cVar2.b1(tLObject2);
                                return;
                            default:
                                p0cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        p0cVar2.Y0 = tL_wallPaper;
                                        p0cVar2.h1(false);
                                        p0cVar2.p1();
                                        p0cVar2.W0.add(0, p0cVar2.Y0);
                                        n0c n0cVar = p0cVar2.S0;
                                        if (n0cVar != null) {
                                            n0cVar.f();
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
