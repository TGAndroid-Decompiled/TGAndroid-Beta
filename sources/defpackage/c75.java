package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c75 extends ChatActivityEnterView {
    public final g75 A9;

    public c75(g75 g75Var, Activity activity, b75 b75Var) {
        super(activity, b75Var, null, false, null);
        this.A9 = g75Var;
    }

    @Override
    public final void H0(Menu menu) {
        rx1.M6(menu, null, false, false, false, false);
    }

    @Override
    public final void l1(float f) {
        g75 g75Var = this.A9;
        g75Var.p1.setInputBubbleHeight(f);
        g75Var.z0();
    }
}
