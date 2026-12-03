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
public final class ehb extends zc1 {
    private final Path R1;
    public final ohb S1;

    public ehb(ohb ohbVar, Activity activity, FrameLayout frameLayout, psa psaVar, FrameLayout frameLayout2, x73 x73Var, rm0 rm0Var) {
        super(activity, frameLayout, psaVar, frameLayout2, x73Var, rm0Var);
        this.S1 = ohbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        u31 u31Var;
        if (ah7.s1(this.V).N3() || ((u31Var = u31.x) != null && u31Var.a == 2)) {
            return false;
        }
        int f = ah7.s1(this.V).n4.t1.f();
        SpannableStringBuilder U2 = pl.U2(qf6.G(Math.round(f / ah7.s1(this.V).n4.s1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = U2.toString().indexOf("__");
        if (indexOf >= 0) {
            U2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = U2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                U2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                U2.setSpan(new br4(wtb.Xc, this.a), indexOf, indexOf2, 33);
                U2.setSpan(new z31(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        u31 I = new c41(this.S1.m0, this.a).I(2131623970, qf6.M0(2131752529, null), U2);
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
        hyb hybVar;
        ohb ohbVar = this.S1;
        if (ohbVar.Z0 != null && (hybVar = ohbVar.a1) != null && hybVar.getVisibility() == 0) {
            return ohbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(vm0 vm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        vm0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.Z(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        ohb ohbVar = this.S1;
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null && sgbVar.L0 != null) {
            ehb ehbVar = ohbVar.d1;
            if (!ehbVar.p0) {
                float x = ehbVar.getX() + f;
                float y = ohbVar.d1.getY() + f2;
                float x2 = ohbVar.m0.getX() + x;
                float y2 = ohbVar.m0.getY() + y;
                float x3 = x2 - ohbVar.i0.getX();
                float y3 = y2 - ohbVar.i0.getY();
                for (int i = 0; i < ohbVar.w1.L0.getChildCount(); i++) {
                    View childAt = ohbVar.w1.L0.getChildAt(i);
                    if (childAt instanceof k64) {
                        jb9 selectionBounds = ((k64) childAt).getSelectionBounds();
                        RectF rectF = pl.P;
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
        yv8 yv8Var = this.S1.u0;
        if (yv8Var != null) {
            yv8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        wdb wdbVar;
        ohb ohbVar = this.S1;
        pr8 pr8Var = ohbVar.c1;
        if (!ohbVar.O1 && !z) {
            xbb O1 = ah7.s1(this.V).O1();
            int A = ohbVar.A();
            ky n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((wdbVar = ohbVar.L1) != null && wdbVar.g)) {
                z2 = true;
                pr8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        pr8Var.setShareEnabled(z2);
    }
}
