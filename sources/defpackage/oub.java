package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oub implements RequestDelegate {
    public final byte a;
    public final uvb b;

    public oub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        uvb uvbVar2 = uvbVar;
                        switch (b2) {
                            case 0:
                                uvbVar2.a1(tLObject2);
                                return;
                            default:
                                uvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        uvbVar2.Y0 = tL_wallPaper;
                                        uvbVar2.g1(false);
                                        uvbVar2.o1();
                                        uvbVar2.W0.add(0, uvbVar2.Y0);
                                        svb svbVar = uvbVar2.S0;
                                        if (svbVar != null) {
                                            svbVar.f();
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
                        uvb uvbVar2 = uvbVar;
                        switch (b2) {
                            case 0:
                                uvbVar2.a1(tLObject2);
                                return;
                            default:
                                uvbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        uvbVar2.Y0 = tL_wallPaper;
                                        uvbVar2.g1(false);
                                        uvbVar2.o1();
                                        uvbVar2.W0.add(0, uvbVar2.Y0);
                                        svb svbVar = uvbVar2.S0;
                                        if (svbVar != null) {
                                            svbVar.f();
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
