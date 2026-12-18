package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.HashSet;
public final class be extends Drawable implements c6c {
    public final ei9 a;
    public final GradientDrawable b;
    public final int c;
    public final int d;
    public final f6c e;

    public be(ei9 ei9Var, int i, int i2, int i3, f6c f6cVar) {
        this.a = ei9Var;
        this.c = i2;
        this.d = i3;
        this.e = f6cVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(cm.M(128.0f));
    }

    @Override
    public final void draw(Canvas canvas) {
        ei9 ei9Var = this.a;
        int width = ei9Var.getWidth();
        int i = this.c;
        GradientDrawable gradientDrawable = this.b;
        gradientDrawable.setBounds((int) ((width - i) / 2.0f), (int) ((ei9Var.getHeight() - i) / 2.0f), (int) ((ei9Var.getWidth() + i) / 2.0f), (int) ((ei9Var.getHeight() + i) / 2.0f));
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
            this.b.setColor(j6c.u0(i, this.e));
            invalidateSelf();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
