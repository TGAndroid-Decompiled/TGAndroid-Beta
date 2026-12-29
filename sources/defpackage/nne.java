package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nne implements RequestDelegate {
    public final byte a;
    public final ooe b;

    public nne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ooe ooeVar2 = ooeVar;
                        switch (b2) {
                            case 0:
                                ooeVar2.i1(tLObject2);
                                return;
                            default:
                                ooeVar2.getClass();
                                if (tLObject2 instanceof q4d) {
                                    q4d q4dVar = (q4d) tLObject2;
                                    if (q4dVar.pattern) {
                                        ooeVar2.b1 = q4dVar;
                                        ooeVar2.o1(false);
                                        ooeVar2.x1();
                                        ooeVar2.Z0.add(0, ooeVar2.b1);
                                        moe moeVar = ooeVar2.V0;
                                        if (moeVar != null) {
                                            moeVar.f();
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
                        ooe ooeVar2 = ooeVar;
                        switch (b2) {
                            case 0:
                                ooeVar2.i1(tLObject2);
                                return;
                            default:
                                ooeVar2.getClass();
                                if (tLObject2 instanceof q4d) {
                                    q4d q4dVar = (q4d) tLObject2;
                                    if (q4dVar.pattern) {
                                        ooeVar2.b1 = q4dVar;
                                        ooeVar2.o1(false);
                                        ooeVar2.x1();
                                        ooeVar2.Z0.add(0, ooeVar2.b1);
                                        moe moeVar = ooeVar2.V0;
                                        if (moeVar != null) {
                                            moeVar.f();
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
