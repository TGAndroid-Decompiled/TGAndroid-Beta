package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class b1b extends View implements otb {
    public final cf0 a;
    public final z0b b;
    public final tm c;
    public boolean d;
    public a1b e;
    public boolean f;
    public boolean h;

    public b1b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        tm tmVar = new tm(new y0b(this, (byte) 0), 380L, j63.h);
        this.c = tmVar;
        cf0 cf0Var = new cf0(context);
        this.a = cf0Var;
        cf0Var.setCallback(this);
        this.d = false;
        tmVar.e(false, 0.0f);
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
        int D = np8.D(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(D, (getMeasuredHeight() - ol.M(24.0f)) / 2);
        canvas.scale(d, d, 0.0f, ol.M(12.0f));
        int M = ol.M(24.0f);
        int M2 = ol.M(24.0f);
        cf0 cf0Var = this.a;
        cf0Var.setBounds(0, 0, M, M2);
        z0b z0bVar = this.b;
        int i = z0bVar.c;
        if (cf0Var.f != i) {
            cf0Var.f = i;
            if (cf0Var.c != null) {
                cf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                cf0Var.invalidateSelf();
            }
        }
        int i2 = z0bVar.d;
        if (cf0Var.e != i2) {
            cf0Var.e = i2;
            Drawable drawable = cf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                cf0Var.invalidateSelf();
            }
        }
        int i3 = z0bVar.c | (-16777216);
        if (cf0Var.h != i3) {
            cf0Var.h = i3;
            cf0Var.b.v(i3, false);
            cf0Var.invalidateSelf();
        }
        cf0Var.draw(canvas);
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
        cf0 cf0Var = this.a;
        if (cf0Var.r != i2 || cf0Var.c == null || cf0Var.d == null) {
            tn tnVar = cf0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            tnVar.t(str, true, true);
            cf0Var.r = i2;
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
            Context context = cf0Var.a;
            if (cf0Var.n != b || cf0Var.c == null || cf0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(cf0.s[i3]).mutate();
                cf0Var.c = mutate;
                int i4 = cf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(cf0.s[i3 + 1]).mutate();
                cf0Var.d = mutate2;
                mutate2.setColorFilter(cf0Var.f, mode);
                cf0Var.n = b;
                Drawable drawable = cf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(cf0Var.getBounds());
                }
                Drawable drawable2 = cf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(cf0Var.getBounds());
                }
            }
            cf0Var.invalidateSelf();
        }
        setContentDescription(of6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(a1b a1bVar) {
        this.e = a1bVar;
    }

    public void setParentExpanded(float f) {
        z0b z0bVar = this.b;
        z0bVar.e = f;
        z0bVar.a(z0bVar.a);
        invalidate();
    }

    public void setResourcesProvider(rtb rtbVar) {
        this.b.b = rtbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            z0b z0bVar = this.b;
            z0bVar.a(z0bVar.a);
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
