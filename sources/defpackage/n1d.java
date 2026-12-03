package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class n1d {
    public static final Rect f = new Rect();
    public final z25 a = new z25();
    public final y25 b = new y25();
    public final p17 c = new p17(new rkc((byte) 5));
    public final p17 d = new p17(new rkc((byte) 6));
    public final p17 e = new p17(new rkc((byte) 7));

    public final int a(x25 x25Var) {
        if (x25Var instanceof z25) {
            return ((z25) x25Var).b;
        }
        if (x25Var instanceof y25) {
            return ((Integer) this.d.I(((y25) x25Var).d)).intValue();
        } else if (x25Var instanceof d35) {
            return a(((d35) x25Var).a);
        } else {
            return 0;
        }
    }

    public final int b(x25 x25Var) {
        if (x25Var instanceof z25) {
            return ((z25) x25Var).b;
        }
        if (x25Var instanceof y25) {
            return ((Integer) this.e.I(((y25) x25Var).d)).intValue();
        } else if (x25Var instanceof d35) {
            return b(((d35) x25Var).a);
        } else {
            return 0;
        }
    }

    public final x25 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        z25 z25Var = this.a;
        if (z) {
            z25Var.a(((ColorDrawable) drawable).getColor());
            return z25Var;
        }
        boolean z2 = drawable instanceof nl7;
        y25 y25Var = this.b;
        if (z2) {
            nl7 nl7Var = (nl7) drawable;
            if (nl7Var.s < 0) {
                z25Var.a(-16777216);
                return z25Var;
            }
            y25Var.a(nl7Var.h);
            return y25Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        p17 p17Var = this.c;
        if (z3) {
            y25Var.a((Bitmap) p17Var.I(((BitmapDrawable) drawable).getBitmap()));
            return y25Var;
        } else if (drawable instanceof v92) {
            return c(((v92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = y25Var.f;
                if (bitmap != null && !bitmap.isRecycled() && y25Var.f.getWidth() == 120 && y25Var.f.getHeight() == 120) {
                    y25Var.f.eraseColor(0);
                } else {
                    y25Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(y25Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                y25Var.a(y25Var.f);
                y25Var.f = null;
                y25Var.a((Bitmap) p17Var.I(y25Var.d));
            }
            return y25Var;
        }
    }
}
