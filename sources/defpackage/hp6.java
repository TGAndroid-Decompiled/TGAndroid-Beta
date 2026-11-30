package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
public final class hp6 {
    public final int a;
    public boolean b;
    public final String c;
    public final rp6 d;
    public final ArrayList e = new ArrayList();
    public SparseArray f = new SparseArray();

    public hp6(int i, String str, rp6 rp6Var) {
        this.a = i;
        this.c = str;
        this.d = rp6Var;
    }

    public final void a(rp6 rp6Var) {
        this.e.add(rp6Var);
    }

    public final void b() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        rp6[] rp6VarArr = (rp6[]) arrayList.toArray(new rp6[size]);
        Arrays.sort(rp6VarArr, new am6((byte) 3));
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            rp6 rp6Var = rp6VarArr[i];
            sparseArray.append(rp6Var.C, rp6Var);
        }
        this.f = sparseArray;
    }
}
