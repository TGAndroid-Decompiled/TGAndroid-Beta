package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public abstract class uy0 extends sz0 {
    public final LinearLayout O1;
    public FrameLayout P1;
    public l61 Q1;

    public uy0(Context context, k0c k0cVar) {
        super(context, (e) null, false, false, k0cVar);
        LinearLayout linearLayout = new LinearLayout(context);
        this.O1 = linearLayout;
        linearLayout.setOrientation(1);
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.k1.setTitle(charSequence);
    }
}
