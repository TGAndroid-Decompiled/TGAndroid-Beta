package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class gjf {
    public final Context a;
    public final String b;
    public final whf c;
    public final kg1 d;
    public final oof e;

    public gjf(Context context, kg1 kg1Var, oof oofVar) {
        String g;
        boolean isEmpty = DesugarCollections.unmodifiableList(kg1Var.b).isEmpty();
        String str = kg1Var.a;
        if (isEmpty) {
            g = f3g.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(kg1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    g = x5b.g(new x5b(str, unmodifiableList));
                } else {
                    po6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                po6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new whf(this);
        this.a = context.getApplicationContext();
        g4h.f(g);
        this.b = g;
        this.d = kg1Var;
        this.e = oofVar;
    }
}
