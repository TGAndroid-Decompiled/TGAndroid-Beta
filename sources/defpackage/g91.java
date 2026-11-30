package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class g91 extends FrameLayout {
    public final int a;
    public final jc0 b;
    public final ImageView c;
    public final qy8 d;
    public final yg2 e;
    public Drawable f;
    public Drawable h;

    public g91(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        qy8 qy8Var = new qy8(context, null);
        this.d = qy8Var;
        qy8Var.O0 = true;
        qy8Var.G0 = true;
        if (xd6.a0) {
            i2 = hl.M(32.0f);
        } else {
            i2 = 0;
        }
        if (xd6.a0) {
            M = 0;
        } else {
            M = hl.M(32.0f);
        }
        qy8Var.setPadding(i2, 0, M, 0);
        if (xd6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        qy8Var.c0 = hl.M(f);
        qy8Var.d0 = -hl.M(7.0f);
        addView(qy8Var, rwe.c(-1.0f, -1));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.setAvatarsTextSize(hl.M(18.0f));
        jc0Var.setStepFactor(0.4f);
        jc0Var.setSize(hl.M(29.0f));
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(jc0Var, rwe.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        vsb.s(imageView, xrb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i5, false), 1, -1);
        rsb M2 = vsb.M(i5);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xd6.M0(2131752607, null));
        if (xd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, rwe.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yg2 yg2Var = new yg2(21, null, context);
        this.e = yg2Var;
        CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
        int w0 = xrb.w0(null, xrb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
