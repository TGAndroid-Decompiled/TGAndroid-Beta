package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class s91 extends FrameLayout {
    public final int a;
    public final tc0 b;
    public final ImageView c;
    public final uz8 d;
    public final qh2 e;
    public Drawable f;
    public Drawable h;

    public s91(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        uz8 uz8Var = new uz8(context, null);
        this.d = uz8Var;
        uz8Var.O0 = true;
        uz8Var.G0 = true;
        if (ue6.a0) {
            i2 = gl.M(32.0f);
        } else {
            i2 = 0;
        }
        if (ue6.a0) {
            M = 0;
        } else {
            M = gl.M(32.0f);
        }
        uz8Var.setPadding(i2, 0, M, 0);
        if (ue6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        uz8Var.c0 = gl.M(f);
        uz8Var.d0 = -gl.M(7.0f);
        addView(uz8Var, vxe.c(-1.0f, -1));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.setAvatarsTextSize(gl.M(18.0f));
        tc0Var.setStepFactor(0.4f);
        tc0Var.setSize(gl.M(29.0f));
        tc0Var.setCentered(true);
        tc0Var.setVisibility(8);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(tc0Var, vxe.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        cub.s(imageView, etb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = etb.i6;
        rf0 f0 = etb.f0(etb.w0(null, i5, false), 1, -1);
        ytb M2 = cub.M(i5);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ue6.M0(2131752607, null));
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, vxe.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        qh2 qh2Var = new qh2(21, null, context);
        this.e = qh2Var;
        CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
        int w0 = etb.w0(null, etb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
