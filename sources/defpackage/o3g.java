package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class o3g extends kr9 {
    public final byte a;
    public final Object b;

    public o3g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((w8g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((w8g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((w8g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((w8g) this.b).b();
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
                f67 f67Var = (f67) obj;
                long e = f67Var.e();
                if (e != f67Var.a) {
                    f67Var.a = e;
                    f67Var.c();
                    if (f67Var.a != 0) {
                        f67Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((w8g) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                jxd jxdVar = ((rg1) this.b).l;
                if (jxdVar != null) {
                    y9g M = ((rq2) jxdVar.b).M();
                    a0g a0gVar = new a0g(str);
                    a0gVar.b = j;
                    a0gVar.c = i;
                    a0gVar.d = j2;
                    a0gVar.e = j3;
                    z1g z1gVar = new z1g(a0gVar);
                    z1gVar.f = M.h;
                    M.d.add(z1gVar);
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
                f67 f67Var = (f67) this.b;
                ArrayList c = vg1.c(iArr);
                if (!((ArrayList) f67Var.d).equals(c)) {
                    f67Var.i();
                    ((p3g) f67Var.f).evictAll();
                    ((ArrayList) f67Var.g).clear();
                    f67Var.d = c;
                    f67.b(f67Var);
                    f67Var.g();
                    f67Var.f();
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
                f67 f67Var = (f67) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) f67Var.d).size();
                } else {
                    i2 = ((SparseIntArray) f67Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((f67) this.b).d();
                        return;
                    }
                }
                ((f67) this.b).i();
                ((ArrayList) ((f67) this.b).d).addAll(i2, vg1.c(iArr));
                f67.b((f67) this.b);
                f67 f67Var2 = (f67) this.b;
                synchronized (((Set) f67Var2.m)) {
                    Iterator it = ((Set) f67Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((f67) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(p77[] p77VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                f67 f67Var = (f67) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) f67Var.e;
                ArrayList arrayList = (ArrayList) f67Var.g;
                arrayList.clear();
                int i = 0;
                for (p77 p77Var : p77VarArr) {
                    int i2 = p77Var.b;
                    ((p3g) f67Var.f).put(Integer.valueOf(i2), p77Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        f67Var.d();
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
                f67Var.i();
                vg1.e(arrayList2);
                f67Var.h();
                f67Var.f();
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
                    ((p3g) ((f67) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((f67) this.b).e).get(i, -1);
                    f67 f67Var = (f67) this.b;
                    if (i2 == -1) {
                        f67Var.d();
                        return;
                    }
                    ((SparseIntArray) f67Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((f67) this.b).i();
                    ((ArrayList) ((f67) this.b).d).removeAll(vg1.c(iArr));
                    f67.b((f67) this.b);
                    f67 f67Var2 = (f67) this.b;
                    vg1.e(arrayList);
                    synchronized (((Set) f67Var2.m)) {
                        Iterator it = ((Set) f67Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((f67) this.b).f();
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
                    ((ArrayList) ((f67) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    f67 f67Var = (f67) this.b;
                    if (isEmpty) {
                        sr6 sr6Var = (sr6) f67Var.b;
                        Log.w(sr6Var.a, sr6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) f67Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((f67) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((f67) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((f67) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((f67) this.b).i();
                f67 f67Var2 = (f67) this.b;
                f67Var2.d = arrayList;
                f67.b(f67Var2);
                f67 f67Var3 = (f67) this.b;
                synchronized (((Set) f67Var3.m)) {
                    Iterator it = ((Set) f67Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((f67) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                f67 f67Var = (f67) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((p3g) f67Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) f67Var.e).get(i2, -1);
                    if (i3 == -1) {
                        f67Var.d();
                        return;
                    }
                    i = yz6.e(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                f67Var.i();
                vg1.e(arrayList);
                f67Var.h();
                f67Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((f67) this.b).d();
                return;
            default:
                return;
        }
    }
}
