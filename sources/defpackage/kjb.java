package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class kjb implements ubf {
    public final byte a;
    public final sjb b;

    public kjb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                xjb xjbVar = sjbVar.d0;
                xjbVar.l1 = (g8c) obj;
                HashSet hashSet = xjbVar.t1;
                hashSet.clear();
                if (xjbVar.D1 && xjbVar.z1) {
                    xjbVar.z1 = false;
                }
                ubf ubfVar = xjbVar.P1;
                if (ubfVar != null) {
                    ubfVar.a(xjbVar.l1);
                }
                dkb dkbVar = xjbVar.Q1;
                if (dkbVar != null) {
                    dkbVar.a(new HashSet(hashSet));
                }
                sjbVar.h(true);
                return;
            case 1:
                xjb xjbVar2 = sjbVar.d0;
                int i = xjb.W1;
                xjbVar2.C0(new vjb(5, xjbVar2.a, (ArrayList) obj), new hg8(xjbVar2, (byte) 1), false);
                return;
            case 2:
                xjb xjbVar3 = sjbVar.d0;
                HashSet hashSet2 = xjbVar3.t1;
                hashSet2.add(Integer.valueOf(((qfb) obj).a));
                sjbVar.h(true);
                dkb dkbVar2 = xjbVar3.Q1;
                if (dkbVar2 != null) {
                    dkbVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                sjbVar.M = str;
                sjbVar.h(false);
                return;
        }
    }
}
