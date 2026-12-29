package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cw1 extends FrameLayout {
    public final ule a;
    public bw1 b;
    public b03 c;
    public boolean d;

    public cw1(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            b03 b03Var = new b03(getContext(), this.a);
            this.c = b03Var;
            b03Var.setReverse(this.d);
            addView(this.c, euh.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        bw1 bw1Var = this.b;
        if (bw1Var.d == null) {
            if (!z) {
                return;
            }
            yj2 yj2Var = new yj2(nm.M(18.0f), nm.M(1.7f), -9079435);
            bw1Var.e = yj2Var;
            yj2Var.f = 90.0f;
            ImageView imageView = new ImageView(bw1Var.getContext());
            bw1Var.d = imageView;
            imageView.setBackground(bw1Var.e);
            bw1Var.d.setVisibility(8);
            bw1Var.addView(bw1Var.d, euh.e(46, 46, 17));
        }
        fo0 fo0Var = bw1Var.a;
        if (!fo0Var.f && fo0Var.e == 0.0f) {
            bw1Var.e.c = -1L;
        }
        fo0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
