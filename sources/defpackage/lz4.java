package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lz4 extends ChatActivityEnterView {
    public final pz4 Z7;

    public lz4(pz4 pz4Var, Activity activity, kz4 kz4Var) {
        super(activity, kz4Var, null, false, null);
        this.Z7 = pz4Var;
    }

    @Override
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        pz4 pz4Var = this.Z7;
        pz4Var.l1.setInputBubbleHeight(f);
        pz4Var.y0();
    }
}
