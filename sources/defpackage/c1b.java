package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class c1b extends View implements ptb {
    public final df0 a;
    public final a1b b;
    public final um c;
    public boolean d;
    public b1b e;
    public boolean f;
    public boolean h;

    public c1b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        um umVar = new um(new z0b(this, (byte) 0), 380L, k63.h);
        this.c = umVar;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setCallback(this);
        this.d = false;
        umVar.e(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z;
        if (this.h && this.f) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.c.d(z);
        setEnabled(this.d);
        setClickable(this.d);
        invalidate();
    }

    public float getVisibilityFactor() {
        return this.c.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float d = this.c.d(this.d);
        int D = op8.D(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(D, (getMeasuredHeight() - pl.M(24.0f)) / 2);
        canvas.scale(d, d, 0.0f, pl.M(12.0f));
        int M = pl.M(24.0f);
        int M2 = pl.M(24.0f);
        df0 df0Var = this.a;
        df0Var.setBounds(0, 0, M, M2);
        a1b a1bVar = this.b;
        int i = a1bVar.c;
        if (df0Var.f != i) {
            df0Var.f = i;
            if (df0Var.c != null) {
                df0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                df0Var.invalidateSelf();
            }
        }
        int i2 = a1bVar.d;
        if (df0Var.e != i2) {
            df0Var.e = i2;
            Drawable drawable = df0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                df0Var.invalidateSelf();
            }
        }
        int i3 = a1bVar.c | (-16777216);
        if (df0Var.h != i3) {
            df0Var.h = i3;
            df0Var.b.v(i3, false);
            df0Var.invalidateSelf();
        }
        df0Var.draw(canvas);
        canvas.restore();
    }

    public void set(TL_stars.Tl_starsRating tl_starsRating) {
        boolean z;
        String str;
        int i;
        int b;
        if (tl_starsRating != null) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        a();
        if (tl_starsRating == null) {
            return;
        }
        int i2 = tl_starsRating.level;
        df0 df0Var = this.a;
        if (df0Var.r != i2 || df0Var.c == null || df0Var.d == null) {
            un unVar = df0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            unVar.t(str, true, true);
            df0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = yze.b(i, 0, 17);
            }
            Context context = df0Var.a;
            if (df0Var.n != b || df0Var.c == null || df0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(df0.s[i3]).mutate();
                df0Var.c = mutate;
                int i4 = df0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(df0.s[i3 + 1]).mutate();
                df0Var.d = mutate2;
                mutate2.setColorFilter(df0Var.f, mode);
                df0Var.n = b;
                Drawable drawable = df0Var.c;
                if (drawable != null) {
                    drawable.setBounds(df0Var.getBounds());
                }
                Drawable drawable2 = df0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(df0Var.getBounds());
                }
            }
            df0Var.invalidateSelf();
        }
        setContentDescription(qf6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(b1b b1bVar) {
        this.e = b1bVar;
    }

    public void setParentExpanded(float f) {
        a1b a1bVar = this.b;
        a1bVar.e = f;
        a1bVar.a(a1bVar.a);
        invalidate();
    }

    public void setResourcesProvider(stb stbVar) {
        this.b.b = stbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            a1b a1bVar = this.b;
            a1bVar.a(a1bVar.a);
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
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
