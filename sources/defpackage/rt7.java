package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class rt7 {
    public final ct4 a;
    public final b73 b;
    public final HashMap c;

    public rt7(Context context, b73 b73Var) {
        ct4 ct4Var = new ct4(context);
        this.c = new HashMap();
        this.a = ct4Var;
        this.b = b73Var;
    }

    public final synchronized kqc a(String str) {
        if (this.c.containsKey(str)) {
            return (kqc) this.c.get(str);
        }
        CctBackendFactory b0 = this.a.b0(str);
        if (b0 == null) {
            return null;
        }
        b73 b73Var = this.b;
        kqc create = b0.create(new ic0((Context) b73Var.b, (fo2) b73Var.c, (fo2) b73Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
