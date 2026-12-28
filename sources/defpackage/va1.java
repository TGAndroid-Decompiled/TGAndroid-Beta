package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class va1 extends FrameLayout {
    public final int a;
    public final ie0 b;
    public final ImageView c;
    public final t39 d;
    public final ji2 e;
    public Drawable f;
    public Drawable h;

    public va1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        t39 t39Var = new t39(context, null);
        this.d = t39Var;
        t39Var.Q0 = true;
        t39Var.I0 = true;
        if (ki6.a0) {
            i2 = nm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (ki6.a0) {
            M = 0;
        } else {
            M = nm.M(32.0f);
        }
        t39Var.setPadding(i2, 0, M, 0);
        if (ki6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        t39Var.e0 = nm.M(f);
        t39Var.f0 = -nm.M(7.0f);
        addView(t39Var, nqh.c(-1.0f, -1));
        ie0 ie0Var = new ie0(context, false);
        this.b = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(18.0f));
        ie0Var.setStepFactor(0.4f);
        ie0Var.setSize(nm.M(29.0f));
        ie0Var.setCentered(true);
        ie0Var.setVisibility(8);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(ie0Var, nqh.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        cke.s(imageView, aje.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i5, false), 1, -1);
        yje M2 = cke.M(i5);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131752577, null));
        if (ki6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, nqh.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ji2 ji2Var = new ji2(21, null, context);
        this.e = ji2Var;
        CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
        int v0 = aje.v0(null, aje.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        addView(ji2Var, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
