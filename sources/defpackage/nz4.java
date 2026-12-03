package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nz4 extends ChatActivityEnterView {
    public final rz4 Z7;

    public nz4(rz4 rz4Var, Activity activity, mz4 mz4Var) {
        super(activity, mz4Var, null, false, null);
        this.Z7 = rz4Var;
    }

    @Override
    public final void E0(Menu menu) {
        cw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        rz4 rz4Var = this.Z7;
        rz4Var.l1.setInputBubbleHeight(f);
        rz4Var.y0();
    }
}
