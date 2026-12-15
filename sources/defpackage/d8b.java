package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d8b implements View.OnClickListener {
    public final byte a;
    public final x8b b;

    public d8b(x8b x8bVar, byte b) {
        this.a = b;
        this.b = x8bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        x8b x8bVar = this.b;
        switch (b) {
            case 0:
                if (x8bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new k9b(), obj);
                    return;
                }
                return;
            default:
                if (x8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new k9b(), obj2);
                    return;
                }
                return;
        }
    }
}
