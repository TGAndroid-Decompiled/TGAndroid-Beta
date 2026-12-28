package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class n9g {
    public final Context a;
    public final String b;
    public final d8g c;
    public final bf1 d;
    public final ueg e;

    public n9g(Context context, bf1 bf1Var, ueg uegVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(bf1Var.b).isEmpty();
        String str = bf1Var.a;
        if (isEmpty) {
            s = eug.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(bf1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    s = ck9.s(new ck9(str, unmodifiableList));
                } else {
                    ji6.l("namespaces cannot be null");
                    throw null;
                }
            } else {
                ji6.l("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new d8g(this);
        this.a = context.getApplicationContext();
        dvh.f(s);
        this.b = s;
        this.d = bf1Var;
        this.e = uegVar;
    }
}
