package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class va9 extends ImageReceiver {
    public final byte K1;

    public va9(View view, byte b) {
        super(view);
        this.K1 = b;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.K1) {
            case 0:
                if (drawable instanceof u89) {
                    ((u89) drawable).J(0, false, true);
                }
                return super.h0(drawable, str, i, z, i2);
            default:
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (h0 && (drawable instanceof u89)) {
                    u89 u89Var = (u89) drawable;
                    u89Var.J(0, false, true);
                    u89Var.stop();
                }
                return h0;
        }
    }
}
