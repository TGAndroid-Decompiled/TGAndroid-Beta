package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class eaa extends t2a {
    public r3a f;
    public final raa h;

    public eaa(raa raaVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = raaVar;
    }

    @Override
    public final void a(String str) {
        r3a r3aVar = this.f;
        if (r3aVar != null) {
            pl.r(r3aVar);
        }
        this.f = new r3a(this, str, (byte) 8);
        boolean isEmpty = TextUtils.isEmpty(str);
        r3a r3aVar2 = this.f;
        if (!isEmpty) {
            pl.f3(r3aVar2, 300L);
        } else {
            r3aVar2.run();
        }
        if (this.f != null) {
            raa raaVar = this.h;
            if (!raaVar.R) {
                raaVar.R = true;
                raaVar.x.E();
                raaVar.y.g1(0, -raaVar.r.getPaddingTop());
            }
        }
    }
}
