package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class o91 extends l91 {
    public final x91 d;

    public o91(x91 x91Var, Context context) {
        super(context);
        this.d = x91Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = an.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
