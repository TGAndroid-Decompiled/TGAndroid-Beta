package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n5b implements View.OnClickListener {
    public final byte a;
    public final g6b b;

    public n5b(g6b g6bVar, byte b) {
        this.a = b;
        this.b = g6bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        g6b g6bVar = this.b;
        switch (b) {
            case 0:
                if (g6bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new t6b(), obj);
                    return;
                }
                return;
            default:
                if (g6bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new t6b(), obj2);
                    return;
                }
                return;
        }
    }
}
