package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class mlb extends ImageReceiver {
    public final z6c Q1;
    public final nlb R1;

    public mlb(nlb nlbVar, z6c z6cVar) {
        super(null);
        this.R1 = nlbVar;
        this.Q1 = z6cVar;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        nlb nlbVar = this.R1;
        ImageView imageView = nlbVar.N;
        if ((drawable instanceof BitmapDrawable) && nlbVar.O == 0) {
            int K0 = cn.K0(((BitmapDrawable) drawable).getBitmap());
            nlbVar.O = K0;
            if (K0 != -1 && K0 != 0) {
                imageView.setBackground(d7c.Z(cn.M(12.0f), nlbVar.O));
            } else {
                int i3 = d7c.k5;
                z6c z6cVar = this.Q1;
                nlbVar.O = d7c.u0(i3, z6cVar);
                f8c.B(imageView, d7c.Z(cn.M(12.0f), nlbVar.O), f8c.M(i3), z6cVar);
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
