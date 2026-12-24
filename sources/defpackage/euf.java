package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class euf extends rk9 {
    public final byte a;
    public final Object b;

    public euf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((mzf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((mzf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((mzf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((mzf) this.b).b();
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
                l17 l17Var = (l17) obj;
                long d = l17Var.d();
                if (d != l17Var.b) {
                    l17Var.b = d;
                    l17Var.b();
                    if (l17Var.b != 0) {
                        l17Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((mzf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                rdd rddVar = ((we1) this.b).l;
                if (rddVar != null) {
                    o0g K = ((ko2) rddVar.b).K();
                    qqf qqfVar = new qqf(str);
                    qqfVar.b = j;
                    qqfVar.c = i;
                    qqfVar.d = j2;
                    qqfVar.e = j3;
                    psf psfVar = new psf(qqfVar);
                    psfVar.f = K.h;
                    K.d.add(psfVar);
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
                l17 l17Var = (l17) this.b;
                ArrayList c = af1.c(iArr);
                if (!l17Var.d.equals(c)) {
                    l17Var.h();
                    l17Var.f.evictAll();
                    l17Var.g.clear();
                    l17Var.d = c;
                    l17.a(l17Var);
                    l17Var.f();
                    l17Var.e();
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
                l17 l17Var = (l17) this.b;
                if (i == 0) {
                    i2 = l17Var.d.size();
                } else {
                    i2 = l17Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((l17) this.b).c();
                        return;
                    }
                }
                ((l17) this.b).h();
                ((l17) this.b).d.addAll(i2, af1.c(iArr));
                l17.a((l17) this.b);
                l17 l17Var2 = (l17) this.b;
                synchronized (l17Var2.m) {
                    Iterator it = l17Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((l17) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(o17[] o17VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                l17 l17Var = (l17) this.b;
                SparseIntArray sparseIntArray = l17Var.e;
                ArrayList arrayList = l17Var.g;
                arrayList.clear();
                int i = 0;
                for (o17 o17Var : o17VarArr) {
                    int i2 = o17Var.b;
                    l17Var.f.put(Integer.valueOf(i2), o17Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        l17Var.c();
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
                l17Var.h();
                af1.e(arrayList2);
                l17Var.g();
                l17Var.e();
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
                    ((l17) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((l17) this.b).e.get(i, -1);
                    l17 l17Var = (l17) this.b;
                    if (i2 == -1) {
                        l17Var.c();
                        return;
                    }
                    l17Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((l17) this.b).h();
                    ((l17) this.b).d.removeAll(af1.c(iArr));
                    l17.a((l17) this.b);
                    l17 l17Var2 = (l17) this.b;
                    af1.e(arrayList);
                    synchronized (l17Var2.m) {
                        Iterator it = l17Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((l17) this.b).e();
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
                    ((l17) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    l17 l17Var = (l17) this.b;
                    if (isEmpty) {
                        ql6 ql6Var = l17Var.a;
                        Log.w(ql6Var.a, ql6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (l17Var.e.get(i, -1) == -1) {
                        ((l17) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((l17) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((l17) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((l17) this.b).h();
                l17 l17Var2 = (l17) this.b;
                l17Var2.d = arrayList;
                l17.a(l17Var2);
                l17 l17Var3 = (l17) this.b;
                synchronized (l17Var3.m) {
                    Iterator it = l17Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((l17) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                l17 l17Var = (l17) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    l17Var.f.remove(Integer.valueOf(i2));
                    int i3 = l17Var.e.get(i2, -1);
                    if (i3 == -1) {
                        l17Var.c();
                        return;
                    }
                    i = ho4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                l17Var.h();
                af1.e(arrayList);
                l17Var.g();
                l17Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((l17) this.b).c();
                return;
            default:
                return;
        }
    }
}
