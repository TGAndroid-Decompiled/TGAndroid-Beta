package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class sqf extends ti9 {
    public final byte a;
    public final Object b;

    public sqf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((awf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((awf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((awf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((awf) this.b).b();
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
                g07 g07Var = (g07) obj;
                long d = g07Var.d();
                if (d != g07Var.b) {
                    g07Var.b = d;
                    g07Var.b();
                    if (g07Var.b != 0) {
                        g07Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((awf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                ajd ajdVar = ((af1) this.b).l;
                if (ajdVar != null) {
                    cxf M = ((mo2) ajdVar.b).M();
                    dnf dnfVar = new dnf(str);
                    dnfVar.b = j;
                    dnfVar.c = i;
                    dnfVar.d = j2;
                    dnfVar.e = j3;
                    cpf cpfVar = new cpf(dnfVar);
                    cpfVar.f = M.h;
                    M.d.add(cpfVar);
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
                g07 g07Var = (g07) this.b;
                ArrayList c = ef1.c(iArr);
                if (!g07Var.d.equals(c)) {
                    g07Var.h();
                    g07Var.f.evictAll();
                    g07Var.g.clear();
                    g07Var.d = c;
                    g07.a(g07Var);
                    g07Var.f();
                    g07Var.e();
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
                g07 g07Var = (g07) this.b;
                if (i == 0) {
                    i2 = g07Var.d.size();
                } else {
                    i2 = g07Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((g07) this.b).c();
                        return;
                    }
                }
                ((g07) this.b).h();
                ((g07) this.b).d.addAll(i2, ef1.c(iArr));
                g07.a((g07) this.b);
                g07 g07Var2 = (g07) this.b;
                synchronized (g07Var2.m) {
                    Iterator it = g07Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((g07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(j07[] j07VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                g07 g07Var = (g07) this.b;
                SparseIntArray sparseIntArray = g07Var.e;
                ArrayList arrayList = g07Var.g;
                arrayList.clear();
                int i = 0;
                for (j07 j07Var : j07VarArr) {
                    int i2 = j07Var.b;
                    g07Var.f.put(Integer.valueOf(i2), j07Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        g07Var.c();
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
                g07Var.h();
                ef1.e(arrayList2);
                g07Var.g();
                g07Var.e();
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
                    ((g07) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((g07) this.b).e.get(i, -1);
                    g07 g07Var = (g07) this.b;
                    if (i2 == -1) {
                        g07Var.c();
                        return;
                    }
                    g07Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((g07) this.b).h();
                    ((g07) this.b).d.removeAll(ef1.c(iArr));
                    g07.a((g07) this.b);
                    g07 g07Var2 = (g07) this.b;
                    ef1.e(arrayList);
                    synchronized (g07Var2.m) {
                        Iterator it = g07Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((g07) this.b).e();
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
                    ((g07) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    g07 g07Var = (g07) this.b;
                    if (isEmpty) {
                        bl6 bl6Var = g07Var.a;
                        Log.w(bl6Var.a, bl6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (g07Var.e.get(i, -1) == -1) {
                        ((g07) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((g07) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((g07) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((g07) this.b).h();
                g07 g07Var2 = (g07) this.b;
                g07Var2.d = arrayList;
                g07.a(g07Var2);
                g07 g07Var3 = (g07) this.b;
                synchronized (g07Var3.m) {
                    Iterator it = g07Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((g07) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                g07 g07Var = (g07) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    g07Var.f.remove(Integer.valueOf(i2));
                    int i3 = g07Var.e.get(i2, -1);
                    if (i3 == -1) {
                        g07Var.c();
                        return;
                    }
                    i = io4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                g07Var.h();
                ef1.e(arrayList);
                g07Var.g();
                g07Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((g07) this.b).c();
                return;
            default:
                return;
        }
    }
}
