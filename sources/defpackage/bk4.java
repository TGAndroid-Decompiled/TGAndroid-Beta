package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class bk4 extends View implements bwb {
    public final ho a;
    public rm0 b;
    public String c;

    public bk4(Activity activity) {
        super(activity);
        ho hoVar = new ho(true, false, false);
        this.a = hoVar;
        hoVar.u(-1);
        hoVar.b = 17;
        hoVar.x(am.o());
        hoVar.w(am.M(14.0f));
        hoVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ho hoVar = this.a;
        int O = (int) (am.O(30.0f) + hoVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        hoVar.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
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
