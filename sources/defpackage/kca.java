package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class kca extends z4a {
    public ty9 f;
    public final xca h;

    public kca(xca xcaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = xcaVar;
    }

    @Override
    public final void a(String str) {
        ty9 ty9Var = this.f;
        if (ty9Var != null) {
            bm.r(ty9Var);
        }
        this.f = new ty9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        ty9 ty9Var2 = this.f;
        if (!isEmpty) {
            bm.g3(ty9Var2, 300L);
        } else {
            ty9Var2.run();
        }
        if (this.f != null) {
            xca xcaVar = this.h;
            if (!xcaVar.R) {
                xcaVar.R = true;
                xcaVar.x.E();
                xcaVar.y.g1(0, -xcaVar.r.getPaddingTop());
            }
        }
    }
}
