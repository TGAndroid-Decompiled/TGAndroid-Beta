package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class kw1 extends FrameLayout {
    public final ewb a;
    public jw1 b;
    public i03 c;
    public boolean d;

    public kw1(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            i03 i03Var = new i03(getContext(), this.a);
            this.c = i03Var;
            i03Var.setReverse(this.d);
            addView(this.c, b1f.e(-1, 28, 48));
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
            bk2 bk2Var = new bk2(am.M(18.0f), am.M(1.7f), -9079435);
            jw1Var.e = bk2Var;
            bk2Var.f = 90.0f;
            ImageView imageView = new ImageView(jw1Var.getContext());
            jw1Var.d = imageView;
            imageView.setBackground(jw1Var.e);
            jw1Var.d.setVisibility(8);
            jw1Var.addView(jw1Var.d, b1f.e(46, 46, 17));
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
