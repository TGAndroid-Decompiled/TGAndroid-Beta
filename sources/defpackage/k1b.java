package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k1b implements View.OnClickListener {
    public final byte a;
    public final b2b b;

    public k1b(b2b b2bVar, byte b) {
        this.a = b;
        this.b = b2bVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new n2b(), obj);
                    return;
                }
                return;
            default:
                if (b2bVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new n2b(), obj2);
                    return;
                }
                return;
        }
    }
}
