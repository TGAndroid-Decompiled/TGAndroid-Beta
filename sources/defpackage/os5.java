package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class os5 extends View implements kt4 {
    public final jp a;

    public os5(Activity activity) {
        super(activity);
        jp jpVar = new jp(true, true, true);
        this.a = jpVar;
        jpVar.n(0.35f, 300L, k93.h);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.s(cn.M(1.4f), cn.M(0.4f), 1275068416);
        jpVar.b = 1;
        jpVar.setCallback(this);
        jpVar.N = cn.q.x;
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        jp jpVar = this.a;
        jpVar.setBounds(0, 0, width, height);
        jpVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override
    public void setInvert(float f) {
        this.a.u(mr2.f(f, -1, -16777216));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
