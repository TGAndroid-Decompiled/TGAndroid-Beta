package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class dbb extends ImageReceiver {
    public final ewb K1;
    public final ebb L1;

    public dbb(ebb ebbVar, ewb ewbVar) {
        super(null);
        this.L1 = ebbVar;
        this.K1 = ewbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        ebb ebbVar = this.L1;
        ImageView imageView = ebbVar.K;
        if ((drawable instanceof BitmapDrawable) && ebbVar.L == 0) {
            int J0 = am.J0(((BitmapDrawable) drawable).getBitmap());
            ebbVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(jwb.b0(am.M(12.0f), ebbVar.L));
            } else {
                int i3 = jwb.q5;
                ewb ewbVar = this.K1;
                ebbVar.L = jwb.w0(i3, ewbVar);
                hxb.B(imageView, jwb.b0(am.M(12.0f), ebbVar.L), hxb.M(i3), ewbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
