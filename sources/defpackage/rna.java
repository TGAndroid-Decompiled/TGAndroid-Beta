package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
public final class rna {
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
    public final nc9 x = new nc9();

    public final boolean a(z77 z77Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int e1 = z77Var.e1();
        String str = z77Var.Y;
        if (sparseArray.indexOfKey(e1) >= 0) {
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
            arrayList.add(0, z77Var);
            arrayList3.add(0, z77Var);
        } else {
            arrayList.add(z77Var);
            arrayList3.add(z77Var);
        }
        sparseArrayArr[i].put(z77Var.e1(), z77Var);
        int[] iArr = this.j;
        if (!z2) {
            if (z77Var.e1() > 0) {
                iArr[i] = Math.min(z77Var.e1(), iArr[i]);
                this.k = Math.max(z77Var.e1(), this.k);
            }
        } else {
            iArr[i] = Math.max(z77Var.e1(), iArr[i]);
            this.k = Math.min(z77Var.e1(), this.k);
        }
        if (!this.v && z77.K4(z77Var.k)) {
            this.v = true;
        }
        if (!this.w && z77.R3(z77Var.k)) {
            this.w = true;
        }
        return true;
    }

    public final z77 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        z77 z77Var = (z77) sparseArrayArr[i2].get(i);
        if (z77Var != null) {
            String str = z77Var.Y;
            HashMap hashMap = this.d;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                return null;
            }
            arrayList.remove(z77Var);
            this.a.remove(z77Var);
            sparseArrayArr[i2].remove(z77Var.e1());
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
            return z77Var;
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
        z77 z77Var = (z77) sparseArrayArr[i].get(i2);
        if (z77Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, z77Var);
            z77Var.k.id = i3;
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
