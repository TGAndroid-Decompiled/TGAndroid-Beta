package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class e6a extends uy9 {
    public op9 f;
    public final r6a h;

    public e6a(r6a r6aVar, Context context, f73 f73Var) {
        super(context, 13.0f, f73Var);
        this.h = r6aVar;
    }

    @Override
    public final void a(String str) {
        op9 op9Var = this.f;
        if (op9Var != null) {
            hm.r(op9Var);
        }
        this.f = new op9(this, str, (byte) 24);
        boolean isEmpty = TextUtils.isEmpty(str);
        op9 op9Var2 = this.f;
        if (!isEmpty) {
            hm.d3(op9Var2, 300L);
        } else {
            op9Var2.run();
        }
        if (this.f != null) {
            r6a r6aVar = this.h;
            if (!r6aVar.R) {
                r6aVar.R = true;
                r6aVar.x.E();
                r6aVar.y.g1(0, -r6aVar.r.getPaddingTop());
            }
        }
    }
}
