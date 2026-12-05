package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class mk7 {
    public final nm4 a;
    public final z17 b;
    public final HashMap c;

    public mk7(Context context, z17 z17Var) {
        nm4 nm4Var = new nm4(context, (byte) 11);
        this.c = new HashMap();
        this.a = nm4Var;
        this.b = z17Var;
    }

    public final synchronized qcc a(String str) {
        if (this.c.containsKey(str)) {
            return (qcc) this.c.get(str);
        }
        CctBackendFactory l = this.a.l(str);
        if (l == null) {
            return null;
        }
        z17 z17Var = this.b;
        qcc create = l.create(new ma0((Context) z17Var.b, (el2) z17Var.c, (el2) z17Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
