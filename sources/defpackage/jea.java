package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class jea extends y6a {
    public ay9 f;
    public final wea h;

    public jea(wea weaVar, Context context, n83 n83Var) {
        super(context, 13.0f, n83Var);
        this.h = weaVar;
    }

    @Override
    public final void a(String str) {
        ay9 ay9Var = this.f;
        if (ay9Var != null) {
            bm.r(ay9Var);
        }
        this.f = new ay9(this, str, (byte) 22);
        boolean isEmpty = TextUtils.isEmpty(str);
        ay9 ay9Var2 = this.f;
        if (!isEmpty) {
            bm.h3(ay9Var2, 300L);
        } else {
            ay9Var2.run();
        }
        if (this.f != null) {
            wea weaVar = this.h;
            if (!weaVar.R) {
                weaVar.R = true;
                weaVar.x.E();
                weaVar.y.g1(0, -weaVar.r.getPaddingTop());
            }
        }
    }
}
