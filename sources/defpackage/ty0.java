package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class ty0 extends rz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public g61 Q1;

    public ty0(Context context, nvb nvbVar) {
        super(context, null, false, false, nvbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        return new ry0(this, (byte) 0);
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
