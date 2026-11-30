package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;
public abstract class sac {
    public final int a;

    public sac() {
        int i = tac.K;
        tac.K = i + 1;
        this.a = i;
    }

    public static void h(sac sacVar) {
        if (tac.M == null) {
            tac.M = new HashMap();
        }
        if (tac.L == null) {
            tac.L = new LongSparseArray();
        }
        Class<?> cls = sacVar.getClass();
        if (!tac.M.containsKey(cls)) {
            tac.M.put(cls, sacVar);
            tac.L.put(sacVar.a, sacVar);
        }
    }

    public boolean c(tac tacVar, tac tacVar2) {
        return tacVar.I(tacVar2);
    }

    public View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        o5 o5Var = new o5(i, kqbVar, context);
        o5Var.setLayoutParams(que.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(tac tacVar, tac tacVar2) {
        return tacVar.J(tacVar2);
    }

    public boolean f() {
        return !(this instanceof gm9);
    }

    public boolean g() {
        return this instanceof a22;
    }

    public void a(l99 l99Var, View view, tac tacVar) {
    }

    public void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
    }
}
