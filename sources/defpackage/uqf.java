package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class uqf extends ui9 {
    public final byte a;
    public final Object b;

    public uqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((cwf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((cwf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((cwf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((cwf) this.b).b();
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
                h07 h07Var = (h07) obj;
                long d = h07Var.d();
                if (d != h07Var.b) {
                    h07Var.b = d;
                    h07Var.b();
                    if (h07Var.b != 0) {
                        h07Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((cwf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                cjd cjdVar = ((af1) this.b).l;
                if (cjdVar != null) {
                    exf M = ((mo2) cjdVar.b).M();
                    fnf fnfVar = new fnf(str);
                    fnfVar.b = j;
                    fnfVar.c = i;
                    fnfVar.d = j2;
                    fnfVar.e = j3;
                    epf epfVar = new epf(fnfVar);
                    epfVar.f = M.h;
                    M.d.add(epfVar);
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
                h07 h07Var = (h07) this.b;
                ArrayList c = ef1.c(iArr);
                if (!h07Var.d.equals(c)) {
                    h07Var.h();
                    h07Var.f.evictAll();
                    h07Var.g.clear();
                    h07Var.d = c;
                    h07.a(h07Var);
                    h07Var.f();
                    h07Var.e();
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
                h07 h07Var = (h07) this.b;
                if (i == 0) {
                    i2 = h07Var.d.size();
                } else {
                    i2 = h07Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((h07) this.b).c();
                        return;
                    }
                }
                ((h07) this.b).h();
                ((h07) this.b).d.addAll(i2, ef1.c(iArr));
                h07.a((h07) this.b);
                h07 h07Var2 = (h07) this.b;
                synchronized (h07Var2.m) {
                    Iterator it = h07Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((h07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(k07[] k07VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                h07 h07Var = (h07) this.b;
                SparseIntArray sparseIntArray = h07Var.e;
                ArrayList arrayList = h07Var.g;
                arrayList.clear();
                int i = 0;
                for (k07 k07Var : k07VarArr) {
                    int i2 = k07Var.b;
                    h07Var.f.put(Integer.valueOf(i2), k07Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        h07Var.c();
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
                h07Var.h();
                ef1.e(arrayList2);
                h07Var.g();
                h07Var.e();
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
                    ((h07) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((h07) this.b).e.get(i, -1);
                    h07 h07Var = (h07) this.b;
                    if (i2 == -1) {
                        h07Var.c();
                        return;
                    }
                    h07Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((h07) this.b).h();
                    ((h07) this.b).d.removeAll(ef1.c(iArr));
                    h07.a((h07) this.b);
                    h07 h07Var2 = (h07) this.b;
                    ef1.e(arrayList);
                    synchronized (h07Var2.m) {
                        Iterator it = h07Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((h07) this.b).e();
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
                    ((h07) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    h07 h07Var = (h07) this.b;
                    if (isEmpty) {
                        cl6 cl6Var = h07Var.a;
                        Log.w(cl6Var.a, cl6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (h07Var.e.get(i, -1) == -1) {
                        ((h07) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((h07) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((h07) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((h07) this.b).h();
                h07 h07Var2 = (h07) this.b;
                h07Var2.d = arrayList;
                h07.a(h07Var2);
                h07 h07Var3 = (h07) this.b;
                synchronized (h07Var3.m) {
                    Iterator it = h07Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((h07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                h07 h07Var = (h07) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    h07Var.f.remove(Integer.valueOf(i2));
                    int i3 = h07Var.e.get(i2, -1);
                    if (i3 == -1) {
                        h07Var.c();
                        return;
                    }
                    i = jo4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                h07Var.h();
                ef1.e(arrayList);
                h07Var.g();
                h07Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((h07) this.b).c();
                return;
            default:
                return;
        }
    }
}
