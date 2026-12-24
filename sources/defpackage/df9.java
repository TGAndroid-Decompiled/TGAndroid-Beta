package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class df9 extends ImageReceiver {
    public final byte J1;

    public df9(View view, byte b) {
        super(view);
        this.J1 = b;
    }

    @Override
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.J1) {
            case 0:
                if (drawable instanceof cd9) {
                    ((cd9) drawable).J(0, false, true);
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (f0 && (drawable instanceof cd9)) {
                    cd9 cd9Var = (cd9) drawable;
                    cd9Var.J(0, false, true);
                    cd9Var.stop();
                }
                return f0;
        }
    }
}
