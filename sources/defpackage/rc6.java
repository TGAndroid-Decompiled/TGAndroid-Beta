package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class rc6 extends FrameLayout {
    public final oc6 a;
    public final ne0 b;
    public final bc0 c;
    public final ImageView d;
    public final pc6 e;
    public tc6 f;

    public rc6(Context context) {
        super(context);
        c4f.a(this);
        oc6 oc6Var = new oc6(this, context);
        this.a = oc6Var;
        oc6Var.setOrientation(0);
        addView(oc6Var, rxe.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new bc0((vsb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(11.0f));
        oc6Var.addView(ne0Var, rxe.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        oc6Var.addView(imageView, rxe.t(18, 18, 19, 0, 0, 3, 0));
        pc6 pc6Var = new pc6(context);
        this.e = pc6Var;
        pc6Var.setLines(1);
        pc6Var.setSingleLine();
        pc6Var.setTextColor(-1);
        pc6Var.setTextSize(1, 14.0f);
        pc6Var.setTypeface(gl.o());
        oc6Var.addView(pc6Var, rxe.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(tc6 tc6Var) {
        this.f = tc6Var;
        int i = (tc6Var.b > 0L ? 1 : (tc6Var.b == 0L ? 0 : -1));
        int i2 = yfc.t0;
        ne0 ne0Var = this.b;
        bc0 bc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(tc6Var.b));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
        } else {
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-tc6Var.b));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
        }
        int i3 = tc6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new se1(getContext(), tc6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(bh3.k(yfc.t0, tc6Var.b));
        this.a.invalidate();
    }
}
