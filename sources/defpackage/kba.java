package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class kba extends a4a {
    public wx9 f;
    public final xba h;

    public kba(xba xbaVar, Context context, g83 g83Var) {
        super(context, 13.0f, g83Var);
        this.h = xbaVar;
    }

    @Override
    public final void a(String str) {
        wx9 wx9Var = this.f;
        if (wx9Var != null) {
            bm.r(wx9Var);
        }
        this.f = new wx9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        wx9 wx9Var2 = this.f;
        if (!isEmpty) {
            bm.g3(wx9Var2, 300L);
        } else {
            wx9Var2.run();
        }
        if (this.f != null) {
            xba xbaVar = this.h;
            if (!xbaVar.R) {
                xbaVar.R = true;
                xbaVar.x.E();
                xbaVar.y.g1(0, -xbaVar.r.getPaddingTop());
            }
        }
    }
}
