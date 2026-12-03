package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ld6 extends FrameLayout {
    public final id6 a;
    public final af0 b;
    public final oc0 c;
    public final ImageView d;
    public final jd6 e;
    public nd6 f;

    public ld6(Context context) {
        super(context);
        d5f.a(this);
        id6 id6Var = new id6(this, context);
        this.a = id6Var;
        id6Var.setOrientation(0);
        addView(id6Var, sye.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(11.0f));
        id6Var.addView(af0Var, sye.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        id6Var.addView(imageView, sye.t(18, 18, 19, 0, 0, 3, 0));
        jd6 jd6Var = new jd6(context);
        this.e = jd6Var;
        jd6Var.setLines(1);
        jd6Var.setSingleLine();
        jd6Var.setTextColor(-1);
        jd6Var.setTextSize(1, 14.0f);
        jd6Var.setTypeface(ol.o());
        id6Var.addView(jd6Var, sye.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(nd6 nd6Var) {
        this.f = nd6Var;
        int i = (nd6Var.b > 0L ? 1 : (nd6Var.b == 0L ? 0 : -1));
        int i2 = xgc.t0;
        af0 af0Var = this.b;
        oc0 oc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(nd6Var.b));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-nd6Var.b));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        int i3 = nd6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ff1(getContext(), nd6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(uh3.k(xgc.t0, nd6Var.b));
        this.a.invalidate();
    }
}
