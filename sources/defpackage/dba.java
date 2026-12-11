package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class dba extends r3a {
    public nx9 f;
    public final qba h;

    public dba(qba qbaVar, Context context, e83 e83Var) {
        super(context, 13.0f, e83Var);
        this.h = qbaVar;
    }

    @Override
    public final void a(String str) {
        nx9 nx9Var = this.f;
        if (nx9Var != null) {
            am.r(nx9Var);
        }
        this.f = new nx9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        nx9 nx9Var2 = this.f;
        if (!isEmpty) {
            am.g3(nx9Var2, 300L);
        } else {
            nx9Var2.run();
        }
        if (this.f != null) {
            qba qbaVar = this.h;
            if (!qbaVar.R) {
                qbaVar.R = true;
                qbaVar.x.E();
                qbaVar.y.g1(0, -qbaVar.r.getPaddingTop());
            }
        }
    }
}
