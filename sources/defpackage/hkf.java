package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class hkf extends jd9 {
    public final byte a;
    public final Object b;

    public hkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((ppf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((ppf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((ppf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((ppf) this.b).b();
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
                iw6 iw6Var = (iw6) obj;
                long d = iw6Var.d();
                if (d != iw6Var.b) {
                    iw6Var.b = d;
                    iw6Var.b();
                    if (iw6Var.b != 0) {
                        iw6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((ppf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                a8e a8eVar = ((od1) this.b).l;
                if (a8eVar != null) {
                    rqf L = ((km2) a8eVar.b).L();
                    tgf tgfVar = new tgf(str);
                    tgfVar.b = j;
                    tgfVar.c = i;
                    tgfVar.d = j2;
                    tgfVar.e = j3;
                    sif sifVar = new sif(tgfVar);
                    sifVar.f = L.h;
                    L.d.add(sifVar);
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
                iw6 iw6Var = (iw6) this.b;
                ArrayList c = sd1.c(iArr);
                if (!iw6Var.d.equals(c)) {
                    iw6Var.h();
                    iw6Var.f.evictAll();
                    iw6Var.g.clear();
                    iw6Var.d = c;
                    iw6.a(iw6Var);
                    iw6Var.f();
                    iw6Var.e();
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
                iw6 iw6Var = (iw6) this.b;
                if (i == 0) {
                    i2 = iw6Var.d.size();
                } else {
                    i2 = iw6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((iw6) this.b).c();
                        return;
                    }
                }
                ((iw6) this.b).h();
                ((iw6) this.b).d.addAll(i2, sd1.c(iArr));
                iw6.a((iw6) this.b);
                iw6 iw6Var2 = (iw6) this.b;
                synchronized (iw6Var2.m) {
                    Iterator it = iw6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((iw6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(lw6[] lw6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                iw6 iw6Var = (iw6) this.b;
                SparseIntArray sparseIntArray = iw6Var.e;
                ArrayList arrayList = iw6Var.g;
                arrayList.clear();
                int i = 0;
                for (lw6 lw6Var : lw6VarArr) {
                    int i2 = lw6Var.b;
                    iw6Var.f.put(Integer.valueOf(i2), lw6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        iw6Var.c();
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
                iw6Var.h();
                sd1.e(arrayList2);
                iw6Var.g();
                iw6Var.e();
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
                    ((iw6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((iw6) this.b).e.get(i, -1);
                    iw6 iw6Var = (iw6) this.b;
                    if (i2 == -1) {
                        iw6Var.c();
                        return;
                    }
                    iw6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((iw6) this.b).h();
                    ((iw6) this.b).d.removeAll(sd1.c(iArr));
                    iw6.a((iw6) this.b);
                    iw6 iw6Var2 = (iw6) this.b;
                    sd1.e(arrayList);
                    synchronized (iw6Var2.m) {
                        Iterator it = iw6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((iw6) this.b).e();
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
                    ((iw6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    iw6 iw6Var = (iw6) this.b;
                    if (isEmpty) {
                        rg6 rg6Var = iw6Var.a;
                        Log.w(rg6Var.a, rg6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (iw6Var.e.get(i, -1) == -1) {
                        ((iw6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((iw6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((iw6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((iw6) this.b).h();
                iw6 iw6Var2 = (iw6) this.b;
                iw6Var2.d = arrayList;
                iw6.a(iw6Var2);
                iw6 iw6Var3 = (iw6) this.b;
                synchronized (iw6Var3.m) {
                    Iterator it = iw6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((iw6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                iw6 iw6Var = (iw6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    iw6Var.f.remove(Integer.valueOf(i2));
                    int i3 = iw6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        iw6Var.c();
                        return;
                    }
                    i = se4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                iw6Var.h();
                sd1.e(arrayList);
                iw6Var.g();
                iw6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((iw6) this.b).c();
                return;
            default:
                return;
        }
    }
}
