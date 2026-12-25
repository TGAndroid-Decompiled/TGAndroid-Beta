package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class f75 extends ChatActivityEnterView {
    public final j75 A9;

    public f75(j75 j75Var, Activity activity, e75 e75Var) {
        super(activity, e75Var, null, false, null);
        this.A9 = j75Var;
    }

    @Override
    public final void H0(Menu menu) {
        wx1.L6(menu, null, false, false, false, false);
    }

    @Override
    public final void l1(float f) {
        j75 j75Var = this.A9;
        j75Var.p1.setInputBubbleHeight(f);
        j75Var.z0();
    }
}
