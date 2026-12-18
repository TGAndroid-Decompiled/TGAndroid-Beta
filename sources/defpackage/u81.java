package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class u81 extends r81 {
    public final c91 d;

    public u81(c91 c91Var, Context context) {
        super(context);
        this.d = c91Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 28));
    }
}
