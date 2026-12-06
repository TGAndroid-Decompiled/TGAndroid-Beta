package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class jw1 extends FrameLayout {
    public final nvb a;
    public iw1 b;
    public g03 c;
    public boolean d;

    public jw1(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            g03 g03Var = new g03(getContext(), this.a);
            this.c = g03Var;
            g03Var.setReverse(this.d);
            addView(this.c, n0f.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        iw1 iw1Var = this.b;
        if (iw1Var.d == null) {
            if (!z) {
                return;
            }
            xj2 xj2Var = new xj2(ul.M(18.0f), ul.M(1.7f), -9079435);
            iw1Var.e = xj2Var;
            xj2Var.f = 90.0f;
            ImageView imageView = new ImageView(iw1Var.getContext());
            iw1Var.d = imageView;
            imageView.setBackground(iw1Var.e);
            iw1Var.d.setVisibility(8);
            iw1Var.addView(iw1Var.d, n0f.e(46, 46, 17));
        }
        in0 in0Var = iw1Var.a;
        if (!in0Var.f && in0Var.e == 0.0f) {
            iw1Var.e.c = -1L;
        }
        in0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
