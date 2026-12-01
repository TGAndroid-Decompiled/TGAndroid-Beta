package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class o0d {
    public static final Rect f = new Rect();
    public final d25 a = new d25();
    public final c25 b = new c25();
    public final u07 c = new u07(new hic((byte) 6));
    public final u07 d = new u07(new hic((byte) 7));
    public final u07 e = new u07(new hic((byte) 8));

    public final int a(b25 b25Var) {
        if (b25Var instanceof d25) {
            return ((d25) b25Var).b;
        }
        if (b25Var instanceof c25) {
            return ((Integer) this.d.I(((c25) b25Var).d)).intValue();
        } else if (b25Var instanceof h25) {
            return a(((h25) b25Var).a);
        } else {
            return 0;
        }
    }

    public final int b(b25 b25Var) {
        if (b25Var instanceof d25) {
            return ((d25) b25Var).b;
        }
        if (b25Var instanceof c25) {
            return ((Integer) this.e.I(((c25) b25Var).d)).intValue();
        } else if (b25Var instanceof h25) {
            return b(((h25) b25Var).a);
        } else {
            return 0;
        }
    }

    public final b25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        d25 d25Var = this.a;
        if (z) {
            d25Var.a(((ColorDrawable) drawable).getColor());
            return d25Var;
        }
        boolean z2 = drawable instanceof sk7;
        c25 c25Var = this.b;
        if (z2) {
            sk7 sk7Var = (sk7) drawable;
            if (sk7Var.q < 0) {
                d25Var.a(-16777216);
                return d25Var;
            }
            c25Var.a(sk7Var.k);
            return c25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        u07 u07Var = this.c;
        if (z3) {
            c25Var.a((Bitmap) u07Var.I(((BitmapDrawable) drawable).getBitmap()));
            return c25Var;
        } else if (drawable instanceof h92) {
            return c(((h92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = c25Var.f;
                if (bitmap != null && !bitmap.isRecycled() && c25Var.f.getWidth() == 120 && c25Var.f.getHeight() == 120) {
                    c25Var.f.eraseColor(0);
                } else {
                    c25Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(c25Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                c25Var.a(c25Var.f);
                c25Var.f = null;
                c25Var.a((Bitmap) u07Var.I(c25Var.d));
            }
            return c25Var;
        }
    }
}
