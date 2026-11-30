package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class pa6 extends FrameLayout {
    public final ma6 a;
    public final de0 b;
    public final rb0 c;
    public final ImageView d;
    public final na6 e;
    public ra6 f;

    public pa6(Context context) {
        super(context);
        g1f.a(this);
        ma6 ma6Var = new ma6(this, context);
        this.a = ma6Var;
        ma6Var.setOrientation(0);
        addView(ma6Var, que.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(gl.M(11.0f));
        ma6Var.addView(de0Var, que.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        ma6Var.addView(imageView, que.t(18, 18, 19, 0, 0, 3, 0));
        na6 na6Var = new na6(context);
        this.e = na6Var;
        na6Var.setLines(1);
        na6Var.setSingleLine();
        na6Var.setTextColor(-1);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setTypeface(gl.o());
        ma6Var.addView(na6Var, que.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(ra6 ra6Var) {
        this.f = ra6Var;
        int i = (ra6Var.b > 0L ? 1 : (ra6Var.b == 0L ? 0 : -1));
        int i2 = pdc.t0;
        de0 de0Var = this.b;
        rb0 rb0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(ra6Var.b));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-ra6Var.b));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        int i3 = ra6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ge1(getContext(), ra6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(fg3.k(pdc.t0, ra6Var.b));
        this.a.invalidate();
    }
}
