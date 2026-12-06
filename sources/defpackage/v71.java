package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class v71 extends s71 {
    public final d81 d;

    public v71(d81 d81Var, Context context) {
        super(context);
        this.d = d81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ul.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
