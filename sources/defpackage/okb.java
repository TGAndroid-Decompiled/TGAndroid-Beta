package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
public final class okb extends ImageReceiver {
    public final f6c Q1;
    public final pkb R1;

    public okb(pkb pkbVar, f6c f6cVar) {
        super(null);
        this.R1 = pkbVar;
        this.Q1 = f6cVar;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        pkb pkbVar = this.R1;
        ImageView imageView = pkbVar.N;
        if ((drawable instanceof BitmapDrawable) && pkbVar.O == 0) {
            int J0 = cm.J0(((BitmapDrawable) drawable).getBitmap());
            pkbVar.O = J0;
            if (J0 != -1 && J0 != 0) {
                imageView.setBackground(j6c.Y(cm.M(12.0f), pkbVar.O));
            } else {
                int i3 = j6c.k5;
                f6c f6cVar = this.Q1;
                pkbVar.O = j6c.u0(i3, f6cVar);
                m7c.B(imageView, j6c.Y(cm.M(12.0f), pkbVar.O), m7c.M(i3), f6cVar);
            }
            invalidate();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
