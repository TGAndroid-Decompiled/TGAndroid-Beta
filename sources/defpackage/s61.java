package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class s61 extends p61 {
    public final a71 d;

    public s61(a71 a71Var, Context context) {
        super(context);
        this.d = a71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
