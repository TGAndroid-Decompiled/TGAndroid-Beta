package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class im7 {
    public final oq4 a;
    public final s37 b;
    public final HashMap c;

    public im7(Context context, s37 s37Var) {
        oq4 oq4Var = new oq4(context);
        this.c = new HashMap();
        this.a = oq4Var;
        this.b = s37Var;
    }

    public final synchronized dfc a(String str) {
        if (this.c.containsKey(str)) {
            return (dfc) this.c.get(str);
        }
        CctBackendFactory q = this.a.q(str);
        if (q == null) {
            return null;
        }
        s37 s37Var = this.b;
        dfc create = q.create(new xa0((Context) s37Var.b, (zl2) s37Var.c, (zl2) s37Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
