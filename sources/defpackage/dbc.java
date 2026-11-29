package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class dbc {
    public final int a;

    public dbc() {
        int i = ebc.K;
        ebc.K = i + 1;
        this.a = i;
    }

    public static void h(dbc dbcVar) {
        if (ebc.M == null) {
            ebc.M = new HashMap();
        }
        if (ebc.L == null) {
            ebc.L = new LongSparseArray();
        }
        Class<?> cls = dbcVar.getClass();
        if (!ebc.M.containsKey(cls)) {
            ebc.M.put(cls, dbcVar);
            ebc.L.put(dbcVar.a, dbcVar);
        }
    }

    public boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.I(ebcVar2);
    }

    public View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        o5 o5Var = new o5(i, wqbVar, context);
        o5Var.setLayoutParams(dve.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.J(ebcVar2);
    }

    public boolean f() {
        return !(this instanceof qm9);
    }

    public boolean g() {
        return this instanceof w22;
    }

    public void a(u99 u99Var, View view, ebc ebcVar) {
    }

    public void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
    }
}
