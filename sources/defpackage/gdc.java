package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class gdc {
    public final int a;

    public gdc() {
        int i = hdc.K;
        hdc.K = i + 1;
        this.a = i;
    }

    public static void h(gdc gdcVar) {
        if (hdc.M == null) {
            hdc.M = new HashMap();
        }
        if (hdc.L == null) {
            hdc.L = new LongSparseArray();
        }
        Class<?> cls = gdcVar.getClass();
        if (!hdc.M.containsKey(cls)) {
            hdc.M.put(cls, gdcVar);
            hdc.L.put(gdcVar.a, gdcVar);
        }
    }

    public boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.J(hdcVar2);
    }

    public View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        o5 o5Var = new o5(i, atbVar, context);
        o5Var.setLayoutParams(vxe.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.K(hdcVar2);
    }

    public boolean f() {
        return !(this instanceof so9);
    }

    public boolean g() {
        return this instanceof r22;
    }

    public void a(ub9 ub9Var, View view, hdc hdcVar) {
    }

    public void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
    }
}
