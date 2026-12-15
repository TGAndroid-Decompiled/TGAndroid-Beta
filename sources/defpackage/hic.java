package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class hic {
    public final int a;

    public hic() {
        int i = iic.K;
        iic.K = i + 1;
        this.a = i;
    }

    public static void h(hic hicVar) {
        if (iic.M == null) {
            iic.M = new HashMap();
        }
        if (iic.L == null) {
            iic.L = new LongSparseArray();
        }
        Class<?> cls = hicVar.getClass();
        if (!iic.M.containsKey(cls)) {
            iic.M.put(cls, hicVar);
            iic.L.put(hicVar.a, hicVar);
        }
    }

    public boolean c(iic iicVar, iic iicVar2) {
        return iicVar.K(iicVar2);
    }

    public View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        o5 o5Var = new o5(i, aybVar, context);
        o5Var.setLayoutParams(j3f.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(iic iicVar, iic iicVar2) {
        return iicVar.L(iicVar2);
    }

    public boolean f() {
        return !(this instanceof us9);
    }

    public boolean g() {
        return this instanceof j32;
    }

    public void a(eg9 eg9Var, View view, iic iicVar) {
    }

    public void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
    }
}
