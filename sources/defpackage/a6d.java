package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class a6d {
    public static final Rect h = new Rect();
    public yn7 c;
    public lx8 d;
    public final j55 a = new j55();
    public final i55 b = new i55();
    public final w37 e = new w37(new pfc((byte) 15));
    public final w37 f = new w37(new pfc((byte) 16));
    public final w37 g = new w37(new pfc((byte) 17));

    public final int a(e55 e55Var) {
        if (e55Var instanceof j55) {
            return ((j55) e55Var).b;
        }
        if (e55Var instanceof i55) {
            return ((Integer) this.f.H(((i55) e55Var).f)).intValue();
        } else if (e55Var instanceof o55) {
            return a(((o55) e55Var).a);
        } else {
            return 0;
        }
    }

    public final int b(e55 e55Var) {
        if (e55Var instanceof j55) {
            return ((j55) e55Var).b;
        }
        if (e55Var instanceof i55) {
            return ((Integer) this.g.H(((i55) e55Var).f)).intValue();
        } else if (e55Var instanceof o55) {
            return b(((o55) e55Var).a);
        } else {
            return 0;
        }
    }

    public final e55 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        j55 j55Var = this.a;
        if (z) {
            j55Var.a(((ColorDrawable) drawable).getColor());
            return j55Var;
        }
        boolean z2 = drawable instanceof yn7;
        h55 h55Var = i55.x;
        i55 i55Var = this.b;
        if (z2) {
            yn7 yn7Var = (yn7) drawable;
            if (yn7Var.s < 0) {
                j55Var.a(-16777216);
                return j55Var;
            }
            i55Var.c(yn7Var.h);
            if (this.c != yn7Var) {
                this.c = yn7Var;
                int i = nwa.T;
                this.d = new lx8(yn7Var, (byte) 17);
            }
            h55 h55Var2 = this.d;
            if (h55Var2 != null) {
                h55Var = h55Var2;
            }
            i55Var.d = h55Var;
            return i55Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        w37 w37Var = this.e;
        if (z3) {
            i55Var.c((Bitmap) w37Var.H(((BitmapDrawable) drawable).getBitmap()));
            i55Var.d = h55Var;
            return i55Var;
        } else if (drawable instanceof ba2) {
            return c(((ba2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = i55Var.w;
                if (bitmap != null && !bitmap.isRecycled() && i55Var.w.getWidth() == 120 && i55Var.w.getHeight() == 120) {
                    i55Var.w.eraseColor(0);
                } else {
                    i55Var.w = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(i55Var.w);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                i55Var.c(i55Var.w);
                i55Var.w = null;
                i55Var.c((Bitmap) w37Var.H(i55Var.f));
                i55Var.d = h55Var;
            }
            return i55Var;
        }
    }
}
