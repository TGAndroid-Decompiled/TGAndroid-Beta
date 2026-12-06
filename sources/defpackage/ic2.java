package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class ic2 extends RadioButton {
    public final jc2 y;

    public ic2(jc2 jc2Var, Context context) {
        super(context);
        this.y = jc2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
