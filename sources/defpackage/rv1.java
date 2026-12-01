package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class rv1 extends FrameLayout {
    public final vsb a;
    public qv1 b;
    public iz2 c;
    public boolean d;

    public rv1(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            iz2 iz2Var = new iz2(getContext(), this.a);
            this.c = iz2Var;
            iz2Var.setReverse(this.d);
            addView(this.c, rxe.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        qv1 qv1Var = this.b;
        if (qv1Var.d == null) {
            if (!z) {
                return;
            }
            fj2 fj2Var = new fj2(gl.M(18.0f), gl.M(1.7f), -9079435);
            qv1Var.e = fj2Var;
            fj2Var.f = 90.0f;
            ImageView imageView = new ImageView(qv1Var.getContext());
            qv1Var.d = imageView;
            imageView.setBackground(qv1Var.e);
            qv1Var.d.setVisibility(8);
            qv1Var.addView(qv1Var.d, rxe.e(46, 46, 17));
        }
        qm0 qm0Var = qv1Var.a;
        if (!qm0Var.f && qm0Var.e == 0.0f) {
            qv1Var.e.c = -1L;
        }
        qm0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
