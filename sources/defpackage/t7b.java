package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class t7b extends ImageReceiver {
    public final vsb K1;
    public final u7b L1;

    public t7b(u7b u7bVar, vsb vsbVar) {
        super(null);
        this.L1 = u7bVar;
        this.K1 = vsbVar;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        u7b u7bVar = this.L1;
        ImageView imageView = u7bVar.K;
        if ((drawable instanceof BitmapDrawable) && u7bVar.L == 0) {
            int J0 = gl.J0(((BitmapDrawable) drawable).getBitmap());
            u7bVar.L = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(zsb.b0(gl.M(12.0f), u7bVar.L));
            } else {
                int i3 = zsb.q5;
                vsb vsbVar = this.K1;
                u7bVar.L = zsb.v0(i3, vsbVar);
                xtb.B(imageView, zsb.b0(gl.M(12.0f), u7bVar.L), xtb.M(i3), vsbVar);
            }
            invalidate();
        }
        return super.h0(drawable, str, i, z, i2);
    }
}
