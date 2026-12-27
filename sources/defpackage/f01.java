package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class f01 extends e11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public z71 T1;

    public f01(Context context, krd krdVar) {
        super(context, (e) null, false, false, krdVar);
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
