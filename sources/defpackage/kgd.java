package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class kgd {
    public static final Rect h = new Rect();
    public rt7 c;
    public kf8 d;
    public final y95 a = new y95();
    public final x95 b = new x95();
    public final p97 e = new p97(new nhc((byte) 23));
    public final p97 f = new p97(new nhc((byte) 24));
    public final p97 g = new p97(new nhc((byte) 25));

    public final int a(t95 t95Var) {
        if (t95Var instanceof y95) {
            return ((y95) t95Var).b;
        }
        if (t95Var instanceof x95) {
            return ((Integer) this.f.H(((x95) t95Var).f)).intValue();
        } else if (t95Var instanceof da5) {
            return a(((da5) t95Var).a);
        } else {
            return 0;
        }
    }

    public final int b(t95 t95Var) {
        if (t95Var instanceof y95) {
            return ((y95) t95Var).b;
        }
        if (t95Var instanceof x95) {
            return ((Integer) this.g.H(((x95) t95Var).f)).intValue();
        } else if (t95Var instanceof da5) {
            return b(((da5) t95Var).a);
        } else {
            return 0;
        }
    }

    public final t95 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        y95 y95Var = this.a;
        if (z) {
            y95Var.a(((ColorDrawable) drawable).getColor());
            return y95Var;
        }
        boolean z2 = drawable instanceof rt7;
        w95 w95Var = x95.x;
        x95 x95Var = this.b;
        if (z2) {
            rt7 rt7Var = (rt7) drawable;
            if (rt7Var.s < 0) {
                y95Var.a(-16777216);
                return y95Var;
            }
            x95Var.c(rt7Var.h);
            if (this.c != rt7Var) {
                this.c = rt7Var;
                int i = l4b.W;
                this.d = new kf8(rt7Var, (byte) 25);
            }
            w95 w95Var2 = this.d;
            if (w95Var2 != null) {
                w95Var = w95Var2;
            }
            x95Var.d = w95Var;
            return x95Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        p97 p97Var = this.e;
        if (z3) {
            x95Var.c((Bitmap) p97Var.H(((BitmapDrawable) drawable).getBitmap()));
            x95Var.d = w95Var;
            return x95Var;
        } else if (drawable instanceof eb2) {
            return c(((eb2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = x95Var.w;
                if (bitmap != null && !bitmap.isRecycled() && x95Var.w.getWidth() == 120 && x95Var.w.getHeight() == 120) {
                    x95Var.w.eraseColor(0);
                } else {
                    x95Var.w = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(x95Var.w);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                x95Var.c(x95Var.w);
                x95Var.w = null;
                x95Var.c((Bitmap) p97Var.H(x95Var.f));
                x95Var.d = w95Var;
            }
            return x95Var;
        }
    }
}
