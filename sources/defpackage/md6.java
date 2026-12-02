package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class md6 extends FrameLayout {
    public final jd6 a;
    public final af0 b;
    public final oc0 c;
    public final ImageView d;
    public final kd6 e;
    public od6 f;

    public md6(Context context) {
        super(context);
        e5f.a(this);
        jd6 jd6Var = new jd6(this, context);
        this.a = jd6Var;
        jd6Var.setOrientation(0);
        addView(jd6Var, tye.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(11.0f));
        jd6Var.addView(af0Var, tye.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        jd6Var.addView(imageView, tye.t(18, 18, 19, 0, 0, 3, 0));
        kd6 kd6Var = new kd6(context);
        this.e = kd6Var;
        kd6Var.setLines(1);
        kd6Var.setSingleLine();
        kd6Var.setTextColor(-1);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setTypeface(ol.o());
        jd6Var.addView(kd6Var, tye.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(od6 od6Var) {
        this.f = od6Var;
        int i = (od6Var.b > 0L ? 1 : (od6Var.b == 0L ? 0 : -1));
        int i2 = ygc.t0;
        af0 af0Var = this.b;
        oc0 oc0Var = this.c;
        if (i >= 0) {
            TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(od6Var.b));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
        } else {
            TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-od6Var.b));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
        }
        int i3 = od6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ff1(getContext(), od6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(uh3.k(ygc.t0, od6Var.b));
        this.a.invalidate();
    }
}
