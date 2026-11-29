package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class gfd {
    public final Context a;
    public final String b;
    public final tdd c;
    public final me1 d;
    public final qkd e;

    public gfd(Context context, me1 me1Var, qkd qkdVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(me1Var.b).isEmpty();
        String str = me1Var.a;
        if (isEmpty) {
            s = myd.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(me1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    s = ufb.s(new ufb(str, unmodifiableList));
                } else {
                    no5.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                no5.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new tdd(this);
        this.a = context.getApplicationContext();
        hze.f(s);
        this.b = s;
        this.d = me1Var;
        this.e = qkdVar;
    }
}
