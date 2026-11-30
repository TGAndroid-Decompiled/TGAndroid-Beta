package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class r6b extends ImageReceiver {
    public final trb K1;
    public final s6b L1;

    public r6b(s6b s6bVar, trb trbVar) {
        super(null);
        this.L1 = s6bVar;
        this.K1 = trbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        s6b s6bVar = this.L1;
        ImageView imageView = s6bVar.K;
        if ((drawable instanceof BitmapDrawable) && s6bVar.L == 0) {
            int J0 = hl.J0(((BitmapDrawable) drawable).getBitmap());
            s6bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(xrb.b0(hl.M(12.0f), s6bVar.L));
            } else {
                int i3 = xrb.q5;
                trb trbVar = this.K1;
                s6bVar.L = xrb.v0(i3, trbVar);
                vsb.B(imageView, xrb.b0(hl.M(12.0f), s6bVar.L), vsb.M(i3), trbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
