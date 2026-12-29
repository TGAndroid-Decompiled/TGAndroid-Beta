package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class fc2 extends RadioButton {
    public final gc2 y;

    public fc2(gc2 gc2Var, Context context) {
        super(context);
        this.y = gc2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
