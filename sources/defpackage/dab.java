package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class dab extends ImageReceiver {
    public final hvb K1;
    public final eab L1;

    public dab(eab eabVar, hvb hvbVar) {
        super(null);
        this.L1 = eabVar;
        this.K1 = hvbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        eab eabVar = this.L1;
        ImageView imageView = eabVar.K;
        if ((drawable instanceof BitmapDrawable) && eabVar.L == 0) {
            int J0 = pl.J0(((BitmapDrawable) drawable).getBitmap());
            eabVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(lvb.b0(pl.M(12.0f), eabVar.L));
            } else {
                int i3 = lvb.q5;
                hvb hvbVar = this.K1;
                eabVar.L = lvb.v0(i3, hvbVar);
                jwb.B(imageView, lvb.b0(pl.M(12.0f), eabVar.L), jwb.M(i3), hvbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
