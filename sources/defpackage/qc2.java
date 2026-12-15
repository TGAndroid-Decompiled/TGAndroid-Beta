package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class qc2 extends RadioButton {
    public final rc2 y;

    public qc2(rc2 rc2Var, Context context) {
        super(context);
        this.y = rc2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
