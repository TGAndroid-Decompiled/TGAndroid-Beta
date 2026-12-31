package defpackage;

import java.util.ArrayList;
public final class nc implements rjf {
    public final byte a;
    public final oc b;

    public nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                agd agdVar = (agd) obj;
                jxb jxbVar = (jxb) obj2;
                ocVar.c = -1;
                if (agdVar != null) {
                    ocVar.e = true;
                    ocVar.a(agdVar);
                    return;
                }
                return;
            case 1:
                xfd xfdVar = (xfd) obj;
                jxb jxbVar2 = (jxb) obj2;
                ArrayList arrayList = (ArrayList) ocVar.g;
                ocVar.b = -1;
                if (xfdVar instanceof yfd) {
                    ocVar.f = System.currentTimeMillis();
                    yfd yfdVar = (yfd) xfdVar;
                    ocVar.d = yfdVar.hash;
                    arrayList.clear();
                    arrayList.addAll(yfdVar.providers);
                    ocVar.i();
                    return;
                } else if (xfdVar instanceof zfd) {
                    ocVar.f = System.currentTimeMillis();
                    return;
                } else {
                    return;
                }
            case 2:
                agd agdVar2 = (agd) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (agdVar2 != null) {
                    ocVar.a(agdVar2);
                    return;
                } else {
                    ocVar.h();
                    return;
                }
            case 3:
                agd agdVar3 = (agd) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (agdVar3 != null) {
                    ocVar.a(agdVar3);
                    return;
                } else {
                    ocVar.h();
                    return;
                }
            case 4:
                agd agdVar4 = (agd) obj;
                jxb jxbVar5 = (jxb) obj2;
                if (agdVar4 != null) {
                    ocVar.a(agdVar4);
                    return;
                }
                return;
            default:
                agd agdVar5 = (agd) obj;
                jxb jxbVar6 = (jxb) obj2;
                if (agdVar5 != null) {
                    ocVar.a(agdVar5);
                    return;
                } else {
                    ocVar.h();
                    return;
                }
        }
    }
}
