package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class ka1 extends FrameLayout {
    public final int a;
    public final md0 b;
    public final ImageView c;
    public final c29 d;
    public final ii2 e;
    public Drawable f;
    public Drawable h;

    public ka1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        c29 c29Var = new c29(context, null);
        this.d = c29Var;
        c29Var.N0 = true;
        c29Var.F0 = true;
        if (fg6.a0) {
            i2 = ul.M(32.0f);
        } else {
            i2 = 0;
        }
        if (fg6.a0) {
            M = 0;
        } else {
            M = ul.M(32.0f);
        }
        c29Var.setPadding(i2, 0, M, 0);
        if (fg6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        c29Var.b0 = ul.M(f);
        c29Var.c0 = -ul.M(7.0f);
        addView(c29Var, n0f.c(-1.0f, -1));
        md0 md0Var = new md0(context, false);
        this.b = md0Var;
        md0Var.setAvatarsTextSize(ul.M(18.0f));
        md0Var.setStepFactor(0.4f);
        md0Var.setSize(ul.M(29.0f));
        md0Var.setCentered(true);
        md0Var.setVisibility(8);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(md0Var, n0f.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qwb.s(imageView, svb.Xl, null, PorterDuff.Mode.SRC_IN);
        int i5 = svb.i6;
        kg0 f0 = svb.f0(svb.x0(null, i5, false), 1, -1);
        mwb M2 = qwb.M(i5);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fg6.M0(2131752608, null));
        if (fg6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, n0f.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ii2 ii2Var = new ii2(21, null, context);
        this.e = ii2Var;
        CheckBoxBase checkBoxBase = ii2Var.getCheckBoxBase();
        int x0 = svb.x0(null, svb.Wl, false);
        if (checkBoxBase.x != x0) {
            checkBoxBase.x = x0;
            checkBoxBase.b();
        }
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
