package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class jb1 extends FrameLayout {
    public final int a;
    public final de0 b;
    public final ImageView c;
    public final cb9 d;
    public final ck2 e;
    public Drawable f;
    public Drawable h;

    public jb1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        cb9 cb9Var = new cb9(context, null);
        this.d = cb9Var;
        cb9Var.Q0 = true;
        cb9Var.I0 = true;
        if (on6.a0) {
            i2 = cm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (on6.a0) {
            M = 0;
        } else {
            M = cm.M(32.0f);
        }
        cb9Var.setPadding(i2, 0, M, 0);
        if (on6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        cb9Var.e0 = cm.M(f);
        cb9Var.f0 = -cm.M(7.0f);
        addView(cb9Var, zdf.c(-1.0f, -1));
        de0 de0Var = new de0(context, false);
        this.b = de0Var;
        de0Var.setAvatarsTextSize(cm.M(18.0f));
        de0Var.setStepFactor(0.4f);
        de0Var.setSize(cm.M(29.0f));
        de0Var.setCentered(true);
        de0Var.setVisibility(8);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(de0Var, zdf.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        m7c.s(imageView, j6c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i5, false), 1, -1);
        i7c M2 = m7c.M(i5);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(on6.M0(2131752609, null));
        if (on6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, zdf.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ck2 ck2Var = new ck2(21, null, context);
        this.e = ck2Var;
        CheckBoxBase checkBoxBase = ck2Var.getCheckBoxBase();
        int v0 = j6c.v0(null, j6c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
