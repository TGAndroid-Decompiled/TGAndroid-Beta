package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oke implements RequestDelegate {
    public final byte a;
    public final ple b;

    public oke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ple pleVar2 = pleVar;
                        switch (b2) {
                            case 0:
                                pleVar2.i1(tLObject2);
                                return;
                            default:
                                pleVar2.getClass();
                                if (tLObject2 instanceof w1d) {
                                    w1d w1dVar = (w1d) tLObject2;
                                    if (w1dVar.pattern) {
                                        pleVar2.b1 = w1dVar;
                                        pleVar2.o1(false);
                                        pleVar2.w1();
                                        pleVar2.Z0.add(0, pleVar2.b1);
                                        nle nleVar = pleVar2.V0;
                                        if (nleVar != null) {
                                            nleVar.f();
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
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ple pleVar2 = pleVar;
                        switch (b2) {
                            case 0:
                                pleVar2.i1(tLObject2);
                                return;
                            default:
                                pleVar2.getClass();
                                if (tLObject2 instanceof w1d) {
                                    w1d w1dVar = (w1d) tLObject2;
                                    if (w1dVar.pattern) {
                                        pleVar2.b1 = w1dVar;
                                        pleVar2.o1(false);
                                        pleVar2.w1();
                                        pleVar2.Z0.add(0, pleVar2.b1);
                                        nle nleVar = pleVar2.V0;
                                        if (nleVar != null) {
                                            nleVar.f();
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
