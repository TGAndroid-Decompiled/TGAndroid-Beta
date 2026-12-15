package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class u15 extends ChatActivityEnterView {
    public final y15 V7;

    public u15(y15 y15Var, Activity activity, t15 t15Var) {
        super(activity, t15Var, null, false, null);
        this.V7 = y15Var;
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        y15 y15Var = this.V7;
        y15Var.l1.setInputBubbleHeight(f);
        y15Var.y0();
    }
}
