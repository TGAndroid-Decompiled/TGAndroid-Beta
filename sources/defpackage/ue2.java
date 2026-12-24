package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class ue2 extends RadioButton {
    public final ve2 y;

    public ue2(ve2 ve2Var, Context context) {
        super(context);
        this.y = ve2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
