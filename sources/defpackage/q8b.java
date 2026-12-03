package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class q8b extends ImageReceiver {
    public final stb K1;
    public final r8b L1;

    public q8b(r8b r8bVar, stb stbVar) {
        super(null);
        this.L1 = r8bVar;
        this.K1 = stbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        r8b r8bVar = this.L1;
        ImageView imageView = r8bVar.K;
        if ((drawable instanceof BitmapDrawable) && r8bVar.L == 0) {
            int J0 = pl.J0(((BitmapDrawable) drawable).getBitmap());
            r8bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(wtb.b0(pl.M(12.0f), r8bVar.L));
            } else {
                int i3 = wtb.q5;
                stb stbVar = this.K1;
                r8bVar.L = wtb.v0(i3, stbVar);
                uub.B(imageView, wtb.b0(pl.M(12.0f), r8bVar.L), uub.M(i3), stbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
