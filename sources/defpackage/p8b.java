package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class p8b extends ImageReceiver {
    public final rtb K1;
    public final q8b L1;

    public p8b(q8b q8bVar, rtb rtbVar) {
        super(null);
        this.L1 = q8bVar;
        this.K1 = rtbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        q8b q8bVar = this.L1;
        ImageView imageView = q8bVar.K;
        if ((drawable instanceof BitmapDrawable) && q8bVar.L == 0) {
            int J0 = ol.J0(((BitmapDrawable) drawable).getBitmap());
            q8bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(wtb.b0(ol.M(12.0f), q8bVar.L));
            } else {
                int i3 = wtb.q5;
                rtb rtbVar = this.K1;
                q8bVar.L = wtb.v0(i3, rtbVar);
                uub.B(imageView, wtb.b0(ol.M(12.0f), q8bVar.L), uub.M(i3), rtbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
