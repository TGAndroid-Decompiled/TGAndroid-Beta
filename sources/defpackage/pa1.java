package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;
public final class pa1 extends FrameLayout {
    public final int a;
    public final rd0 b;
    public final ImageView c;
    public final m39 d;
    public final mi2 e;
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
        m39 m39Var = new m39(context, null);
        this.d = m39Var;
        m39Var.N0 = true;
        m39Var.F0 = true;
        if (kh6.a0) {
            i2 = bm.M(32.0f);
        } else {
            i2 = 0;
        }
        if (kh6.a0) {
            M = 0;
        } else {
            M = bm.M(32.0f);
        }
        m39Var.setPadding(i2, 0, M, 0);
        if (kh6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        m39Var.b0 = bm.M(f);
        m39Var.c0 = -bm.M(7.0f);
        addView(m39Var, k1f.c(-1.0f, -1));
        rd0 rd0Var = new rd0(context, false);
        this.b = rd0Var;
        rd0Var.setAvatarsTextSize(bm.M(18.0f));
        rd0Var.setStepFactor(0.4f);
        rd0Var.setSize(bm.M(29.0f));
        rd0Var.setCentered(true);
        rd0Var.setVisibility(8);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(rd0Var, k1f.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        lxb.s(imageView, nwb.Xl, null, PorterDuff.Mode.SRC_IN);
        int i5 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.x0(null, i5, false), 1, -1);
        hxb M2 = lxb.M(i5);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(kh6.M0(2131752608, null));
        if (kh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, k1f.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        mi2 mi2Var = new mi2(21, null, context);
        this.e = mi2Var;
        CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
        int x0 = nwb.x0(null, nwb.Wl, false);
        if (checkBoxBase.x != x0) {
            checkBoxBase.x = x0;
            checkBoxBase.b();
        }
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
