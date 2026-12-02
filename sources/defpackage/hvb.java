package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hvb implements RequestDelegate {
    public final byte a;
    public final nwb b;

    public hvb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nwb nwbVar2 = nwbVar;
                        switch (b2) {
                            case 0:
                                nwbVar2.a1(tLObject2);
                                return;
                            default:
                                nwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nwbVar2.Y0 = tL_wallPaper;
                                        nwbVar2.g1(false);
                                        nwbVar2.o1();
                                        nwbVar2.W0.add(0, nwbVar2.Y0);
                                        lwb lwbVar = nwbVar2.S0;
                                        if (lwbVar != null) {
                                            lwbVar.f();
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
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nwb nwbVar2 = nwbVar;
                        switch (b2) {
                            case 0:
                                nwbVar2.a1(tLObject2);
                                return;
                            default:
                                nwbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        nwbVar2.Y0 = tL_wallPaper;
                                        nwbVar2.g1(false);
                                        nwbVar2.o1();
                                        nwbVar2.W0.add(0, nwbVar2.Y0);
                                        lwb lwbVar = nwbVar2.S0;
                                        if (lwbVar != null) {
                                            lwbVar.f();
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
