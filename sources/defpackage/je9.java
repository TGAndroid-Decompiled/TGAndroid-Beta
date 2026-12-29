package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class je9 extends ImageReceiver {
    public final byte Q1;

    public je9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof ic9) {
                    ((ic9) drawable).J(0, false, true);
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (f0 && (drawable instanceof ic9)) {
                    ic9 ic9Var = (ic9) drawable;
                    ic9Var.J(0, false, true);
                    ic9Var.stop();
                }
                return f0;
        }
    }
}
