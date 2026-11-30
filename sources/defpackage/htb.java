package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class htb implements RequestDelegate {
    public final byte a;
    public final nub b;

    public htb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nub nubVar2 = nubVar;
                        switch (b2) {
                            case 0:
                                nubVar2.Z0(tLObject2);
                                return;
                            default:
                                nubVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nubVar2.Y0 = tL_wallPaper;
                                        nubVar2.f1(false);
                                        nubVar2.n1();
                                        nubVar2.W0.add(0, nubVar2.Y0);
                                        lub lubVar = nubVar2.S0;
                                        if (lubVar != null) {
                                            lubVar.f();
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
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nub nubVar2 = nubVar;
                        switch (b2) {
                            case 0:
                                nubVar2.Z0(tLObject2);
                                return;
                            default:
                                nubVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nubVar2.Y0 = tL_wallPaper;
                                        nubVar2.f1(false);
                                        nubVar2.n1();
                                        nubVar2.W0.add(0, nubVar2.Y0);
                                        lub lubVar = nubVar2.S0;
                                        if (lubVar != null) {
                                            lubVar.f();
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
