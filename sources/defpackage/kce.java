package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class kce {
    public final int a;

    public kce() {
        int i = lce.K;
        lce.K = i + 1;
        this.a = i;
    }

    public static void h(kce kceVar) {
        if (lce.M == null) {
            lce.M = new HashMap();
        }
        if (lce.L == null) {
            lce.L = new LongSparseArray();
        }
        Class<?> cls = kceVar.getClass();
        if (!lce.M.containsKey(cls)) {
            lce.M.put(cls, kceVar);
            lce.L.put(kceVar.a, kceVar);
        }
    }

    public boolean c(lce lceVar, lce lceVar2) {
        return lceVar.K(lceVar2);
    }

    public View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        o5 o5Var = new o5(i, krdVar, context);
        o5Var.setLayoutParams(tzg.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(lce lceVar, lce lceVar2) {
        return lceVar.L(lceVar2);
    }

    public boolean f() {
        return !(this instanceof d1a);
    }

    public boolean g() {
        return this instanceof b52;
    }

    public void a(oo9 oo9Var, View view, lce lceVar) {
    }

    public void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
    }
}
