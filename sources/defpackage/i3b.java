package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i3b implements View.OnClickListener {
    public final byte a;
    public final b4b b;

    public i3b(b4b b4bVar, byte b) {
        this.a = b;
        this.b = b4bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                if (b4bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new m4b(), obj);
                    return;
                }
                return;
            default:
                if (b4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new m4b(), obj2);
                    return;
                }
                return;
        }
    }
}
