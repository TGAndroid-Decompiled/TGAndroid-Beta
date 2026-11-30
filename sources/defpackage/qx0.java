package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class qx0 extends oy0 {
    public final LinearLayout S1;
    public FrameLayout T1;
    public d51 U1;

    public qx0(Context context, trb trbVar) {
        super(context, null, false, false, trbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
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
