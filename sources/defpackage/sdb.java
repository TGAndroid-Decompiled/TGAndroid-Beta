package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class sdb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final deb j;

    public sdb(int i, long j, deb debVar) {
        boolean z;
        this.j = debVar;
        this.a = i;
        this.b = j;
        if (j == b6f.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        d();
    }

    public final boolean a() {
        if ((this.c || this.j.h(this.b)) && this.f && this.h.size() < gj7.w1(this.a).r4.G.f()) {
            return true;
        }
        return false;
    }

    public final xdb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                xdb xdbVar = (xdb) arrayList.get(i2);
                if (i == xdbVar.a) {
                    return xdbVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final int c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (i == ((xdb) arrayList.get(i2)).a) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void d() {
        if (!this.e && !this.f) {
            this.e = true;
            boolean z = this.d;
            long j = this.b;
            int i = this.a;
            if (!z) {
                xl7 b0 = xl7.b0(i);
                b0.a.b(new ti6(b0, j, new fy8(this, (byte) 1), (byte) 17));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gj7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kpa(this, (byte) 9));
        }
    }

    public final void e(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            xdb xdbVar = (xdb) obj;
            hashMap.put(Integer.valueOf(xdbVar.a), xdbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            xdb xdbVar2 = (xdb) hashMap.get(num);
            if (xdbVar2 != null) {
                arrayList3.add(xdbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        int i = this.a;
        tLMethod.peer = gj7.w1(i).n1(this.b);
        tLMethod.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tLMethod.order.add(Integer.valueOf(((xdb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        xl7 b0 = xl7.b0(i);
        is3 is3Var = b0.a;
        long j = this.b;
        is3Var.b(new dl7(b0, j, this.h, (byte) 2));
        if (z) {
            yv7.f(i).k(yv7.p3, Long.valueOf(j), this);
        }
    }
}
