package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class f2g extends kq9 {
    public final byte a;
    public final Object b;

    public f2g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((n7g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((n7g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((n7g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((n7g) this.b).b();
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
                q57 q57Var = (q57) obj;
                long e = q57Var.e();
                if (e != q57Var.a) {
                    q57Var.a = e;
                    q57Var.c();
                    if (q57Var.a != 0) {
                        q57Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((n7g) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                awd awdVar = ((pg1) this.b).l;
                if (awdVar != null) {
                    p8g M = ((pq2) awdVar.b).M();
                    ryf ryfVar = new ryf(str);
                    ryfVar.b = j;
                    ryfVar.c = i;
                    ryfVar.d = j2;
                    ryfVar.e = j3;
                    q0g q0gVar = new q0g(ryfVar);
                    q0gVar.f = M.h;
                    M.d.add(q0gVar);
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
                q57 q57Var = (q57) this.b;
                ArrayList c = tg1.c(iArr);
                if (!((ArrayList) q57Var.d).equals(c)) {
                    q57Var.i();
                    ((g2g) q57Var.f).evictAll();
                    ((ArrayList) q57Var.g).clear();
                    q57Var.d = c;
                    q57.b(q57Var);
                    q57Var.g();
                    q57Var.f();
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
                q57 q57Var = (q57) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) q57Var.d).size();
                } else {
                    i2 = ((SparseIntArray) q57Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((q57) this.b).d();
                        return;
                    }
                }
                ((q57) this.b).i();
                ((ArrayList) ((q57) this.b).d).addAll(i2, tg1.c(iArr));
                q57.b((q57) this.b);
                q57 q57Var2 = (q57) this.b;
                synchronized (((Set) q57Var2.m)) {
                    Iterator it = ((Set) q57Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((q57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(a77[] a77VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                q57 q57Var = (q57) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) q57Var.e;
                ArrayList arrayList = (ArrayList) q57Var.g;
                arrayList.clear();
                int i = 0;
                for (a77 a77Var : a77VarArr) {
                    int i2 = a77Var.b;
                    ((g2g) q57Var.f).put(Integer.valueOf(i2), a77Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        q57Var.d();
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
                q57Var.i();
                tg1.e(arrayList2);
                q57Var.h();
                q57Var.f();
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
                    ((g2g) ((q57) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((q57) this.b).e).get(i, -1);
                    q57 q57Var = (q57) this.b;
                    if (i2 == -1) {
                        q57Var.d();
                        return;
                    }
                    ((SparseIntArray) q57Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((q57) this.b).i();
                    ((ArrayList) ((q57) this.b).d).removeAll(tg1.c(iArr));
                    q57.b((q57) this.b);
                    q57 q57Var2 = (q57) this.b;
                    tg1.e(arrayList);
                    synchronized (((Set) q57Var2.m)) {
                        Iterator it = ((Set) q57Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((q57) this.b).f();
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
                    ((ArrayList) ((q57) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    q57 q57Var = (q57) this.b;
                    if (isEmpty) {
                        pr6 pr6Var = (pr6) q57Var.b;
                        Log.w(pr6Var.a, pr6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) q57Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((q57) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((q57) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((q57) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((q57) this.b).i();
                q57 q57Var2 = (q57) this.b;
                q57Var2.d = arrayList;
                q57.b(q57Var2);
                q57 q57Var3 = (q57) this.b;
                synchronized (((Set) q57Var3.m)) {
                    Iterator it = ((Set) q57Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((q57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                q57 q57Var = (q57) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((g2g) q57Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) q57Var.e).get(i2, -1);
                    if (i3 == -1) {
                        q57Var.d();
                        return;
                    }
                    i = jz6.f(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                q57Var.i();
                tg1.e(arrayList);
                q57Var.h();
                q57Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((q57) this.b).d();
                return;
            default:
                return;
        }
    }
}
