package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class gc1 extends FrameLayout {
    public final int a;
    public final df0 b;
    public final ImageView c;
    public final ub9 d;
    public final dl2 e;
    public Drawable f;
    public Drawable h;

    public gc1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        ub9 ub9Var = new ub9(context, null);
        this.d = ub9Var;
        ub9Var.Q0 = true;
        ub9Var.I0 = true;
        if (uo6.a0) {
            i2 = cn.M(32.0f);
        } else {
            i2 = 0;
        }
        if (uo6.a0) {
            M = 0;
        } else {
            M = cn.M(32.0f);
        }
        ub9Var.setPadding(i2, 0, M, 0);
        if (uo6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        ub9Var.e0 = cn.M(f);
        ub9Var.f0 = -cn.M(7.0f);
        addView(ub9Var, eff.c(-1.0f, -1));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        df0Var.setStepFactor(0.4f);
        df0Var.setSize(cn.M(29.0f));
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(df0Var, eff.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        f8c.s(imageView, d7c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = d7c.c6;
        k3a d0 = d7c.d0(d7c.v0(null, i5, false), 1, -1);
        b8c M2 = f8c.M(i5);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(uo6.M0(2131752577, null));
        if (uo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, eff.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        dl2 dl2Var = new dl2(21, null, context);
        this.e = dl2Var;
        CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
        int v0 = d7c.v0(null, d7c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
