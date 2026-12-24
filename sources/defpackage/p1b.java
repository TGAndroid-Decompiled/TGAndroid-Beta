package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
public final class p1b {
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
    public final np9 t = new np9();

    public final boolean a(fi7 fi7Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int i1 = fi7Var.i1();
        String str = fi7Var.Y;
        if (sparseArray.indexOfKey(i1) >= 0) {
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
            arrayList.add(0, fi7Var);
            arrayList3.add(0, fi7Var);
        } else {
            arrayList.add(fi7Var);
            arrayList3.add(fi7Var);
        }
        sparseArrayArr[i].put(fi7Var.i1(), fi7Var);
        int[] iArr = this.j;
        if (!z2) {
            if (fi7Var.i1() > 0) {
                iArr[i] = Math.min(fi7Var.i1(), iArr[i]);
                this.k = Math.max(fi7Var.i1(), this.k);
            }
        } else {
            iArr[i] = Math.max(fi7Var.i1(), iArr[i]);
            this.k = Math.min(fi7Var.i1(), this.k);
        }
        if (!this.r && fi7.X4(fi7Var.k)) {
            this.r = true;
        }
        if (!this.s && fi7.d4(fi7Var.k)) {
            this.s = true;
        }
        return true;
    }

    public final fi7 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        fi7 fi7Var = (fi7) sparseArrayArr[i2].get(i);
        if (fi7Var != null) {
            String str = fi7Var.Y;
            HashMap hashMap = this.d;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                return null;
            }
            arrayList.remove(fi7Var);
            this.a.remove(fi7Var);
            sparseArrayArr[i2].remove(fi7Var.i1());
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
            return fi7Var;
        }
        return null;
    }

    public final int c() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void d(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        fi7 fi7Var = (fi7) sparseArrayArr[i].get(i2);
        if (fi7Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, fi7Var);
            fi7Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }
}
