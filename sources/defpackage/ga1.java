package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class ga1 extends FrameLayout {
    public final int a;
    public final jd0 b;
    public final ImageView c;
    public final rx8 d;
    public final vh2 e;
    public Drawable f;
    public Drawable h;

    public ga1(Context context, int i) {
        super(context);
        int i2;
        int L;
        float f;
        int i3;
        int i4;
        this.a = i;
        rx8 rx8Var = new rx8(context, null);
        this.d = rx8Var;
        rx8Var.O0 = true;
        rx8Var.G0 = true;
        if (nd6.a0) {
            i2 = hm.L(32.0f);
        } else {
            i2 = 0;
        }
        if (nd6.a0) {
            L = 0;
        } else {
            L = hm.L(32.0f);
        }
        rx8Var.setPadding(i2, 0, L, 0);
        if (nd6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        rx8Var.c0 = hm.L(f);
        rx8Var.d0 = -hm.L(7.0f);
        addView(rx8Var, dve.c(-1.0f, -1));
        jd0 jd0Var = new jd0(context, false);
        this.b = jd0Var;
        jd0Var.setAvatarsTextSize(hm.L(18.0f));
        jd0Var.setStepFactor(0.4f);
        jd0Var.setSize(hm.L(29.0f));
        jd0Var.setCentered(true);
        jd0Var.setVisibility(8);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(jd0Var, dve.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        asb.s(imageView, brb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i5, false), 1, -1);
        wrb M = asb.M(i5);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(nd6.M0(2131752583, null));
        if (nd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, dve.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        vh2 vh2Var = new vh2(21, null, context);
        this.e = vh2Var;
        CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
        int w0 = brb.w0(null, brb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
