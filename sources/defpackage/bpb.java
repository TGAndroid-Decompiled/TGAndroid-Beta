package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class bpb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final npb j;

    public bpb(int i, long j, npb npbVar) {
        boolean z;
        this.j = npbVar;
        this.a = i;
        this.b = j;
        if (j == mfe.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        d();
    }

    public final boolean a() {
        if ((this.c || this.j.h(this.b)) && this.f && this.h.size() < kq7.w1(this.a).r4.H.f()) {
            return true;
        }
        return false;
    }

    public final gpb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                gpb gpbVar = (gpb) arrayList.get(i2);
                if (i == gpbVar.a) {
                    return gpbVar;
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
                if (i == ((gpb) arrayList.get(i2)).a) {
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
                at7 b0 = at7.b0(i);
                b0.a.b(new zo6(b0, j, new t69(this, (byte) 1), (byte) 17));
                return;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kq7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sja(this, (byte) 10));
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
            gpb gpbVar = (gpb) obj;
            hashMap.put(Integer.valueOf(gpbVar.a), gpbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            gpb gpbVar2 = (gpb) hashMap.get(num);
            if (gpbVar2 != null) {
                arrayList3.add(gpbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        int i = this.a;
        tLMethod.peer = kq7.w1(i).n1(this.b);
        tLMethod.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tLMethod.order.add(Integer.valueOf(((gpb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        at7 b0 = at7.b0(i);
        jv3 jv3Var = b0.a;
        long j = this.b;
        jv3Var.b(new hs7(b0, j, this.h, (byte) 2));
        if (z) {
            e38.f(i).k(e38.p3, Long.valueOf(j), this);
        }
    }
}
