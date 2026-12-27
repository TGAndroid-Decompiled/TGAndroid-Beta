package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class js5 extends View implements ft4 {
    public final hp a;

    public js5(Activity activity) {
        super(activity);
        hp hpVar = new hp(true, true, true);
        this.a = hpVar;
        hpVar.n(0.35f, 300L, d93.h);
        hpVar.u(-1);
        hpVar.w(an.M(14.0f));
        hpVar.s(an.M(1.4f), an.M(0.4f), 1275068416);
        hpVar.b = 1;
        hpVar.setCallback(this);
        hpVar.N = an.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        hp hpVar = this.a;
        hpVar.setBounds(0, 0, width, height);
        hpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(gr2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
