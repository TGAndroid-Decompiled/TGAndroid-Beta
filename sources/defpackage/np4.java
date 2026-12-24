package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class np4 extends View implements e8c {
    public final jp a;
    public io0 b;
    public String c;

    public np4(Activity activity) {
        super(activity);
        jp jpVar = new jp(true, false, false);
        this.a = jpVar;
        jpVar.u(-1);
        jpVar.b = 17;
        jpVar.x(cn.o());
        jpVar.w(cn.M(14.0f));
        jpVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jp jpVar = this.a;
        int O = (int) (cn.O(30.0f) + jpVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        io0 io0Var = this.b;
        if (io0Var != null) {
            io0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        jpVar.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override
    public final void updateColors() {
        io0 io0Var = this.b;
        if (io0Var != null) {
            io0Var.updateColors();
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
