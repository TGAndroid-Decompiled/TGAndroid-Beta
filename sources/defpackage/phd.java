package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class phd {
    public final Context a;
    public final String b;
    public final cgd c;
    public final zd1 d;
    public final and e;

    public phd(Context context, zd1 zd1Var, and andVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(zd1Var.b).isEmpty();
        String str = zd1Var.a;
        if (isEmpty) {
            s = b1e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(zd1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    s = whb.s(new whb(str, unmodifiableList));
                } else {
                    ue6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                ue6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new cgd(this);
        this.a = context.getApplicationContext();
        w1f.f(s);
        this.b = s;
        this.d = zd1Var;
        this.e = andVar;
    }
}
