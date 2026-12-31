package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class b0b {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public c0b g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public b0b(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        c0b e = e(i);
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            ws7.f(i3).k(ws7.M3, Long.valueOf(j), e);
            o(i);
        }
        bje bjeVar = new bje();
        bjeVar.peer = gg7.w1(i3).n1(j);
        bjeVar.collection_id = i;
        bjeVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            etc etcVar = (etc) obj;
            m(etcVar, i, true);
            if (etcVar.msg_id > 0) {
                ?? tLObject = new TLObject();
                tLObject.msg_id = etcVar.msg_id;
                bjeVar.add_stargift.add(tLObject);
            } else if (etcVar.saved_id != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.peer = gg7.w1(i3).n1(j);
                tLObject2.saved_id = etcVar.saved_id;
                bjeVar.add_stargift.add(tLObject2);
            } else {
                qe4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(bjeVar, new zza(this, (byte) 1));
    }

    public final void b(yjf yjfVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        ?? tLObject = new TLObject();
        tLObject.collection_id = -1;
        tLObject.title = str;
        this.e.add(tLObject);
        j();
        int i = this.a;
        long j = this.b;
        c0b c0bVar = new c0b(i, j, false);
        c0bVar.c = true;
        c0bVar.d = -1;
        c0bVar.n = 0;
        c0bVar.j = true;
        this.h.put(-1, c0bVar);
        ?? tLMethod = new TLMethod();
        tLMethod.stargift = new ArrayList<>();
        tLMethod.peer = gg7.w1(i).n1(j);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new gv0(this, (Object) tLObject, c0bVar, yjfVar, (byte) 24));
    }

    public final kxc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                kxc kxcVar = (kxc) arrayList.get(i2);
                if (i == kxcVar.collection_id) {
                    return kxcVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final ArrayList d() {
        if (h()) {
            return this.e;
        }
        return this.f;
    }

    public final c0b e(int i) {
        return (c0b) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                if (i == ((kxc) arrayList.get(i2)).collection_id) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void g() {
        if (this.i != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        this.c = false;
        this.d = false;
        if (this.j) {
            i();
        }
    }

    public final boolean h() {
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            if (i != 0 && j != zhf.h(i2).e()) {
                return false;
            }
            return true;
        }
        return gd2.w(5, gg7.w1(i2).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (!this.c && !this.d) {
            this.c = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.peer = gg7.w1(i).n1(this.b);
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            long j = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                j = cw6.s(j, ((kxc) obj).hash);
            }
            tLMethod.hash = j;
            this.i = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zza(this, (byte) 0));
        }
    }

    public final void j() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                kxc kxcVar = (kxc) arrayList2.get(i);
                if (kxcVar.gifts_count > 0) {
                    arrayList.add(kxcVar);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void k(int i, etc etcVar) {
        char c;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(etcVar);
        if (arrayList.isEmpty()) {
            return;
        }
        c0b e = e(i);
        char c2 = 1;
        boolean z2 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    etc etcVar2 = (etc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        } else if (l0b.h(etcVar2, (etc) arrayList.get(i3))) {
                            arrayList2.remove(i2);
                            e.n = Math.max(0, e.n - 1);
                            i2--;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
            }
        }
        o(i);
        bje bjeVar = new bje();
        int i4 = this.a;
        gg7 w1 = gg7.w1(i4);
        long j = this.b;
        bjeVar.peer = w1.n1(j);
        bjeVar.collection_id = i;
        bjeVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            etc etcVar3 = (etc) obj;
            m(etcVar3, i, z2);
            if (etcVar3.msg_id > 0) {
                ?? tLObject = new TLObject();
                tLObject.msg_id = etcVar3.msg_id;
                bjeVar.delete_stargift.add(tLObject);
                c = c2;
                z = z2;
            } else if (etcVar3.saved_id != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.peer = gg7.w1(i4).n1(j);
                c = c2;
                z = z2;
                tLObject2.saved_id = etcVar3.saved_id;
                bjeVar.delete_stargift.add(tLObject2);
            } else {
                c = c2;
                z = z2;
                qe4.l("can't convert gift to inputgift to add into the collection");
            }
            c2 = c;
            z2 = z;
        }
        bjeVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(bjeVar, new zza(this, (byte) 2));
        ws7 f = ws7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z2 ? 1 : 0] = Long.valueOf(j);
        objArr[c2] = e;
        f.k(ws7.M3, objArr);
    }

    public final void l(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            kxc kxcVar = (kxc) obj;
            hashMap.put(Integer.valueOf(kxcVar.collection_id), kxcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            kxc kxcVar2 = (kxc) hashMap.get(num);
            if (kxcVar2 != null) {
                arrayList3.add(kxcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(etc etcVar, int i, boolean z) {
        for (c0b c0bVar : this.h.values()) {
            c0bVar.s(etcVar, i, z);
        }
        c0b c0bVar2 = this.g;
        if (c0bVar2 != null) {
            c0bVar2.s(etcVar, i, z);
        }
    }

    public final void n(etc etcVar, boolean z) {
        for (c0b c0bVar : this.h.values()) {
            c0bVar.t(etcVar, z);
        }
        c0b c0bVar2 = this.g;
        if (c0bVar2 != null) {
            c0bVar2.t(etcVar, z);
        }
    }

    public final void o(int i) {
        etc etcVar;
        c0b e = e(i);
        kxc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                if (arrayList.isEmpty()) {
                    etcVar = null;
                } else {
                    etcVar = (etc) arrayList.get(0);
                }
                int i2 = c.flags;
                if (etcVar == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = roe.b(etcVar.gift);
                }
                ws7.f(this.a).k(ws7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
