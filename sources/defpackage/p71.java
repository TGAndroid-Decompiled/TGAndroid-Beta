package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class p71 extends m71 {
    public final x71 d;

    public p71(x71 x71Var, Context context) {
        super(context);
        this.d = x71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ol.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
