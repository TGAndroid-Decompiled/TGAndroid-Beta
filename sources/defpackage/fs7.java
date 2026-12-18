package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class fs7 {
    public final lu4 a;
    public final p97 b;
    public final HashMap c;

    public fs7(Context context, p97 p97Var) {
        lu4 lu4Var = new lu4(context);
        this.c = new HashMap();
        this.a = lu4Var;
        this.b = p97Var;
    }

    public final synchronized eoc a(String str) {
        if (this.c.containsKey(str)) {
            return (eoc) this.c.get(str);
        }
        CctBackendFactory L = this.a.L(str);
        if (L == null) {
            return null;
        }
        p97 p97Var = this.b;
        eoc create = L.create(new ib0((Context) p97Var.b, (cn2) p97Var.c, (cn2) p97Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
