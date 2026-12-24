package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class um6 extends FrameLayout {
    public final rm6 a;
    public final yg0 b;
    public final le0 c;
    public final ImageView d;
    public final sm6 e;
    public wm6 f;

    public um6(Context context) {
        super(context);
        anf.a(this);
        rm6 rm6Var = new rm6(this, context);
        this.a = rm6Var;
        rm6Var.setOrientation(0);
        addView(rm6Var, mgf.d(-2, -2.0f, 119, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(11.0f));
        rm6Var.addView(yg0Var, mgf.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        rm6Var.addView(imageView, mgf.t(18, 18, 19, 0, 0, 3, 0));
        sm6 sm6Var = new sm6(context);
        this.e = sm6Var;
        sm6Var.setLines(1);
        sm6Var.setSingleLine();
        sm6Var.setTextColor(-1);
        sm6Var.setTextSize(1, 14.0f);
        sm6Var.setTypeface(cn.o());
        rm6Var.addView(sm6Var, mgf.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(wm6 wm6Var) {
        this.f = wm6Var;
        int i = (wm6Var.b > 0L ? 1 : (wm6Var.b == 0L ? 0 : -1));
        int i2 = hwc.w0;
        yg0 yg0Var = this.b;
        le0 le0Var = this.c;
        if (i >= 0) {
            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(wm6Var.b));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-wm6Var.b));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
        int i3 = wm6Var.e;
        ImageView imageView = this.d;
        if (i3 > 0) {
            imageView.setImageDrawable(new ih1(getContext(), wm6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(km3.k(hwc.w0, wm6Var.b));
        this.a.invalidate();
    }
}
