package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class bnd {
    public final Context a;
    public final String b;
    public final old c;
    public final ze1 d;
    public final msd e;

    public bnd(Context context, ze1 ze1Var, msd msdVar) {
        String k;
        boolean isEmpty = DesugarCollections.unmodifiableList(ze1Var.b).isEmpty();
        String str = ze1Var.a;
        if (isEmpty) {
            k = o6e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ze1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    k = hza.k(new hza(str, unmodifiableList));
                } else {
                    ji6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                ji6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new old(this);
        this.a = context.getApplicationContext();
        n7f.f(k);
        this.b = k;
        this.d = ze1Var;
        this.e = msdVar;
    }
}
