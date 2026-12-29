package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mf9 implements nbf {
    public final byte a;
    public final rf9 b;

    public mf9(rf9 rf9Var, byte b) {
        this.a = b;
        this.b = rf9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        rf9 rf9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                arrayList.clear();
                ArrayList arrayList2 = rf9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    eic eicVar = (eic) obj3;
                    long n = gj3.n(eicVar.peer);
                    TLObject f2 = mk7.w1(rf9Var.a).f2(n);
                    int i2 = eicVar.date;
                    l00 l00Var = new l00(rf9Var, n, (byte) 5);
                    int i3 = of9.b;
                    v6f M = v6f.M(of9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = l00Var;
                    arrayList.add(M);
                }
                if (!rf9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = pf9.b;
                        arrayList.add(v6f.M(pf9.class));
                        arrayList.add(v6f.M(pf9.class));
                        arrayList.add(v6f.M(pf9.class));
                        arrayList.add(v6f.M(pf9.class));
                        arrayList.add(v6f.M(pf9.class));
                        return;
                    }
                    int i5 = qf9.b;
                    arrayList.add(v6f.M(qf9.class));
                    return;
                }
                return;
            default:
                dhd dhdVar = (dhd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = rf9Var.a;
                rf9Var.i = false;
                if (dhdVar != null) {
                    mk7.w1(i6).o4(dhdVar.users, false);
                    mk7.w1(i6).h4(dhdVar.chats, false);
                    String str = dhdVar.next_offset;
                    rf9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    rf9Var.h = z;
                    rf9Var.j.addAll(dhdVar.votes);
                    rf9Var.e.run();
                    return;
                }
                rf9Var.g = null;
                rf9Var.h = true;
                return;
        }
    }
}
