package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class s89 extends ImageReceiver {
    public final byte K1;

    public s89(View view, byte b) {
        super(view);
        this.K1 = b;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.K1) {
            case 0:
                if (drawable instanceof o69) {
                    ((o69) drawable).I(0, false, true);
                }
                return super.h0(drawable, str, i, z, i2);
            default:
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (h0 && (drawable instanceof o69)) {
                    o69 o69Var = (o69) drawable;
                    o69Var.I(0, false, true);
                    o69Var.stop();
                }
                return h0;
        }
    }
}
