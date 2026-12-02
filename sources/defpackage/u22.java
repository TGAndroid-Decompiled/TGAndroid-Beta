package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class u22 extends View {
    public final k25 a;
    public final t22 b;

    public u22(Context context, w22 w22Var, t22 t22Var) {
        super(context);
        this.b = t22Var;
        k25 a = ch0.a(w22Var.e, w22Var.I4, w22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        w22Var.g1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + ol.M(5.33f)));
        k25 k25Var = this.a;
        Rect bounds = k25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            k25Var.setBounds(0, 0, getWidth(), min);
        }
        k25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        k25 k25Var = this.a;
        if (k25Var.c != i2) {
            k25Var.setAlpha(i2);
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
