package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class gi7 {
    public final ao4 a;
    public final wz6 b;
    public final HashMap c;

    public gi7(Context context, wz6 wz6Var) {
        ao4 ao4Var = new ao4(context, (byte) 9);
        this.c = new HashMap();
        this.a = ao4Var;
        this.b = wz6Var;
    }

    public final synchronized b9c a(String str) {
        if (this.c.containsKey(str)) {
            return (b9c) this.c.get(str);
        }
        CctBackendFactory x = this.a.x(str);
        if (x == null) {
            return null;
        }
        wz6 wz6Var = this.b;
        b9c create = x.create(new o90((Context) wz6Var.b, (yj2) wz6Var.c, (yj2) wz6Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
