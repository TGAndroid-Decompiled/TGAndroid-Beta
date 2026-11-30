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
public final class gfb extends bc1 {
    private final Path R1;
    public final qfb S1;

    public gfb(qfb qfbVar, Activity activity, FrameLayout frameLayout, rqa rqaVar, FrameLayout frameLayout2, j63 j63Var, tl0 tl0Var) {
        super(activity, frameLayout, rqaVar, frameLayout2, j63Var, tl0Var);
        this.S1 = qfbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        w21 w21Var;
        if (ef7.s1(this.V).M3() || ((w21Var = w21.x) != null && w21Var.a == 2)) {
            return false;
        }
        int f = ef7.s1(this.V).l4.s1.f();
        SpannableStringBuilder T2 = hl.T2(xd6.G(Math.round(f / ef7.s1(this.V).l4.r1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = T2.toString().indexOf("__");
        if (indexOf >= 0) {
            T2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = T2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                T2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                T2.setSpan(new kp4(xrb.Xc, this.a), indexOf, indexOf2, 33);
                T2.setSpan(new b31(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        w21 I = new e31(this.S1.m0, this.a).I(2131623970, xd6.M0(2131752529, null), T2);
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
        hwb hwbVar;
        qfb qfbVar = this.S1;
        if (qfbVar.Z0 != null && (hwbVar = qfbVar.a1) != null && hwbVar.getVisibility() == 0) {
            return qfbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(xl0 xl0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        xl0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.X(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        qfb qfbVar = this.S1;
        ueb uebVar = qfbVar.w1;
        if (uebVar != null && uebVar.H0 != null) {
            gfb gfbVar = qfbVar.d1;
            if (!gfbVar.p0) {
                float x = gfbVar.getX() + f;
                float y = qfbVar.d1.getY() + f2;
                float x2 = qfbVar.m0.getX() + x;
                float y2 = qfbVar.m0.getY() + y;
                float x3 = x2 - qfbVar.i0.getX();
                float y3 = y2 - qfbVar.i0.getY();
                for (int i = 0; i < qfbVar.w1.H0.getChildCount(); i++) {
                    View childAt = qfbVar.w1.H0.getChildAt(i);
                    if (childAt instanceof t44) {
                        o99 selectionBounds = ((t44) childAt).getSelectionBounds();
                        RectF rectF = hl.P;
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
        eu8 eu8Var = this.S1.u0;
        if (eu8Var != null) {
            eu8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        zbb zbbVar;
        qfb qfbVar = this.S1;
        vp8 vp8Var = qfbVar.c1;
        if (!qfbVar.O1 && !z) {
            z9b O1 = ef7.s1(this.V).O1();
            int A = qfbVar.A();
            wx n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((zbbVar = qfbVar.L1) != null && zbbVar.g)) {
                z2 = true;
                vp8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        vp8Var.setShareEnabled(z2);
    }
}
