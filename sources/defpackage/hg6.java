package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class hg6 extends FrameLayout {
    public final eg6 a;
    public final mf0 b;
    public final ad0 c;
    public final ImageView d;
    public final fg6 e;
    public jg6 f;

    public hg6(Context context) {
        super(context);
        v9f.a(this);
        eg6 eg6Var = new eg6(this, context);
        this.a = eg6Var;
        eg6Var.setOrientation(0);
        addView(eg6Var, l3f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ad0((cyb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        eg6Var.addView(mf0Var, l3f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        eg6Var.addView(imageView, l3f.t(18, 18, 19, 0, 0, 3, 0));
        fg6 fg6Var = new fg6(context);
        this.e = fg6Var;
        fg6Var.setLines(1);
        fg6Var.setSingleLine();
        fg6Var.setTextColor(-1);
        fg6Var.setTextSize(1, 14.0f);
        fg6Var.setTypeface(bm.o());
        eg6Var.addView(fg6Var, l3f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(jg6 jg6Var) {
        this.f = jg6Var;
        int i = (jg6Var.b > 0L ? 1 : (jg6Var.b == 0L ? 0 : -1));
        int i2 = ilc.t0;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(jg6Var.b));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-jg6Var.b));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        int i3 = jg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new sf1(getContext(), jg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(si3.k(ilc.t0, jg6Var.b));
        this.a.invalidate();
    }
}
