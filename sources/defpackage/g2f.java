package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class g2f {
    public static final Rect h = new Rect();
    public zu7 c;
    public g9a d;
    public final bb5 a = new bb5();
    public final ab5 b = new ab5();
    public final ta7 e = new ta7(new zwd((byte) 25));
    public final ta7 f = new ta7(new zwd((byte) 26));
    public final ta7 g = new ta7(new zwd((byte) 27));

    public final int a(wa5 wa5Var) {
        if (wa5Var instanceof bb5) {
            return ((bb5) wa5Var).b;
        }
        if (wa5Var instanceof ab5) {
            return ((Integer) this.f.F(((ab5) wa5Var).f)).intValue();
        } else if (wa5Var instanceof gb5) {
            return a(((gb5) wa5Var).a);
        } else {
            return 0;
        }
    }

    public final int b(wa5 wa5Var) {
        if (wa5Var instanceof bb5) {
            return ((bb5) wa5Var).b;
        }
        if (wa5Var instanceof ab5) {
            return ((Integer) this.g.F(((ab5) wa5Var).f)).intValue();
        } else if (wa5Var instanceof gb5) {
            return b(((gb5) wa5Var).a);
        } else {
            return 0;
        }
    }

    public final wa5 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        bb5 bb5Var = this.a;
        if (z) {
            bb5Var.a(((ColorDrawable) drawable).getColor());
            return bb5Var;
        }
        boolean z2 = drawable instanceof zu7;
        za5 za5Var = ab5.s;
        ab5 ab5Var = this.b;
        if (z2) {
            zu7 zu7Var = (zu7) drawable;
            if (zu7Var.s < 0) {
                bb5Var.a(-16777216);
                return bb5Var;
            }
            ab5Var.b(zu7Var.h);
            if (this.c != zu7Var) {
                this.c = zu7Var;
                int i = b6b.W;
                this.d = new g9a(zu7Var, (byte) 6);
            }
            za5 za5Var2 = this.d;
            if (za5Var2 != null) {
                za5Var = za5Var2;
            }
            ab5Var.d = za5Var;
            return ab5Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        ta7 ta7Var = this.e;
        if (z3) {
            ab5Var.b((Bitmap) ta7Var.F(((BitmapDrawable) drawable).getBitmap()));
            ab5Var.d = za5Var;
            return ab5Var;
        } else if (drawable instanceof xb2) {
            return c(((xb2) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = ab5Var.r;
                if (bitmap != null && !bitmap.isRecycled() && ab5Var.r.getWidth() == 120 && ab5Var.r.getHeight() == 120) {
                    ab5Var.r.eraseColor(0);
                } else {
                    ab5Var.r = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(ab5Var.r);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = h;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                ab5Var.b(ab5Var.r);
                ab5Var.r = null;
                ab5Var.b((Bitmap) ta7Var.F(ab5Var.f));
                ab5Var.d = za5Var;
            }
            return ab5Var;
        }
    }
}
