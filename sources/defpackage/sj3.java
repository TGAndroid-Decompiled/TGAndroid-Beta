package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class sj3 extends bn {
    public final byte e;

    public sj3(Drawable drawable, int i, int i2, byte b) {
        super(i, i2, drawable);
        this.e = b;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.e) {
            case 0:
                canvas.save();
                canvas.translate(nm.M(-2.0f), nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
            case 1:
                canvas.save();
                canvas.translate(nm.M(-2.0f), nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
            default:
                canvas.save();
                canvas.translate(0.0f, nm.M(1.0f));
                super.draw(canvas);
                canvas.restore();
                return;
        }
    }
}
