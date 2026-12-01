package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class mhd {
    public final Context a;
    public final String b;
    public final zfd c;
    public final zd1 d;
    public final xmd e;

    public mhd(Context context, zd1 zd1Var, xmd xmdVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(zd1Var.b).isEmpty();
        String str = zd1Var.a;
        if (isEmpty) {
            s = y0e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(zd1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    s = thb.s(new thb(str, unmodifiableList));
                } else {
                    te6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                te6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new zfd(this);
        this.a = context.getApplicationContext();
        t1f.f(s);
        this.b = s;
        this.d = zd1Var;
        this.e = xmdVar;
    }
}
