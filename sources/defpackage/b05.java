package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class b05 extends ChatActivityEnterView {
    public final f05 X7;

    public b05(f05 f05Var, Activity activity, a05 a05Var) {
        super(activity, a05Var, null, false, null);
        this.X7 = f05Var;
    }

    @Override
    public final void E0(Menu menu) {
        gw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        f05 f05Var = this.X7;
        f05Var.l1.setInputBubbleHeight(f);
        f05Var.y0();
    }
}
