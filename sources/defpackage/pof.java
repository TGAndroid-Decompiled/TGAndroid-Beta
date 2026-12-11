package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class pof extends oh9 {
    public final byte a;
    public final Object b;

    public pof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((xtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((xtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((xtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((xtf) this.b).b();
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
                iz6 iz6Var = (iz6) obj;
                long d = iz6Var.d();
                if (d != iz6Var.b) {
                    iz6Var.b = d;
                    iz6Var.b();
                    if (iz6Var.b != 0) {
                        iz6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((xtf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                ykd ykdVar = ((we1) this.b).l;
                if (ykdVar != null) {
                    avf M = ((ao2) ykdVar.b).M();
                    blf blfVar = new blf(str);
                    blfVar.b = j;
                    blfVar.c = i;
                    blfVar.d = j2;
                    blfVar.e = j3;
                    anf anfVar = new anf(blfVar);
                    anfVar.f = M.h;
                    M.d.add(anfVar);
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
                iz6 iz6Var = (iz6) this.b;
                ArrayList c = af1.c(iArr);
                if (!iz6Var.d.equals(c)) {
                    iz6Var.h();
                    iz6Var.f.evictAll();
                    iz6Var.g.clear();
                    iz6Var.d = c;
                    iz6.a(iz6Var);
                    iz6Var.f();
                    iz6Var.e();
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
                iz6 iz6Var = (iz6) this.b;
                if (i == 0) {
                    i2 = iz6Var.d.size();
                } else {
                    i2 = iz6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((iz6) this.b).c();
                        return;
                    }
                }
                ((iz6) this.b).h();
                ((iz6) this.b).d.addAll(i2, af1.c(iArr));
                iz6.a((iz6) this.b);
                iz6 iz6Var2 = (iz6) this.b;
                synchronized (iz6Var2.m) {
                    Iterator it = iz6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((iz6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(lz6[] lz6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                iz6 iz6Var = (iz6) this.b;
                SparseIntArray sparseIntArray = iz6Var.e;
                ArrayList arrayList = iz6Var.g;
                arrayList.clear();
                int i = 0;
                for (lz6 lz6Var : lz6VarArr) {
                    int i2 = lz6Var.b;
                    iz6Var.f.put(Integer.valueOf(i2), lz6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        iz6Var.c();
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
                iz6Var.h();
                af1.e(arrayList2);
                iz6Var.g();
                iz6Var.e();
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
                    ((iz6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((iz6) this.b).e.get(i, -1);
                    iz6 iz6Var = (iz6) this.b;
                    if (i2 == -1) {
                        iz6Var.c();
                        return;
                    }
                    iz6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((iz6) this.b).h();
                    ((iz6) this.b).d.removeAll(af1.c(iArr));
                    iz6.a((iz6) this.b);
                    iz6 iz6Var2 = (iz6) this.b;
                    af1.e(arrayList);
                    synchronized (iz6Var2.m) {
                        Iterator it = iz6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((iz6) this.b).e();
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
                    ((iz6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    iz6 iz6Var = (iz6) this.b;
                    if (isEmpty) {
                        dk6 dk6Var = iz6Var.a;
                        Log.w(dk6Var.a, dk6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (iz6Var.e.get(i, -1) == -1) {
                        ((iz6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((iz6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((iz6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((iz6) this.b).h();
                iz6 iz6Var2 = (iz6) this.b;
                iz6Var2.d = arrayList;
                iz6.a(iz6Var2);
                iz6 iz6Var3 = (iz6) this.b;
                synchronized (iz6Var3.m) {
                    Iterator it = iz6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((iz6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                iz6 iz6Var = (iz6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    iz6Var.f.remove(Integer.valueOf(i2));
                    int i3 = iz6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        iz6Var.c();
                        return;
                    }
                    i = ah4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                iz6Var.h();
                af1.e(arrayList);
                iz6Var.g();
                iz6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((iz6) this.b).c();
                return;
            default:
                return;
        }
    }
}
