package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class j81 extends g81 {
    public final s81 d;

    public j81(s81 s81Var, Context context) {
        super(context);
        this.d = s81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
