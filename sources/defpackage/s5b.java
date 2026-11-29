package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class s5b extends ImageReceiver {
    public final wqb K1;
    public final t5b L1;

    public s5b(t5b t5bVar, wqb wqbVar) {
        super(null);
        this.L1 = t5bVar;
        this.K1 = wqbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        t5b t5bVar = this.L1;
        ImageView imageView = t5bVar.K;
        if ((drawable instanceof BitmapDrawable) && t5bVar.L == 0) {
            int I0 = hm.I0(((BitmapDrawable) drawable).getBitmap());
            t5bVar.L = I0;
            if (I0 != -1 && I0 != 0) {
                imageView.setBackground(brb.b0(hm.L(12.0f), t5bVar.L));
            } else {
                int i3 = brb.q5;
                wqb wqbVar = this.K1;
                t5bVar.L = brb.v0(i3, wqbVar);
                asb.B(imageView, brb.b0(hm.L(12.0f), t5bVar.L), asb.M(i3), wqbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
