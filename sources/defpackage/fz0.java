package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class fz0 extends d01 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public v61 T1;

    public fz0(Context context, wie wieVar) {
        super(context, (e) null, false, false, wieVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.n1.setTitle(charSequence);
    }
}
