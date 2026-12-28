package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class t22 extends View {
    public final i65 a;
    public final s22 b;

    public t22(Context context, v22 v22Var, s22 s22Var) {
        super(context);
        this.b = s22Var;
        i65 a = di0.a(v22Var.e, v22Var.L4, v22Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        v22Var.j1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + nm.M(5.33f)));
        i65 i65Var = this.a;
        Rect bounds = i65Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            i65Var.setBounds(0, 0, getWidth(), min);
        }
        i65Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        i65 i65Var = this.a;
        if (i65Var.c != i2) {
            i65Var.setAlpha(i2);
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
