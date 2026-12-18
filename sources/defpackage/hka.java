package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class hka extends tca {
    public gka f;
    public final uka h;

    public hka(uka ukaVar, Context context, y93 y93Var) {
        super(context, 13.0f, y93Var);
        this.h = ukaVar;
    }

    @Override
    public final void a(String str) {
        gka gkaVar = this.f;
        if (gkaVar != null) {
            cm.r(gkaVar);
        }
        this.f = new gka(this, str, (byte) 0);
        boolean isEmpty = TextUtils.isEmpty(str);
        gka gkaVar2 = this.f;
        if (!isEmpty) {
            cm.g3(gkaVar2, 300L);
        } else {
            gkaVar2.run();
        }
        if (this.f != null) {
            uka ukaVar = this.h;
            if (!ukaVar.U) {
                ukaVar.U = true;
                ukaVar.x.E();
                ukaVar.y.g1(0, -ukaVar.r.getPaddingTop());
            }
        }
    }
}
