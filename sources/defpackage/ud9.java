package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ud9 implements w7f {
    public final byte a;
    public final zd9 b;

    public ud9(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                arrayList.clear();
                ArrayList arrayList2 = zd9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    mfc mfcVar = (mfc) obj3;
                    long n = fj3.n(mfcVar.peer);
                    TLObject f2 = gj7.w1(zd9Var.a).f2(n);
                    int i2 = mfcVar.date;
                    l00 l00Var = new l00(zd9Var, n, (byte) 5);
                    int i3 = wd9.b;
                    d3f M = d3f.M(wd9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = l00Var;
                    arrayList.add(M);
                }
                if (!zd9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = xd9.b;
                        arrayList.add(d3f.M(xd9.class));
                        arrayList.add(d3f.M(xd9.class));
                        arrayList.add(d3f.M(xd9.class));
                        arrayList.add(d3f.M(xd9.class));
                        arrayList.add(d3f.M(xd9.class));
                        return;
                    }
                    int i5 = yd9.b;
                    arrayList.add(d3f.M(yd9.class));
                    return;
                }
                return;
            default:
                jed jedVar = (jed) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = zd9Var.a;
                zd9Var.i = false;
                if (jedVar != null) {
                    gj7.w1(i6).q4(jedVar.users, false);
                    gj7.w1(i6).j4(jedVar.chats, false);
                    String str = jedVar.next_offset;
                    zd9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    zd9Var.h = z;
                    zd9Var.j.addAll(jedVar.votes);
                    zd9Var.e.run();
                    return;
                }
                zd9Var.g = null;
                zd9Var.h = true;
                return;
        }
    }
}
