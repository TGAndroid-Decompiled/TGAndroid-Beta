package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mz4 extends ChatActivityEnterView {
    public final qz4 Z7;

    public mz4(qz4 qz4Var, Activity activity, lz4 lz4Var) {
        super(activity, lz4Var, null, false, null);
        this.Z7 = qz4Var;
    }

    @Override
    public final void F0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        qz4 qz4Var = this.Z7;
        qz4Var.l1.setInputBubbleHeight(f);
        qz4Var.y0();
    }
}
