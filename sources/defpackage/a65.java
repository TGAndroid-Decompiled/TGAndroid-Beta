package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class a65 extends ChatActivityEnterView {
    public final e65 r9;

    public a65(e65 e65Var, Activity activity, z55 z55Var) {
        super(activity, z55Var, null, false, null);
        this.r9 = e65Var;
    }

    @Override
    public final void G0(Menu menu) {
        zw1.K6(menu, null, false, false, false, false);
    }

    @Override
    public final void h1(float f) {
        e65 e65Var = this.r9;
        e65Var.o1.setInputBubbleHeight(f);
        e65Var.x0();
    }
}
