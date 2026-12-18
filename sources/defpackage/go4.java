package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class go4 extends View implements c6c {
    public final jo a;
    public hn0 b;
    public String c;

    public go4(Activity activity) {
        super(activity);
        jo joVar = new jo(true, false, false);
        this.a = joVar;
        joVar.u(-1);
        joVar.b = 17;
        joVar.x(cm.o());
        joVar.w(cm.M(14.0f));
        joVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jo joVar = this.a;
        int O = (int) (cm.O(30.0f) + joVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        hn0 hn0Var = this.b;
        if (hn0Var != null) {
            hn0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        joVar.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override
    public final void updateColors() {
        hn0 hn0Var = this.b;
        if (hn0Var != null) {
            hn0Var.updateColors();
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
