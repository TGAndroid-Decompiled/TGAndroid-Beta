package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class tg6 extends FrameLayout {
    public final qg6 a;
    public final mf0 b;
    public final ad0 c;
    public final ImageView d;
    public final rg6 e;
    public vg6 f;

    public tg6(Context context) {
        super(context);
        bdf.a(this);
        qg6 qg6Var = new qg6(this, context);
        this.a = qg6Var;
        qg6Var.setOrientation(0);
        addView(qg6Var, n6f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(11.0f));
        qg6Var.addView(mf0Var, n6f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        qg6Var.addView(imageView, n6f.t(18, 18, 19, 0, 0, 3, 0));
        rg6 rg6Var = new rg6(context);
        this.e = rg6Var;
        rg6Var.setLines(1);
        rg6Var.setSingleLine();
        rg6Var.setTextColor(-1);
        rg6Var.setTextSize(1, 14.0f);
        rg6Var.setTypeface(bm.o());
        qg6Var.addView(rg6Var, n6f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(vg6 vg6Var) {
        this.f = vg6Var;
        int i = (vg6Var.b > 0L ? 1 : (vg6Var.b == 0L ? 0 : -1));
        int i2 = znc.t0;
        mf0 mf0Var = this.b;
        ad0 ad0Var = this.c;
        if (i >= 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(vg6Var.b));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
        } else {
            TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-vg6Var.b));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        int i3 = vg6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new pf1(getContext(), vg6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(qi3.k(znc.t0, vg6Var.b));
        this.a.invalidate();
    }
}
