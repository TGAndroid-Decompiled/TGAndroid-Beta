package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class uy0 extends sz0 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public k61 T1;

    public uy0(Context context, wue wueVar) {
        super(context, (e) null, false, false, wueVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 1);
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
