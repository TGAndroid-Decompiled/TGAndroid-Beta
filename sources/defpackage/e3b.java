package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class e3b implements View.OnClickListener {
    public final byte a;
    public final x3b b;

    public e3b(x3b x3bVar, byte b) {
        this.a = b;
        this.b = x3bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        x3b x3bVar = this.b;
        switch (b) {
            case 0:
                if (x3bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new i4b(), obj);
                    return;
                }
                return;
            default:
                if (x3bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new i4b(), obj2);
                    return;
                }
                return;
        }
    }
}
