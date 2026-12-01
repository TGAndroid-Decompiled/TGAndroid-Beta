package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class qb2 extends RadioButton {
    public final rb2 y;

    public qb2(rb2 rb2Var, Context context) {
        super(context);
        this.y = rb2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
