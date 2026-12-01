package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class h22 extends View {
    public final q15 a;
    public final g22 b;

    public h22(Context context, j22 j22Var, g22 g22Var) {
        super(context);
        this.b = g22Var;
        q15 a = pg0.a(j22Var.e, j22Var.I4, j22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        j22Var.g1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + gl.M(5.33f)));
        q15 q15Var = this.a;
        Rect bounds = q15Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            q15Var.setBounds(0, 0, getWidth(), min);
        }
        q15Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        q15 q15Var = this.a;
        if (q15Var.c != i2) {
            q15Var.setAlpha(i2);
        }
        if (i2 > 0) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
