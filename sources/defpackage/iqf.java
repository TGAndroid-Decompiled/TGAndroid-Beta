package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class iqf extends qi9 {
    public final byte a;
    public final Object b;

    public iqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((qvf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((qvf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((qvf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((qvf) this.b).b();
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
                d07 d07Var = (d07) obj;
                long d = d07Var.d();
                if (d != d07Var.b) {
                    d07Var.b = d;
                    d07Var.b();
                    if (d07Var.b != 0) {
                        d07Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((qvf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                rid ridVar = ((af1) this.b).l;
                if (ridVar != null) {
                    swf M = ((mo2) ridVar.b).M();
                    tmf tmfVar = new tmf(str);
                    tmfVar.b = j;
                    tmfVar.c = i;
                    tmfVar.d = j2;
                    tmfVar.e = j3;
                    sof sofVar = new sof(tmfVar);
                    sofVar.f = M.h;
                    M.d.add(sofVar);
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
                d07 d07Var = (d07) this.b;
                ArrayList c = ef1.c(iArr);
                if (!d07Var.d.equals(c)) {
                    d07Var.h();
                    d07Var.f.evictAll();
                    d07Var.g.clear();
                    d07Var.d = c;
                    d07.a(d07Var);
                    d07Var.f();
                    d07Var.e();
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
                d07 d07Var = (d07) this.b;
                if (i == 0) {
                    i2 = d07Var.d.size();
                } else {
                    i2 = d07Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((d07) this.b).c();
                        return;
                    }
                }
                ((d07) this.b).h();
                ((d07) this.b).d.addAll(i2, ef1.c(iArr));
                d07.a((d07) this.b);
                d07 d07Var2 = (d07) this.b;
                synchronized (d07Var2.m) {
                    Iterator it = d07Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((d07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(g07[] g07VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                d07 d07Var = (d07) this.b;
                SparseIntArray sparseIntArray = d07Var.e;
                ArrayList arrayList = d07Var.g;
                arrayList.clear();
                int i = 0;
                for (g07 g07Var : g07VarArr) {
                    int i2 = g07Var.b;
                    d07Var.f.put(Integer.valueOf(i2), g07Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        d07Var.c();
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
                d07Var.h();
                ef1.e(arrayList2);
                d07Var.g();
                d07Var.e();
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
                    ((d07) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((d07) this.b).e.get(i, -1);
                    d07 d07Var = (d07) this.b;
                    if (i2 == -1) {
                        d07Var.c();
                        return;
                    }
                    d07Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((d07) this.b).h();
                    ((d07) this.b).d.removeAll(ef1.c(iArr));
                    d07.a((d07) this.b);
                    d07 d07Var2 = (d07) this.b;
                    ef1.e(arrayList);
                    synchronized (d07Var2.m) {
                        Iterator it = d07Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((d07) this.b).e();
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
                    ((d07) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    d07 d07Var = (d07) this.b;
                    if (isEmpty) {
                        zk6 zk6Var = d07Var.a;
                        Log.w(zk6Var.a, zk6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (d07Var.e.get(i, -1) == -1) {
                        ((d07) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((d07) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((d07) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((d07) this.b).h();
                d07 d07Var2 = (d07) this.b;
                d07Var2.d = arrayList;
                d07.a(d07Var2);
                d07 d07Var3 = (d07) this.b;
                synchronized (d07Var3.m) {
                    Iterator it = d07Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((d07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                d07 d07Var = (d07) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    d07Var.f.remove(Integer.valueOf(i2));
                    int i3 = d07Var.e.get(i2, -1);
                    if (i3 == -1) {
                        d07Var.c();
                        return;
                    }
                    i = go4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                d07Var.h();
                ef1.e(arrayList);
                d07Var.g();
                d07Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((d07) this.b).c();
                return;
            default:
                return;
        }
    }
}
