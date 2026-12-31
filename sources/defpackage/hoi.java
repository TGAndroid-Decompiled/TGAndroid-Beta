package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class hoi extends he9 {
    public final byte a;
    public final Object b;

    public hoi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((pti) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((pti) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((pti) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((pti) this.b).b();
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
                kw6 kw6Var = (kw6) obj;
                long e = kw6Var.e();
                if (e != kw6Var.a) {
                    kw6Var.a = e;
                    kw6Var.c();
                    if (kw6Var.a != 0) {
                        kw6Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((pti) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                ina inaVar = ((oe1) this.b).l;
                if (inaVar != null) {
                    rui R = ((hm2) inaVar.b).R();
                    uki ukiVar = new uki(str);
                    ukiVar.b = j;
                    ukiVar.c = i;
                    ukiVar.d = j2;
                    ukiVar.e = j3;
                    smi smiVar = new smi(ukiVar);
                    smiVar.f = R.h;
                    R.d.add(smiVar);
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
                kw6 kw6Var = (kw6) this.b;
                ArrayList c = se1.c(iArr);
                if (!((ArrayList) kw6Var.d).equals(c)) {
                    kw6Var.i();
                    ((ioi) kw6Var.f).evictAll();
                    ((ArrayList) kw6Var.g).clear();
                    kw6Var.d = c;
                    kw6.b(kw6Var);
                    kw6Var.g();
                    kw6Var.f();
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
                kw6 kw6Var = (kw6) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) kw6Var.d).size();
                } else {
                    i2 = ((SparseIntArray) kw6Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((kw6) this.b).d();
                        return;
                    }
                }
                ((kw6) this.b).i();
                ((ArrayList) ((kw6) this.b).d).addAll(i2, se1.c(iArr));
                kw6.b((kw6) this.b);
                kw6 kw6Var2 = (kw6) this.b;
                synchronized (((Set) kw6Var2.m)) {
                    Iterator it = ((Set) kw6Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((kw6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(vx6[] vx6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                kw6 kw6Var = (kw6) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) kw6Var.e;
                ArrayList arrayList = (ArrayList) kw6Var.g;
                arrayList.clear();
                int i = 0;
                for (vx6 vx6Var : vx6VarArr) {
                    int i2 = vx6Var.b;
                    ((ioi) kw6Var.f).put(Integer.valueOf(i2), vx6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        kw6Var.d();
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
                kw6Var.i();
                se1.e(arrayList2);
                kw6Var.h();
                kw6Var.f();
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
                    ((ioi) ((kw6) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((kw6) this.b).e).get(i, -1);
                    kw6 kw6Var = (kw6) this.b;
                    if (i2 == -1) {
                        kw6Var.d();
                        return;
                    }
                    ((SparseIntArray) kw6Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((kw6) this.b).i();
                    ((ArrayList) ((kw6) this.b).d).removeAll(se1.c(iArr));
                    kw6.b((kw6) this.b);
                    kw6 kw6Var2 = (kw6) this.b;
                    se1.e(arrayList);
                    synchronized (((Set) kw6Var2.m)) {
                        Iterator it = ((Set) kw6Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((kw6) this.b).f();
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
                    ((ArrayList) ((kw6) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    kw6 kw6Var = (kw6) this.b;
                    if (isEmpty) {
                        ii6 ii6Var = (ii6) kw6Var.b;
                        Log.w(ii6Var.a, ii6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) kw6Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((kw6) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((kw6) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((kw6) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((kw6) this.b).i();
                kw6 kw6Var2 = (kw6) this.b;
                kw6Var2.d = arrayList;
                kw6.b(kw6Var2);
                kw6 kw6Var3 = (kw6) this.b;
                synchronized (((Set) kw6Var3.m)) {
                    Iterator it = ((Set) kw6Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((kw6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                kw6 kw6Var = (kw6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((ioi) kw6Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) kw6Var.e).get(i2, -1);
                    if (i3 == -1) {
                        kw6Var.d();
                        return;
                    }
                    i = zo6.h(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                kw6Var.i();
                se1.e(arrayList);
                kw6Var.h();
                kw6Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((kw6) this.b).d();
                return;
            default:
                return;
        }
    }
}
