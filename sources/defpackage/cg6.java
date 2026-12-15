package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class cg6 extends FrameLayout {
    public final zf6 a;
    public final mf0 b;
    public final ad0 c;
    public final ImageView d;
    public final ag6 e;
    public eg6 f;

    public cg6(Context context) {
        super(context);
        h9f.a(this);
        zf6 zf6Var = new zf6(this, context);
        this.a = zf6Var;
        zf6Var.setOrientation(0);
        addView(zf6Var, x2f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        zf6Var.addView(mf0Var, x2f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        zf6Var.addView(imageView, x2f.t(18, 18, 19, 0, 0, 3, 0));
        ag6 ag6Var = new ag6(context);
        this.e = ag6Var;
        ag6Var.setLines(1);
        ag6Var.setSingleLine();
        ag6Var.setTextColor(-1);
        ag6Var.setTextSize(1, 14.0f);
        ag6Var.setTypeface(bm.o());
        zf6Var.addView(ag6Var, x2f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(eg6 eg6Var) {
        this.f = eg6Var;
        int i = (eg6Var.b > 0L ? 1 : (eg6Var.b == 0L ? 0 : -1));
        int i2 = wkc.t0;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(eg6Var.b));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-eg6Var.b));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        int i3 = eg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new sf1(getContext(), eg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(ri3.k(wkc.t0, eg6Var.b));
        this.a.invalidate();
    }
}
