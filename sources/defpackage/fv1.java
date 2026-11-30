package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fv1 extends FrameLayout {
    public final trb a;
    public ev1 b;
    public py2 c;
    public boolean d;

    public fv1(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            py2 py2Var = new py2(getContext(), this.a);
            this.c = py2Var;
            py2Var.setReverse(this.d);
            addView(this.c, rwe.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        ev1 ev1Var = this.b;
        if (ev1Var.d == null) {
            if (!z) {
                return;
            }
            mi2 mi2Var = new mi2(hl.M(18.0f), hl.M(1.7f), -9079435);
            ev1Var.e = mi2Var;
            mi2Var.f = 90.0f;
            ImageView imageView = new ImageView(ev1Var.getContext());
            ev1Var.d = imageView;
            imageView.setBackground(ev1Var.e);
            ev1Var.d.setVisibility(8);
            ev1Var.addView(ev1Var.d, rwe.e(46, 46, 17));
        }
        fm0 fm0Var = ev1Var.a;
        if (!fm0Var.f && fm0Var.e == 0.0f) {
            ev1Var.e.c = -1L;
        }
        fm0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
