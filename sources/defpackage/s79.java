package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class s79 extends ImageReceiver {
    public final byte K1;

    public s79(View view, byte b) {
        super(view);
        this.K1 = b;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.K1) {
            case 0:
                if (drawable instanceof p59) {
                    ((p59) drawable).I(0, false, true);
                }
                return super.h0(drawable, str, i, z, i2);
            default:
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (h0 && (drawable instanceof p59)) {
                    p59 p59Var = (p59) drawable;
                    p59Var.I(0, false, true);
                    p59Var.stop();
                }
                return h0;
        }
    }
}
