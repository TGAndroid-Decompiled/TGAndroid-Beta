package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class hf6 extends FrameLayout {
    public final ef6 a;
    public final lf0 b;
    public final zc0 c;
    public final ImageView d;
    public final ff6 e;
    public jf6 f;

    public hf6(Context context) {
        super(context);
        w7f.a(this);
        ef6 ef6Var = new ef6(this, context);
        this.a = ef6Var;
        ef6Var.setOrientation(0);
        addView(ef6Var, k1f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(11.0f));
        ef6Var.addView(lf0Var, k1f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        ef6Var.addView(imageView, k1f.t(18, 18, 19, 0, 0, 3, 0));
        ff6 ff6Var = new ff6(context);
        this.e = ff6Var;
        ff6Var.setLines(1);
        ff6Var.setSingleLine();
        ff6Var.setTextColor(-1);
        ff6Var.setTextSize(1, 14.0f);
        ff6Var.setTypeface(bm.o());
        ef6Var.addView(ff6Var, k1f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(jf6 jf6Var) {
        this.f = jf6Var;
        int i = (jf6Var.b > 0L ? 1 : (jf6Var.b == 0L ? 0 : -1));
        int i2 = njc.t0;
        lf0 lf0Var = this.b;
        zc0 zc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(jf6Var.b));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-jf6Var.b));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        int i3 = jf6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new pf1(getContext(), jf6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(gi3.k(njc.t0, jf6Var.b));
        this.a.invalidate();
    }
}
