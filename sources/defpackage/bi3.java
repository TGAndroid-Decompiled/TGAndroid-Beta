package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class bi3 extends dn {
    public final byte e;

    public bi3(Drawable drawable, int i, int i2, byte b) {
        super(i, i2, drawable);
        this.e = b;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.e) {
            case 0:
                canvas.save();
                canvas.translate(pm.M(-2.0f), pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
            case 1:
                canvas.save();
                canvas.translate(pm.M(-2.0f), pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
            default:
                canvas.save();
                canvas.translate(0.0f, pm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
        }
    }
}
