package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
public final class tqa {
    public boolean g;
    public boolean h;
    public int k;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean r;
    public int t;
    public int u;
    public boolean v;
    public boolean w;
    public final ArrayList a = new ArrayList();
    public final SparseArray[] b = {new SparseArray(), new SparseArray()};
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final int[] f = {0, 0};
    public final boolean[] i = {false, true};
    public final int[] j = {0, 0};
    public boolean l = true;
    public byte q = 0;
    public final ArrayList s = new ArrayList();
    public final rf9 x = new rf9();

    public final boolean a(ca7 ca7Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int f1 = ca7Var.f1();
        String str = ca7Var.Y;
        if (sparseArray.indexOfKey(f1) >= 0) {
            return false;
        }
        HashMap hashMap = this.d;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
            ArrayList arrayList2 = this.c;
            if (z) {
                arrayList2.add(0, str);
            } else {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = this.a;
        if (z) {
            arrayList.add(0, ca7Var);
            arrayList3.add(0, ca7Var);
        } else {
            arrayList.add(ca7Var);
            arrayList3.add(ca7Var);
        }
        sparseArrayArr[i].put(ca7Var.f1(), ca7Var);
        int[] iArr = this.j;
        if (!z2) {
            if (ca7Var.f1() > 0) {
                iArr[i] = Math.min(ca7Var.f1(), iArr[i]);
                this.k = Math.max(ca7Var.f1(), this.k);
            }
        } else {
            iArr[i] = Math.max(ca7Var.f1(), iArr[i]);
            this.k = Math.min(ca7Var.f1(), this.k);
        }
        if (!this.v && ca7.L4(ca7Var.k)) {
            this.v = true;
        }
        if (!this.w && ca7.S3(ca7Var.k)) {
            this.w = true;
        }
        return true;
    }

    public final ca7 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        ca7 ca7Var = (ca7) sparseArrayArr[i2].get(i);
        if (ca7Var != null) {
            String str = ca7Var.Y;
            HashMap hashMap = this.d;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                return null;
            }
            arrayList.remove(ca7Var);
            this.a.remove(ca7Var);
            sparseArrayArr[i2].remove(ca7Var.f1());
            if (arrayList.isEmpty()) {
                hashMap.remove(str);
                this.c.remove(str);
            }
            int[] iArr = this.f;
            int i3 = iArr[i2] - 1;
            iArr[i2] = i3;
            if (i3 < 0) {
                iArr[i2] = 0;
            }
            return ca7Var;
        }
        return null;
    }

    public final ArrayList c() {
        if (this.r) {
            return this.s;
        }
        return this.a;
    }

    public final int d() {
        if (this.r) {
            return this.t;
        }
        return this.m;
    }

    public final int e() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void f(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        ca7 ca7Var = (ca7) sparseArrayArr[i].get(i2);
        if (ca7Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, ca7Var);
            ca7Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }

    public final void g(boolean z) {
        if (this.r != z) {
            this.r = z;
            if (z) {
                this.t = this.m;
                this.u = this.n;
                ArrayList arrayList = this.s;
                arrayList.clear();
                arrayList.addAll(this.a);
            }
        }
    }
}
