package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class km7 {
    public final jf4 a;
    public final bl2 b;
    public final HashMap c;

    public km7(Context context, bl2 bl2Var) {
        jf4 jf4Var = new jf4(context, (byte) 16);
        this.c = new HashMap();
        this.a = jf4Var;
        this.b = bl2Var;
    }

    public final synchronized l0f a(String str) {
        if (this.c.containsKey(str)) {
            return (l0f) this.c.get(str);
        }
        CctBackendFactory I = this.a.I(str);
        if (I == null) {
            return null;
        }
        bl2 bl2Var = this.b;
        l0f create = I.create(new qb0((Context) bl2Var.b, (il2) bl2Var.c, (il2) bl2Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
