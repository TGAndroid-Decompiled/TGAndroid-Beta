package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cy1 extends FrameLayout {
    public final h8c a;
    public by1 b;
    public c33 c;
    public boolean d;

    public cy1(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            c33 c33Var = new c33(getContext(), this.a);
            this.c = c33Var;
            c33Var.setReverse(this.d);
            addView(this.c, mgf.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        by1 by1Var = this.b;
        if (by1Var.d == null) {
            if (!z) {
                return;
            }
            tm2 tm2Var = new tm2(cn.M(18.0f), cn.M(1.7f), -9079435);
            by1Var.e = tm2Var;
            tm2Var.f = 90.0f;
            ImageView imageView = new ImageView(by1Var.getContext());
            by1Var.d = imageView;
            imageView.setBackground(by1Var.e);
            by1Var.d.setVisibility(8);
            by1Var.addView(by1Var.d, mgf.e(46, 46, 17));
        }
        fp0 fp0Var = by1Var.a;
        if (!fp0Var.f && fp0Var.e == 0.0f) {
            by1Var.e.c = -1L;
        }
        fp0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
