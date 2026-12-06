package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cxb implements RequestDelegate {
    public final byte a;
    public final jyb b;

    public cxb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jyb jybVar2 = jybVar;
                        switch (b2) {
                            case 0:
                                jybVar2.a1(tLObject2);
                                return;
                            default:
                                jybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        jybVar2.Y0 = tL_wallPaper;
                                        jybVar2.g1(false);
                                        jybVar2.o1();
                                        jybVar2.W0.add(0, jybVar2.Y0);
                                        hyb hybVar = jybVar2.S0;
                                        if (hybVar != null) {
                                            hybVar.f();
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
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jyb jybVar2 = jybVar;
                        switch (b2) {
                            case 0:
                                jybVar2.a1(tLObject2);
                                return;
                            default:
                                jybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        jybVar2.Y0 = tL_wallPaper;
                                        jybVar2.g1(false);
                                        jybVar2.o1();
                                        jybVar2.W0.add(0, jybVar2.Y0);
                                        hyb hybVar = jybVar2.S0;
                                        if (hybVar != null) {
                                            hybVar.f();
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
