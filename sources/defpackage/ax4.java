package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ax4 extends ChatActivityEnterView {
    public final ex4 Y7;

    public ax4(ex4 ex4Var, Activity activity, zw4 zw4Var) {
        super(activity, zw4Var, null, false, null);
        this.Y7 = ex4Var;
    }

    @Override
    public final void F0(Menu menu) {
        cv1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        ex4 ex4Var = this.Y7;
        ex4Var.p1.setInputBubbleHeight(f);
        ex4Var.E0();
    }
}
