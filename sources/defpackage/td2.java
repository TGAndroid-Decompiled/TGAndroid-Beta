package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class td2 extends RadioButton {
    public final ud2 y;

    public td2(ud2 ud2Var, Context context) {
        super(context);
        this.y = ud2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
