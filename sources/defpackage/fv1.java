package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fv1 extends FrameLayout {
    public final kqb a;
    public ev1 b;
    public ny2 c;
    public boolean d;

    public fv1(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            ny2 ny2Var = new ny2(getContext(), this.a);
            this.c = ny2Var;
            ny2Var.setReverse(this.d);
            addView(this.c, que.e(-1, 28, 48));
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
            li2 li2Var = new li2(gl.M(18.0f), gl.M(1.7f), -9079435);
            ev1Var.e = li2Var;
            li2Var.f = 90.0f;
            ImageView imageView = new ImageView(ev1Var.getContext());
            ev1Var.d = imageView;
            imageView.setBackground(ev1Var.e);
            ev1Var.d.setVisibility(8);
            ev1Var.addView(ev1Var.d, que.e(46, 46, 17));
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
