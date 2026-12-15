package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class qcb extends ImageReceiver {
    public final rxb K1;
    public final rcb L1;

    public qcb(rcb rcbVar, rxb rxbVar) {
        super(null);
        this.L1 = rcbVar;
        this.K1 = rxbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        rcb rcbVar = this.L1;
        ImageView imageView = rcbVar.K;
        if ((drawable instanceof BitmapDrawable) && rcbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            rcbVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(vxb.Y(bm.M(12.0f), rcbVar.L));
            } else {
                int i3 = vxb.k5;
                rxb rxbVar = this.K1;
                rcbVar.L = vxb.u0(i3, rxbVar);
                xyb.B(imageView, vxb.Y(bm.M(12.0f), rcbVar.L), xyb.M(i3), rxbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
