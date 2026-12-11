package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class ll7 {
    public final bq4 a;
    public final x27 b;
    public final HashMap c;

    public ll7(Context context, x27 x27Var) {
        bq4 bq4Var = new bq4(context);
        this.c = new HashMap();
        this.a = bq4Var;
        this.b = x27Var;
    }

    public final synchronized kdc a(String str) {
        if (this.c.containsKey(str)) {
            return (kdc) this.c.get(str);
        }
        CctBackendFactory l = this.a.l(str);
        if (l == null) {
            return null;
        }
        x27 x27Var = this.b;
        kdc create = l.create(new wa0((Context) x27Var.b, (nl2) x27Var.c, (nl2) x27Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
