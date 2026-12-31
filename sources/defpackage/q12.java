package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class q12 extends View {
    public final p35 a;
    public final p12 b;

    public q12(Context context, s12 s12Var, p12 p12Var) {
        super(context);
        this.b = p12Var;
        p35 a = xh0.a(s12Var.e, s12Var.L4, s12Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        s12Var.j1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + pm.M(5.33f)));
        p35 p35Var = this.a;
        Rect bounds = p35Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            p35Var.setBounds(0, 0, getWidth(), min);
        }
        p35Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        p35 p35Var = this.a;
        if (p35Var.c != i2) {
            p35Var.setAlpha(i2);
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
