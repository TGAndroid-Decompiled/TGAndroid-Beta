package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class msb implements RequestDelegate {
    public final byte a;
    public final stb b;

    public msb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        stb stbVar2 = stbVar;
                        switch (b2) {
                            case 0:
                                stbVar2.a1(tLObject2);
                                return;
                            default:
                                stbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        stbVar2.Y0 = tL_wallPaper;
                                        stbVar2.g1(false);
                                        stbVar2.o1();
                                        stbVar2.W0.add(0, stbVar2.Y0);
                                        qtb qtbVar = stbVar2.S0;
                                        if (qtbVar != null) {
                                            qtbVar.f();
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
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        stb stbVar2 = stbVar;
                        switch (b2) {
                            case 0:
                                stbVar2.a1(tLObject2);
                                return;
                            default:
                                stbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        stbVar2.Y0 = tL_wallPaper;
                                        stbVar2.g1(false);
                                        stbVar2.o1();
                                        stbVar2.W0.add(0, stbVar2.Y0);
                                        qtb qtbVar = stbVar2.S0;
                                        if (qtbVar != null) {
                                            qtbVar.f();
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
