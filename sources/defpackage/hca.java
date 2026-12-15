package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class hca extends w4a {
    public ty9 f;
    public final uca h;

    public hca(uca ucaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = ucaVar;
    }

    @Override
    public final void a(String str) {
        ty9 ty9Var = this.f;
        if (ty9Var != null) {
            bm.r(ty9Var);
        }
        this.f = new ty9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        ty9 ty9Var2 = this.f;
        if (!isEmpty) {
            bm.g3(ty9Var2, 300L);
        } else {
            ty9Var2.run();
        }
        if (this.f != null) {
            uca ucaVar = this.h;
            if (!ucaVar.R) {
                ucaVar.R = true;
                ucaVar.x.E();
                ucaVar.y.g1(0, -ucaVar.r.getPaddingTop());
            }
        }
    }
}
