package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class e8a extends t0a {
    public fq9 f;
    public final r8a h;

    public e8a(r8a r8aVar, Context context, d73 d73Var) {
        super(context, 13.0f, d73Var);
        this.h = r8aVar;
    }

    @Override
    public final void a(String str) {
        fq9 fq9Var = this.f;
        if (fq9Var != null) {
            gl.r(fq9Var);
        }
        this.f = new fq9(this, str, (byte) 27);
        boolean isEmpty = TextUtils.isEmpty(str);
        fq9 fq9Var2 = this.f;
        if (!isEmpty) {
            gl.e3(fq9Var2, 300L);
        } else {
            fq9Var2.run();
        }
        if (this.f != null) {
            r8a r8aVar = this.h;
            if (!r8aVar.R) {
                r8aVar.R = true;
                r8aVar.x.E();
                r8aVar.y.g1(0, -r8aVar.r.getPaddingTop());
            }
        }
    }
}
