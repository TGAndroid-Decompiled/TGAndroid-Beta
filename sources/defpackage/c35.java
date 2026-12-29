package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c35 extends ChatActivityEnterView {
    public final g35 A9;

    public c35(g35 g35Var, Activity activity, b35 b35Var) {
        super(activity, b35Var, null, false, null);
        this.A9 = g35Var;
    }

    @Override
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, false, false, false);
    }

    @Override
    public final void l1(float f) {
        g35 g35Var = this.A9;
        g35Var.p1.setInputBubbleHeight(f);
        g35Var.z0();
    }
}
