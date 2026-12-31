package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class ba9 implements rjf {
    public final byte a;
    public final ga9 b;

    public ba9(ga9 ga9Var, byte b) {
        this.a = b;
        this.b = ga9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ga9 ga9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ga9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    ugc ugcVar = (ugc) obj3;
                    long n = nth.n(ugcVar.peer);
                    TLObject f2 = gg7.w1(ga9Var.a).f2(n);
                    int i2 = ugcVar.date;
                    h00 h00Var = new h00(ga9Var, n, (byte) 5);
                    int i3 = da9.b;
                    aff M = aff.M(da9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = h00Var;
                    arrayList.add(M);
                }
                if (!ga9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = ea9.b;
                        arrayList.add(aff.M(ea9.class));
                        arrayList.add(aff.M(ea9.class));
                        arrayList.add(aff.M(ea9.class));
                        arrayList.add(aff.M(ea9.class));
                        arrayList.add(aff.M(ea9.class));
                        return;
                    }
                    int i5 = fa9.b;
                    arrayList.add(aff.M(fa9.class));
                    return;
                }
                return;
            default:
                rpd rpdVar = (rpd) obj;
                jxb jxbVar = (jxb) obj2;
                int i6 = ga9Var.a;
                ga9Var.i = false;
                if (rpdVar != null) {
                    gg7.w1(i6).o4(rpdVar.users, false);
                    gg7.w1(i6).h4(rpdVar.chats, false);
                    String str = rpdVar.next_offset;
                    ga9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ga9Var.h = z;
                    ga9Var.j.addAll(rpdVar.votes);
                    ga9Var.e.run();
                    return;
                }
                ga9Var.g = null;
                ga9Var.h = true;
                return;
        }
    }
}
