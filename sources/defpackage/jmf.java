package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
public final class jmf extends ef9 {
    public final byte a;
    public final Object b;

    public jmf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((rrf) this.b).b();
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
                zx6 zx6Var = (zx6) obj;
                long d = zx6Var.d();
                if (d != zx6Var.b) {
                    zx6Var.b = d;
                    zx6Var.b();
                    if (zx6Var.b != 0) {
                        zx6Var.c();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((rrf) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                mhe mheVar = ((ne1) this.b).l;
                if (mheVar != null) {
                    tsf M = ((sn2) mheVar.b).M();
                    vif vifVar = new vif(str);
                    vifVar.b = j;
                    vifVar.c = i;
                    vifVar.d = j2;
                    vifVar.e = j3;
                    ukf ukfVar = new ukf(vifVar);
                    ukfVar.f = M.h;
                    M.d.add(ukfVar);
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
                zx6 zx6Var = (zx6) this.b;
                ArrayList c = re1.c(iArr);
                if (!zx6Var.d.equals(c)) {
                    zx6Var.h();
                    zx6Var.f.evictAll();
                    zx6Var.g.clear();
                    zx6Var.d = c;
                    zx6.a(zx6Var);
                    zx6Var.f();
                    zx6Var.e();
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
                zx6 zx6Var = (zx6) this.b;
                if (i == 0) {
                    i2 = zx6Var.d.size();
                } else {
                    i2 = zx6Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((zx6) this.b).c();
                        return;
                    }
                }
                ((zx6) this.b).h();
                ((zx6) this.b).d.addAll(i2, re1.c(iArr));
                zx6.a((zx6) this.b);
                zx6 zx6Var2 = (zx6) this.b;
                synchronized (zx6Var2.m) {
                    Iterator it = zx6Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((zx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(cy6[] cy6VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                zx6 zx6Var = (zx6) this.b;
                SparseIntArray sparseIntArray = zx6Var.e;
                ArrayList arrayList = zx6Var.g;
                arrayList.clear();
                int i = 0;
                for (cy6 cy6Var : cy6VarArr) {
                    int i2 = cy6Var.b;
                    zx6Var.f.put(Integer.valueOf(i2), cy6Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        zx6Var.c();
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
                zx6Var.h();
                re1.e(arrayList2);
                zx6Var.g();
                zx6Var.e();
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
                    ((zx6) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((zx6) this.b).e.get(i, -1);
                    zx6 zx6Var = (zx6) this.b;
                    if (i2 == -1) {
                        zx6Var.c();
                        return;
                    }
                    zx6Var.e.delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((zx6) this.b).h();
                    ((zx6) this.b).d.removeAll(re1.c(iArr));
                    zx6.a((zx6) this.b);
                    zx6 zx6Var2 = (zx6) this.b;
                    re1.e(arrayList);
                    synchronized (zx6Var2.m) {
                        Iterator it = zx6Var2.m.iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((zx6) this.b).e();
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
                    ((zx6) this.b).d.size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    zx6 zx6Var = (zx6) this.b;
                    if (isEmpty) {
                        ki6 ki6Var = zx6Var.a;
                        Log.w(ki6Var.a, ki6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (zx6Var.e.get(i, -1) == -1) {
                        ((zx6) this.b).e.get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((zx6) this.b).e.get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((zx6) this.b).c();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((zx6) this.b).h();
                zx6 zx6Var2 = (zx6) this.b;
                zx6Var2.d = arrayList;
                zx6.a(zx6Var2);
                zx6 zx6Var3 = (zx6) this.b;
                synchronized (zx6Var3.m) {
                    Iterator it = zx6Var3.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((zx6) this.b).e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                zx6 zx6Var = (zx6) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    zx6Var.f.remove(Integer.valueOf(i2));
                    int i3 = zx6Var.e.get(i2, -1);
                    if (i3 == -1) {
                        zx6Var.c();
                        return;
                    }
                    i = en4.g(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                zx6Var.h();
                re1.e(arrayList);
                zx6Var.g();
                zx6Var.e();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((zx6) this.b).c();
                return;
            default:
                return;
        }
    }
}
