package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class lc2 extends RadioButton {
    public final mc2 y;

    public lc2(mc2 mc2Var, Context context) {
        super(context);
        this.y = mc2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
