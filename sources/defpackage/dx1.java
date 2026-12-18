package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class dx1 extends FrameLayout {
    public final f6c a;
    public cx1 b;
    public a23 c;
    public boolean d;

    public dx1(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            a23 a23Var = new a23(getContext(), this.a);
            this.c = a23Var;
            a23Var.setReverse(this.d);
            addView(this.c, zdf.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        cx1 cx1Var = this.b;
        if (cx1Var.d == null) {
            if (!z) {
                return;
            }
            ql2 ql2Var = new ql2(cm.M(18.0f), cm.M(1.7f), -9079435);
            cx1Var.e = ql2Var;
            ql2Var.f = 90.0f;
            ImageView imageView = new ImageView(cx1Var.getContext());
            cx1Var.d = imageView;
            imageView.setBackground(cx1Var.e);
            cx1Var.d.setVisibility(8);
            cx1Var.addView(cx1Var.d, zdf.e(46, 46, 17));
        }
        fo0 fo0Var = cx1Var.a;
        if (!fo0Var.f && fo0Var.e == 0.0f) {
            cx1Var.e.c = -1L;
        }
        fo0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
