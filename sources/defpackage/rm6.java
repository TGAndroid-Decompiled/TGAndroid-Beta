package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class rm6 extends FrameLayout {
    public final om6 a;
    public final yg0 b;
    public final le0 c;
    public final ImageView d;
    public final pm6 e;
    public tm6 f;

    public rm6(Context context) {
        super(context);
        slf.a(this);
        om6 om6Var = new om6(this, context);
        this.a = om6Var;
        om6Var.setOrientation(0);
        addView(om6Var, eff.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(11.0f));
        om6Var.addView(yg0Var, eff.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        om6Var.addView(imageView, eff.t(18, 18, 19, 0, 0, 3, 0));
        pm6 pm6Var = new pm6(context);
        this.e = pm6Var;
        pm6Var.setLines(1);
        pm6Var.setSingleLine();
        pm6Var.setTextColor(-1);
        pm6Var.setTextSize(1, 14.0f);
        pm6Var.setTypeface(cn.o());
        om6Var.addView(pm6Var, eff.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(tm6 tm6Var) {
        this.f = tm6Var;
        int i = (tm6Var.b > 0L ? 1 : (tm6Var.b == 0L ? 0 : -1));
        int i2 = yuc.w0;
        yg0 yg0Var = this.b;
        le0 le0Var = this.c;
        if (i >= 0) {
            TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(tm6Var.b));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
        } else {
            TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-tm6Var.b));
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
        }
        int i3 = tm6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new gh1(getContext(), tm6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(im3.k(yuc.w0, tm6Var.b));
        this.a.invalidate();
    }
}
