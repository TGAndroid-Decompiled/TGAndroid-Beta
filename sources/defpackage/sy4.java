package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy4 extends ChatActivityEnterView {
    public final wy4 Y7;

    public sy4(wy4 wy4Var, Activity activity, ry4 ry4Var) {
        super(activity, ry4Var, null, false, null);
        this.Y7 = wy4Var;
    }

    @Override
    public final void F0(Menu menu) {
        ov1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        wy4 wy4Var = this.Y7;
        wy4Var.l1.setInputBubbleHeight(f);
        wy4Var.y0();
    }
}
