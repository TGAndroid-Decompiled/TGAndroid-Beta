package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class mbb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final xbb j;

    public mbb(int i, long j, xbb xbbVar) {
        boolean z;
        this.j = xbbVar;
        this.a = i;
        this.b = j;
        if (j == ygc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        d();
    }

    public final boolean a() {
        if ((this.c || this.j.h(this.b)) && this.f && this.h.size() < ah7.s1(this.a).n4.B.f()) {
            return true;
        }
        return false;
    }

    public final rbb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                rbb rbbVar = (rbb) arrayList.get(i2);
                if (i == rbbVar.a) {
                    return rbbVar;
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
                if (i == ((rbb) arrayList.get(i2)).a) {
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
                pj7 a0 = pj7.a0(i);
                a0.a.b(new au6(a0, j, new dv8(this, (byte) 1), (byte) 15));
                return;
            }
            TL_stories.TL_getAlbums tL_getAlbums = new TL_stories.TL_getAlbums();
            tL_getAlbums.peer = ah7.s1(i).j1(j);
            ConnectionsManager.getInstance(i).sendRequest(tL_getAlbums, new iv9(this, (byte) 11));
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
            rbb rbbVar = (rbb) obj;
            hashMap.put(Integer.valueOf(rbbVar.a), rbbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            rbb rbbVar2 = (rbb) hashMap.get(num);
            if (rbbVar2 != null) {
                arrayList3.add(rbbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        TL_stories.TL_reorderAlbums tL_reorderAlbums = new TL_stories.TL_reorderAlbums();
        int i = this.a;
        tL_reorderAlbums.peer = ah7.s1(i).j1(this.b);
        tL_reorderAlbums.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tL_reorderAlbums.order.add(Integer.valueOf(((rbb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_reorderAlbums, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        pj7 a0 = pj7.a0(i);
        vq3 vq3Var = a0.a;
        long j = this.b;
        vq3Var.b(new xi7(a0, j, this.h, (byte) 3));
        if (z) {
            es7.f(i).k(es7.k3, Long.valueOf(j), this);
        }
    }
}
