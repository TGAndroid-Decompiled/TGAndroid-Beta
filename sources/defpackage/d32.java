package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class d32 extends View {
    public final e45 a;
    public final c32 b;

    public d32(Context context, f32 f32Var, c32 c32Var) {
        super(context);
        this.b = c32Var;
        e45 a = nh0.a(f32Var.e, f32Var.I4, f32Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        f32Var.g1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + bm.M(5.33f)));
        e45 e45Var = this.a;
        Rect bounds = e45Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            e45Var.setBounds(0, 0, getWidth(), min);
        }
        e45Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        e45 e45Var = this.a;
        if (e45Var.c != i2) {
            e45Var.setAlpha(i2);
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
