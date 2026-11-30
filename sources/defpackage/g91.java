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
    public final hx8 d;
    public final xg2 e;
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
        hx8 hx8Var = new hx8(context, null);
        this.d = hx8Var;
        hx8Var.O0 = true;
        hx8Var.G0 = true;
        if (sc6.a0) {
            i2 = gl.M(32.0f);
        } else {
            i2 = 0;
        }
        if (sc6.a0) {
            M = 0;
        } else {
            M = gl.M(32.0f);
        }
        hx8Var.setPadding(i2, 0, M, 0);
        if (sc6.a0) {
            f = 2.0f;
        } else {
            f = -2.0f;
        }
        hx8Var.c0 = gl.M(f);
        hx8Var.d0 = -gl.M(7.0f);
        addView(hx8Var, que.c(-1.0f, -1));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.setAvatarsTextSize(gl.M(18.0f));
        jc0Var.setStepFactor(0.4f);
        jc0Var.setSize(gl.M(29.0f));
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(jc0Var, que.d(72, -1.0f, i3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        nrb.s(imageView, pqb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i5 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.w0(null, i5, false), 1, -1);
        jrb M2 = nrb.M(i5);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(sc6.M0(2131752607, null));
        if (sc6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(imageView, que.d(48, 48.0f, i4 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
        int w0 = pqb.w0(null, pqb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        xg2Var.b(-1, pqb.d6, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
