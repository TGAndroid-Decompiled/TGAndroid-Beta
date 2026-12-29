package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class u6f {
    public final int a;

    public u6f() {
        int i = v6f.K;
        v6f.K = i + 1;
        this.a = i;
    }

    public static void h(u6f u6fVar) {
        if (v6f.M == null) {
            v6f.M = new HashMap();
        }
        if (v6f.L == null) {
            v6f.L = new LongSparseArray();
        }
        Class<?> cls = u6fVar.getClass();
        if (!v6f.M.containsKey(cls)) {
            v6f.M.put(cls, u6fVar);
            v6f.L.put(u6fVar.a, u6fVar);
        }
    }

    public boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.K(v6fVar2);
    }

    public View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        n5 n5Var = new n5(i, uleVar, context);
        n5Var.setLayoutParams(euh.c(-2.0f, -1));
        return n5Var;
    }

    public boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.L(v6fVar2);
    }

    public boolean f() {
        return !(this instanceof ot9);
    }

    public boolean g() {
        return this instanceof e32;
    }

    public void a(ch9 ch9Var, View view, v6f v6fVar) {
    }

    public void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
    }
}
