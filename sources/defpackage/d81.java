package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class d81 extends a81 {
    public final l81 d;

    public d81(l81 l81Var, Context context) {
        super(context);
        this.d = l81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
