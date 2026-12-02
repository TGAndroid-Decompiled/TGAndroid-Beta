package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class ea1 extends FrameLayout {
    public final int a;
    public final gd0 b;
    public final ImageView c;
    public final l09 d;
    public final di2 e;
    public Drawable f;
    public Drawable h;

    public ea1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        l09 l09Var = new l09(context, null);
        this.d = l09Var;
        l09Var.O0 = true;
        l09Var.G0 = true;
        if (pf6.a0) {
            i2 = ol.M(32.0f);
        } else {
            i2 = 0;
        }
        if (pf6.a0) {
            M = 0;
        } else {
            M = ol.M(32.0f);
        }
        l09Var.setPadding(i2, 0, M, 0);
        if (pf6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        l09Var.c0 = ol.M(f);
        l09Var.d0 = -ol.M(7.0f);
        addView(l09Var, tye.c(-1.0f, -1));
        gd0 gd0Var = new gd0(context, false);
        this.b = gd0Var;
        gd0Var.setAvatarsTextSize(ol.M(18.0f));
        gd0Var.setStepFactor(0.4f);
        gd0Var.setSize(ol.M(29.0f));
        gd0Var.setCentered(true);
        gd0Var.setVisibility(8);
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(gd0Var, tye.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        vub.s(imageView, xtb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.w0(null, i5, false), 1, -1);
        rub M2 = vub.M(i5);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(pf6.M0(2131752607, null));
        if (pf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, tye.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
        int w0 = xtb.w0(null, xtb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
