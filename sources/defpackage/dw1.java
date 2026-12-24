package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class dw1 extends FrameLayout {
    public final k0c a;
    public cw1 b;
    public s03 c;
    public boolean d;

    public dw1(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            s03 s03Var = new s03(getContext(), this.a);
            this.c = s03Var;
            s03Var.setReverse(this.d);
            addView(this.c, o6f.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        cw1 cw1Var = this.b;
        if (cw1Var.d == null) {
            if (!z) {
                return;
            }
            nk2 nk2Var = new nk2(bm.M(18.0f), bm.M(1.7f), -9079435);
            cw1Var.e = nk2Var;
            nk2Var.f = 90.0f;
            ImageView imageView = new ImageView(cw1Var.getContext());
            cw1Var.d = imageView;
            imageView.setBackground(cw1Var.e);
            cw1Var.d.setVisibility(8);
            cw1Var.addView(cw1Var.d, o6f.e(46, 46, 17));
        }
        mn0 mn0Var = cw1Var.a;
        if (!mn0Var.f && mn0Var.e == 0.0f) {
            cw1Var.e.c = -1L;
        }
        mn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
