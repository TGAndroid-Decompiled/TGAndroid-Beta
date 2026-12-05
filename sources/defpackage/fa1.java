package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class fa1 extends FrameLayout {
    public final int a;
    public final hd0 b;
    public final ImageView c;
    public final t19 d;
    public final di2 e;
    public Drawable f;
    public Drawable h;

    public fa1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        t19 t19Var = new t19(context, null);
        this.d = t19Var;
        t19Var.O0 = true;
        t19Var.G0 = true;
        if (ag6.a0) {
            i2 = pl.M(32.0f);
        } else {
            i2 = 0;
        }
        if (ag6.a0) {
            M = 0;
        } else {
            M = pl.M(32.0f);
        }
        t19Var.setPadding(i2, 0, M, 0);
        if (ag6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        t19Var.c0 = pl.M(f);
        t19Var.d0 = -pl.M(7.0f);
        addView(t19Var, j0f.c(-1.0f, -1));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        hd0Var.setStepFactor(0.4f);
        hd0Var.setSize(pl.M(29.0f));
        hd0Var.setCentered(true);
        hd0Var.setVisibility(8);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(hd0Var, j0f.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        jwb.s(imageView, lvb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.w0(null, i5, false), 1, -1);
        fwb M2 = jwb.M(i5);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ag6.M0(2131752607, null));
        if (ag6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, j0f.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
        int w0 = lvb.w0(null, lvb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
