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
public final class ilb extends pd1 {
    private final Path U1;
    public final rlb V1;

    public ilb(rlb rlbVar, Activity activity, FrameLayout frameLayout, uwa uwaVar, FrameLayout frameLayout2, y73 y73Var, tn0 tn0Var) {
        super(activity, frameLayout, uwaVar, frameLayout2, y73Var, tn0Var);
        this.V1 = rlbVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        o41 o41Var;
        if (mk7.w1(this.b0).R3() || ((o41Var = o41.x) != null && o41Var.a == 2)) {
            return false;
        }
        int f = mk7.w1(this.b0).r4.B1.f();
        SpannableStringBuilder X2 = nm.X2(fj6.G(Math.round(f / mk7.w1(this.b0).r4.A1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new bt4(yle.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new s41(this, (byte) 13), indexOf, indexOf2, 33);
            }
        }
        o41 I = new v41(this.V1.p0, this.a).I(2131623970, fj6.M0(2131752499, null), X2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override
    public final boolean g() {
        return this.V1.v0.c();
    }

    @Override
    public final int getTimelineHeight() {
        rqe rqeVar;
        rlb rlbVar = this.V1;
        if (rlbVar.c1 != null && (rqeVar = rlbVar.d1) != null && rqeVar.getVisibility() == 0) {
            return rlbVar.d1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.U1.rewind();
        this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.U1);
        canvas.translate(f2, f3);
        xn0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.V1.n.Q(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        rlb rlbVar = this.V1;
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null && wkbVar.v0 != null) {
            ilb ilbVar = rlbVar.g1;
            if (!ilbVar.s0) {
                float x = ilbVar.getX() + f;
                float y = rlbVar.g1.getY() + f2;
                float x2 = rlbVar.p0.getX() + x;
                float y2 = rlbVar.p0.getY() + y;
                float x3 = x2 - rlbVar.l0.getX();
                float y3 = y2 - rlbVar.l0.getY();
                for (int i = 0; i < rlbVar.z1.v0.getChildCount(); i++) {
                    View childAt = rlbVar.z1.v0.getChildAt(i);
                    if (childAt instanceof o74) {
                        ag9 selectionBounds = ((o74) childAt).getSelectionBounds();
                        RectF rectF = nm.P;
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
        vv8 vv8Var = this.V1.x0;
        if (vv8Var != null) {
            vv8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        fib fibVar;
        rlb rlbVar = this.V1;
        pw8 pw8Var = rlbVar.f1;
        if (!rlbVar.R1 && !z) {
            xfb S1 = mk7.w1(this.b0).S1();
            int A = rlbVar.A();
            iz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((fibVar = rlbVar.O1) != null && fibVar.g)) {
                z2 = true;
                pw8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        pw8Var.setShareEnabled(z2);
    }
}
