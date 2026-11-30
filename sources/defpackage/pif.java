package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class pif extends cc9 {
    public final byte a;
    public final Object b;

    public pif(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((xnf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((xnf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((xnf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((xnf) this.b).b();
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
                fv6 fv6Var = (fv6) obj;
                long d = fv6Var.d();
                if (d != fv6Var.b) {
                    fv6Var.b = d;
                    fv6Var.b();
                    if (fv6Var.b != 0) {
                        fv6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((xnf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                rde rdeVar = ((od1) this.b).l;
                if (rdeVar != null) {
                    zof L = ((jm2) rdeVar.b).L();
                    bff bffVar = new bff(str);
                    bffVar.b = j;
                    bffVar.c = i;
                    bffVar.d = j2;
                    bffVar.e = j3;
                    ahf ahfVar = new ahf(bffVar);
                    ahfVar.f = L.h;
                    L.d.add(ahfVar);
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
                fv6 fv6Var = (fv6) this.b;
                ArrayList c = sd1.c(iArr);
                if (!fv6Var.d.equals(c)) {
                    fv6Var.h();
                    fv6Var.f.evictAll();
                    fv6Var.g.clear();
                    fv6Var.d = c;
                    fv6.a(fv6Var);
                    fv6Var.f();
                    fv6Var.e();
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
                fv6 fv6Var = (fv6) this.b;
                if (i == 0) {
                    i2 = fv6Var.d.size();
                } else {
                    i2 = fv6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((fv6) this.b).c();
                        return;
                    }
                }
                ((fv6) this.b).h();
                ((fv6) this.b).d.addAll(i2, sd1.c(iArr));
                fv6.a((fv6) this.b);
                fv6 fv6Var2 = (fv6) this.b;
                synchronized (fv6Var2.m) {
                    Iterator it = fv6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((fv6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(iv6[] iv6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                fv6 fv6Var = (fv6) this.b;
                SparseIntArray sparseIntArray = fv6Var.e;
                ArrayList arrayList = fv6Var.g;
                arrayList.clear();
                int i = 0;
                for (iv6 iv6Var : iv6VarArr) {
                    int i2 = iv6Var.b;
                    fv6Var.f.put(Integer.valueOf(i2), iv6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        fv6Var.c();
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
                fv6Var.h();
                sd1.e(arrayList2);
                fv6Var.g();
                fv6Var.e();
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
                    ((fv6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((fv6) this.b).e.get(i, -1);
                    fv6 fv6Var = (fv6) this.b;
                    if (i2 == -1) {
                        fv6Var.c();
                        return;
                    }
                    fv6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((fv6) this.b).h();
                    ((fv6) this.b).d.removeAll(sd1.c(iArr));
                    fv6.a((fv6) this.b);
                    fv6 fv6Var2 = (fv6) this.b;
                    sd1.e(arrayList);
                    synchronized (fv6Var2.m) {
                        Iterator it = fv6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((fv6) this.b).e();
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
                    ((fv6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    fv6 fv6Var = (fv6) this.b;
                    if (isEmpty) {
                        mf6 mf6Var = fv6Var.a;
                        Log.w(mf6Var.a, mf6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (fv6Var.e.get(i, -1) == -1) {
                        ((fv6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((fv6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((fv6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((fv6) this.b).h();
                fv6 fv6Var2 = (fv6) this.b;
                fv6Var2.d = arrayList;
                fv6.a(fv6Var2);
                fv6 fv6Var3 = (fv6) this.b;
                synchronized (fv6Var3.m) {
                    Iterator it = fv6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((fv6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                fv6 fv6Var = (fv6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    fv6Var.f.remove(Integer.valueOf(i2));
                    int i3 = fv6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        fv6Var.c();
                        return;
                    }
                    i = me4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                fv6Var.h();
                sd1.e(arrayList);
                fv6Var.g();
                fv6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((fv6) this.b).c();
                return;
            default:
                return;
        }
    }
}
