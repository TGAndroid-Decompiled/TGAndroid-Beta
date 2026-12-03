package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class m99 extends ImageReceiver {
    public final byte K1;

    public m99(View view, byte b) {
        super(view);
        this.K1 = b;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.K1) {
            case 0:
                if (drawable instanceof k79) {
                    ((k79) drawable).J(0, false, true);
                }
                return super.h0(drawable, str, i, z, i2);
            default:
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (h0 && (drawable instanceof k79)) {
                    k79 k79Var = (k79) drawable;
                    k79Var.J(0, false, true);
                    k79Var.stop();
                }
                return h0;
        }
    }
}
