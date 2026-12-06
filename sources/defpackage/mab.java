package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class mab extends ImageReceiver {
    public final nvb K1;
    public final nab L1;

    public mab(nab nabVar, nvb nvbVar) {
        super(null);
        this.L1 = nabVar;
        this.K1 = nvbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        nab nabVar = this.L1;
        ImageView imageView = nabVar.K;
        if ((drawable instanceof BitmapDrawable) && nabVar.L == 0) {
            int J0 = ul.J0(((BitmapDrawable) drawable).getBitmap());
            nabVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(svb.b0(ul.M(12.0f), nabVar.L));
            } else {
                int i3 = svb.q5;
                nvb nvbVar = this.K1;
                nabVar.L = svb.w0(i3, nvbVar);
                qwb.B(imageView, svb.b0(ul.M(12.0f), nabVar.L), qwb.M(i3), nvbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
