package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cw1 extends FrameLayout {
    public final wie a;
    public bw1 b;
    public zz2 c;
    public boolean d;

    public cw1(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            zz2 zz2Var = new zz2(getContext(), this.a);
            this.c = zz2Var;
            zz2Var.setReverse(this.d);
            addView(this.c, nqh.e(-1, 28, 48));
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
            xj2 xj2Var = new xj2(nm.M(18.0f), nm.M(1.7f), -9079435);
            bw1Var.e = xj2Var;
            xj2Var.f = 90.0f;
            ImageView imageView = new ImageView(bw1Var.getContext());
            bw1Var.d = imageView;
            imageView.setBackground(bw1Var.e);
            bw1Var.d.setVisibility(8);
            bw1Var.addView(bw1Var.d, nqh.e(46, 46, 17));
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
