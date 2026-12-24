package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class u91 extends r91 {
    public final da1 d;

    public u91(da1 da1Var, Context context) {
        super(context);
        this.d = da1Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
