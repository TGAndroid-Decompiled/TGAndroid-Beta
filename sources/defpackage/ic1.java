package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class ic1 extends FrameLayout {
    public final int a;
    public final df0 b;
    public final ImageView c;
    public final tc9 d;
    public final fl2 e;
    public Drawable f;
    public Drawable h;

    public ic1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        tc9 tc9Var = new tc9(context, null);
        this.d = tc9Var;
        tc9Var.Q0 = true;
        tc9Var.I0 = true;
        if (xo6.a0) {
            i2 = cn.M(32.0f);
        } else {
            i2 = 0;
        }
        if (xo6.a0) {
            M = 0;
        } else {
            M = cn.M(32.0f);
        }
        tc9Var.setPadding(i2, 0, M, 0);
        if (xo6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        tc9Var.e0 = cn.M(f);
        tc9Var.f0 = -cn.M(7.0f);
        addView(tc9Var, mgf.c(-1.0f, -1));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        df0Var.setStepFactor(0.4f);
        df0Var.setSize(cn.M(29.0f));
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(df0Var, mgf.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        n9c.s(imageView, l8c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i5, false), 1, -1);
        j9c M2 = n9c.M(i5);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xo6.M0(2131752577, null));
        if (xo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, mgf.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        fl2 fl2Var = new fl2(21, null, context);
        this.e = fl2Var;
        CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
        int v0 = l8c.v0(null, l8c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(3);
        addView(fl2Var, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
