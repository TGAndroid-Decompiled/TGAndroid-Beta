package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class mgd {
    public final Context a;
    public final String b;
    public final zed c;
    public final nd1 d;
    public final wld e;

    public mgd(Context context, nd1 nd1Var, wld wldVar) {
        String u;
        boolean isEmpty = DesugarCollections.unmodifiableList(nd1Var.b).isEmpty();
        String str = nd1Var.a;
        if (isEmpty) {
            u = yzd.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(nd1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    u = gbb.u(new gbb(str, unmodifiableList));
                } else {
                    wd6.i("namespaces cannot be null");
                    throw null;
                }
            } else {
                wd6.i("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new zed(this);
        this.a = context.getApplicationContext();
        r0f.f(u);
        this.b = u;
        this.d = nd1Var;
        this.e = wldVar;
    }
}
