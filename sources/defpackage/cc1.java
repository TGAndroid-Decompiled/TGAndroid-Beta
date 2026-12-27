package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class cc1 extends FrameLayout {
    public final int a;
    public final bf0 b;
    public final ImageView c;
    public final pc9 d;
    public final wk2 e;
    public Drawable f;
    public Drawable h;

    public cc1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        pc9 pc9Var = new pc9(context, null);
        this.d = pc9Var;
        pc9Var.Q0 = true;
        pc9Var.I0 = true;
        if (qo6.a0) {
            i2 = an.M(32.0f);
        } else {
            i2 = 0;
        }
        if (qo6.a0) {
            M = 0;
        } else {
            M = an.M(32.0f);
        }
        pc9Var.setPadding(i2, 0, M, 0);
        if (qo6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        pc9Var.e0 = an.M(f);
        pc9Var.f0 = -an.M(7.0f);
        addView(pc9Var, tzg.c(-1.0f, -1));
        bf0 bf0Var = new bf0(context, false);
        this.b = bf0Var;
        bf0Var.setAvatarsTextSize(an.M(18.0f));
        bf0Var.setStepFactor(0.4f);
        bf0Var.setSize(an.M(29.0f));
        bf0Var.setCentered(true);
        bf0Var.setVisibility(8);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(bf0Var, tzg.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qsd.s(imageView, ord.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = ord.c6;
        e4a d0 = ord.d0(ord.v0(null, i5, false), 1, -1);
        msd M2 = qsd.M(i5);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qo6.M0(2131752577, null));
        if (qo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, tzg.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        wk2 wk2Var = new wk2(21, null, context);
        this.e = wk2Var;
        CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
        int v0 = ord.v0(null, ord.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        addView(wk2Var, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
