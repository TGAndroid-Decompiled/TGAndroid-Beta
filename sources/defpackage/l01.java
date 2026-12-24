package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class l01 extends k11 {
    public final LinearLayout R1;
    public FrameLayout S1;
    public f81 T1;

    public l01(Context context, h8c h8cVar) {
        super(context, (e) null, false, false, h8cVar);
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
