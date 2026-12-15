package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class kw1 extends FrameLayout {
    public final rxb a;
    public jw1 b;
    public v03 c;
    public boolean d;

    public kw1(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            v03 v03Var = new v03(getContext(), this.a);
            this.c = v03Var;
            v03Var.setReverse(this.d);
            addView(this.c, x2f.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        jw1 jw1Var = this.b;
        if (jw1Var.d == null) {
            if (!z) {
                return;
            }
            nk2 nk2Var = new nk2(bm.M(18.0f), bm.M(1.7f), -9079435);
            jw1Var.e = nk2Var;
            nk2Var.f = 90.0f;
            ImageView imageView = new ImageView(jw1Var.getContext());
            jw1Var.d = imageView;
            imageView.setBackground(jw1Var.e);
            jw1Var.d.setVisibility(8);
            jw1Var.addView(jw1Var.d, x2f.e(46, 46, 17));
        }
        on0 on0Var = jw1Var.a;
        if (!on0Var.f && on0Var.e == 0.0f) {
            jw1Var.e.c = -1L;
        }
        on0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
