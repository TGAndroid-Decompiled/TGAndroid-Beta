package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r8c implements RequestDelegate {
    public final byte a;
    public final y9c b;

    public r8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        y9c y9cVar2 = y9cVar;
                        switch (b2) {
                            case 0:
                                y9cVar2.i1(tLObject2);
                                return;
                            default:
                                y9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y9cVar2.b1 = tL_wallPaper;
                                        y9cVar2.o1(false);
                                        y9cVar2.w1();
                                        y9cVar2.Z0.add(0, y9cVar2.b1);
                                        w9c w9cVar = y9cVar2.V0;
                                        if (w9cVar != null) {
                                            w9cVar.f();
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
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        y9c y9cVar2 = y9cVar;
                        switch (b2) {
                            case 0:
                                y9cVar2.i1(tLObject2);
                                return;
                            default:
                                y9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        y9cVar2.b1 = tL_wallPaper;
                                        y9cVar2.o1(false);
                                        y9cVar2.w1();
                                        y9cVar2.Z0.add(0, y9cVar2.b1);
                                        w9c w9cVar = y9cVar2.V0;
                                        if (w9cVar != null) {
                                            w9cVar.f();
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
