package defpackage;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class c1g extends sp9 {
    public final byte a;
    public final Object b;

    public c1g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 2:
                ((k6g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 2:
                ((k6g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 2:
                ((k6g) this.b).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 2:
                ((k6g) this.b).b();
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
                t47 t47Var = (t47) obj;
                long e = t47Var.e();
                if (e != t47Var.a) {
                    t47Var.a = e;
                    t47Var.c();
                    if (t47Var.a != 0) {
                        t47Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((k6g) obj).b();
                return;
            default:
                return;
        }
    }

    @Override
    public final void h(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                zzb zzbVar = ((rf1) this.b).l;
                if (zzbVar != null) {
                    m7g N = ((pp2) zzbVar.b).N();
                    nxf nxfVar = new nxf(str);
                    nxfVar.b = j;
                    nxfVar.c = i;
                    nxfVar.d = j2;
                    nxfVar.e = j3;
                    nzf nzfVar = new nzf(nxfVar);
                    nzfVar.f = N.h;
                    N.d.add(nzfVar);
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
                t47 t47Var = (t47) this.b;
                ArrayList c = vf1.c(iArr);
                if (!((ArrayList) t47Var.d).equals(c)) {
                    t47Var.i();
                    ((d1g) t47Var.f).evictAll();
                    ((ArrayList) t47Var.g).clear();
                    t47Var.d = c;
                    t47.b(t47Var);
                    t47Var.g();
                    t47Var.f();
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
                t47 t47Var = (t47) this.b;
                if (i == 0) {
                    i2 = ((ArrayList) t47Var.d).size();
                } else {
                    i2 = ((SparseIntArray) t47Var.e).get(i, -1);
                    if (i2 == -1) {
                        ((t47) this.b).d();
                        return;
                    }
                }
                ((t47) this.b).i();
                ((ArrayList) ((t47) this.b).d).addAll(i2, vf1.c(iArr));
                t47.b((t47) this.b);
                t47 t47Var2 = (t47) this.b;
                synchronized (((Set) t47Var2.m)) {
                    Iterator it = ((Set) t47Var2.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((t47) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(d67[] d67VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                t47 t47Var = (t47) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) t47Var.e;
                ArrayList arrayList = (ArrayList) t47Var.g;
                arrayList.clear();
                int i = 0;
                for (d67 d67Var : d67VarArr) {
                    int i2 = d67Var.b;
                    ((d1g) t47Var.f).put(Integer.valueOf(i2), d67Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        t47Var.d();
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
                t47Var.i();
                vf1.e(arrayList2);
                t47Var.h();
                t47Var.f();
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
                    ((d1g) ((t47) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((t47) this.b).e).get(i, -1);
                    t47 t47Var = (t47) this.b;
                    if (i2 == -1) {
                        t47Var.d();
                        return;
                    }
                    ((SparseIntArray) t47Var.e).delete(i);
                    arrayList.add(Integer.valueOf(i2));
                }
                if (!arrayList.isEmpty()) {
                    Collections.sort(arrayList);
                    ((t47) this.b).i();
                    ((ArrayList) ((t47) this.b).d).removeAll(vf1.c(iArr));
                    t47.b((t47) this.b);
                    t47 t47Var2 = (t47) this.b;
                    vf1.e(arrayList);
                    synchronized (((Set) t47Var2.m)) {
                        Iterator it = ((Set) t47Var2.m).iterator();
                        if (it.hasNext()) {
                            if (it.next() == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                    }
                    ((t47) this.b).f();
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
                    ((ArrayList) ((t47) this.b).d).size();
                } else {
                    boolean isEmpty = arrayList2.isEmpty();
                    t47 t47Var = (t47) this.b;
                    if (isEmpty) {
                        jq6 jq6Var = (jq6) t47Var.b;
                        Log.w(jq6Var.a, jq6Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (((SparseIntArray) t47Var.e).get(i, -1) == -1) {
                        ((SparseIntArray) ((t47) this.b).e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                    }
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((t47) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((t47) this.b).d();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((t47) this.b).i();
                t47 t47Var2 = (t47) this.b;
                t47Var2.d = arrayList;
                t47.b(t47Var2);
                t47 t47Var3 = (t47) this.b;
                synchronized (((Set) t47Var3.m)) {
                    Iterator it = ((Set) t47Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
                ((t47) this.b).f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(int[] iArr) {
        switch (this.a) {
            case 1:
                t47 t47Var = (t47) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ((d1g) t47Var.f).remove(Integer.valueOf(i2));
                    int i3 = ((SparseIntArray) t47Var.e).get(i2, -1);
                    if (i3 == -1) {
                        t47Var.d();
                        return;
                    }
                    i = ny6.e(i3, i, 1, arrayList);
                }
                Collections.sort(arrayList);
                t47Var.i();
                vf1.e(arrayList);
                t47Var.h();
                t47Var.f();
                return;
            default:
                return;
        }
    }

    @Override
    public final void o() {
        switch (this.a) {
            case 1:
                ((t47) this.b).d();
                return;
            default:
                return;
        }
    }
}
