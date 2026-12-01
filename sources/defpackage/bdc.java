package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class bdc {
    public final int a;

    public bdc() {
        int i = cdc.K;
        cdc.K = i + 1;
        this.a = i;
    }

    public static void h(bdc bdcVar) {
        if (cdc.M == null) {
            cdc.M = new HashMap();
        }
        if (cdc.L == null) {
            cdc.L = new LongSparseArray();
        }
        Class<?> cls = bdcVar.getClass();
        if (!cdc.M.containsKey(cls)) {
            cdc.M.put(cls, bdcVar);
            cdc.L.put(bdcVar.a, bdcVar);
        }
    }

    public boolean c(cdc cdcVar, cdc cdcVar2) {
        return cdcVar.I(cdcVar2);
    }

    public View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        o5 o5Var = new o5(i, vsbVar, context);
        o5Var.setLayoutParams(rxe.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(cdc cdcVar, cdc cdcVar2) {
        return cdcVar.J(cdcVar2);
    }

    public boolean f() {
        return !(this instanceof no9);
    }

    public boolean g() {
        return this instanceof r22;
    }

    public void a(qb9 qb9Var, View view, cdc cdcVar) {
    }

    public void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
    }
}
