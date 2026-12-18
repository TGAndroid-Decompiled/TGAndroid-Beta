package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class lxd {
    public final Context a;
    public final String b;
    public final bwd c;
    public final qf1 d;
    public final s2e e;

    public lxd(Context context, qf1 qf1Var, s2e s2eVar) {
        String g;
        boolean isEmpty = DesugarCollections.unmodifiableList(qf1Var.b).isEmpty();
        String str = qf1Var.a;
        if (isEmpty) {
            g = ehe.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(qf1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    g = hsa.g(new hsa(str, unmodifiableList));
                } else {
                    nn6.k("namespaces cannot be null");
                    throw null;
                }
            } else {
                nn6.k("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new bwd(this);
        this.a = context.getApplicationContext();
        mif.f(g);
        this.b = g;
        this.d = qf1Var;
        this.e = s2eVar;
    }
}
