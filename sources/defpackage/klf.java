package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class klf extends oe9 {
    public final byte a;
    public final Object b;

    public klf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((sqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((sqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((sqf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((sqf) this.b).b();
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
                fx6 fx6Var = (fx6) obj;
                long d = fx6Var.d();
                if (d != fx6Var.b) {
                    fx6Var.b = d;
                    fx6Var.b();
                    if (fx6Var.b != 0) {
                        fx6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((sqf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                osd osdVar = ((ae1) this.b).l;
                if (osdVar != null) {
                    urf M = ((dn2) osdVar.b).M();
                    whf whfVar = new whf(str);
                    whfVar.b = j;
                    whfVar.c = i;
                    whfVar.d = j2;
                    whfVar.e = j3;
                    vjf vjfVar = new vjf(whfVar);
                    vjfVar.f = M.h;
                    M.d.add(vjfVar);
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
                fx6 fx6Var = (fx6) this.b;
                ArrayList c = ee1.c(iArr);
                if (!fx6Var.d.equals(c)) {
                    fx6Var.h();
                    fx6Var.f.evictAll();
                    fx6Var.g.clear();
                    fx6Var.d = c;
                    fx6.a(fx6Var);
                    fx6Var.f();
                    fx6Var.e();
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
                fx6 fx6Var = (fx6) this.b;
                if (i == 0) {
                    i2 = fx6Var.d.size();
                } else {
                    i2 = fx6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((fx6) this.b).c();
                        return;
                    }
                }
                ((fx6) this.b).h();
                ((fx6) this.b).d.addAll(i2, ee1.c(iArr));
                fx6.a((fx6) this.b);
                fx6 fx6Var2 = (fx6) this.b;
                synchronized (fx6Var2.m) {
                    Iterator it = fx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((fx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(ix6[] ix6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                fx6 fx6Var = (fx6) this.b;
                SparseIntArray sparseIntArray = fx6Var.e;
                ArrayList arrayList = fx6Var.g;
                arrayList.clear();
                int i = 0;
                for (ix6 ix6Var : ix6VarArr) {
                    int i2 = ix6Var.b;
                    fx6Var.f.put(Integer.valueOf(i2), ix6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        fx6Var.c();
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
                fx6Var.h();
                ee1.e(arrayList2);
                fx6Var.g();
                fx6Var.e();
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
                    ((fx6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((fx6) this.b).e.get(i, -1);
                    fx6 fx6Var = (fx6) this.b;
                    if (i2 == -1) {
                        fx6Var.c();
                        return;
                    }
                    fx6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((fx6) this.b).h();
                    ((fx6) this.b).d.removeAll(ee1.c(iArr));
                    fx6.a((fx6) this.b);
                    fx6 fx6Var2 = (fx6) this.b;
                    ee1.e(arrayList);
                    synchronized (fx6Var2.m) {
                        Iterator it = fx6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((fx6) this.b).e();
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
                    ((fx6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    fx6 fx6Var = (fx6) this.b;
                    if (isEmpty) {
                        oh6 oh6Var = fx6Var.a;
                        Log.w(oh6Var.a, oh6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (fx6Var.e.get(i, -1) == -1) {
                        ((fx6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((fx6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((fx6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((fx6) this.b).h();
                fx6 fx6Var2 = (fx6) this.b;
                fx6Var2.d = arrayList;
                fx6.a(fx6Var2);
                fx6 fx6Var3 = (fx6) this.b;
                synchronized (fx6Var3.m) {
                    Iterator it = fx6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((fx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                fx6 fx6Var = (fx6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    fx6Var.f.remove(Integer.valueOf(i2));
                    int i3 = fx6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        fx6Var.c();
                        return;
                    }
                    i = nf4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                fx6Var.h();
                ee1.e(arrayList);
                fx6Var.g();
                fx6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((fx6) this.b).c();
                return;
            default:
                return;
        }
    }
}
