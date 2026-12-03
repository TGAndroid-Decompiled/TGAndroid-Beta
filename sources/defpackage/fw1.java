package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fw1 extends FrameLayout {
    public final stb a;
    public ew1 b;
    public c03 c;
    public boolean d;

    public fw1(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            c03 c03Var = new c03(getContext(), this.a);
            this.c = c03Var;
            c03Var.setReverse(this.d);
            addView(this.c, sye.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        ew1 ew1Var = this.b;
        if (ew1Var.d == null) {
            if (!z) {
                return;
            }
            tj2 tj2Var = new tj2(pl.M(18.0f), pl.M(1.7f), -9079435);
            ew1Var.e = tj2Var;
            tj2Var.f = 90.0f;
            ImageView imageView = new ImageView(ew1Var.getContext());
            ew1Var.d = imageView;
            imageView.setBackground(ew1Var.e);
            ew1Var.d.setVisibility(8);
            ew1Var.addView(ew1Var.d, sye.e(46, 46, 17));
        }
        dn0 dn0Var = ew1Var.a;
        if (!dn0Var.f && dn0Var.e == 0.0f) {
            ew1Var.e.c = -1L;
        }
        dn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
