package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.HashSet;
public final class ae extends Drawable implements zxb {
    public final jb9 a;
    public final GradientDrawable b;
    public final int c;
    public final int d;
    public final cyb e;

    public ae(jb9 jb9Var, int i, int i2, int i3, cyb cybVar) {
        this.a = jb9Var;
        this.c = i2;
        this.d = i3;
        this.e = cybVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(bm.M(128.0f));
    }

    @Override
    public final void draw(Canvas canvas) {
        jb9 jb9Var = this.a;
        int width = jb9Var.getWidth();
        int i = this.c;
        GradientDrawable gradientDrawable = this.b;
        gradientDrawable.setBounds((int) ((width - i) / 2.0f), (int) ((jb9Var.getHeight() - i) / 2.0f), (int) ((jb9Var.getWidth() + i) / 2.0f), (int) ((jb9Var.getHeight() + i) / 2.0f));
        gradientDrawable.draw(canvas);
    }

    @Override
    public final int getOpacity() {
        return this.b.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }

    @Override
    public final void updateColors() {
        int i = this.d;
        if (i >= 0) {
            this.b.setColor(gyb.u0(i, this.e));
            invalidateSelf();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
