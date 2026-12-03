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
    public final m09 d;
    public final ei2 e;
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
        m09 m09Var = new m09(context, null);
        this.d = m09Var;
        m09Var.O0 = true;
        m09Var.G0 = true;
        if (qf6.a0) {
            i2 = pl.M(32.0f);
        } else {
            i2 = 0;
        }
        if (qf6.a0) {
            M = 0;
        } else {
            M = pl.M(32.0f);
        }
        m09Var.setPadding(i2, 0, M, 0);
        if (qf6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        m09Var.c0 = pl.M(f);
        m09Var.d0 = -pl.M(7.0f);
        addView(m09Var, sye.c(-1.0f, -1));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        hd0Var.setStepFactor(0.4f);
        hd0Var.setSize(pl.M(29.0f));
        hd0Var.setCentered(true);
        hd0Var.setVisibility(8);
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(hd0Var, sye.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        uub.s(imageView, wtb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i5, false), 1, -1);
        qub M2 = uub.M(i5);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qf6.M0(2131752607, null));
        if (qf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, sye.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ei2 ei2Var = new ei2(21, null, context);
        this.e = ei2Var;
        CheckBoxBase checkBoxBase = ei2Var.getCheckBoxBase();
        int w0 = wtb.w0(null, wtb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        addView(ei2Var, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
