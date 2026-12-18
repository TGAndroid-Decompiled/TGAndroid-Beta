package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
public final class b0b {
    public boolean g;
    public boolean h;
    public int k;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean r;
    public boolean s;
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
    public final un9 t = new un9();

    public final boolean a(ug7 ug7Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int f1 = ug7Var.f1();
        String str = ug7Var.Y;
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
            arrayList.add(0, ug7Var);
            arrayList3.add(0, ug7Var);
        } else {
            arrayList.add(ug7Var);
            arrayList3.add(ug7Var);
        }
        sparseArrayArr[i].put(ug7Var.f1(), ug7Var);
        int[] iArr = this.j;
        if (!z2) {
            if (ug7Var.f1() > 0) {
                iArr[i] = Math.min(ug7Var.f1(), iArr[i]);
                this.k = Math.max(ug7Var.f1(), this.k);
            }
        } else {
            iArr[i] = Math.max(ug7Var.f1(), iArr[i]);
            this.k = Math.min(ug7Var.f1(), this.k);
        }
        if (!this.r && ug7.Q4(ug7Var.k)) {
            this.r = true;
        }
        if (!this.s && ug7.W3(ug7Var.k)) {
            this.s = true;
        }
        return true;
    }

    public final ug7 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        ug7 ug7Var = (ug7) sparseArrayArr[i2].get(i);
        if (ug7Var != null) {
            String str = ug7Var.Y;
            HashMap hashMap = this.d;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                return null;
            }
            arrayList.remove(ug7Var);
            this.a.remove(ug7Var);
            sparseArrayArr[i2].remove(ug7Var.f1());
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
            return ug7Var;
        }
        return null;
    }

    public final int c() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void d(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        ug7 ug7Var = (ug7) sparseArrayArr[i].get(i2);
        if (ug7Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, ug7Var);
            ug7Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }
}
