package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class te2 extends RadioButton {
    public final ue2 y;

    public te2(ue2 ue2Var, Context context) {
        super(context);
        this.y = ue2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
