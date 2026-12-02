package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class cf0 extends Drawable implements Drawable.Callback {
    public static int[] s;
    public final Context a;
    public final tn b;
    public Drawable c;
    public Drawable d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public cf0(Context context) {
        this.a = context;
        tn tnVar = new tn(false, false, false);
        this.b = tnVar;
        tnVar.x(ol.o1("fonts/rcondensedbold.ttf"));
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(10.0f));
        tnVar.b = 17;
        tnVar.setCallback(this);
        tnVar.U = true;
        if (s != null) {
            return;
        }
        s = new int[]{2131232605, 2131232606, 2131232609, 2131232610, 2131232613, 2131232614, 2131232617, 2131232618, 2131232621, 2131232622, 2131232625, 2131232626, 2131232629, 2131232630, 2131232633, 2131232634, 2131232637, 2131232638, 2131232603, 2131232604, 2131232607, 2131232608, 2131232611, 2131232612, 2131232615, 2131232616, 2131232619, 2131232620, 2131232623, 2131232624, 2131232627, 2131232628, 2131232631, 2131232632, 2131232635, 2131232636, 2131232639, 2131232640};
    }

    @Override
    public final void draw(Canvas canvas) {
        Drawable drawable = this.d;
        if (drawable != null && this.c != null) {
            drawable.draw(canvas);
            this.c.draw(canvas);
            canvas.save();
            canvas.translate(getBounds().exactCenterX(), getBounds().exactCenterY());
            this.b.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return ol.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ol.M(24.0f);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setBounds(getBounds());
        }
        Drawable drawable2 = this.d;
        if (drawable2 != null) {
            drawable2.setBounds(getBounds());
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override
    public final void setAlpha(int i) {
        int o = lo2.o(this.e, i);
        if (this.e != o) {
            this.e = o;
            Drawable drawable = this.c;
            if (drawable != null) {
                drawable.setColorFilter(o, PorterDuff.Mode.MULTIPLY);
                invalidateSelf();
            }
        }
        int o2 = lo2.o(this.f, i);
        if (this.f != o2) {
            this.f = o2;
            if (this.c != null) {
                this.d.setColorFilter(o2, PorterDuff.Mode.MULTIPLY);
                invalidateSelf();
            }
        }
        int o3 = lo2.o(this.h, i);
        if (this.h != o3) {
            this.h = o3;
            this.b.v(o3, false);
            invalidateSelf();
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
