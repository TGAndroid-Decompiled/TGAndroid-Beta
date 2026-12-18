package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class jha {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final kha e;

    public jha(kha khaVar) {
        this.e = khaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, rha rhaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.o3.o1);
        } else if ((rhaVar.r || rhaVar.S) && rhaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = rhaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), rhaVar.f.w());
            rhaVar.f.setAlpha(f);
            rhaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
