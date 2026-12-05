package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class oy0 extends mz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public b61 Q1;

    public oy0(Context context, hvb hvbVar) {
        super(context, null, false, false, hvbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        return new my0(this, (byte) 0);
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
