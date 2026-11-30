package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class qx0 extends oy0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public d51 U1;

    public qx0(Context context, kqb kqbVar) {
        super(context, null, false, false, kqbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        return new ox0(this, (byte) 0);
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.o1.setTitle(charSequence);
    }
}
