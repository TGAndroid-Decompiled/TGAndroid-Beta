package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class by0 extends zy0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public o51 Q1;

    public by0(Context context, ysb ysbVar) {
        super(context, null, false, false, ysbVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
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
