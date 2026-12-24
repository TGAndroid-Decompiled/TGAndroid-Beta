package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class i75 extends ChatActivityEnterView {
    public final m75 A9;

    public i75(m75 m75Var, Activity activity, h75 h75Var) {
        super(activity, h75Var, null, false, null);
        this.A9 = m75Var;
    }

    @Override
    public final void H0(Menu menu) {
        yx1.L6(menu, null, false, false, false, false);
    }

    @Override
    public final void l1(float f) {
        m75 m75Var = this.A9;
        m75Var.o1.setInputBubbleHeight(f);
        m75Var.z0();
    }
}
