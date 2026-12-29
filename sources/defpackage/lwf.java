package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class lwf {
    public static final Rect h = new Rect();
    public bp7 c;
    public v87 d;
    public final a75 a = new a75();
    public final z65 b = new z65();
    public final d57 e = new d57(new cze((byte) 27));
    public final d57 f = new d57(new cze((byte) 28));
    public final d57 g = new d57(new cze((byte) 29));

    public final int a(v65 v65Var) {
        if (v65Var instanceof a75) {
            return ((a75) v65Var).b;
        }
        if (v65Var instanceof z65) {
            return ((Integer) this.f.E(((z65) v65Var).f)).intValue();
        } else if (v65Var instanceof f75) {
            return a(((f75) v65Var).a);
        } else {
            return 0;
        }
    }

    public final int b(v65 v65Var) {
        if (v65Var instanceof a75) {
            return ((a75) v65Var).b;
        }
        if (v65Var instanceof z65) {
            return ((Integer) this.g.E(((z65) v65Var).f)).intValue();
        } else if (v65Var instanceof f75) {
            return b(((f75) v65Var).a);
        } else {
            return 0;
        }
    }

    public final v65 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        a75 a75Var = this.a;
        if (z) {
            a75Var.a(((ColorDrawable) drawable).getColor());
            return a75Var;
        }
        boolean z2 = drawable instanceof bp7;
        y65 y65Var = z65.s;
        z65 z65Var = this.b;
        if (z2) {
            bp7 bp7Var = (bp7) drawable;
            if (bp7Var.s < 0) {
                a75Var.a(-16777216);
                return a75Var;
            }
            z65Var.b(bp7Var.h);
            if (this.c != bp7Var) {
                this.c = bp7Var;
                int i = uwa.W;
                this.d = new v87(bp7Var, (byte) 28);
            }
            y65 y65Var2 = this.d;
            if (y65Var2 != null) {
                y65Var = y65Var2;
            }
            z65Var.d = y65Var;
            return z65Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        d57 d57Var = this.e;
        if (z3) {
            z65Var.b((Bitmap) d57Var.E(((BitmapDrawable) drawable).getBitmap()));
            z65Var.d = y65Var;
            return z65Var;
        } else if (drawable instanceof w92) {
            return c(((w92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = z65Var.r;
                if (bitmap != null && !bitmap.isRecycled() && z65Var.r.getWidth() == 120 && z65Var.r.getHeight() == 120) {
                    z65Var.r.eraseColor(0);
                } else {
                    z65Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(z65Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                z65Var.b(z65Var.r);
                z65Var.r = null;
                z65Var.b((Bitmap) d57Var.E(z65Var.f));
                z65Var.d = y65Var;
            }
            return z65Var;
        }
    }
}
