package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class nd6 extends FrameLayout {
    public final kd6 a;
    public final bf0 b;
    public final pc0 c;
    public final ImageView d;
    public final ld6 e;
    public pd6 f;

    public nd6(Context context) {
        super(context);
        d5f.a(this);
        kd6 kd6Var = new kd6(this, context);
        this.a = kd6Var;
        kd6Var.setOrientation(0);
        addView(kd6Var, sye.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(11.0f));
        kd6Var.addView(bf0Var, sye.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        kd6Var.addView(imageView, sye.t(18, 18, 19, 0, 0, 3, 0));
        ld6 ld6Var = new ld6(context);
        this.e = ld6Var;
        ld6Var.setLines(1);
        ld6Var.setSingleLine();
        ld6Var.setTextColor(-1);
        ld6Var.setTextSize(1, 14.0f);
        ld6Var.setTypeface(pl.o());
        kd6Var.addView(ld6Var, sye.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(pd6 pd6Var) {
        this.f = pd6Var;
        int i = (pd6Var.b > 0L ? 1 : (pd6Var.b == 0L ? 0 : -1));
        int i2 = ygc.t0;
        bf0 bf0Var = this.b;
        pc0 pc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(pd6Var.b));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
        } else {
            TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-pd6Var.b));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
        }
        int i3 = pd6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new gf1(getContext(), pd6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(vh3.k(ygc.t0, pd6Var.b));
        this.a.invalidate();
    }
}
