package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class ha1 extends FrameLayout {
    public final int a;
    public final de0 b;
    public final ImageView c;
    public final f09 d;
    public final xg2 e;
    public Drawable f;
    public Drawable h;

    public ha1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        f09 f09Var = new f09(context, null);
        this.d = f09Var;
        f09Var.Q0 = true;
        f09Var.I0 = true;
        if (rf6.a0) {
            i2 = pm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (rf6.a0) {
            M = 0;
        } else {
            M = pm.M(32.0f);
        }
        f09Var.setPadding(i2, 0, M, 0);
        if (rf6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        f09Var.e0 = pm.M(f);
        f09Var.f0 = -pm.M(7.0f);
        addView(f09Var, g2i.c(-1.0f, -1));
        de0 de0Var = new de0(context, false);
        this.b = de0Var;
        de0Var.setAvatarsTextSize(pm.M(18.0f));
        de0Var.setStepFactor(0.4f);
        de0Var.setSize(pm.M(29.0f));
        de0Var.setCentered(true);
        de0Var.setVisibility(8);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(de0Var, g2i.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        bwe.s(imageView, ave.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i5, false), 1, -1);
        xve M2 = bwe.M(i5);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(rf6.M0(2131752577, null));
        if (rf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, g2i.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
        int v0 = ave.v0(null, ave.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
