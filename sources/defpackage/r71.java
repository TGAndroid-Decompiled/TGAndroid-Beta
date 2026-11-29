package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class r71 extends o71 {
    public final z71 d;

    public r71(z71 z71Var, Context context) {
        super(context);
        this.d = z71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hm.L(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
