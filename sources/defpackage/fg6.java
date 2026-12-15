package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class fg6 extends FrameLayout {
    public final cg6 a;
    public final mf0 b;
    public final ad0 c;
    public final ImageView d;
    public final dg6 e;
    public hg6 f;

    public fg6(Context context) {
        super(context);
        t9f.a(this);
        cg6 cg6Var = new cg6(this, context);
        this.a = cg6Var;
        cg6Var.setOrientation(0);
        addView(cg6Var, j3f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        cg6Var.addView(mf0Var, j3f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        cg6Var.addView(imageView, j3f.t(18, 18, 19, 0, 0, 3, 0));
        dg6 dg6Var = new dg6(context);
        this.e = dg6Var;
        dg6Var.setLines(1);
        dg6Var.setSingleLine();
        dg6Var.setTextColor(-1);
        dg6Var.setTextSize(1, 14.0f);
        dg6Var.setTypeface(bm.o());
        cg6Var.addView(dg6Var, j3f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(hg6 hg6Var) {
        this.f = hg6Var;
        int i = (hg6Var.b > 0L ? 1 : (hg6Var.b == 0L ? 0 : -1));
        int i2 = glc.t0;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(hg6Var.b));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-hg6Var.b));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        int i3 = hg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new sf1(getContext(), hg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(si3.k(glc.t0, hg6Var.b));
        this.a.invalidate();
    }
}
