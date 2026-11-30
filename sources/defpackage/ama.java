package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
public final class ama {
    public final f83 a;
    public final bma b;
    public final Context c;
    public final String d;
    public final jjb e;
    public final LinkedHashSet f;

    public ama(Context context, String str, Set set, f83 f83Var, bma bmaVar) {
        LinkedHashSet linkedHashSet;
        set.getClass();
        am8 am8Var = new am8((byte) 1, context, str);
        this.a = f83Var;
        this.b = bmaVar;
        this.c = context;
        this.d = str;
        this.e = new jjb(am8Var);
        if (set == dma.a) {
            linkedHashSet = null;
        } else {
            linkedHashSet = new LinkedHashSet(set);
        }
        this.f = linkedHashSet;
    }

    public final java.lang.Object a(java.lang.Object r5, defpackage.jx2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ama.a(java.lang.Object, jx2):java.lang.Object");
    }
}
