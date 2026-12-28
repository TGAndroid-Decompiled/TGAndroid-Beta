package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class pba extends g4a {
    public or9 f;
    public final cca h;

    public pba(cca ccaVar, Context context, x73 x73Var) {
        super(context, 13.0f, x73Var);
        this.h = ccaVar;
    }

    @Override
    public final void a(String str) {
        or9 or9Var = this.f;
        if (or9Var != null) {
            nm.r(or9Var);
        }
        this.f = new or9(this, str, (byte) 29);
        boolean isEmpty = TextUtils.isEmpty(str);
        or9 or9Var2 = this.f;
        if (!isEmpty) {
            nm.i3(or9Var2, 300L);
        } else {
            or9Var2.run();
        }
        if (this.f != null) {
            cca ccaVar = this.h;
            if (!ccaVar.U) {
                ccaVar.U = true;
                ccaVar.x.E();
                ccaVar.y.g1(0, -ccaVar.r.getPaddingTop());
            }
        }
    }
}
