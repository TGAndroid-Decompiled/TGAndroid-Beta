package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class nc2 extends RadioButton {
    public final oc2 y;

    public nc2(oc2 oc2Var, Context context) {
        super(context);
        this.y = oc2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
