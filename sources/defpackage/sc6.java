package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class sc6 extends FrameLayout {
    public final pc6 a;
    public final ne0 b;
    public final bc0 c;
    public final ImageView d;
    public final qc6 e;
    public uc6 f;

    public sc6(Context context) {
        super(context);
        f4f.a(this);
        pc6 pc6Var = new pc6(this, context);
        this.a = pc6Var;
        pc6Var.setOrientation(0);
        addView(pc6Var, uxe.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(11.0f));
        pc6Var.addView(ne0Var, uxe.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        pc6Var.addView(imageView, uxe.t(18, 18, 19, 0, 0, 3, 0));
        qc6 qc6Var = new qc6(context);
        this.e = qc6Var;
        qc6Var.setLines(1);
        qc6Var.setSingleLine();
        qc6Var.setTextColor(-1);
        qc6Var.setTextSize(1, 14.0f);
        qc6Var.setTypeface(gl.o());
        pc6Var.addView(qc6Var, uxe.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(uc6 uc6Var) {
        this.f = uc6Var;
        int i = (uc6Var.b > 0L ? 1 : (uc6Var.b == 0L ? 0 : -1));
        int i2 = bgc.t0;
        ne0 ne0Var = this.b;
        bc0 bc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(uc6Var.b));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-uc6Var.b));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
        }
        int i3 = uc6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new se1(getContext(), uc6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(bh3.k(bgc.t0, uc6Var.b));
        this.a.invalidate();
    }
}
