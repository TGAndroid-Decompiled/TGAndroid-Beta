package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class cw1 extends FrameLayout {
    public final wqb a;
    public bw1 b;
    public kz2 c;
    public boolean d;

    public cw1(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            kz2 kz2Var = new kz2(getContext(), this.a);
            this.c = kz2Var;
            kz2Var.setReverse(this.d);
            addView(this.c, dve.e(-1, 28, 48));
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
            kj2 kj2Var = new kj2(hm.L(18.0f), hm.L(1.7f), -9079435);
            bw1Var.e = kj2Var;
            kj2Var.f = 90.0f;
            ImageView imageView = new ImageView(bw1Var.getContext());
            bw1Var.d = imageView;
            imageView.setBackground(bw1Var.e);
            bw1Var.d.setVisibility(8);
            bw1Var.addView(bw1Var.d, dve.e(46, 46, 17));
        }
        fn0 fn0Var = bw1Var.a;
        if (!fn0Var.f && fn0Var.e == 0.0f) {
            bw1Var.e.c = -1L;
        }
        fn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
