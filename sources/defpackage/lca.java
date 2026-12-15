package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class lca extends a5a {
    public uy9 f;
    public final yca h;

    public lca(yca ycaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = ycaVar;
    }

    @Override
    public final void a(String str) {
        uy9 uy9Var = this.f;
        if (uy9Var != null) {
            bm.r(uy9Var);
        }
        this.f = new uy9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        uy9 uy9Var2 = this.f;
        if (!isEmpty) {
            bm.g3(uy9Var2, 300L);
        } else {
            uy9Var2.run();
        }
        if (this.f != null) {
            yca ycaVar = this.h;
            if (!ycaVar.R) {
                ycaVar.R = true;
                ycaVar.x.E();
                ycaVar.y.g1(0, -ycaVar.r.getPaddingTop());
            }
        }
    }
}
