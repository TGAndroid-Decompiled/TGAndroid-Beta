package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
public final class h1b {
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
    public final hp9 t = new hp9();

    public final boolean a(vh7 vh7Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int i1 = vh7Var.i1();
        String str = vh7Var.Y;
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
            arrayList.add(0, vh7Var);
            arrayList3.add(0, vh7Var);
        } else {
            arrayList.add(vh7Var);
            arrayList3.add(vh7Var);
        }
        sparseArrayArr[i].put(vh7Var.i1(), vh7Var);
        int[] iArr = this.j;
        if (!z2) {
            if (vh7Var.i1() > 0) {
                iArr[i] = Math.min(vh7Var.i1(), iArr[i]);
                this.k = Math.max(vh7Var.i1(), this.k);
            }
        } else {
            iArr[i] = Math.max(vh7Var.i1(), iArr[i]);
            this.k = Math.min(vh7Var.i1(), this.k);
        }
        if (!this.r && vh7.X4(vh7Var.k)) {
            this.r = true;
        }
        if (!this.s && vh7.d4(vh7Var.k)) {
            this.s = true;
        }
        return true;
    }

    public final vh7 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        vh7 vh7Var = (vh7) sparseArrayArr[i2].get(i);
        if (vh7Var != null) {
            String str = vh7Var.Y;
            HashMap hashMap = this.d;
            ArrayList arrayList = (ArrayList) hashMap.get(str);
            if (arrayList == null) {
                return null;
            }
            arrayList.remove(vh7Var);
            this.a.remove(vh7Var);
            sparseArrayArr[i2].remove(vh7Var.i1());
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
            return vh7Var;
        }
        return null;
    }

    public final int c() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void d(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        vh7 vh7Var = (vh7) sparseArrayArr[i].get(i2);
        if (vh7Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, vh7Var);
            vh7Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }
}
