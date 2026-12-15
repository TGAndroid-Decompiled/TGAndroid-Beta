package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class sa1 extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final ImageView c;
    public final h49 d;
    public final yi2 e;
    public Drawable f;
    public Drawable h;

    public sa1(Context context, int i) {
        super(context);
        int i2;
        int M;
        float f;
        int i3;
        int i4;
        this.a = i;
        h49 h49Var = new h49(context, null);
        this.d = h49Var;
        h49Var.N0 = true;
        h49Var.F0 = true;
        if (ii6.a0) {
            i2 = bm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (ii6.a0) {
            M = 0;
        } else {
            M = bm.M(32.0f);
        }
        h49Var.setPadding(i2, 0, M, 0);
        if (ii6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        h49Var.b0 = bm.M(f);
        h49Var.c0 = -bm.M(7.0f);
        addView(h49Var, j3f.c(-1.0f, -1));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        sd0Var.setStepFactor(0.4f);
        sd0Var.setSize(bm.M(29.0f));
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(sd0Var, j3f.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        gzb.s(imageView, eyb.Rl, null, PorterDuff.Mode.SRC_IN);
        int i5 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.v0(null, i5, false), 1, -1);
        czb M2 = gzb.M(i5);
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ii6.M0(2131752609, null));
        if (ii6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, j3f.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
        int v0 = eyb.v0(null, eyb.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        yi2Var.b(-1, eyb.X5, eyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
