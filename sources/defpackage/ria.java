package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class ria {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final sia e;

    public ria(sia siaVar) {
        this.e = siaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, zia ziaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((ziaVar.r || ziaVar.S) && ziaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ziaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), ziaVar.f.w());
            ziaVar.f.setAlpha(f);
            ziaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
