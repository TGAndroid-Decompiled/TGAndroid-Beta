package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class lmb extends ImageReceiver {
    public final h8c Q1;
    public final mmb R1;

    public lmb(mmb mmbVar, h8c h8cVar) {
        super(null);
        this.R1 = mmbVar;
        this.Q1 = h8cVar;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        mmb mmbVar = this.R1;
        ImageView imageView = mmbVar.N;
        if ((drawable instanceof BitmapDrawable) && mmbVar.O == 0) {
            int K0 = cn.K0(((BitmapDrawable) drawable).getBitmap());
            mmbVar.O = K0;
            if (K0 != -1 && K0 != 0) {
                imageView.setBackground(l8c.Z(cn.M(12.0f), mmbVar.O));
            } else {
                int i3 = l8c.k5;
                h8c h8cVar = this.Q1;
                mmbVar.O = l8c.u0(i3, h8cVar);
                n9c.B(imageView, l8c.Z(cn.M(12.0f), mmbVar.O), n9c.M(i3), h8cVar);
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
