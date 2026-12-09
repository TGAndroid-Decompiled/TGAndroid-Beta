package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class cld {
    public final Context a;
    public final String b;
    public final pjd c;
    public final we1 d;
    public final nqd e;

    public cld(Context context, we1 we1Var, nqd nqdVar) {
        String j;
        boolean isEmpty = DesugarCollections.unmodifiableList(we1Var.b).isEmpty();
        String str = we1Var.a;
        if (isEmpty) {
            j = p4e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(we1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    j = yxa.j(new yxa(str, unmodifiableList));
                } else {
                    jh6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                jh6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new pjd(this);
        this.a = context.getApplicationContext();
        o5f.f(j);
        this.b = j;
        this.d = we1Var;
        this.e = nqdVar;
    }
}
