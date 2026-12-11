package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n6b implements View.OnClickListener {
    public final byte a;
    public final h7b b;

    public n6b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                if (h7bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new t7b(), obj);
                    return;
                }
                return;
            default:
                if (h7bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new t7b(), obj2);
                    return;
                }
                return;
        }
    }
}
