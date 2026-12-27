package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class umh extends er9 {
    public final byte a;
    public final Object b;

    public umh(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((dsh) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((dsh) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((dsh) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((dsh) this.b).b();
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
                y57 y57Var = (y57) obj;
                long e = y57Var.e();
                if (e != y57Var.a) {
                    y57Var.a = e;
                    y57Var.c();
                    if (y57Var.a != 0) {
                        y57Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((dsh) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                tee teeVar = ((lg1) this.b).l;
                if (teeVar != null) {
                    fth L = ((jq2) teeVar.b).L();
                    gjh gjhVar = new gjh(str);
                    gjhVar.b = j;
                    gjhVar.c = i;
                    gjhVar.d = j2;
                    gjhVar.e = j3;
                    flh flhVar = new flh(gjhVar);
                    flhVar.f = L.h;
                    L.d.add(flhVar);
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
                y57 y57Var = (y57) this.b;
                ArrayList c = pg1.c(iArr);
                if (!((ArrayList) y57Var.d).equals(c)) {
                    y57Var.i();
                    ((vmh) y57Var.f).evictAll();
                    ((ArrayList) y57Var.g).clear();
                    y57Var.d = c;
                    y57.b(y57Var);
                    y57Var.g();
                    y57Var.f();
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
                y57 y57Var = (y57) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) y57Var.d).size();
                } else {
                    i2 = ((SparseIntArray) y57Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((y57) this.b).d();
                        return;
                    }
                }
                ((y57) this.b).i();
                ((ArrayList) ((y57) this.b).d).addAll(i2, pg1.c(iArr));
                y57.b((y57) this.b);
                y57 y57Var2 = (y57) this.b;
                synchronized (((Set) y57Var2.m)) {
                    Iterator it = ((Set) y57Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((y57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(i77[] i77VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                y57 y57Var = (y57) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) y57Var.e;
                ArrayList arrayList = (ArrayList) y57Var.g;
                arrayList.clear();
                int i = 0;
                for (i77 i77Var : i77VarArr) {
                    int i2 = i77Var.b;
                    ((vmh) y57Var.f).put(Integer.valueOf(i2), i77Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        y57Var.d();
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
                y57Var.i();
                pg1.e(arrayList2);
                y57Var.h();
                y57Var.f();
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
                    ((vmh) ((y57) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((y57) this.b).e).get(i, -1);
                    y57 y57Var = (y57) this.b;
                    if (i2 == -1) {
                        y57Var.d();
                        return;
                    }
                    ((SparseIntArray) y57Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((y57) this.b).i();
                    ((ArrayList) ((y57) this.b).d).removeAll(pg1.c(iArr));
                    y57.b((y57) this.b);
                    y57 y57Var2 = (y57) this.b;
                    pg1.e(arrayList);
                    synchronized (((Set) y57Var2.m)) {
                        Iterator it = ((Set) y57Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((y57) this.b).f();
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
                    ((ArrayList) ((y57) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    y57 y57Var = (y57) this.b;
                    if (isEmpty) {
                        lr6 lr6Var = (lr6) y57Var.b;
                        Log.w(lr6Var.a, lr6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) y57Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((y57) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((y57) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((y57) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((y57) this.b).i();
                y57 y57Var2 = (y57) this.b;
                y57Var2.d = arrayList;
                y57.b(y57Var2);
                y57 y57Var3 = (y57) this.b;
                synchronized (((Set) y57Var3.m)) {
                    Iterator it = ((Set) y57Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((y57) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                y57 y57Var = (y57) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((vmh) y57Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) y57Var.e).get(i2, -1);
                    if (i3 == -1) {
                        y57Var.d();
                        return;
                    }
                    i = qz6.f(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                y57Var.i();
                pg1.e(arrayList);
                y57Var.h();
                y57Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((y57) this.b).d();
                return;
            default:
                return;
        }
    }
}
