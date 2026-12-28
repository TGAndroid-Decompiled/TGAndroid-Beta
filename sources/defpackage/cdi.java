package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class cdi extends zh9 {
    public final byte a;
    public final Object b;

    public cdi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((kii) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((kii) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((kii) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((kii) this.b).b();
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
                az6 az6Var = (az6) obj;
                long e = az6Var.e();
                if (e != az6Var.a) {
                    az6Var.a = e;
                    az6Var.c();
                    if (az6Var.a != 0) {
                        az6Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((kii) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                x6b x6bVar = ((cf1) this.b).l;
                if (x6bVar != null) {
                    mji P = ((un2) x6bVar.b).P();
                    o9i o9iVar = new o9i(str);
                    o9iVar.b = j;
                    o9iVar.c = i;
                    o9iVar.d = j2;
                    o9iVar.e = j3;
                    nbi nbiVar = new nbi(o9iVar);
                    nbiVar.f = P.h;
                    P.d.add(nbiVar);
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
                az6 az6Var = (az6) this.b;
                ArrayList c = gf1.c(iArr);
                if (!((ArrayList) az6Var.d).equals(c)) {
                    az6Var.i();
                    ((ddi) az6Var.f).evictAll();
                    ((ArrayList) az6Var.g).clear();
                    az6Var.d = c;
                    az6.b(az6Var);
                    az6Var.g();
                    az6Var.f();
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
                az6 az6Var = (az6) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) az6Var.d).size();
                } else {
                    i2 = ((SparseIntArray) az6Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((az6) this.b).d();
                        return;
                    }
                }
                ((az6) this.b).i();
                ((ArrayList) ((az6) this.b).d).addAll(i2, gf1.c(iArr));
                az6.b((az6) this.b);
                az6 az6Var2 = (az6) this.b;
                synchronized (((Set) az6Var2.m)) {
                    Iterator it = ((Set) az6Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((az6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(l07[] l07VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                az6 az6Var = (az6) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) az6Var.e;
                ArrayList arrayList = (ArrayList) az6Var.g;
                arrayList.clear();
                int i = 0;
                for (l07 l07Var : l07VarArr) {
                    int i2 = l07Var.b;
                    ((ddi) az6Var.f).put(Integer.valueOf(i2), l07Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        az6Var.d();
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
                az6Var.i();
                gf1.e(arrayList2);
                az6Var.h();
                az6Var.f();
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
                    ((ddi) ((az6) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((az6) this.b).e).get(i, -1);
                    az6 az6Var = (az6) this.b;
                    if (i2 == -1) {
                        az6Var.d();
                        return;
                    }
                    ((SparseIntArray) az6Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((az6) this.b).i();
                    ((ArrayList) ((az6) this.b).d).removeAll(gf1.c(iArr));
                    az6.b((az6) this.b);
                    az6 az6Var2 = (az6) this.b;
                    gf1.e(arrayList);
                    synchronized (((Set) az6Var2.m)) {
                        Iterator it = ((Set) az6Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((az6) this.b).f();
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
                    ((ArrayList) ((az6) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    az6 az6Var = (az6) this.b;
                    if (isEmpty) {
                        el6 el6Var = (el6) az6Var.b;
                        Log.w(el6Var.a, el6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) az6Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((az6) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((az6) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((az6) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((az6) this.b).i();
                az6 az6Var2 = (az6) this.b;
                az6Var2.d = arrayList;
                az6.b(az6Var2);
                az6 az6Var3 = (az6) this.b;
                synchronized (((Set) az6Var3.m)) {
                    Iterator it = ((Set) az6Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((az6) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                az6 az6Var = (az6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((ddi) az6Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) az6Var.e).get(i2, -1);
                    if (i3 == -1) {
                        az6Var.d();
                        return;
                    }
                    i = ss6.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                az6Var.i();
                gf1.e(arrayList);
                az6Var.h();
                az6Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((az6) this.b).d();
                return;
            default:
                return;
        }
    }
}
