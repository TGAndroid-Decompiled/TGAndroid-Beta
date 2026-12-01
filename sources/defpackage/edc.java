package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class edc {
    public final int a;

    public edc() {
        int i = fdc.K;
        fdc.K = i + 1;
        this.a = i;
    }

    public static void h(edc edcVar) {
        if (fdc.M == null) {
            fdc.M = new HashMap();
        }
        if (fdc.L == null) {
            fdc.L = new LongSparseArray();
        }
        Class<?> cls = edcVar.getClass();
        if (!fdc.M.containsKey(cls)) {
            fdc.M.put(cls, edcVar);
            fdc.L.put(edcVar.a, edcVar);
        }
    }

    public boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.J(fdcVar2);
    }

    public View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        o5 o5Var = new o5(i, ysbVar, context);
        o5Var.setLayoutParams(uxe.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.K(fdcVar2);
    }

    public boolean f() {
        return !(this instanceof qo9);
    }

    public boolean g() {
        return this instanceof r22;
    }

    public void a(tb9 tb9Var, View view, fdc fdcVar) {
    }

    public void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
    }
}
