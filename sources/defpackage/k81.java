package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class k81 extends h81 {
    public final t81 d;

    public k81(t81 t81Var, Context context) {
        super(context);
        this.d = t81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
