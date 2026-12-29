package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u2b implements RequestDelegate {
    public final byte a;
    public final v4b b;

    public u2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b2) {
                            case 0:
                                v4bVar2.v3 = false;
                                if (tLObject2 instanceof shd) {
                                    shd shdVar = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar.users, false);
                                    v4bVar2.w3 = shdVar;
                                    v4bVar2.e2();
                                    return;
                                }
                                o41 Z = v4bVar2.i().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                f1b f1bVar = v4bVar2.y3;
                                v4bVar2.v3 = false;
                                if (tLObject2 instanceof shd) {
                                    shd shdVar2 = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar2.users, false);
                                    v4bVar2.w3 = shdVar2;
                                    nm.r(f1bVar);
                                    nm.h3(f1bVar);
                                    return;
                                }
                                o41 Z2 = v4bVar2.i().Z(tL_error2);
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
                        v4b v4bVar2 = v4bVar;
                        switch (b2) {
                            case 0:
                                v4bVar2.v3 = false;
                                if (tLObject2 instanceof shd) {
                                    shd shdVar = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar.users, false);
                                    v4bVar2.w3 = shdVar;
                                    v4bVar2.e2();
                                    return;
                                }
                                o41 Z = v4bVar2.i().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                f1b f1bVar = v4bVar2.y3;
                                v4bVar2.v3 = false;
                                if (tLObject2 instanceof shd) {
                                    shd shdVar2 = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar2.users, false);
                                    v4bVar2.w3 = shdVar2;
                                    nm.r(f1bVar);
                                    nm.h3(f1bVar);
                                    return;
                                }
                                o41 Z2 = v4bVar2.i().Z(tL_error2);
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
