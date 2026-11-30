package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class ued {
    public final Context a;
    public final String b;
    public final hdd c;
    public final nd1 d;
    public final ekd e;

    public ued(Context context, nd1 nd1Var, ekd ekdVar) {
        String u;
        boolean isEmpty = DesugarCollections.unmodifiableList(nd1Var.b).isEmpty();
        String str = nd1Var.a;
        if (isEmpty) {
            u = yxd.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(nd1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    u = z9b.u(new z9b(str, unmodifiableList));
                } else {
                    kr5.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                kr5.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new hdd(this);
        this.a = context.getApplicationContext();
        vye.f(u);
        this.b = u;
        this.d = nd1Var;
        this.e = ekdVar;
    }
}
