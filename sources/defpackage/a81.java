package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class a81 extends x71 {
    public final i81 d;

    public a81(i81 i81Var, Context context) {
        super(context);
        this.d = i81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = bm.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
