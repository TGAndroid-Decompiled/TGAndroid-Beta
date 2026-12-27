package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class me2 extends RadioButton {
    public final ne2 y;

    public me2(ne2 ne2Var, Context context) {
        super(context);
        this.y = ne2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
