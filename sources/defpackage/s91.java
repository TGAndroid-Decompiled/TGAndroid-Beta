package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class s91 extends p91 {
    public final ba1 d;

    public s91(ba1 ba1Var, Context context) {
        super(context);
        this.d = ba1Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cn.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
