package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ew1 extends FrameLayout {
    public final hvb a;
    public dw1 b;
    public b03 c;
    public boolean d;

    public ew1(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            b03 b03Var = new b03(getContext(), this.a);
            this.c = b03Var;
            b03Var.setReverse(this.d);
            addView(this.c, j0f.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        dw1 dw1Var = this.b;
        if (dw1Var.d == null) {
            if (!z) {
                return;
            }
            sj2 sj2Var = new sj2(pl.M(18.0f), pl.M(1.7f), -9079435);
            dw1Var.e = sj2Var;
            sj2Var.f = 90.0f;
            ImageView imageView = new ImageView(dw1Var.getContext());
            dw1Var.d = imageView;
            imageView.setBackground(dw1Var.e);
            dw1Var.d.setVisibility(8);
            dw1Var.addView(dw1Var.d, j0f.e(46, 46, 17));
        }
        dn0 dn0Var = dw1Var.a;
        if (!dn0Var.f && dn0Var.e == 0.0f) {
            dw1Var.e.c = -1L;
        }
        dn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
