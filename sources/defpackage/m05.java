package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class m05 extends ChatActivityEnterView {
    public final q05 A9;

    public m05(q05 q05Var, Activity activity, l05 l05Var) {
        super(activity, l05Var, null, false, null);
        this.A9 = q05Var;
    }

    @Override
    public final void H0(Menu menu) {
        wu1.M6(menu, null, false, false, false, false);
    }

    @Override
    public final void m1(float f) {
        q05 q05Var = this.A9;
        q05Var.p1.setInputBubbleHeight(f);
        q05Var.y0();
    }
}
