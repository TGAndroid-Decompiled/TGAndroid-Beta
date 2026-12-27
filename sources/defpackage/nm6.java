package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class nm6 extends FrameLayout {
    public final km6 a;
    public final vg0 b;
    public final je0 c;
    public final ImageView d;
    public final lm6 e;
    public pm6 f;

    public nm6(Context context) {
        super(context);
        m6h.a(this);
        km6 km6Var = new km6(this, context);
        this.a = km6Var;
        km6Var.setOrientation(0);
        addView(km6Var, tzg.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(11.0f));
        km6Var.addView(vg0Var, tzg.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        km6Var.addView(imageView, tzg.t(18, 18, 19, 0, 0, 3, 0));
        lm6 lm6Var = new lm6(context);
        this.e = lm6Var;
        lm6Var.setLines(1);
        lm6Var.setSingleLine();
        lm6Var.setTextColor(-1);
        lm6Var.setTextSize(1, 14.0f);
        lm6Var.setTypeface(an.o());
        km6Var.addView(lm6Var, tzg.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(pm6 pm6Var) {
        this.f = pm6Var;
        int i = (pm6Var.b > 0L ? 1 : (pm6Var.b == 0L ? 0 : -1));
        int i2 = mfe.w0;
        vg0 vg0Var = this.b;
        je0 je0Var = this.c;
        if (i >= 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(pm6Var.b));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-pm6Var.b));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        int i3 = pm6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ch1(getContext(), pm6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(dm3.k(mfe.w0, pm6Var.b));
        this.a.invalidate();
    }
}
