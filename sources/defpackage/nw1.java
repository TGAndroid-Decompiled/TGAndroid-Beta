package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class nw1 extends FrameLayout {
    public final iwb a;
    public mw1 b;
    public l03 c;
    public boolean d;

    public nw1(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            l03 l03Var = new l03(getContext(), this.a);
            this.c = l03Var;
            l03Var.setReverse(this.d);
            addView(this.c, k1f.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        mw1 mw1Var = this.b;
        if (mw1Var.d == null) {
            if (!z) {
                return;
            }
            bk2 bk2Var = new bk2(bm.M(18.0f), bm.M(1.7f), -9079435);
            mw1Var.e = bk2Var;
            bk2Var.f = 90.0f;
            ImageView imageView = new ImageView(mw1Var.getContext());
            mw1Var.d = imageView;
            imageView.setBackground(mw1Var.e);
            mw1Var.d.setVisibility(8);
            mw1Var.addView(mw1Var.d, k1f.e(46, 46, 17));
        }
        nn0 nn0Var = mw1Var.a;
        if (!nn0Var.f && nn0Var.e == 0.0f) {
            mw1Var.e.c = -1L;
        }
        nn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
