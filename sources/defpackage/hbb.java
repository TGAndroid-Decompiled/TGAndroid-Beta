package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class hbb extends ImageReceiver {
    public final iwb K1;
    public final ibb L1;

    public hbb(ibb ibbVar, iwb iwbVar) {
        super(null);
        this.L1 = ibbVar;
        this.K1 = iwbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        ibb ibbVar = this.L1;
        ImageView imageView = ibbVar.K;
        if ((drawable instanceof BitmapDrawable) && ibbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            ibbVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(nwb.b0(bm.M(12.0f), ibbVar.L));
            } else {
                int i3 = nwb.q5;
                iwb iwbVar = this.K1;
                ibbVar.L = nwb.w0(i3, iwbVar);
                lxb.B(imageView, nwb.b0(bm.M(12.0f), ibbVar.L), lxb.M(i3), iwbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
