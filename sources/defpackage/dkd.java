package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class dkd {
    public final Context a;
    public final String b;
    public final qid c;
    public final me1 d;
    public final qpd e;

    public dkd(Context context, me1 me1Var, qpd qpdVar) {
        String j;
        boolean isEmpty = DesugarCollections.unmodifiableList(me1Var.b).isEmpty();
        String str = me1Var.a;
        if (isEmpty) {
            j = r3e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(me1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    j = wqb.j(new wqb(str, unmodifiableList));
                } else {
                    zf6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                zf6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new qid(this);
        this.a = context.getApplicationContext();
        n4f.f(j);
        this.b = j;
        this.d = me1Var;
        this.e = qpdVar;
    }
}
