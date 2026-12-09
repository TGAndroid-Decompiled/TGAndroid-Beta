package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class geb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final reb j;

    public geb(int i, long j, reb rebVar) {
        boolean z;
        this.j = rebVar;
        this.a = i;
        this.b = j;
        if (j == njc.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        d();
    }

    public final boolean a() {
        if ((this.c || this.j.h(this.b)) && this.f && this.h.size() < xi7.s1(this.a).n4.C.f()) {
            return true;
        }
        return false;
    }

    public final leb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                leb lebVar = (leb) arrayList.get(i2);
                if (i == lebVar.a) {
                    return lebVar;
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
                if (i == ((leb) arrayList.get(i2)).a) {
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
                ml7 a0 = ml7.a0(i);
                a0.a.b(new vv6(a0, j, new ux8(this, (byte) 1), (byte) 15));
                return;
            }
            TL_stories.TL_getAlbums tL_getAlbums = new TL_stories.TL_getAlbums();
            tL_getAlbums.peer = xi7.s1(i).j1(j);
            ConnectionsManager.getInstance(i).sendRequest(tL_getAlbums, new uu9(this, (byte) 12));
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
            leb lebVar = (leb) obj;
            hashMap.put(Integer.valueOf(lebVar.a), lebVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            leb lebVar2 = (leb) hashMap.get(num);
            if (lebVar2 != null) {
                arrayList3.add(lebVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        TL_stories.TL_reorderAlbums tL_reorderAlbums = new TL_stories.TL_reorderAlbums();
        int i = this.a;
        tL_reorderAlbums.peer = xi7.s1(i).j1(this.b);
        tL_reorderAlbums.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tL_reorderAlbums.order.add(Integer.valueOf(((leb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_reorderAlbums, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        ml7 a0 = ml7.a0(i);
        dr3 dr3Var = a0.a;
        long j = this.b;
        dr3Var.b(new uk7(a0, j, this.h, (byte) 3));
        if (z) {
            dv7.f(i).k(dv7.m3, Long.valueOf(j), this);
        }
    }
}
