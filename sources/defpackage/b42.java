package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class b42 extends View {
    public final h95 a;
    public final a42 b;

    public b42(Context context, d42 d42Var, a42 a42Var) {
        super(context);
        this.b = a42Var;
        h95 a = zh0.a(d42Var.e, d42Var.L4, d42Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        d42Var.j1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + cm.M(5.33f)));
        h95 h95Var = this.a;
        Rect bounds = h95Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            h95Var.setBounds(0, 0, getWidth(), min);
        }
        h95Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        h95 h95Var = this.a;
        if (h95Var.c != i2) {
            h95Var.setAlpha(i2);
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
