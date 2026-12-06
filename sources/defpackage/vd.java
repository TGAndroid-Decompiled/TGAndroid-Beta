package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.HashSet;
public final class vd extends Drawable implements kvb {
    public final g99 a;
    public final GradientDrawable b;
    public final int c;
    public final int d;
    public final nvb e;

    public vd(g99 g99Var, int i, int i2, int i3, nvb nvbVar) {
        this.a = g99Var;
        this.c = i2;
        this.d = i3;
        this.e = nvbVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(ul.M(128.0f));
    }

    @Override
    public final void draw(Canvas canvas) {
        g99 g99Var = this.a;
        int width = g99Var.getWidth();
        int i = this.c;
        GradientDrawable gradientDrawable = this.b;
        gradientDrawable.setBounds((int) ((width - i) / 2.0f), (int) ((g99Var.getHeight() - i) / 2.0f), (int) ((g99Var.getWidth() + i) / 2.0f), (int) ((g99Var.getHeight() + i) / 2.0f));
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
            this.b.setColor(svb.w0(i, this.e));
            invalidateSelf();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
