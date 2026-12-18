package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public abstract class mz0 extends k01 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public f71 T1;

    public mz0(Context context, f6c f6cVar) {
        super(context, null, false, false, f6cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.R1 = linearLayout;
        linearLayout.setOrientation(1);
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
