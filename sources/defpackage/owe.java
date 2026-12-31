package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class owe implements RequestDelegate {
    public final byte a;
    public final kxe b;

    public owe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kxe kxeVar2 = kxeVar;
                        switch (b2) {
                            case 0:
                                kxeVar2.i1(tLObject2);
                                return;
                            default:
                                kxeVar2.getClass();
                                if (tLObject2 instanceof mbd) {
                                    mbd mbdVar = (mbd) tLObject2;
                                    if (mbdVar.pattern) {
                                        kxeVar2.b1 = mbdVar;
                                        kxeVar2.o1(false);
                                        kxeVar2.x1();
                                        kxeVar2.Z0.add(0, kxeVar2.b1);
                                        ixe ixeVar = kxeVar2.V0;
                                        if (ixeVar != null) {
                                            ixeVar.f();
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
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kxe kxeVar2 = kxeVar;
                        switch (b2) {
                            case 0:
                                kxeVar2.i1(tLObject2);
                                return;
                            default:
                                kxeVar2.getClass();
                                if (tLObject2 instanceof mbd) {
                                    mbd mbdVar = (mbd) tLObject2;
                                    if (mbdVar.pattern) {
                                        kxeVar2.b1 = mbdVar;
                                        kxeVar2.o1(false);
                                        kxeVar2.x1();
                                        kxeVar2.Z0.add(0, kxeVar2.b1);
                                        ixe ixeVar = kxeVar2.V0;
                                        if (ixeVar != null) {
                                            ixeVar.f();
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
