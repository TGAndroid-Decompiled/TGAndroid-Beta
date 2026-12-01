package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jub implements RequestDelegate {
    public final byte a;
    public final pvb b;

    public jub(pvb pvbVar, byte b) {
        this.a = b;
        this.b = pvbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pvb pvbVar2 = pvbVar;
                        switch (b2) {
                            case 0:
                                pvbVar2.Z0(tLObject2);
                                return;
                            default:
                                pvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        pvbVar2.Y0 = tL_wallPaper;
                                        pvbVar2.f1(false);
                                        pvbVar2.n1();
                                        pvbVar2.W0.add(0, pvbVar2.Y0);
                                        nvb nvbVar = pvbVar2.S0;
                                        if (nvbVar != null) {
                                            nvbVar.f();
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
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pvb pvbVar2 = pvbVar;
                        switch (b2) {
                            case 0:
                                pvbVar2.Z0(tLObject2);
                                return;
                            default:
                                pvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        pvbVar2.Y0 = tL_wallPaper;
                                        pvbVar2.f1(false);
                                        pvbVar2.n1();
                                        pvbVar2.W0.add(0, pvbVar2.Y0);
                                        nvb nvbVar = pvbVar2.S0;
                                        if (nvbVar != null) {
                                            nvbVar.f();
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
