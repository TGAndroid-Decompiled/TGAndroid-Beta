package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
public final class nxa extends Drawable {
    public long a = 0;
    public final float[] b = {0.0f, -0.5f};
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final byte f;

    public nxa(Context context, int i) {
        this.f = i;
        if (i == 4) {
            this.c = y50.e(context, 2131231112);
            this.d = y50.e(context, 2131232766);
            this.e = y50.e(context, 2131232767);
        } else if (i == 5) {
            this.c = y50.e(context, 2131231179);
            this.d = y50.e(context, 2131232766);
            this.e = y50.e(context, 2131232767);
        } else if (i == 1) {
            this.c = y50.e(context, 2131232765);
            this.d = y50.e(context, 2131232766);
            this.e = y50.e(context, 2131232767);
        } else {
            this.c = y50.e(context, 2131230872);
            this.d = y50.e(context, 2131230873);
            this.e = y50.e(context, 2131230874);
        }
    }

    @Override
    public final void draw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxa.draw(android.graphics.Canvas):void");
    }

    @Override
    public final int getIntrinsicHeight() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return cn.M(100.0f);
            }
            if (b == 2) {
                return cn.M(74.0f);
            }
            if (b == 1) {
                return cn.M(40.0f);
            }
            return cn.M(180.0f);
        }
        return cn.M(42.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        byte b = this.f;
        if (b != 4 && b != 5) {
            if (b == 3) {
                return cn.M(100.0f);
            }
            if (b == 2) {
                return cn.M(74.0f);
            }
            if (b == 1) {
                return cn.M(40.0f);
            }
            return cn.M(120.0f);
        }
        return cn.M(42.0f);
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
