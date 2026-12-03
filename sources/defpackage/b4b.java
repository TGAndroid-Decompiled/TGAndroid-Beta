package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b4b implements View.OnClickListener {
    public final byte a;
    public final u4b b;

    public b4b(u4b u4bVar, byte b) {
        this.a = b;
        this.b = u4bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        u4b u4bVar = this.b;
        switch (b) {
            case 0:
                if (u4bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new f5b(), obj);
                    return;
                }
                return;
            default:
                if (u4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new f5b(), obj2);
                    return;
                }
                return;
        }
    }
}
