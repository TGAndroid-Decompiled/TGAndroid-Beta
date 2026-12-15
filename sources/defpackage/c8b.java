package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class c8b implements View.OnClickListener {
    public final byte a;
    public final w8b b;

    public c8b(w8b w8bVar, byte b) {
        this.a = b;
        this.b = w8bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w8b w8bVar = this.b;
        switch (b) {
            case 0:
                if (w8bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new j9b(), obj);
                    return;
                }
                return;
            default:
                if (w8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new j9b(), obj2);
                    return;
                }
                return;
        }
    }
}
