package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class k3d {
    public static final Rect f = new Rect();
    public final n35 a = new n35();
    public final m35 b = new m35();
    public final f27 c = new f27(new lec((byte) 11));
    public final f27 d = new f27(new lec((byte) 12));
    public final f27 e = new f27(new lec((byte) 13));

    public final int a(l35 l35Var) {
        if (l35Var instanceof n35) {
            return ((n35) l35Var).b;
        }
        if (l35Var instanceof m35) {
            return ((Integer) this.d.I(((m35) l35Var).d)).intValue();
        } else if (l35Var instanceof r35) {
            return a(((r35) l35Var).a);
        } else {
            return 0;
        }
    }

    public final int b(l35 l35Var) {
        if (l35Var instanceof n35) {
            return ((n35) l35Var).b;
        }
        if (l35Var instanceof m35) {
            return ((Integer) this.e.I(((m35) l35Var).d)).intValue();
        } else if (l35Var instanceof r35) {
            return b(((r35) l35Var).a);
        } else {
            return 0;
        }
    }

    public final l35 c(Drawable drawable) {
        boolean z = drawable instanceof ColorDrawable;
        n35 n35Var = this.a;
        if (z) {
            n35Var.a(((ColorDrawable) drawable).getColor());
            return n35Var;
        }
        boolean z2 = drawable instanceof em7;
        m35 m35Var = this.b;
        if (z2) {
            em7 em7Var = (em7) drawable;
            if (em7Var.s < 0) {
                n35Var.a(-16777216);
                return n35Var;
            }
            m35Var.b(em7Var.h);
            return m35Var;
        }
        boolean z3 = drawable instanceof BitmapDrawable;
        f27 f27Var = this.c;
        if (z3) {
            m35Var.b((Bitmap) f27Var.I(((BitmapDrawable) drawable).getBitmap()));
            return m35Var;
        } else if (drawable instanceof z92) {
            return c(((z92) drawable).c(false));
        } else {
            if (drawable != null) {
                Bitmap bitmap = m35Var.n;
                if (bitmap != null && !bitmap.isRecycled() && m35Var.n.getWidth() == 120 && m35Var.n.getHeight() == 120) {
                    m35Var.n.eraseColor(0);
                } else {
                    m35Var.n = Bitmap.createBitmap(120, 120, Bitmap.Config.ARGB_8888);
                }
                Canvas canvas = new Canvas(m35Var.n);
                canvas.scale(1.0f, 1.3333334f);
                Rect bounds = drawable.getBounds();
                Rect rect = f;
                rect.set(bounds);
                drawable.setBounds(0, 0, 120, 160);
                drawable.draw(canvas);
                drawable.setBounds(rect);
                m35Var.b(m35Var.n);
                m35Var.n = null;
                m35Var.b((Bitmap) f27Var.I(m35Var.d));
            }
            return m35Var;
        }
    }
}
