package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f8b implements View.OnClickListener {
    public final byte a;
    public final a9b b;

    public f8b(a9b a9bVar, byte b) {
        this.a = b;
        this.b = a9bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                if (a9bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new m9b(), obj);
                    return;
                }
                return;
            default:
                if (a9bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new m9b(), obj2);
                    return;
                }
                return;
        }
    }
}
