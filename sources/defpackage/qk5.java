package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class qk5 extends View implements tn4 {
    public final zn a;

    public qk5(Activity activity) {
        super(activity);
        zn znVar = new zn(true, true, true);
        this.a = znVar;
        znVar.n(0.35f, 300L, n63.h);
        znVar.u(-1);
        znVar.w(ul.M(14.0f));
        znVar.s(ul.M(1.4f), ul.M(0.4f), 1275068416);
        znVar.b = 1;
        znVar.setCallback(this);
        znVar.N = ul.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        zn znVar = this.a;
        znVar.setBounds(0, 0, width, height);
        znVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(qo2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
