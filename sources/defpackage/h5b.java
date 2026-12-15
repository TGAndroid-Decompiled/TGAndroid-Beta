package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class h5b extends View implements zxb {
    public final of0 a;
    public final f5b b;
    public final gn c;
    public boolean d;
    public g5b e;
    public boolean f;
    public boolean h;

    public h5b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        gn gnVar = new gn(new e5b(this, (byte) 0), 380L, f73.h);
        this.c = gnVar;
        of0 of0Var = new of0(context);
        this.a = of0Var;
        of0Var.setCallback(this);
        this.d = false;
        gnVar.e(false, 0.0f);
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
        int E = ft8.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - bm.M(24.0f)) / 2);
        canvas.scale(d, d, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        of0 of0Var = this.a;
        of0Var.setBounds(0, 0, M, M2);
        f5b f5bVar = this.b;
        int i = f5bVar.c;
        if (of0Var.f != i) {
            of0Var.f = i;
            if (of0Var.c != null) {
                of0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i2 = f5bVar.d;
        if (of0Var.e != i2) {
            of0Var.e = i2;
            Drawable drawable = of0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                of0Var.invalidateSelf();
            }
        }
        int i3 = f5bVar.c | (-16777216);
        if (of0Var.h != i3) {
            of0Var.h = i3;
            of0Var.b.v(i3, false);
            of0Var.invalidateSelf();
        }
        of0Var.draw(canvas);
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
        of0 of0Var = this.a;
        if (of0Var.r != i2 || of0Var.c == null || of0Var.d == null) {
            io ioVar = of0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            ioVar.t(str, true, true);
            of0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = q4f.b(i, 0, 17);
            }
            Context context = of0Var.a;
            if (of0Var.n != b || of0Var.c == null || of0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(of0.s[i3]).mutate();
                of0Var.c = mutate;
                int i4 = of0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(of0.s[i3 + 1]).mutate();
                of0Var.d = mutate2;
                mutate2.setColorFilter(of0Var.f, mode);
                of0Var.n = b;
                Drawable drawable = of0Var.c;
                if (drawable != null) {
                    drawable.setBounds(of0Var.getBounds());
                }
                Drawable drawable2 = of0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(of0Var.getBounds());
                }
            }
            of0Var.invalidateSelf();
        }
        setContentDescription(ki6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(g5b g5bVar) {
        this.e = g5bVar;
    }

    public void setParentExpanded(float f) {
        f5b f5bVar = this.b;
        f5bVar.e = f;
        f5bVar.a(f5bVar.a);
        invalidate();
    }

    public void setResourcesProvider(cyb cybVar) {
        this.b.b = cybVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            f5b f5bVar = this.b;
            f5bVar.a(f5bVar.a);
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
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
