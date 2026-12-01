package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ry4 extends ChatActivityEnterView {
    public final vy4 Y7;

    public ry4(vy4 vy4Var, Activity activity, qy4 qy4Var) {
        super(activity, qy4Var, null, false, null);
        this.Y7 = vy4Var;
    }

    @Override
    public final void F0(Menu menu) {
        ov1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        vy4 vy4Var = this.Y7;
        vy4Var.l1.setInputBubbleHeight(f);
        vy4Var.y0();
    }
}
