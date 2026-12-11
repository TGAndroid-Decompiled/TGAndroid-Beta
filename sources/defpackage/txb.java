package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class txb implements RequestDelegate {
    public final byte a;
    public final zyb b;

    public txb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        zyb zybVar2 = zybVar;
                        switch (b2) {
                            case 0:
                                zybVar2.b1(tLObject2);
                                return;
                            default:
                                zybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        zybVar2.Y0 = tL_wallPaper;
                                        zybVar2.h1(false);
                                        zybVar2.p1();
                                        zybVar2.W0.add(0, zybVar2.Y0);
                                        xyb xybVar = zybVar2.S0;
                                        if (xybVar != null) {
                                            xybVar.f();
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
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        zyb zybVar2 = zybVar;
                        switch (b2) {
                            case 0:
                                zybVar2.b1(tLObject2);
                                return;
                            default:
                                zybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        zybVar2.Y0 = tL_wallPaper;
                                        zybVar2.h1(false);
                                        zybVar2.p1();
                                        zybVar2.W0.add(0, zybVar2.Y0);
                                        xyb xybVar = zybVar2.S0;
                                        if (xybVar != null) {
                                            xybVar.f();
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
