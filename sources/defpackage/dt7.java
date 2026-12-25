package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class dt7 {
    public final at4 a;
    public final z63 b;
    public final HashMap c;

    public dt7(Context context, z63 z63Var) {
        at4 at4Var = new at4(context);
        this.c = new HashMap();
        this.a = at4Var;
        this.b = z63Var;
    }

    public final synchronized bpc a(String str) {
        if (this.c.containsKey(str)) {
            return (bpc) this.c.get(str);
        }
        CctBackendFactory b0 = this.a.b0(str);
        if (b0 == null) {
            return null;
        }
        z63 z63Var = this.b;
        bpc create = b0.create(new ic0((Context) z63Var.b, (do2) z63Var.c, (do2) z63Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
