package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class d71 extends a71 {
    public final l71 d;

    public d71(l71 l71Var, Context context) {
        super(context);
        this.d = l71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
