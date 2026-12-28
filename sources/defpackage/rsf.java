package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class rsf {
    public static final Rect h = new Rect();
    public wn7 c;
    public p77 d;
    public final z65 a = new z65();
    public final y65 b = new y65();
    public final w37 e = new w37(new wte((byte) 24));
    public final w37 f = new w37(new wte((byte) 25));
    public final w37 g = new w37(new wte((byte) 26));

    public final int a(u65 u65Var) {
        if (u65Var instanceof z65) {
            return ((z65) u65Var).b;
        }
        if (u65Var instanceof y65) {
            return ((Integer) this.f.E(((y65) u65Var).f)).intValue();
        } else if (u65Var instanceof e75) {
            return a(((e75) u65Var).a);
        } else {
            return 0;
        }
    }

    public final int b(u65 u65Var) {
        if (u65Var instanceof z65) {
            return ((z65) u65Var).b;
        }
        if (u65Var instanceof y65) {
            return ((Integer) this.g.E(((y65) u65Var).f)).intValue();
        } else if (u65Var instanceof e75) {
            return b(((e75) u65Var).a);
        } else {
            return 0;
        }
    }

    public final u65 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        z65 z65Var = this.a;
        if (z) {
            z65Var.a(((ColorDrawable) drawable).getColor());
            return z65Var;
        }
        boolean z2 = drawable instanceof wn7;
        x65 x65Var = y65.s;
        y65 y65Var = this.b;
        if (z2) {
            wn7 wn7Var = (wn7) drawable;
            if (wn7Var.s < 0) {
                z65Var.a(-16777216);
                return z65Var;
            }
            y65Var.b(wn7Var.h);
            if (this.c != wn7Var) {
                this.c = wn7Var;
                int i = zua.W;
                this.d = new p77(wn7Var, (byte) 28);
            }
            x65 x65Var2 = this.d;
            if (x65Var2 != null) {
                x65Var = x65Var2;
            }
            y65Var.d = x65Var;
            return y65Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        w37 w37Var = this.e;
        if (z3) {
            y65Var.b((Bitmap) w37Var.E(((BitmapDrawable) drawable).getBitmap()));
            y65Var.d = x65Var;
            return y65Var;
        } else if (drawable instanceof v92) {
            return c(((v92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = y65Var.r;
                if (bitmap != null && !bitmap.isRecycled() && y65Var.r.getWidth() == 120 && y65Var.r.getHeight() == 120) {
                    y65Var.r.eraseColor(0);
                } else {
                    y65Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(y65Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                y65Var.b(y65Var.r);
                y65Var.r = null;
                y65Var.b((Bitmap) w37Var.E(y65Var.f));
                y65Var.d = x65Var;
            }
            return y65Var;
        }
    }
}
