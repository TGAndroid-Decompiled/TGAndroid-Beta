package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class b35 extends ChatActivityEnterView {
    public final f35 A9;

    public b35(f35 f35Var, Activity activity, a35 a35Var) {
        super(activity, a35Var, null, false, null);
        this.A9 = f35Var;
    }

    @Override
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, false, false, false);
    }

    @Override
    public final void l1(float f) {
        f35 f35Var = this.A9;
        f35Var.p1.setInputBubbleHeight(f);
        f35Var.z0();
    }
}
