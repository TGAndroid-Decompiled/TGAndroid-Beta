package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class ll6 extends FrameLayout {
    public final il6 a;
    public final xf0 b;
    public final ld0 c;
    public final ImageView d;
    public final jl6 e;
    public nl6 f;

    public ll6(Context context) {
        super(context);
        nkf.a(this);
        il6 il6Var = new il6(this, context);
        this.a = il6Var;
        il6Var.setOrientation(0);
        addView(il6Var, zdf.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(11.0f));
        il6Var.addView(xf0Var, zdf.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        il6Var.addView(imageView, zdf.t(18, 18, 19, 0, 0, 3, 0));
        jl6 jl6Var = new jl6(context);
        this.e = jl6Var;
        jl6Var.setLines(1);
        jl6Var.setSingleLine();
        jl6Var.setTextColor(-1);
        jl6Var.setTextSize(1, 14.0f);
        jl6Var.setTypeface(cm.o());
        il6Var.addView(jl6Var, zdf.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(nl6 nl6Var) {
        this.f = nl6Var;
        int i = (nl6Var.b > 0L ? 1 : (nl6Var.b == 0L ? 0 : -1));
        int i2 = ztc.w0;
        xf0 xf0Var = this.b;
        ld0 ld0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(nl6Var.b));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
        } else {
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-nl6Var.b));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
        int i3 = nl6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new kg1(getContext(), nl6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(gl3.k(ztc.w0, nl6Var.b));
        this.a.invalidate();
    }
}
