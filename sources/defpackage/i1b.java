package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
public final class i1b {
    public final zc3 a;
    public final j1b b;
    public final Context c;
    public final String d;
    public final wzb e;
    public final LinkedHashSet f;

    public i1b(Context context, String str, Set set, zc3 zc3Var, j1b j1bVar) {
        LinkedHashSet linkedHashSet;
        set.getClass();
        a09 a09Var = new a09((byte) 1, context, str);
        this.a = zc3Var;
        this.b = j1bVar;
        this.c = context;
        this.d = str;
        this.e = new wzb(a09Var);
        if (set == l1b.a) {
            linkedHashSet = null;
        } else {
            linkedHashSet = new LinkedHashSet(set);
        }
        this.f = linkedHashSet;
    }

    public final java.lang.Object a(java.lang.Object r5, defpackage.w13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i1b.a(java.lang.Object, w13):java.lang.Object");
    }
}
