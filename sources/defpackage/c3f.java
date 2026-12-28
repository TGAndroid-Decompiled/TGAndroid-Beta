package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class c3f {
    public final int a;

    public c3f() {
        int i = d3f.K;
        d3f.K = i + 1;
        this.a = i;
    }

    public static void h(c3f c3fVar) {
        if (d3f.M == null) {
            d3f.M = new HashMap();
        }
        if (d3f.L == null) {
            d3f.L = new LongSparseArray();
        }
        Class<?> cls = c3fVar.getClass();
        if (!d3f.M.containsKey(cls)) {
            d3f.M.put(cls, c3fVar);
            d3f.L.put(c3fVar.a, c3fVar);
        }
    }

    public boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.K(d3fVar2);
    }

    public View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        n5 n5Var = new n5(i, wieVar, context);
        n5Var.setLayoutParams(nqh.c(-2.0f, -1));
        return n5Var;
    }

    public boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.L(d3fVar2);
    }

    public boolean f() {
        return !(this instanceof wr9);
    }

    public boolean g() {
        return this instanceof d32;
    }

    public void a(kf9 kf9Var, View view, d3f d3fVar) {
    }

    public void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
    }
}
