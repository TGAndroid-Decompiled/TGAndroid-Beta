package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class dh7 {
    public final vn4 a;
    public final vy6 b;
    public final HashMap c;

    public dh7(Context context, vy6 vy6Var) {
        vn4 vn4Var = new vn4(context, (byte) 9);
        this.c = new HashMap();
        this.a = vn4Var;
        this.b = vy6Var;
    }

    public final synchronized u7c a(String str) {
        if (this.c.containsKey(str)) {
            return (u7c) this.c.get(str);
        }
        CctBackendFactory y = this.a.y(str);
        if (y == null) {
            return null;
        }
        vy6 vy6Var = this.b;
        u7c create = y.create(new o90((Context) vy6Var.b, (xj2) vy6Var.c, (xj2) vy6Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
