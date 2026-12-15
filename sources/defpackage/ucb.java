package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class ucb extends ImageReceiver {
    public final ayb K1;
    public final vcb L1;

    public ucb(vcb vcbVar, ayb aybVar) {
        super(null);
        this.L1 = vcbVar;
        this.K1 = aybVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        vcb vcbVar = this.L1;
        ImageView imageView = vcbVar.K;
        if ((drawable instanceof BitmapDrawable) && vcbVar.L == 0) {
            int J0 = bm.J0(((BitmapDrawable) drawable).getBitmap());
            vcbVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(eyb.Y(bm.M(12.0f), vcbVar.L));
            } else {
                int i3 = eyb.k5;
                ayb aybVar = this.K1;
                vcbVar.L = eyb.u0(i3, aybVar);
                gzb.B(imageView, eyb.Y(bm.M(12.0f), vcbVar.L), gzb.M(i3), aybVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
