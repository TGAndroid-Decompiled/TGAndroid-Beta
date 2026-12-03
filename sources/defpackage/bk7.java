package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class bk7 {
    public final em4 a;
    public final p17 b;
    public final HashMap c;

    public bk7(Context context, p17 p17Var) {
        em4 em4Var = new em4(context, (byte) 11);
        this.c = new HashMap();
        this.a = em4Var;
        this.b = p17Var;
    }

    public final synchronized cbc a(String str) {
        if (this.c.containsKey(str)) {
            return (cbc) this.c.get(str);
        }
        CctBackendFactory l = this.a.l(str);
        if (l == null) {
            return null;
        }
        p17 p17Var = this.b;
        cbc create = l.create(new ma0((Context) p17Var.b, (fl2) p17Var.c, (fl2) p17Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
