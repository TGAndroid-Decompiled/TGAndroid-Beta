package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class jlf extends ne9 {
    public final byte a;
    public final Object b;

    public jlf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((rqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((rqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((rqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((rqf) this.b).b();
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
                gx6 gx6Var = (gx6) obj;
                long d = gx6Var.d();
                if (d != gx6Var.b) {
                    gx6Var.b = d;
                    gx6Var.b();
                    if (gx6Var.b != 0) {
                        gx6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((rqf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                nsd nsdVar = ((ae1) this.b).l;
                if (nsdVar != null) {
                    trf M = ((dn2) nsdVar.b).M();
                    vhf vhfVar = new vhf(str);
                    vhfVar.b = j;
                    vhfVar.c = i;
                    vhfVar.d = j2;
                    vhfVar.e = j3;
                    ujf ujfVar = new ujf(vhfVar);
                    ujfVar.f = M.h;
                    M.d.add(ujfVar);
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
                gx6 gx6Var = (gx6) this.b;
                ArrayList c = ee1.c(iArr);
                if (!gx6Var.d.equals(c)) {
                    gx6Var.h();
                    gx6Var.f.evictAll();
                    gx6Var.g.clear();
                    gx6Var.d = c;
                    gx6.a(gx6Var);
                    gx6Var.f();
                    gx6Var.e();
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
                gx6 gx6Var = (gx6) this.b;
                if (i == 0) {
                    i2 = gx6Var.d.size();
                } else {
                    i2 = gx6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((gx6) this.b).c();
                        return;
                    }
                }
                ((gx6) this.b).h();
                ((gx6) this.b).d.addAll(i2, ee1.c(iArr));
                gx6.a((gx6) this.b);
                gx6 gx6Var2 = (gx6) this.b;
                synchronized (gx6Var2.m) {
                    Iterator it = gx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((gx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(jx6[] jx6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                gx6 gx6Var = (gx6) this.b;
                SparseIntArray sparseIntArray = gx6Var.e;
                ArrayList arrayList = gx6Var.g;
                arrayList.clear();
                int i = 0;
                for (jx6 jx6Var : jx6VarArr) {
                    int i2 = jx6Var.b;
                    gx6Var.f.put(Integer.valueOf(i2), jx6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        gx6Var.c();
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
                gx6Var.h();
                ee1.e(arrayList2);
                gx6Var.g();
                gx6Var.e();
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
                    ((gx6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((gx6) this.b).e.get(i, -1);
                    gx6 gx6Var = (gx6) this.b;
                    if (i2 == -1) {
                        gx6Var.c();
                        return;
                    }
                    gx6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((gx6) this.b).h();
                    ((gx6) this.b).d.removeAll(ee1.c(iArr));
                    gx6.a((gx6) this.b);
                    gx6 gx6Var2 = (gx6) this.b;
                    ee1.e(arrayList);
                    synchronized (gx6Var2.m) {
                        Iterator it = gx6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((gx6) this.b).e();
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
                    ((gx6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    gx6 gx6Var = (gx6) this.b;
                    if (isEmpty) {
                        ph6 ph6Var = gx6Var.a;
                        Log.w(ph6Var.a, ph6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (gx6Var.e.get(i, -1) == -1) {
                        ((gx6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((gx6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((gx6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((gx6) this.b).h();
                gx6 gx6Var2 = (gx6) this.b;
                gx6Var2.d = arrayList;
                gx6.a(gx6Var2);
                gx6 gx6Var3 = (gx6) this.b;
                synchronized (gx6Var3.m) {
                    Iterator it = gx6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((gx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                gx6 gx6Var = (gx6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    gx6Var.f.remove(Integer.valueOf(i2));
                    int i3 = gx6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        gx6Var.c();
                        return;
                    }
                    i = of4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                gx6Var.h();
                ee1.e(arrayList);
                gx6Var.g();
                gx6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((gx6) this.b).c();
                return;
            default:
                return;
        }
    }
}
