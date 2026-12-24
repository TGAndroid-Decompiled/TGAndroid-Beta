package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class g25 extends ChatActivityEnterView {
    public final k25 W7;

    public g25(k25 k25Var, Activity activity, f25 f25Var) {
        super(activity, f25Var, null, false, null);
        this.W7 = k25Var;
    }

    @Override
    public final void F0(Menu menu) {
        zv1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        k25 k25Var = this.W7;
        k25Var.l1.setInputBubbleHeight(f);
        k25Var.z0();
    }
}
