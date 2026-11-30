package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class va2 extends RadioButton {
    public final wa2 y;

    public va2(wa2 wa2Var, Context context) {
        super(context);
        this.y = wa2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
