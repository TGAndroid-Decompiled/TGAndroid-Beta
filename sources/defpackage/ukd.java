package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class ukd {
    public final Context a;
    public final String b;
    public final hjd c;
    public final ve1 d;
    public final gqd e;

    public ukd(Context context, ve1 ve1Var, gqd gqdVar) {
        String m;
        boolean isEmpty = DesugarCollections.unmodifiableList(ve1Var.b).isEmpty();
        String str = ve1Var.a;
        if (isEmpty) {
            m = i4e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ve1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    m = sxa.m(new sxa(str, unmodifiableList));
                } else {
                    ih6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                ih6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new hjd(this);
        this.a = context.getApplicationContext();
        f5f.f(m);
        this.b = m;
        this.d = ve1Var;
        this.e = gqdVar;
    }
}
