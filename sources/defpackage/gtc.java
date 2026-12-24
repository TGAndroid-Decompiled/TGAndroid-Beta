package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class gtc {
    public final int a;

    public gtc() {
        int i = htc.K;
        htc.K = i + 1;
        this.a = i;
    }

    public static void h(gtc gtcVar) {
        if (htc.M == null) {
            htc.M = new HashMap();
        }
        if (htc.L == null) {
            htc.L = new LongSparseArray();
        }
        Class<?> cls = gtcVar.getClass();
        if (!htc.M.containsKey(cls)) {
            htc.M.put(cls, gtcVar);
            htc.L.put(gtcVar.a, gtcVar);
        }
    }

    public boolean c(htc htcVar, htc htcVar2) {
        return htcVar.K(htcVar2);
    }

    public View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        o5 o5Var = new o5(i, h8cVar, context);
        o5Var.setLayoutParams(mgf.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(htc htcVar, htc htcVar2) {
        return htcVar.L(htcVar2);
    }

    public boolean f() {
        return !(this instanceof k1a);
    }

    public boolean g() {
        return this instanceof i52;
    }

    public void a(uo9 uo9Var, View view, htc htcVar) {
    }

    public void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
    }
}
