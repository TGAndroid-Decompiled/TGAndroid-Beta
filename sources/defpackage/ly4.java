package defpackage;

import org.telegram.tgnet.TLEnumObject;
public final class ly4 implements rjf {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ly4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        g8d g8dVar = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zqd zqdVar = (zqd) obj;
                ((ii) obj3).a(((ry4) obj4).b(j), (jxb) obj2);
                return;
            case 1:
                wz5 wz5Var = (wz5) obj4;
                tce tceVar = (tce) obj3;
                sld sldVar = (sld) obj;
                jxb jxbVar = (jxb) obj2;
                if (sldVar instanceof tld) {
                    g8dVar = ((tld) sldVar).updates;
                    gg7.w1(wz5Var.a).d4(g8dVar, false);
                } else if (sldVar instanceof uld) {
                    pm.h3(new sz5(wz5Var, (uld) sldVar, this.b, (byte) 0));
                }
                pm.h3(new tb5(wz5Var, jxbVar, g8dVar, tceVar, (byte) 7));
                return;
            case 2:
                gg7 gg7Var = (gg7) obj4;
                kp2 kp2Var = (kp2) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (tLEnumObject != null) {
                    gg7Var.h3(0, j, true);
                }
                kp2Var.a(tLEnumObject, jxbVar2);
                return;
            case 3:
                gg7 gg7Var2 = (gg7) obj4;
                kp2 kp2Var2 = (kp2) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (tLEnumObject2 != null) {
                    gg7Var2.h3(0, j, true);
                }
                kp2Var2.a(tLEnumObject2, jxbVar3);
                return;
            case 4:
                ml6 ml6Var = (ml6) obj3;
                egd egdVar = (egd) obj;
                jxb jxbVar4 = (jxb) obj2;
                ((bf) obj4).dismiss();
                if (jxbVar4 != null) {
                    ml6Var.a(Long.valueOf(j), null, jxbVar4.text);
                    return;
                } else {
                    ml6Var.a(Long.valueOf(j), egdVar, null);
                    return;
                }
            case 5:
                th9 th9Var = (th9) obj4;
                nxc nxcVar = (nxc) obj3;
                dxa dxaVar = (dxa) obj;
                t11 t11Var = (t11) obj2;
                t11Var.d();
                l0b.u(th9Var.a, dxaVar.a).f(dxaVar.b, nxcVar, this.b, null, true, new p(th9Var, t11Var, nxcVar, (byte) 27));
                return;
            default:
                ((y1b) obj4).U0((aff) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public ly4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
