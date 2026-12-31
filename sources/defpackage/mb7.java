package defpackage;

import java.util.ArrayList;
public final class mb7 implements rjf {
    public final byte a;
    public final gg7 b;

    public mb7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                pm.h3(new tb7(gg7Var, (rfd) obj2, (byte) 0));
                return;
            case 1:
                qfd qfdVar = (qfd) obj;
                jxb jxbVar = (jxb) obj2;
                if (qfdVar instanceof rfd) {
                    gg7Var.j5((rfd) qfdVar);
                    return;
                }
                return;
            case 2:
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (g8dVar != null) {
                    gg7Var.d4(g8dVar, false);
                }
                pm.h3(new xa7(gg7Var, (byte) 26));
                return;
            case 3:
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (g8dVar2 != null) {
                    gg7Var.d4(g8dVar2, false);
                }
                pm.h3(new xa7(gg7Var, (byte) 25));
                return;
            case 4:
                qfd qfdVar2 = (qfd) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (qfdVar2 instanceof rfd) {
                    gg7Var.j5((rfd) qfdVar2);
                    return;
                }
                return;
            case 5:
                kmd kmdVar = (kmd) obj;
                jxb jxbVar5 = (jxb) obj2;
                if (kmdVar != null) {
                    gg7Var.u5 = kmdVar;
                }
                ArrayList arrayList = gg7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((yjf) obj3).a(Boolean.valueOf(gg7Var.u5 instanceof lmd));
                }
                gg7Var.t5 = null;
                return;
            default:
                g8d g8dVar3 = (g8d) obj;
                jxb jxbVar6 = (jxb) obj2;
                if (g8dVar3 != null) {
                    gg7Var.d4(g8dVar3, false);
                    return;
                }
                return;
        }
    }
}
