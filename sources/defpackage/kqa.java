package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
public final class kqa {
    public final v93 a;
    public final lqa b;
    public final Context c;
    public final String d;
    public final cob e;
    public final LinkedHashSet f;

    public kqa(Context context, String str, Set set, v93 v93Var, lqa lqaVar) {
        LinkedHashSet linkedHashSet;
        set.getClass();
        nq8 nq8Var = new nq8((byte) 1, context, str);
        this.a = v93Var;
        this.b = lqaVar;
        this.c = context;
        this.d = str;
        this.e = new cob(nq8Var);
        if (set == nqa.a) {
            linkedHashSet = null;
        } else {
            linkedHashSet = new LinkedHashSet(set);
        }
        this.f = linkedHashSet;
    }

    public final java.lang.Object a(java.lang.Object r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqa.a(java.lang.Object, xy2):java.lang.Object");
    }
}
