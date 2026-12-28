package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class hg6 extends FrameLayout {
    public final eg6 a;
    public final cg0 b;
    public final sd0 c;
    public final ImageView d;
    public final fg6 e;
    public jg6 f;

    public hg6(Context context) {
        super(context);
        cxh.a(this);
        eg6 eg6Var = new eg6(this, context);
        this.a = eg6Var;
        eg6Var.setOrientation(0);
        addView(eg6Var, nqh.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(11.0f));
        eg6Var.addView(cg0Var, nqh.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        eg6Var.addView(imageView, nqh.t(18, 18, 19, 0, 0, 3, 0));
        fg6 fg6Var = new fg6(context);
        this.e = fg6Var;
        fg6Var.setLines(1);
        fg6Var.setSingleLine();
        fg6Var.setTextColor(-1);
        fg6Var.setTextSize(1, 14.0f);
        fg6Var.setTypeface(nm.o());
        eg6Var.addView(fg6Var, nqh.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(jg6 jg6Var) {
        this.f = jg6Var;
        int i = (jg6Var.b > 0L ? 1 : (jg6Var.b == 0L ? 0 : -1));
        int i2 = b6f.w0;
        cg0 cg0Var = this.b;
        sd0 sd0Var = this.c;
        if (i >= 0) {
            qzc b2 = gj7.w1(i2).b2(Long.valueOf(jg6Var.b));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            tub O0 = gj7.w1(i2).O0(Long.valueOf(-jg6Var.b));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        int i3 = jg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new tf1(getContext(), jg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(fj3.k(b6f.w0, jg6Var.b));
        this.a.invalidate();
    }
}
