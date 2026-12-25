package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ay1 extends FrameLayout {
    public final z6c a;
    public zx1 b;
    public a33 c;
    public boolean d;

    public ay1(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            a33 a33Var = new a33(getContext(), this.a);
            this.c = a33Var;
            a33Var.setReverse(this.d);
            addView(this.c, eff.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        zx1 zx1Var = this.b;
        if (zx1Var.d == null) {
            if (!z) {
                return;
            }
            rm2 rm2Var = new rm2(cn.M(18.0f), cn.M(1.7f), -9079435);
            zx1Var.e = rm2Var;
            rm2Var.f = 90.0f;
            ImageView imageView = new ImageView(zx1Var.getContext());
            zx1Var.d = imageView;
            imageView.setBackground(zx1Var.e);
            zx1Var.d.setVisibility(8);
            zx1Var.addView(zx1Var.d, eff.e(46, 46, 17));
        }
        ep0 ep0Var = zx1Var.a;
        if (!ep0Var.f && ep0Var.e == 0.0f) {
            zx1Var.e.c = -1L;
        }
        ep0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
