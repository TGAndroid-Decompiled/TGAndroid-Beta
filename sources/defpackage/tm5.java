package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class tm5 extends View implements oo4 {
    public final io a;

    public tm5(Activity activity) {
        super(activity);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.u(-1);
        ioVar.w(bm.M(14.0f));
        ioVar.s(bm.M(1.4f), bm.M(0.4f), 1275068416);
        ioVar.b = 1;
        ioVar.setCallback(this);
        ioVar.N = bm.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        io ioVar = this.a;
        ioVar.setBounds(0, 0, width, height);
        ioVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(hp2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
