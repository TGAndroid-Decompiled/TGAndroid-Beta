package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class oid {
    public final Context a;
    public final String b;
    public final bhd c;
    public final le1 d;
    public final aod e;

    public oid(Context context, le1 le1Var, aod aodVar) {
        String f;
        boolean isEmpty = DesugarCollections.unmodifiableList(le1Var.b).isEmpty();
        String str = le1Var.a;
        if (isEmpty) {
            f = b2e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(le1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    f = ipb.f(new ipb(str, unmodifiableList));
                } else {
                    nf6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                nf6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new bhd(this);
        this.a = context.getApplicationContext();
        u2f.f(f);
        this.b = f;
        this.d = le1Var;
        this.e = aodVar;
    }
}
