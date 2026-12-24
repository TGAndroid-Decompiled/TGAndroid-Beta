package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class pa1 extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final ImageView c;
    public final d69 d;
    public final yi2 e;
    public Drawable f;
    public Drawable h;

    public pa1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        d69 d69Var = new d69(context, null);
        this.d = d69Var;
        d69Var.N0 = true;
        d69Var.F0 = true;
        if (wi6.a0) {
            i2 = bm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (wi6.a0) {
            M = 0;
        } else {
            M = bm.M(32.0f);
        }
        d69Var.setPadding(i2, 0, M, 0);
        if (wi6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        d69Var.b0 = bm.M(f);
        d69Var.c0 = -bm.M(7.0f);
        addView(d69Var, o6f.c(-1.0f, -1));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        sd0Var.setStepFactor(0.4f);
        sd0Var.setSize(bm.M(29.0f));
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(sd0Var, o6f.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        r1c.s(imageView, p0c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.v0(null, i5, false), 1, -1);
        n1c M2 = r1c.M(i5);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(wi6.M0(2131752609, null));
        if (wi6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, o6f.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
        int v0 = p0c.v0(null, p0c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
