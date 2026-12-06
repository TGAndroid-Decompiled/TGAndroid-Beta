package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class eof extends ug9 {
    public final byte a;
    public final Object b;

    public eof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((mtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((mtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((mtf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((mtf) this.b).b();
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
                py6 py6Var = (py6) obj;
                long d = py6Var.d();
                if (d != py6Var.b) {
                    py6Var.b = d;
                    py6Var.b();
                    if (py6Var.b != 0) {
                        py6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((mtf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                hje hjeVar = ((se1) this.b).l;
                if (hjeVar != null) {
                    puf M = ((vn2) hjeVar.b).M();
                    qkf qkfVar = new qkf(str);
                    qkfVar.b = j;
                    qkfVar.c = i;
                    qkfVar.d = j2;
                    qkfVar.e = j3;
                    pmf pmfVar = new pmf(qkfVar);
                    pmfVar.f = M.h;
                    M.d.add(pmfVar);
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
                py6 py6Var = (py6) this.b;
                ArrayList c = we1.c(iArr);
                if (!py6Var.d.equals(c)) {
                    py6Var.h();
                    py6Var.f.evictAll();
                    py6Var.g.clear();
                    py6Var.d = c;
                    py6.a(py6Var);
                    py6Var.f();
                    py6Var.e();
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
                py6 py6Var = (py6) this.b;
                if (i == 0) {
                    i2 = py6Var.d.size();
                } else {
                    i2 = py6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((py6) this.b).c();
                        return;
                    }
                }
                ((py6) this.b).h();
                ((py6) this.b).d.addAll(i2, we1.c(iArr));
                py6.a((py6) this.b);
                py6 py6Var2 = (py6) this.b;
                synchronized (py6Var2.m) {
                    Iterator it = py6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((py6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(sy6[] sy6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                py6 py6Var = (py6) this.b;
                SparseIntArray sparseIntArray = py6Var.e;
                ArrayList arrayList = py6Var.g;
                arrayList.clear();
                int i = 0;
                for (sy6 sy6Var : sy6VarArr) {
                    int i2 = sy6Var.b;
                    py6Var.f.put(Integer.valueOf(i2), sy6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        py6Var.c();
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
                py6Var.h();
                we1.e(arrayList2);
                py6Var.g();
                py6Var.e();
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
                    ((py6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((py6) this.b).e.get(i, -1);
                    py6 py6Var = (py6) this.b;
                    if (i2 == -1) {
                        py6Var.c();
                        return;
                    }
                    py6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((py6) this.b).h();
                    ((py6) this.b).d.removeAll(we1.c(iArr));
                    py6.a((py6) this.b);
                    py6 py6Var2 = (py6) this.b;
                    we1.e(arrayList);
                    synchronized (py6Var2.m) {
                        Iterator it = py6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((py6) this.b).e();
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
                    ((py6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    py6 py6Var = (py6) this.b;
                    if (isEmpty) {
                        zi6 zi6Var = py6Var.a;
                        Log.w(zi6Var.a, zi6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (py6Var.e.get(i, -1) == -1) {
                        ((py6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((py6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((py6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((py6) this.b).h();
                py6 py6Var2 = (py6) this.b;
                py6Var2.d = arrayList;
                py6.a(py6Var2);
                py6 py6Var3 = (py6) this.b;
                synchronized (py6Var3.m) {
                    Iterator it = py6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((py6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                py6 py6Var = (py6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    py6Var.f.remove(Integer.valueOf(i2));
                    int i3 = py6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        py6Var.c();
                        return;
                    }
                    i = xg4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                py6Var.h();
                we1.e(arrayList);
                py6Var.g();
                py6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((py6) this.b).c();
                return;
            default:
                return;
        }
    }
}
