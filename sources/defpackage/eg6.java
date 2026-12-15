package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class eg6 extends FrameLayout {
    public final bg6 a;
    public final mf0 b;
    public final ad0 c;
    public final ImageView d;
    public final cg6 e;
    public gg6 f;

    public eg6(Context context) {
        super(context);
        r9f.a(this);
        bg6 bg6Var = new bg6(this, context);
        this.a = bg6Var;
        bg6Var.setOrientation(0);
        addView(bg6Var, h3f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        bg6Var.addView(mf0Var, h3f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        bg6Var.addView(imageView, h3f.t(18, 18, 19, 0, 0, 3, 0));
        cg6 cg6Var = new cg6(context);
        this.e = cg6Var;
        cg6Var.setLines(1);
        cg6Var.setSingleLine();
        cg6Var.setTextColor(-1);
        cg6Var.setTextSize(1, 14.0f);
        cg6Var.setTypeface(bm.o());
        bg6Var.addView(cg6Var, h3f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(gg6 gg6Var) {
        this.f = gg6Var;
        int i = (gg6Var.b > 0L ? 1 : (gg6Var.b == 0L ? 0 : -1));
        int i2 = dlc.t0;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(gg6Var.b));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-gg6Var.b));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        int i3 = gg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new sf1(getContext(), gg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(si3.k(dlc.t0, gg6Var.b));
        this.a.invalidate();
    }
}
