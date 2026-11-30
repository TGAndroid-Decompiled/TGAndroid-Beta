package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d2b implements View.OnClickListener {
    public final byte a;
    public final w2b b;

    public d2b(w2b w2bVar, byte b) {
        this.a = b;
        this.b = w2bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w2b w2bVar = this.b;
        switch (b) {
            case 0:
                if (w2bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new h3b(), obj);
                    return;
                }
                return;
            default:
                if (w2bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new h3b(), obj2);
                    return;
                }
                return;
        }
    }
}
