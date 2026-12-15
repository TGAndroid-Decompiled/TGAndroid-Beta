package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class mm7 {
    public final rq4 a;
    public final w37 b;
    public final HashMap c;

    public mm7(Context context, w37 w37Var) {
        rq4 rq4Var = new rq4(context);
        this.c = new HashMap();
        this.a = rq4Var;
        this.b = w37Var;
    }

    public final synchronized mfc a(String str) {
        if (this.c.containsKey(str)) {
            return (mfc) this.c.get(str);
        }
        CctBackendFactory s = this.a.s(str);
        if (s == null) {
            return null;
        }
        w37 w37Var = this.b;
        mfc create = s.create(new xa0((Context) w37Var.b, (zl2) w37Var.c, (zl2) w37Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
