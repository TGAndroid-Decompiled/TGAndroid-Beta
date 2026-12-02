package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class kmf extends ef9 {
    public final byte a;
    public final Object b;

    public kmf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((srf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((srf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((srf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((srf) this.b).b();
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
                yx6 yx6Var = (yx6) obj;
                long d = yx6Var.d();
                if (d != yx6Var.b) {
                    yx6Var.b = d;
                    yx6Var.b();
                    if (yx6Var.b != 0) {
                        yx6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((srf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                nhe nheVar = ((me1) this.b).l;
                if (nheVar != null) {
                    usf M = ((rn2) nheVar.b).M();
                    wif wifVar = new wif(str);
                    wifVar.b = j;
                    wifVar.c = i;
                    wifVar.d = j2;
                    wifVar.e = j3;
                    vkf vkfVar = new vkf(wifVar);
                    vkfVar.f = M.h;
                    M.d.add(vkfVar);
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
                yx6 yx6Var = (yx6) this.b;
                ArrayList c = qe1.c(iArr);
                if (!yx6Var.d.equals(c)) {
                    yx6Var.h();
                    yx6Var.f.evictAll();
                    yx6Var.g.clear();
                    yx6Var.d = c;
                    yx6.a(yx6Var);
                    yx6Var.f();
                    yx6Var.e();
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
                yx6 yx6Var = (yx6) this.b;
                if (i == 0) {
                    i2 = yx6Var.d.size();
                } else {
                    i2 = yx6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((yx6) this.b).c();
                        return;
                    }
                }
                ((yx6) this.b).h();
                ((yx6) this.b).d.addAll(i2, qe1.c(iArr));
                yx6.a((yx6) this.b);
                yx6 yx6Var2 = (yx6) this.b;
                synchronized (yx6Var2.m) {
                    Iterator it = yx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((yx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(by6[] by6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                yx6 yx6Var = (yx6) this.b;
                SparseIntArray sparseIntArray = yx6Var.e;
                ArrayList arrayList = yx6Var.g;
                arrayList.clear();
                int i = 0;
                for (by6 by6Var : by6VarArr) {
                    int i2 = by6Var.b;
                    yx6Var.f.put(Integer.valueOf(i2), by6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        yx6Var.c();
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
                yx6Var.h();
                qe1.e(arrayList2);
                yx6Var.g();
                yx6Var.e();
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
                    ((yx6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((yx6) this.b).e.get(i, -1);
                    yx6 yx6Var = (yx6) this.b;
                    if (i2 == -1) {
                        yx6Var.c();
                        return;
                    }
                    yx6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((yx6) this.b).h();
                    ((yx6) this.b).d.removeAll(qe1.c(iArr));
                    yx6.a((yx6) this.b);
                    yx6 yx6Var2 = (yx6) this.b;
                    qe1.e(arrayList);
                    synchronized (yx6Var2.m) {
                        Iterator it = yx6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((yx6) this.b).e();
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
                    ((yx6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    yx6 yx6Var = (yx6) this.b;
                    if (isEmpty) {
                        ji6 ji6Var = yx6Var.a;
                        Log.w(ji6Var.a, ji6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (yx6Var.e.get(i, -1) == -1) {
                        ((yx6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((yx6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((yx6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((yx6) this.b).h();
                yx6 yx6Var2 = (yx6) this.b;
                yx6Var2.d = arrayList;
                yx6.a(yx6Var2);
                yx6 yx6Var3 = (yx6) this.b;
                synchronized (yx6Var3.m) {
                    Iterator it = yx6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((yx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                yx6 yx6Var = (yx6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    yx6Var.f.remove(Integer.valueOf(i2));
                    int i3 = yx6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        yx6Var.c();
                        return;
                    }
                    i = jg4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                yx6Var.h();
                qe1.e(arrayList);
                yx6Var.g();
                yx6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((yx6) this.b).c();
                return;
            default:
                return;
        }
    }
}
