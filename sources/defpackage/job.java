package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getAlbums;
import org.telegram.tlgen.TLMethod_stories_reorderAlbums;
public final class job {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final uob j;

    public job(int i, long j, uob uobVar) {
        boolean z;
        this.j = uobVar;
        this.a = i;
        this.b = j;
        if (j == yuc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        d();
    }

    public final boolean a() {
        if ((this.c || this.j.h(this.b)) && this.f && this.h.size() < cq7.w1(this.a).r4.H.f()) {
            return true;
        }
        return false;
    }

    public final oob b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                oob oobVar = (oob) arrayList.get(i2);
                if (i == oobVar.a) {
                    return oobVar;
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
                if (i == ((oob) arrayList.get(i2)).a) {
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
                qs7 a0 = qs7.a0(i);
                a0.a.b(new dp6(a0, j, new z59(this, (byte) 1), (byte) 17));
                return;
            }
            TLMethod_stories_getAlbums tLMethod_stories_getAlbums = new TLMethod_stories_getAlbums();
            tLMethod_stories_getAlbums.peer = cq7.w1(i).n1(j);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_getAlbums, new aja(this, (byte) 10));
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
            oob oobVar = (oob) obj;
            hashMap.put(Integer.valueOf(oobVar.a), oobVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            oob oobVar2 = (oob) hashMap.get(num);
            if (oobVar2 != null) {
                arrayList3.add(oobVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        TLMethod_stories_reorderAlbums tLMethod_stories_reorderAlbums = new TLMethod_stories_reorderAlbums();
        int i = this.a;
        tLMethod_stories_reorderAlbums.peer = cq7.w1(i).n1(this.b);
        tLMethod_stories_reorderAlbums.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tLMethod_stories_reorderAlbums.order.add(Integer.valueOf(((oob) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_reorderAlbums, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        qs7 a0 = qs7.a0(i);
        nv3 nv3Var = a0.a;
        long j = this.b;
        nv3Var.b(new yr7(a0, j, this.h, (byte) 2));
        if (z) {
            v28.f(i).k(v28.p3, Long.valueOf(j), this);
        }
    }
}
