package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class kba {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final lba e;

    public kba(lba lbaVar) {
        this.e = lbaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, sba sbaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.k3.l1);
        } else if ((sbaVar.r || sbaVar.P) && sbaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = sbaVar.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), sbaVar.f.w());
            sbaVar.f.setAlpha(f);
            sbaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
