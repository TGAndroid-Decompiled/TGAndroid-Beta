package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
public final class jja extends Drawable {
    public long a = 0;
    public final float[] b = {0.0f, -0.5f};
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final byte f;

    public jja(Context context, int i) {
        this.f = i;
        if (i == 4) {
            this.c = m00.e(context, 2131231111);
            this.d = m00.e(context, 2131232753);
            this.e = m00.e(context, 2131232754);
        } else if (i == 5) {
            this.c = m00.e(context, 2131231178);
            this.d = m00.e(context, 2131232753);
            this.e = m00.e(context, 2131232754);
        } else if (i == 1) {
            this.c = m00.e(context, 2131232752);
            this.d = m00.e(context, 2131232753);
            this.e = m00.e(context, 2131232754);
        } else {
            this.c = m00.e(context, 2131230871);
            this.d = m00.e(context, 2131230872);
            this.e = m00.e(context, 2131230873);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jja.draw(android.graphics.Canvas):void");
    }

    @Override
    public final int getIntrinsicHeight() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return gl.M(100.0f);
            }
            if (b == 2) {
                return gl.M(74.0f);
            }
            if (b == 1) {
                return gl.M(40.0f);
            }
            return gl.M(180.0f);
        }
        return gl.M(42.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return gl.M(100.0f);
            }
            if (b == 2) {
                return gl.M(74.0f);
            }
            if (b == 1) {
                return gl.M(40.0f);
            }
            return gl.M(120.0f);
        }
        return gl.M(42.0f);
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
