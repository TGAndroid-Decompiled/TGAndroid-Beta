package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a4b implements View.OnClickListener {
    public final byte a;
    public final t4b b;

    public a4b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (t4bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new e5b(), obj);
                    return;
                }
                return;
            default:
                if (t4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new e5b(), obj2);
                    return;
                }
                return;
        }
    }
}
