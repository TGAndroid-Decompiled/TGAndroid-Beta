package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class c6d {
    public static final Rect h = new Rect();
    public ao7 c;
    public nx8 d;
    public final l55 a = new l55();
    public final k55 b = new k55();
    public final y37 e = new y37(new rfc((byte) 15));
    public final y37 f = new y37(new rfc((byte) 16));
    public final y37 g = new y37(new rfc((byte) 17));

    public final int a(g55 g55Var) {
        if (g55Var instanceof l55) {
            return ((l55) g55Var).b;
        }
        if (g55Var instanceof k55) {
            return ((Integer) this.f.H(((k55) g55Var).f)).intValue();
        } else if (g55Var instanceof q55) {
            return a(((q55) g55Var).a);
        } else {
            return 0;
        }
    }

    public final int b(g55 g55Var) {
        if (g55Var instanceof l55) {
            return ((l55) g55Var).b;
        }
        if (g55Var instanceof k55) {
            return ((Integer) this.g.H(((k55) g55Var).f)).intValue();
        } else if (g55Var instanceof q55) {
            return b(((q55) g55Var).a);
        } else {
            return 0;
        }
    }

    public final g55 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        l55 l55Var = this.a;
        if (z) {
            l55Var.a(((ColorDrawable) drawable).getColor());
            return l55Var;
        }
        boolean z2 = drawable instanceof ao7;
        j55 j55Var = k55.x;
        k55 k55Var = this.b;
        if (z2) {
            ao7 ao7Var = (ao7) drawable;
            if (ao7Var.s < 0) {
                l55Var.a(-16777216);
                return l55Var;
            }
            k55Var.c(ao7Var.h);
            if (this.c != ao7Var) {
                this.c = ao7Var;
                int i = pwa.T;
                this.d = new nx8(ao7Var, (byte) 17);
            }
            j55 j55Var2 = this.d;
            if (j55Var2 != null) {
                j55Var = j55Var2;
            }
            k55Var.d = j55Var;
            return k55Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        y37 y37Var = this.e;
        if (z3) {
            k55Var.c((Bitmap) y37Var.H(((BitmapDrawable) drawable).getBitmap()));
            k55Var.d = j55Var;
            return k55Var;
        } else if (drawable instanceof ba2) {
            return c(((ba2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = k55Var.w;
                if (bitmap != null && !bitmap.isRecycled() && k55Var.w.getWidth() == 120 && k55Var.w.getHeight() == 120) {
                    k55Var.w.eraseColor(0);
                } else {
                    k55Var.w = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(k55Var.w);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                k55Var.c(k55Var.w);
                k55Var.w = null;
                k55Var.c((Bitmap) y37Var.H(k55Var.f));
                k55Var.d = j55Var;
            }
            return k55Var;
        }
    }
}
