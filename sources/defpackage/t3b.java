package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class t3b extends View implements fwb {
    public final nf0 a;
    public final r3b b;
    public final gn c;
    public boolean d;
    public s3b e;
    public boolean f;
    public boolean h;

    public t3b(Context context) {
        super(context);
        ?? obj = new Object();
        obj.c = -16777216;
        obj.d = -1;
        this.b = obj;
        gn gnVar = new gn(new q3b(this, (byte) 0), 380L, t63.h);
        this.c = gnVar;
        nf0 nf0Var = new nf0(context);
        this.a = nf0Var;
        nf0Var.setCallback(this);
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
        int E = js8.E(24.0f, getMeasuredWidth(), 2);
        canvas.save();
        canvas.translate(E, (getMeasuredHeight() - bm.M(24.0f)) / 2);
        canvas.scale(d, d, 0.0f, bm.M(12.0f));
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        nf0 nf0Var = this.a;
        nf0Var.setBounds(0, 0, M, M2);
        r3b r3bVar = this.b;
        int i = r3bVar.c;
        if (nf0Var.f != i) {
            nf0Var.f = i;
            if (nf0Var.c != null) {
                nf0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i2 = r3bVar.d;
        if (nf0Var.e != i2) {
            nf0Var.e = i2;
            Drawable drawable = nf0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                nf0Var.invalidateSelf();
            }
        }
        int i3 = r3bVar.c | (-16777216);
        if (nf0Var.h != i3) {
            nf0Var.h = i3;
            nf0Var.b.v(i3, false);
            nf0Var.invalidateSelf();
        }
        nf0Var.draw(canvas);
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
        nf0 nf0Var = this.a;
        if (nf0Var.r != i2 || nf0Var.c == null || nf0Var.d == null) {
            ho hoVar = nf0Var.b;
            if (i2 >= 0) {
                str = Integer.toString(i2);
            } else {
                str = "!";
            }
            hoVar.t(str, true, true);
            nf0Var.r = i2;
            if (i2 < 0) {
                b = 18;
            } else {
                if (i2 <= 10) {
                    i = i2 - 1;
                } else {
                    i = (i2 / 10) + 8;
                }
                b = r2f.b(i, 0, 17);
            }
            Context context = nf0Var.a;
            if (nf0Var.n != b || nf0Var.c == null || nf0Var.d == null) {
                int i3 = b << 1;
                Drawable mutate = context.getResources().getDrawable(nf0.s[i3]).mutate();
                nf0Var.c = mutate;
                int i4 = nf0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i4, mode);
                Drawable mutate2 = context.getResources().getDrawable(nf0.s[i3 + 1]).mutate();
                nf0Var.d = mutate2;
                mutate2.setColorFilter(nf0Var.f, mode);
                nf0Var.n = b;
                Drawable drawable = nf0Var.c;
                if (drawable != null) {
                    drawable.setBounds(nf0Var.getBounds());
                }
                Drawable drawable2 = nf0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(nf0Var.getBounds());
                }
            }
            nf0Var.invalidateSelf();
        }
        setContentDescription(kh6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(s3b s3bVar) {
        this.e = s3bVar;
    }

    public void setParentExpanded(float f) {
        r3b r3bVar = this.b;
        r3bVar.e = f;
        r3bVar.a(r3bVar.a);
        invalidate();
    }

    public void setResourcesProvider(iwb iwbVar) {
        this.b.b = iwbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override
    public final void updateColors() {
        try {
            r3b r3bVar = this.b;
            r3bVar.a(r3bVar.a);
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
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
