package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class f15 extends ChatActivityEnterView {
    public final j15 X7;

    public f15(j15 j15Var, Activity activity, e15 e15Var) {
        super(activity, e15Var, null, false, null);
        this.X7 = j15Var;
    }

    @Override
    public final void E0(Menu menu) {
        kw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        j15 j15Var = this.X7;
        j15Var.l1.setInputBubbleHeight(f);
        j15Var.y0();
    }
}
