package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r6b implements View.OnClickListener {
    public final byte a;
    public final l7b b;

    public r6b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                if (l7bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new y7b(), obj);
                    return;
                }
                return;
            default:
                if (l7bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new y7b(), obj2);
                    return;
                }
                return;
        }
    }
}
