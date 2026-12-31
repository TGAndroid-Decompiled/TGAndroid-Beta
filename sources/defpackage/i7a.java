package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class i7a extends d0a {
    public s2a f;
    public final u7a h;

    public i7a(u7a u7aVar, Context context, j63 j63Var) {
        super(context, 13.0f, j63Var);
        this.h = u7aVar;
    }

    @Override
    public final void a(String str) {
        s2a s2aVar = this.f;
        if (s2aVar != null) {
            pm.r(s2aVar);
        }
        this.f = new s2a(this, str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        s2a s2aVar2 = this.f;
        if (!isEmpty) {
            pm.i3(s2aVar2, 300L);
        } else {
            s2aVar2.run();
        }
        if (this.f != null) {
            u7a u7aVar = this.h;
            if (!u7aVar.U) {
                u7aVar.U = true;
                u7aVar.x.j0();
                u7aVar.y.g1(0, -u7aVar.r.getPaddingTop());
            }
        }
    }
}
