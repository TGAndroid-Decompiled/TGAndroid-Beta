package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class e7a extends tz9 {
    public fp9 f;
    public final r7a h;

    public e7a(r7a r7aVar, Context context, j63 j63Var) {
        super(context, 13.0f, j63Var);
        this.h = r7aVar;
    }

    @Override
    public final void a(String str) {
        fp9 fp9Var = this.f;
        if (fp9Var != null) {
            hl.r(fp9Var);
        }
        this.f = new fp9(this, str, (byte) 27);
        boolean isEmpty = TextUtils.isEmpty(str);
        fp9 fp9Var2 = this.f;
        if (!isEmpty) {
            hl.e3(fp9Var2, 300L);
        } else {
            fp9Var2.run();
        }
        if (this.f != null) {
            r7a r7aVar = this.h;
            if (!r7aVar.R) {
                r7aVar.R = true;
                r7aVar.x.E();
                r7aVar.y.g1(0, -r7aVar.r.getPaddingTop());
            }
        }
    }
}
