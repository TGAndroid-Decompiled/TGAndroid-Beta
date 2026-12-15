package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class fic {
    public final int a;

    public fic() {
        int i = gic.K;
        gic.K = i + 1;
        this.a = i;
    }

    public static void h(fic ficVar) {
        if (gic.M == null) {
            gic.M = new HashMap();
        }
        if (gic.L == null) {
            gic.L = new LongSparseArray();
        }
        Class<?> cls = ficVar.getClass();
        if (!gic.M.containsKey(cls)) {
            gic.M.put(cls, ficVar);
            gic.L.put(ficVar.a, ficVar);
        }
    }

    public boolean c(gic gicVar, gic gicVar2) {
        return gicVar.K(gicVar2);
    }

    public View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        o5 o5Var = new o5(i, yxbVar, context);
        o5Var.setLayoutParams(h3f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(gic gicVar, gic gicVar2) {
        return gicVar.L(gicVar2);
    }

    public boolean f() {
        return !(this instanceof ts9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(dg9 dg9Var, View view, gic gicVar) {
    }

    public void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
    }
}
