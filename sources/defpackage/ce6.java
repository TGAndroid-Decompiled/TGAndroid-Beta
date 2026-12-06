package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ce6 extends FrameLayout {
    public final zd6 a;
    public final gf0 b;
    public final uc0 c;
    public final ImageView d;
    public final ae6 e;
    public ee6 f;

    public ce6(Context context) {
        super(context);
        b7f.a(this);
        zd6 zd6Var = new zd6(this, context);
        this.a = zd6Var;
        zd6Var.setOrientation(0);
        addView(zd6Var, n0f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(11.0f));
        zd6Var.addView(gf0Var, n0f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        zd6Var.addView(imageView, n0f.t(18, 18, 19, 0, 0, 3, 0));
        ae6 ae6Var = new ae6(context);
        this.e = ae6Var;
        ae6Var.setLines(1);
        ae6Var.setSingleLine();
        ae6Var.setTextColor(-1);
        ae6Var.setTextSize(1, 14.0f);
        ae6Var.setTypeface(ul.o());
        zd6Var.addView(ae6Var, n0f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(ee6 ee6Var) {
        this.f = ee6Var;
        int i = (ee6Var.b > 0L ? 1 : (ee6Var.b == 0L ? 0 : -1));
        int i2 = uic.t0;
        gf0 gf0Var = this.b;
        uc0 uc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(ee6Var.b));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
        } else {
            TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-ee6Var.b));
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
        }
        int i3 = ee6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new lf1(getContext(), ee6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(ai3.k(uic.t0, ee6Var.b));
        this.a.invalidate();
    }
}
