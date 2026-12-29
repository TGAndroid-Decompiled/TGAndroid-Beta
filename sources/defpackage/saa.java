package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class saa {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final taa e;

    public saa(taa taaVar) {
        this.e = taaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, aba abaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((abaVar.r || abaVar.S) && abaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = abaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), abaVar.f.w());
            abaVar.f.setAlpha(f);
            abaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
