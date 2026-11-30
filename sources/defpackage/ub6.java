package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ub6 extends FrameLayout {
    public final rb6 a;
    public final de0 b;
    public final rb0 c;
    public final ImageView d;
    public final sb6 e;
    public wb6 f;

    public ub6(Context context) {
        super(context);
        c3f.a(this);
        rb6 rb6Var = new rb6(this, context);
        this.a = rb6Var;
        rb6Var.setOrientation(0);
        addView(rb6Var, rwe.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(11.0f));
        rb6Var.addView(de0Var, rwe.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        rb6Var.addView(imageView, rwe.t(18, 18, 19, 0, 0, 3, 0));
        sb6 sb6Var = new sb6(context);
        this.e = sb6Var;
        sb6Var.setLines(1);
        sb6Var.setSingleLine();
        sb6Var.setTextColor(-1);
        sb6Var.setTextSize(1, 14.0f);
        sb6Var.setTypeface(hl.o());
        rb6Var.addView(sb6Var, rwe.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(wb6 wb6Var) {
        this.f = wb6Var;
        int i = (wb6Var.b > 0L ? 1 : (wb6Var.b == 0L ? 0 : -1));
        int i2 = wec.t0;
        de0 de0Var = this.b;
        rb0 rb0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(wb6Var.b));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-wb6Var.b));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        int i3 = wb6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ge1(getContext(), wb6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(ig3.k(wec.t0, wb6Var.b));
        this.a.invalidate();
    }
}
