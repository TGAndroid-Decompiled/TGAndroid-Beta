package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ctd implements RequestDelegate {
    public final byte a;
    public final jud b;

    public ctd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jud judVar2 = judVar;
                        switch (b2) {
                            case 0:
                                judVar2.i1(tLObject2);
                                return;
                            default:
                                judVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        judVar2.b1 = tL_wallPaper;
                                        judVar2.o1(false);
                                        judVar2.w1();
                                        judVar2.Z0.add(0, judVar2.b1);
                                        hud hudVar = judVar2.V0;
                                        if (hudVar != null) {
                                            hudVar.f();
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
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jud judVar2 = judVar;
                        switch (b2) {
                            case 0:
                                judVar2.i1(tLObject2);
                                return;
                            default:
                                judVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        judVar2.b1 = tL_wallPaper;
                                        judVar2.o1(false);
                                        judVar2.w1();
                                        judVar2.Z0.add(0, judVar2.b1);
                                        hud hudVar = judVar2.V0;
                                        if (hudVar != null) {
                                            hudVar.f();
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
