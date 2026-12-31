package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class cwa implements RequestDelegate {
    public final byte a;
    public final zxa b;

    public cwa(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.getClass();
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        zxa zxaVar2 = zxaVar;
                        switch (b2) {
                            case 0:
                                rua ruaVar = zxaVar2.y3;
                                zxaVar2.v3 = false;
                                if (tLObject2 instanceof hqd) {
                                    hqd hqdVar = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar.users, false);
                                    zxaVar2.w3 = hqdVar;
                                    pm.r(ruaVar);
                                    pm.h3(ruaVar);
                                    return;
                                }
                                c41 Z = zxaVar2.j().Z(jxbVar2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                zxaVar2.v3 = false;
                                if (tLObject2 instanceof hqd) {
                                    hqd hqdVar2 = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar2.users, false);
                                    zxaVar2.w3 = hqdVar2;
                                    zxaVar2.f2();
                                    return;
                                }
                                c41 Z2 = zxaVar2.j().Z(jxbVar2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        zxa zxaVar2 = zxaVar;
                        switch (b2) {
                            case 0:
                                rua ruaVar = zxaVar2.y3;
                                zxaVar2.v3 = false;
                                if (tLObject2 instanceof hqd) {
                                    hqd hqdVar = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar.users, false);
                                    zxaVar2.w3 = hqdVar;
                                    pm.r(ruaVar);
                                    pm.h3(ruaVar);
                                    return;
                                }
                                c41 Z = zxaVar2.j().Z(jxbVar2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                zxaVar2.v3 = false;
                                if (tLObject2 instanceof hqd) {
                                    hqd hqdVar2 = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar2.users, false);
                                    zxaVar2.w3 = hqdVar2;
                                    zxaVar2.f2();
                                    return;
                                }
                                c41 Z2 = zxaVar2.j().Z(jxbVar2);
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
