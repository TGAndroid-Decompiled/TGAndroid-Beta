package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class gf6 extends FrameLayout {
    public final df6 a;
    public final lf0 b;
    public final zc0 c;
    public final ImageView d;
    public final ef6 e;
    public if6 f;

    public gf6(Context context) {
        super(context);
        n7f.a(this);
        df6 df6Var = new df6(this, context);
        this.a = df6Var;
        df6Var.setOrientation(0);
        addView(df6Var, b1f.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(11.0f));
        df6Var.addView(lf0Var, b1f.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        df6Var.addView(imageView, b1f.t(18, 18, 19, 0, 0, 3, 0));
        ef6 ef6Var = new ef6(context);
        this.e = ef6Var;
        ef6Var.setLines(1);
        ef6Var.setSingleLine();
        ef6Var.setTextColor(-1);
        ef6Var.setTextSize(1, 14.0f);
        ef6Var.setTypeface(am.o());
        df6Var.addView(ef6Var, b1f.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(if6 if6Var) {
        this.f = if6Var;
        int i = (if6Var.b > 0L ? 1 : (if6Var.b == 0L ? 0 : -1));
        int i2 = djc.t0;
        lf0 lf0Var = this.b;
        zc0 zc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(if6Var.b));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-if6Var.b));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        int i3 = if6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new of1(getContext(), if6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(fi3.k(djc.t0, if6Var.b));
        this.a.invalidate();
    }
}
