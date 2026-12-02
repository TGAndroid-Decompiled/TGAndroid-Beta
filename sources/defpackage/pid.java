package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class pid {
    public final Context a;
    public final String b;
    public final chd c;
    public final le1 d;
    public final bod e;

    public pid(Context context, le1 le1Var, bod bodVar) {
        String f;
        boolean isEmpty = DesugarCollections.unmodifiableList(le1Var.b).isEmpty();
        String str = le1Var.a;
        if (isEmpty) {
            f = c2e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(le1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    f = jpb.f(new jpb(str, unmodifiableList));
                } else {
                    of6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                of6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new chd(this);
        this.a = context.getApplicationContext();
        v2f.f(f);
        this.b = f;
        this.d = le1Var;
        this.e = bodVar;
    }
}
