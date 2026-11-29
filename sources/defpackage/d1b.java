package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d1b implements View.OnClickListener {
    public final byte a;
    public final w1b b;

    public d1b(w1b w1bVar, byte b) {
        this.a = b;
        this.b = w1bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w1b w1bVar = this.b;
        switch (b) {
            case 0:
                if (w1bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new h2b(), obj);
                    return;
                }
                return;
            default:
                if (w1bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new h2b(), obj2);
                    return;
                }
                return;
        }
    }
}
