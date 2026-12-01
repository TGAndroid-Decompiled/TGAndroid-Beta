package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class hj7 {
    public final jl4 a;
    public final u07 b;
    public final HashMap c;

    public hj7(Context context, u07 u07Var) {
        jl4 jl4Var = new jl4(context, (byte) 11);
        this.c = new HashMap();
        this.a = jl4Var;
        this.b = u07Var;
    }

    public final synchronized jac a(String str) {
        if (this.c.containsKey(str)) {
            return (jac) this.c.get(str);
        }
        CctBackendFactory i = this.a.i(str);
        if (i == null) {
            return null;
        }
        u07 u07Var = this.b;
        jac create = i.create(new y90((Context) u07Var.b, (rk2) u07Var.c, (rk2) u07Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
