package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class m1d {
    public static final Rect f = new Rect();
    public final x25 a = new x25();
    public final w25 b = new w25();
    public final n17 c = new n17(new qkc((byte) 5));
    public final n17 d = new n17(new qkc((byte) 6));
    public final n17 e = new n17(new qkc((byte) 7));

    public final int a(v25 v25Var) {
        if (v25Var instanceof x25) {
            return ((x25) v25Var).b;
        }
        if (v25Var instanceof w25) {
            return ((Integer) this.d.I(((w25) v25Var).d)).intValue();
        } else if (v25Var instanceof b35) {
            return a(((b35) v25Var).a);
        } else {
            return 0;
        }
    }

    public final int b(v25 v25Var) {
        if (v25Var instanceof x25) {
            return ((x25) v25Var).b;
        }
        if (v25Var instanceof w25) {
            return ((Integer) this.e.I(((w25) v25Var).d)).intValue();
        } else if (v25Var instanceof b35) {
            return b(((b35) v25Var).a);
        } else {
            return 0;
        }
    }

    public final v25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        x25 x25Var = this.a;
        if (z) {
            x25Var.a(((ColorDrawable) drawable).getColor());
            return x25Var;
        }
        boolean z2 = drawable instanceof ml7;
        w25 w25Var = this.b;
        if (z2) {
            ml7 ml7Var = (ml7) drawable;
            if (ml7Var.o < 0) {
                x25Var.a(-16777216);
                return x25Var;
            }
            w25Var.a(ml7Var.h);
            return w25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        n17 n17Var = this.c;
        if (z3) {
            w25Var.a((Bitmap) n17Var.I(((BitmapDrawable) drawable).getBitmap()));
            return w25Var;
        } else if (drawable instanceof u92) {
            return c(((u92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = w25Var.f;
                if (bitmap != null && !bitmap.isRecycled() && w25Var.f.getWidth() == 120 && w25Var.f.getHeight() == 120) {
                    w25Var.f.eraseColor(0);
                } else {
                    w25Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(w25Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                w25Var.a(w25Var.f);
                w25Var.f = null;
                w25Var.a((Bitmap) n17Var.I(w25Var.d));
            }
            return w25Var;
        }
    }
}
