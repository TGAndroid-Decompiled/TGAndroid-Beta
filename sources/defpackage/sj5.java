package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sj5 extends View implements wm4 {
    public final wo a;

    public sj5(Activity activity) {
        super(activity);
        wo woVar = new wo(true, true, true);
        this.a = woVar;
        woVar.n(0.35f, 300L, t43.h);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.s(pm.M(1.4f), pm.M(0.4f), 1275068416);
        woVar.b = 1;
        woVar.setCallback(this);
        woVar.N = pm.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        wo woVar = this.a;
        woVar.setBounds(0, 0, width, height);
        woVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(en2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
