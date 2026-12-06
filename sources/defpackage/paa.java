package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class paa extends e3a {
    public b4a f;
    public final cba h;

    public paa(cba cbaVar, Context context, b83 b83Var) {
        super(context, 13.0f, b83Var);
        this.h = cbaVar;
    }

    @Override
    public final void a(String str) {
        b4a b4aVar = this.f;
        if (b4aVar != null) {
            ul.r(b4aVar);
        }
        this.f = new b4a(this, str, (byte) 8);
        boolean isEmpty = TextUtils.isEmpty(str);
        b4a b4aVar2 = this.f;
        if (!isEmpty) {
            ul.f3(b4aVar2, 300L);
        } else {
            b4aVar2.run();
        }
        if (this.f != null) {
            cba cbaVar = this.h;
            if (!cbaVar.R) {
                cbaVar.R = true;
                cbaVar.x.E();
                cbaVar.y.g1(0, -cbaVar.r.getPaddingTop());
            }
        }
    }
}
