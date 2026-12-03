package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class oid {
    public final Context a;
    public final String b;
    public final bhd c;
    public final me1 d;
    public final aod e;

    public oid(Context context, me1 me1Var, aod aodVar) {
        String f;
        boolean isEmpty = DesugarCollections.unmodifiableList(me1Var.b).isEmpty();
        String str = me1Var.a;
        if (isEmpty) {
            f = b2e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(me1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    f = jpb.f(new jpb(str, unmodifiableList));
                } else {
                    pf6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                pf6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new bhd(this);
        this.a = context.getApplicationContext();
        u2f.f(f);
        this.b = f;
        this.d = me1Var;
        this.e = aodVar;
    }
}
