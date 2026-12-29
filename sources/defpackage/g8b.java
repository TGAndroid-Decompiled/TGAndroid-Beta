package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class g8b implements View.OnClickListener {
    public final byte a;
    public final z8b b;

    public g8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        z8b z8bVar = this.b;
        switch (b) {
            case 0:
                if (z8bVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new l9b(), obj);
                    return;
                }
                return;
            default:
                if (z8bVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new l9b(), obj2);
                    return;
                }
                return;
        }
    }
}
