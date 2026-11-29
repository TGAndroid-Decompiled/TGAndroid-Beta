package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class sb2 extends RadioButton {
    public final tb2 y;

    public sb2(tb2 tb2Var, Context context) {
        super(context);
        this.y = tb2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
