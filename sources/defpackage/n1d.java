package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class n1d {
    public static final Rect f = new Rect();
    public final y25 a = new y25();
    public final x25 b = new x25();
    public final o17 c = new o17(new rkc((byte) 5));
    public final o17 d = new o17(new rkc((byte) 6));
    public final o17 e = new o17(new rkc((byte) 7));

    public final int a(w25 w25Var) {
        if (w25Var instanceof y25) {
            return ((y25) w25Var).b;
        }
        if (w25Var instanceof x25) {
            return ((Integer) this.d.I(((x25) w25Var).d)).intValue();
        } else if (w25Var instanceof c35) {
            return a(((c35) w25Var).a);
        } else {
            return 0;
        }
    }

    public final int b(w25 w25Var) {
        if (w25Var instanceof y25) {
            return ((y25) w25Var).b;
        }
        if (w25Var instanceof x25) {
            return ((Integer) this.e.I(((x25) w25Var).d)).intValue();
        } else if (w25Var instanceof c35) {
            return b(((c35) w25Var).a);
        } else {
            return 0;
        }
    }

    public final w25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        y25 y25Var = this.a;
        if (z) {
            y25Var.a(((ColorDrawable) drawable).getColor());
            return y25Var;
        }
        boolean z2 = drawable instanceof nl7;
        x25 x25Var = this.b;
        if (z2) {
            nl7 nl7Var = (nl7) drawable;
            if (nl7Var.o < 0) {
                y25Var.a(-16777216);
                return y25Var;
            }
            x25Var.a(nl7Var.h);
            return x25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        o17 o17Var = this.c;
        if (z3) {
            x25Var.a((Bitmap) o17Var.I(((BitmapDrawable) drawable).getBitmap()));
            return x25Var;
        } else if (drawable instanceof u92) {
            return c(((u92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = x25Var.f;
                if (bitmap != null && !bitmap.isRecycled() && x25Var.f.getWidth() == 120 && x25Var.f.getHeight() == 120) {
                    x25Var.f.eraseColor(0);
                } else {
                    x25Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(x25Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                x25Var.a(x25Var.f);
                x25Var.f = null;
                x25Var.a((Bitmap) o17Var.I(x25Var.d));
            }
            return x25Var;
        }
    }
}
