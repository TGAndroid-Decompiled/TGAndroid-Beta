package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class hj7 {
    public final jl4 a;
    public final v07 b;
    public final HashMap c;

    public hj7(Context context, v07 v07Var) {
        jl4 jl4Var = new jl4(context, (byte) 11);
        this.c = new HashMap();
        this.a = jl4Var;
        this.b = v07Var;
    }

    public final synchronized gac a(String str) {
        if (this.c.containsKey(str)) {
            return (gac) this.c.get(str);
        }
        CctBackendFactory i = this.a.i(str);
        if (i == null) {
            return null;
        }
        v07 v07Var = this.b;
        gac create = i.create(new y90((Context) v07Var.b, (rk2) v07Var.c, (rk2) v07Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
