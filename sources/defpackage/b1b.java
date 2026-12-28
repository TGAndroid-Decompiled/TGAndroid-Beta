package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b1b implements RequestDelegate {
    public final byte a;
    public final c3b b;

    public b1b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        c3b c3bVar2 = c3bVar;
                        switch (b2) {
                            case 0:
                                c3bVar2.v3 = false;
                                if (tLObject2 instanceof yed) {
                                    yed yedVar = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar.users, false);
                                    c3bVar2.w3 = yedVar;
                                    c3bVar2.e2();
                                    return;
                                }
                                n41 Z = c3bVar2.i().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                lza lzaVar = c3bVar2.y3;
                                c3bVar2.v3 = false;
                                if (tLObject2 instanceof yed) {
                                    yed yedVar2 = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar2.users, false);
                                    c3bVar2.w3 = yedVar2;
                                    nm.r(lzaVar);
                                    nm.h3(lzaVar);
                                    return;
                                }
                                n41 Z2 = c3bVar2.i().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        c3b c3bVar2 = c3bVar;
                        switch (b2) {
                            case 0:
                                c3bVar2.v3 = false;
                                if (tLObject2 instanceof yed) {
                                    yed yedVar = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar.users, false);
                                    c3bVar2.w3 = yedVar;
                                    c3bVar2.e2();
                                    return;
                                }
                                n41 Z = c3bVar2.i().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                lza lzaVar = c3bVar2.y3;
                                c3bVar2.v3 = false;
                                if (tLObject2 instanceof yed) {
                                    yed yedVar2 = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar2.users, false);
                                    c3bVar2.w3 = yedVar2;
                                    nm.r(lzaVar);
                                    nm.h3(lzaVar);
                                    return;
                                }
                                n41 Z2 = c3bVar2.i().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
