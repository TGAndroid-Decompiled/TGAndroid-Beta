package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rhb implements View.OnClickListener {
    public final byte a;
    public final kib b;

    public rhb(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                if (kibVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new wib(), obj);
                    return;
                }
                return;
            default:
                if (kibVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new wib(), obj2);
                    return;
                }
                return;
        }
    }
}
