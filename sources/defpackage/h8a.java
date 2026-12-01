package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class h8a extends v0a {
    public iq9 f;
    public final u8a h;

    public h8a(u8a u8aVar, Context context, d73 d73Var) {
        super(context, 13.0f, d73Var);
        this.h = u8aVar;
    }

    @Override
    public final void a(String str) {
        iq9 iq9Var = this.f;
        if (iq9Var != null) {
            gl.r(iq9Var);
        }
        this.f = new iq9(this, str, (byte) 27);
        boolean isEmpty = TextUtils.isEmpty(str);
        iq9 iq9Var2 = this.f;
        if (!isEmpty) {
            gl.e3(iq9Var2, 300L);
        } else {
            iq9Var2.run();
        }
        if (this.f != null) {
            u8a u8aVar = this.h;
            if (!u8aVar.R) {
                u8aVar.R = true;
                u8aVar.x.E();
                u8aVar.y.g1(0, -u8aVar.r.getPaddingTop());
            }
        }
    }
}
