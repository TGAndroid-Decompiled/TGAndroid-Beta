package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class gyc {
    public static final Rect f = new Rect();
    public final h15 a = new h15();
    public final g15 b = new g15();
    public final oz6 c = new oz6(new xjc((byte) 4));
    public final oz6 d = new oz6(new xjc((byte) 5));
    public final oz6 e = new oz6(new xjc((byte) 6));

    public final int a(f15 f15Var) {
        if (f15Var instanceof h15) {
            return ((h15) f15Var).b;
        }
        if (f15Var instanceof g15) {
            return ((Integer) this.d.G(((g15) f15Var).d)).intValue();
        } else if (f15Var instanceof l15) {
            return a(((l15) f15Var).a);
        } else {
            return 0;
        }
    }

    public final int b(f15 f15Var) {
        if (f15Var instanceof h15) {
            return ((h15) f15Var).b;
        }
        if (f15Var instanceof g15) {
            return ((Integer) this.e.G(((g15) f15Var).d)).intValue();
        } else if (f15Var instanceof l15) {
            return b(((l15) f15Var).a);
        } else {
            return 0;
        }
    }

    public final f15 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        h15 h15Var = this.a;
        if (z) {
            h15Var.a(((ColorDrawable) drawable).getColor());
            return h15Var;
        }
        boolean z2 = drawable instanceof lj7;
        g15 g15Var = this.b;
        if (z2) {
            lj7 lj7Var = (lj7) drawable;
            if (lj7Var.q < 0) {
                h15Var.a(-16777216);
                return h15Var;
            }
            g15Var.a(lj7Var.k);
            return g15Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        oz6 oz6Var = this.c;
        if (z3) {
            g15Var.a((Bitmap) oz6Var.G(((BitmapDrawable) drawable).getBitmap()));
            return g15Var;
        } else if (drawable instanceof j92) {
            return c(((j92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = g15Var.f;
                if (bitmap != null && !bitmap.isRecycled() && g15Var.f.getWidth() == 120 && g15Var.f.getHeight() == 120) {
                    g15Var.f.eraseColor(0);
                } else {
                    g15Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(g15Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                g15Var.a(g15Var.f);
                g15Var.f = null;
                g15Var.a((Bitmap) oz6Var.G(g15Var.d));
            }
            return g15Var;
        }
    }
}
