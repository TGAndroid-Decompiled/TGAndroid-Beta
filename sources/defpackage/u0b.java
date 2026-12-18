package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
public final class u0b {
    public final xb3 a;
    public final v0b b;
    public final Context c;
    public final String d;
    public final bzb e;
    public final LinkedHashSet f;

    public u0b(Context context, String str, Set set, xb3 xb3Var, v0b v0bVar) {
        LinkedHashSet linkedHashSet;
        set.getClass();
        mz8 mz8Var = new mz8((byte) 1, context, str);
        this.a = xb3Var;
        this.b = v0bVar;
        this.c = context;
        this.d = str;
        this.e = new bzb(mz8Var);
        if (set == x0b.a) {
            linkedHashSet = null;
        } else {
            linkedHashSet = new LinkedHashSet(set);
        }
        this.f = linkedHashSet;
    }

    public final java.lang.Object a(java.lang.Object r5, defpackage.w03 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0b.a(java.lang.Object, w03):java.lang.Object");
    }
}
