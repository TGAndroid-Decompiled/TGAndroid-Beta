package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class rgc {
    public final int a;

    public rgc() {
        int i = sgc.K;
        sgc.K = i + 1;
        this.a = i;
    }

    public static void h(rgc rgcVar) {
        if (sgc.M == null) {
            sgc.M = new HashMap();
        }
        if (sgc.L == null) {
            sgc.L = new LongSparseArray();
        }
        Class<?> cls = rgcVar.getClass();
        if (!sgc.M.containsKey(cls)) {
            sgc.M.put(cls, rgcVar);
            sgc.L.put(rgcVar.a, rgcVar);
        }
    }

    public boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.J(sgcVar2);
    }

    public View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        o5 o5Var = new o5(i, iwbVar, context);
        o5Var.setLayoutParams(k1f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.K(sgcVar2);
    }

    public boolean f() {
        return !(this instanceof sr9);
    }

    public boolean g() {
        return this instanceof n32;
    }

    public void a(hf9 hf9Var, View view, sgc sgcVar) {
    }

    public void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
    }
}
