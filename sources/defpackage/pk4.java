package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
public final class pk4 extends View implements vxb {
    public final io a;
    public rm0 b;
    public String c;

    public pk4(Activity activity) {
        super(activity);
        io ioVar = new io(true, false, false);
        this.a = ioVar;
        ioVar.u(-1);
        ioVar.b = 17;
        ioVar.x(bm.o());
        ioVar.w(bm.M(14.0f));
        ioVar.setCallback(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        io ioVar = this.a;
        int O = (int) (bm.O(30.0f) + ioVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        ioVar.draw(canvas);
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
