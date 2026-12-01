package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class kgb extends mc1 {
    private final Path R1;
    public final ugb S1;

    public kgb(ugb ugbVar, Activity activity, FrameLayout frameLayout, vra vraVar, FrameLayout frameLayout2, d73 d73Var, em0 em0Var) {
        super(activity, frameLayout, vraVar, frameLayout2, d73Var, em0Var);
        this.S1 = ugbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        h31 h31Var;
        if (fg7.s1(this.V).M3() || ((h31Var = h31.x) != null && h31Var.a == 2)) {
            return false;
        }
        int f = fg7.s1(this.V).l4.s1.f();
        SpannableStringBuilder T2 = gl.T2(ve6.G(Math.round(f / fg7.s1(this.V).l4.r1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = T2.toString().indexOf("__");
        if (indexOf >= 0) {
            T2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = T2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                T2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                T2.setSpan(new hq4(ctb.Xc, this.a), indexOf, indexOf2, 33);
                T2.setSpan(new m31(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        h31 I = new p31(this.S1.m0, this.a).I(2131623970, ve6.M0(2131752529, null), T2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override
    public final boolean g() {
        return this.S1.s0.c();
    }

    @Override
    public final int getTimelineHeight() {
        nxb nxbVar;
        ugb ugbVar = this.S1;
        if (ugbVar.Z0 != null && (nxbVar = ugbVar.a1) != null && nxbVar.getVisibility() == 0) {
            return ugbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(im0 im0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        im0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.X(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        ugb ugbVar = this.S1;
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null && yfbVar.H0 != null) {
            kgb kgbVar = ugbVar.d1;
            if (!kgbVar.p0) {
                float x = kgbVar.getX() + f;
                float y = ugbVar.d1.getY() + f2;
                float x2 = ugbVar.m0.getX() + x;
                float y2 = ugbVar.m0.getY() + y;
                float x3 = x2 - ugbVar.i0.getX();
                float y3 = y2 - ugbVar.i0.getY();
                for (int i = 0; i < ugbVar.w1.H0.getChildCount(); i++) {
                    View childAt = ugbVar.w1.H0.getChildAt(i);
                    if (childAt instanceof p54) {
                        qa9 selectionBounds = ((p54) childAt).getSelectionBounds();
                        RectF rectF = gl.P;
                        float f3 = selectionBounds.a;
                        float f4 = selectionBounds.b;
                        rectF.set(f3, f4, selectionBounds.c + f3, selectionBounds.d + f4);
                        if (rectF.contains(x3, y3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void n() {
        hv8 hv8Var = this.S1.u0;
        if (hv8Var != null) {
            hv8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        cdb cdbVar;
        ugb ugbVar = this.S1;
        zq8 zq8Var = ugbVar.c1;
        if (!ugbVar.O1 && !z) {
            dbb O1 = fg7.s1(this.V).O1();
            int A = ugbVar.A();
            vx n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((cdbVar = ugbVar.L1) != null && cdbVar.g)) {
                z2 = true;
                zq8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        zq8Var.setShareEnabled(z2);
    }
}
