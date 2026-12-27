package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class fp4 extends View implements hrd {
    public final hp a;
    public eo0 b;
    public String c;

    public fp4(Activity activity) {
        super(activity);
        hp hpVar = new hp(true, false, false);
        this.a = hpVar;
        hpVar.u(-1);
        hpVar.b = 17;
        hpVar.x(an.o());
        hpVar.w(an.M(14.0f));
        hpVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hp hpVar = this.a;
        int O = (int) (an.O(30.0f) + hpVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            eo0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        hpVar.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override
    public final void updateColors() {
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            eo0Var.updateColors();
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
