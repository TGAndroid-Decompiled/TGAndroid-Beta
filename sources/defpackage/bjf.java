package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class bjf extends mc9 {
    public final byte a;
    public final Object b;

    public bjf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((jof) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((jof) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((jof) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((jof) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void g() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                zv6 zv6Var = (zv6) obj;
                long d = zv6Var.d();
                if (d != zv6Var.b) {
                    zv6Var.b = d;
                    zv6Var.b();
                    if (zv6Var.b != 0) {
                        zv6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((jof) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                u6e u6eVar = ((ne1) this.b).l;
                if (u6eVar != null) {
                    lpf L = ((hn2) u6eVar.b).L();
                    nff nffVar = new nff(str);
                    nffVar.b = j;
                    nffVar.c = i;
                    nffVar.d = j2;
                    nffVar.e = j3;
                    mhf mhfVar = new mhf(nffVar);
                    mhfVar.f = L.h;
                    L.d.add(mhfVar);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void i(int[] iArr) {
        switch (this.a) {
            case 1:
                zv6 zv6Var = (zv6) this.b;
                ArrayList c = re1.c(iArr);
                if (!zv6Var.d.equals(c)) {
                    zv6Var.h();
                    zv6Var.f.evictAll();
                    zv6Var.g.clear();
                    zv6Var.d = c;
                    zv6.a(zv6Var);
                    zv6Var.f();
                    zv6Var.e();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void j(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                zv6 zv6Var = (zv6) this.b;
                if (i == 0) {
                    i2 = zv6Var.d.size();
                } else {
                    i2 = zv6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((zv6) this.b).c();
                        return;
                    }
                }
                ((zv6) this.b).h();
                ((zv6) this.b).d.addAll(i2, re1.c(iArr));
                zv6.a((zv6) this.b);
                zv6 zv6Var2 = (zv6) this.b;
                synchronized (zv6Var2.m) {
                    Iterator it = zv6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((zv6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(cw6[] cw6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                zv6 zv6Var = (zv6) this.b;
                SparseIntArray sparseIntArray = zv6Var.e;
                ArrayList arrayList = zv6Var.g;
                arrayList.clear();
                int i = 0;
                for (cw6 cw6Var : cw6VarArr) {
                    int i2 = cw6Var.b;
                    zv6Var.f.put(Integer.valueOf(i2), cw6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        zv6Var.c();
                        return;
                    }
                    hashSet.add(Integer.valueOf(i3));
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int i4 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                    if (i4 != -1) {
                        hashSet.add(Integer.valueOf(i4));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                zv6Var.h();
                re1.e(arrayList2);
                zv6Var.g();
                zv6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((zv6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((zv6) this.b).e.get(i, -1);
                    zv6 zv6Var = (zv6) this.b;
                    if (i2 == -1) {
                        zv6Var.c();
                        return;
                    }
                    zv6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((zv6) this.b).h();
                    ((zv6) this.b).d.removeAll(re1.c(iArr));
                    zv6.a((zv6) this.b);
                    zv6 zv6Var2 = (zv6) this.b;
                    re1.e(arrayList);
                    synchronized (zv6Var2.m) {
                        Iterator it = zv6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((zv6) this.b).e();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void m(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((zv6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    zv6 zv6Var = (zv6) this.b;
                    if (isEmpty) {
                        hg6 hg6Var = zv6Var.a;
                        Log.w(hg6Var.a, hg6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (zv6Var.e.get(i, -1) == -1) {
                        ((zv6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((zv6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((zv6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((zv6) this.b).h();
                zv6 zv6Var2 = (zv6) this.b;
                zv6Var2.d = arrayList;
                zv6.a(zv6Var2);
                zv6 zv6Var3 = (zv6) this.b;
                synchronized (zv6Var3.m) {
                    Iterator it = zv6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((zv6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                zv6 zv6Var = (zv6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    zv6Var.f.remove(Integer.valueOf(i2));
                    int i3 = zv6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        zv6Var.c();
                        return;
                    }
                    i = te4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                zv6Var.h();
                re1.e(arrayList);
                zv6Var.g();
                zv6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((zv6) this.b).c();
                return;
            default:
                return;
        }
    }
}
