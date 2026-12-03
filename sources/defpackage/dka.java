package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
public final class dka extends Drawable {
    public long a = 0;
    public final float[] b = {0.0f, -0.5f};
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final byte f;

    public dka(Context context, int i) {
        this.f = i;
        if (i == 4) {
            this.c = a10.e(context, 2131231111);
            this.d = a10.e(context, 2131232754);
            this.e = a10.e(context, 2131232755);
        } else if (i == 5) {
            this.c = a10.e(context, 2131231178);
            this.d = a10.e(context, 2131232754);
            this.e = a10.e(context, 2131232755);
        } else if (i == 1) {
            this.c = a10.e(context, 2131232753);
            this.d = a10.e(context, 2131232754);
            this.e = a10.e(context, 2131232755);
        } else {
            this.c = a10.e(context, 2131230871);
            this.d = a10.e(context, 2131230872);
            this.e = a10.e(context, 2131230873);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dka.draw(android.graphics.Canvas):void");
    }

    @Override
    public final int getIntrinsicHeight() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return pl.M(100.0f);
            }
            if (b == 2) {
                return pl.M(74.0f);
            }
            if (b == 1) {
                return pl.M(40.0f);
            }
            return pl.M(180.0f);
        }
        return pl.M(42.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return pl.M(100.0f);
            }
            if (b == 2) {
                return pl.M(74.0f);
            }
            if (b == 1) {
                return pl.M(40.0f);
            }
            return pl.M(120.0f);
        }
        return pl.M(42.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.d.setColorFilter(colorFilter);
        this.e.setColorFilter(colorFilter);
    }

    @Override
    public final void setAlpha(int i) {
    }
}
