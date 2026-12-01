package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class i8a extends x0a {
    public ko9 f;
    public final v8a h;

    public i8a(v8a v8aVar, Context context, d73 d73Var) {
        super(context, 13.0f, d73Var);
        this.h = v8aVar;
    }

    @Override
    public final void a(String str) {
        ko9 ko9Var = this.f;
        if (ko9Var != null) {
            gl.r(ko9Var);
        }
        this.f = new ko9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        ko9 ko9Var2 = this.f;
        if (!isEmpty) {
            gl.e3(ko9Var2, 300L);
        } else {
            ko9Var2.run();
        }
        if (this.f != null) {
            v8a v8aVar = this.h;
            if (!v8aVar.R) {
                v8aVar.R = true;
                v8aVar.x.E();
                v8aVar.y.g1(0, -v8aVar.r.getPaddingTop());
            }
        }
    }
}
