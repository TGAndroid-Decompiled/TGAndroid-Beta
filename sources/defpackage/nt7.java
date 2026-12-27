package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class nt7 {
    public final us4 a;
    public final t63 b;
    public final HashMap c;

    public nt7(Context context, t63 t63Var) {
        us4 us4Var = new us4(context);
        this.c = new HashMap();
        this.a = us4Var;
        this.b = t63Var;
    }

    public final synchronized o9e a(String str) {
        if (this.c.containsKey(str)) {
            return (o9e) this.c.get(str);
        }
        CctBackendFactory U = this.a.U(str);
        if (U == null) {
            return null;
        }
        t63 t63Var = this.b;
        o9e create = U.create(new gc0((Context) t63Var.b, (xn2) t63Var.c, (xn2) t63Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
