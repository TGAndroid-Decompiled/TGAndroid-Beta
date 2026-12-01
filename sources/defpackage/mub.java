package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mub implements RequestDelegate {
    public final byte a;
    public final svb b;

    public mub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        svb svbVar2 = svbVar;
                        switch (b2) {
                            case 0:
                                svbVar2.Z0(tLObject2);
                                return;
                            default:
                                svbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        svbVar2.Y0 = tL_wallPaper;
                                        svbVar2.f1(false);
                                        svbVar2.n1();
                                        svbVar2.W0.add(0, svbVar2.Y0);
                                        qvb qvbVar = svbVar2.S0;
                                        if (qvbVar != null) {
                                            qvbVar.f();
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
                        svb svbVar2 = svbVar;
                        switch (b2) {
                            case 0:
                                svbVar2.Z0(tLObject2);
                                return;
                            default:
                                svbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        svbVar2.Y0 = tL_wallPaper;
                                        svbVar2.f1(false);
                                        svbVar2.n1();
                                        svbVar2.W0.add(0, svbVar2.Y0);
                                        qvb qvbVar = svbVar2.S0;
                                        if (qvbVar != null) {
                                            qvbVar.f();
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
