package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class lg6 extends FrameLayout {
    public final ig6 a;
    public final cg0 b;
    public final sd0 c;
    public final ImageView d;
    public final jg6 e;
    public ng6 f;

    public lg6(Context context) {
        super(context);
        u0i.a(this);
        ig6 ig6Var = new ig6(this, context);
        this.a = ig6Var;
        ig6Var.setOrientation(0);
        addView(ig6Var, euh.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(11.0f));
        ig6Var.addView(cg0Var, euh.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        ig6Var.addView(imageView, euh.t(18, 18, 19, 0, 0, 3, 0));
        jg6 jg6Var = new jg6(context);
        this.e = jg6Var;
        jg6Var.setLines(1);
        jg6Var.setSingleLine();
        jg6Var.setTextColor(-1);
        jg6Var.setTextSize(1, 14.0f);
        jg6Var.setTypeface(nm.o());
        ig6Var.addView(jg6Var, euh.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(ng6 ng6Var) {
        this.f = ng6Var;
        int i = (ng6Var.b > 0L ? 1 : (ng6Var.b == 0L ? 0 : -1));
        int i2 = t9f.w0;
        cg0 cg0Var = this.b;
        sd0 sd0Var = this.c;
        if (i >= 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(ng6Var.b));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-ng6Var.b));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        int i3 = ng6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new uf1(getContext(), ng6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(gj3.k(t9f.w0, ng6Var.b));
        this.a.invalidate();
    }
}
