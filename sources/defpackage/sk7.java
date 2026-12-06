package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class sk7 {
    public final xp4 a;
    public final f27 b;
    public final HashMap c;

    public sk7(Context context, f27 f27Var) {
        xp4 xp4Var = new xp4(context);
        this.c = new HashMap();
        this.a = xp4Var;
        this.b = f27Var;
    }

    public final synchronized wcc a(String str) {
        if (this.c.containsKey(str)) {
            return (wcc) this.c.get(str);
        }
        CctBackendFactory k = this.a.k(str);
        if (k == null) {
            return null;
        }
        f27 f27Var = this.b;
        wcc create = k.create(new ra0((Context) f27Var.b, (jl2) f27Var.c, (jl2) f27Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
