package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class n6b implements View.OnClickListener {
    public final byte a;
    public final g7b b;

    public n6b(g7b g7bVar, byte b) {
        this.a = b;
        this.b = g7bVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                if (g7bVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new s7b(), obj);
                    return;
                }
                return;
            default:
                if (g7bVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new s7b(), obj2);
                    return;
                }
                return;
        }
    }
}
