package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aac implements RequestDelegate {
    public final byte a;
    public final hbc b;

    public aac(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hbc hbcVar = this.b;
        switch (b) {
            case 0:
                hbcVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        hbc hbcVar2 = hbcVar;
                        switch (b2) {
                            case 0:
                                hbcVar2.i1(tLObject2);
                                return;
                            default:
                                hbcVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        hbcVar2.b1 = tL_wallPaper;
                                        hbcVar2.o1(false);
                                        hbcVar2.w1();
                                        hbcVar2.Z0.add(0, hbcVar2.b1);
                                        fbc fbcVar = hbcVar2.V0;
                                        if (fbcVar != null) {
                                            fbcVar.f();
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
                        hbc hbcVar2 = hbcVar;
                        switch (b2) {
                            case 0:
                                hbcVar2.i1(tLObject2);
                                return;
                            default:
                                hbcVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        hbcVar2.b1 = tL_wallPaper;
                                        hbcVar2.o1(false);
                                        hbcVar2.w1();
                                        hbcVar2.Z0.add(0, hbcVar2.b1);
                                        fbc fbcVar = hbcVar2.V0;
                                        if (fbcVar != null) {
                                            fbcVar.f();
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
