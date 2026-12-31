package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class r4a {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final s4a e;

    public r4a(s4a s4aVar) {
        this.e = s4aVar;
    }

    public final void a(Canvas canvas, Drawable drawable, z4a z4aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((z4aVar.r || z4aVar.S) && z4aVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = z4aVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), z4aVar.f.w());
            z4aVar.f.setAlpha(f);
            z4aVar.f.g(canvas);
            canvas.restore();
        }
    }
}
