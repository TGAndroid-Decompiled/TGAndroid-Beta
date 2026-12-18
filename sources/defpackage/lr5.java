package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class lr5 extends View implements gs4 {
    public final jo a;

    public lr5(Activity activity) {
        super(activity);
        jo joVar = new jo(true, true, true);
        this.a = joVar;
        joVar.n(0.35f, 300L, i83.h);
        joVar.u(-1);
        joVar.w(cm.M(14.0f));
        joVar.s(cm.M(1.4f), cm.M(0.4f), 1275068416);
        joVar.b = 1;
        joVar.setCallback(this);
        joVar.N = cm.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        jo joVar = this.a;
        joVar.setBounds(0, 0, width, height);
        joVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(lq2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
