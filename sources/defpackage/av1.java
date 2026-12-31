package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class av1 extends FrameLayout {
    public final wue a;
    public zu1 b;
    public my2 c;
    public boolean d;

    public av1(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            my2 my2Var = new my2(getContext(), this.a);
            this.c = my2Var;
            my2Var.setReverse(this.d);
            addView(this.c, g2i.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        zu1 zu1Var = this.b;
        if (zu1Var.d == null) {
            if (!z) {
                return;
            }
            mi2 mi2Var = new mi2(pm.M(18.0f), pm.M(1.7f), -9079435);
            zu1Var.e = mi2Var;
            mi2Var.f = 90.0f;
            ImageView imageView = new ImageView(zu1Var.getContext());
            zu1Var.d = imageView;
            imageView.setBackground(zu1Var.e);
            zu1Var.d.setVisibility(8);
            zu1Var.addView(zu1Var.d, g2i.e(46, 46, 17));
        }
        zn0 zn0Var = zu1Var.a;
        if (!zn0Var.f && zn0Var.e == 0.0f) {
            zu1Var.e.c = -1L;
        }
        zn0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
