package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class k01 extends j11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public d81 T1;

    public k01(Context context, z6c z6cVar) {
        super(context, (e) null, false, false, z6cVar);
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
