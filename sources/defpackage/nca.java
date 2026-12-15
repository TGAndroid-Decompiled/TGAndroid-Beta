package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class nca extends c5a {
    public wy9 f;
    public final ada h;

    public nca(ada adaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = adaVar;
    }

    @Override
    public final void a(String str) {
        wy9 wy9Var = this.f;
        if (wy9Var != null) {
            bm.r(wy9Var);
        }
        this.f = new wy9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        wy9 wy9Var2 = this.f;
        if (!isEmpty) {
            bm.g3(wy9Var2, 300L);
        } else {
            wy9Var2.run();
        }
        if (this.f != null) {
            ada adaVar = this.h;
            if (!adaVar.R) {
                adaVar.R = true;
                adaVar.x.E();
                adaVar.y.g1(0, -adaVar.r.getPaddingTop());
            }
        }
    }
}
