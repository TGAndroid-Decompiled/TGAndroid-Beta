package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class d3d {
    public static final Rect f = new Rect();
    public final h35 a = new h35();
    public final g35 b = new g35();
    public final z17 c = new z17(new ucc((byte) 12));
    public final z17 d = new z17(new ucc((byte) 13));
    public final z17 e = new z17(new ucc((byte) 14));

    public final int a(f35 f35Var) {
        if (f35Var instanceof h35) {
            return ((h35) f35Var).b;
        }
        if (f35Var instanceof g35) {
            return ((Integer) this.d.I(((g35) f35Var).d)).intValue();
        } else if (f35Var instanceof l35) {
            return a(((l35) f35Var).a);
        } else {
            return 0;
        }
    }

    public final int b(f35 f35Var) {
        if (f35Var instanceof h35) {
            return ((h35) f35Var).b;
        }
        if (f35Var instanceof g35) {
            return ((Integer) this.e.I(((g35) f35Var).d)).intValue();
        } else if (f35Var instanceof l35) {
            return b(((l35) f35Var).a);
        } else {
            return 0;
        }
    }

    public final f35 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        h35 h35Var = this.a;
        if (z) {
            h35Var.a(((ColorDrawable) drawable).getColor());
            return h35Var;
        }
        boolean z2 = drawable instanceof yl7;
        g35 g35Var = this.b;
        if (z2) {
            yl7 yl7Var = (yl7) drawable;
            if (yl7Var.s < 0) {
                h35Var.a(-16777216);
                return h35Var;
            }
            g35Var.a(yl7Var.h);
            return g35Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        z17 z17Var = this.c;
        if (z3) {
            g35Var.a((Bitmap) z17Var.I(((BitmapDrawable) drawable).getBitmap()));
            return g35Var;
        } else if (drawable instanceof u92) {
            return c(((u92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = g35Var.f;
                if (bitmap != null && !bitmap.isRecycled() && g35Var.f.getWidth() == 120 && g35Var.f.getHeight() == 120) {
                    g35Var.f.eraseColor(0);
                } else {
                    g35Var.f = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(g35Var.f);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                g35Var.a(g35Var.f);
                g35Var.f = null;
                g35Var.a((Bitmap) z17Var.I(g35Var.d));
            }
            return g35Var;
        }
    }
}
