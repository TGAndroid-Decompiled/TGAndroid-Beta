package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class lj4 extends View implements ptb {
    public final tn a;
    public gm0 b;
    public String c;

    public lj4(Activity activity) {
        super(activity);
        tn tnVar = new tn(true, false, false);
        this.a = tnVar;
        tnVar.u(-1);
        tnVar.b = 17;
        tnVar.x(ol.o());
        tnVar.w(ol.M(14.0f));
        tnVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tn tnVar = this.a;
        int O = (int) (ol.O(30.0f) + tnVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        gm0 gm0Var = this.b;
        if (gm0Var != null) {
            gm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        tnVar.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override
    public final void updateColors() {
        gm0 gm0Var = this.b;
        if (gm0Var != null) {
            gm0Var.updateColors();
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
