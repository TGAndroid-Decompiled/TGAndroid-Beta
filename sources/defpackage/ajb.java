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
public final class ajb extends ed1 {
    private final Path R1;
    public final kjb S1;

    public ajb(kjb kjbVar, Activity activity, FrameLayout frameLayout, kua kuaVar, FrameLayout frameLayout2, b83 b83Var, wm0 wm0Var) {
        super(activity, frameLayout, kuaVar, frameLayout2, b83Var, wm0Var);
        this.S1 = kjbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        z31 z31Var;
        if (qh7.s1(this.V).N3() || ((z31Var = z31.x) != null && z31Var.a == 2)) {
            return false;
        }
        int f = qh7.s1(this.V).n4.u1.f();
        SpannableStringBuilder U2 = ul.U2(fg6.G(Math.round(f / qh7.s1(this.V).n4.t1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = U2.toString().indexOf("__");
        if (indexOf >= 0) {
            U2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = U2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                U2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                U2.setSpan(new lr4(svb.Xc, this.a), indexOf, indexOf2, 33);
                U2.setSpan(new e41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        z31 I = new h41(this.S1.m0, this.a).I(2131623970, fg6.M0(2131752530, null), U2);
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
        e0c e0cVar;
        kjb kjbVar = this.S1;
        if (kjbVar.Z0 != null && (e0cVar = kjbVar.a1) != null && e0cVar.getVisibility() == 0) {
            return kjbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(an0 an0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        an0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        kjb kjbVar = this.S1;
        oib oibVar = kjbVar.w1;
        if (oibVar != null && oibVar.r0 != null) {
            ajb ajbVar = kjbVar.d1;
            if (!ajbVar.p0) {
                float x = ajbVar.getX() + f;
                float y = kjbVar.d1.getY() + f2;
                float x2 = kjbVar.m0.getX() + x;
                float y2 = kjbVar.m0.getY() + y;
                float x3 = x2 - kjbVar.i0.getX();
                float y3 = y2 - kjbVar.i0.getY();
                for (int i = 0; i < kjbVar.w1.r0.getChildCount(); i++) {
                    View childAt = kjbVar.w1.r0.getChildAt(i);
                    if (childAt instanceof n64) {
                        zc9 selectionBounds = ((n64) childAt).getSelectionBounds();
                        RectF rectF = ul.P;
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
        ox8 ox8Var = this.S1.u0;
        if (ox8Var != null) {
            ox8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        ufb ufbVar;
        kjb kjbVar = this.S1;
        ft8 ft8Var = kjbVar.c1;
        if (!kjbVar.O1 && !z) {
            vdb O1 = qh7.s1(this.V).O1();
            int A = kjbVar.A();
            py n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((ufbVar = kjbVar.L1) != null && ufbVar.g)) {
                z2 = true;
                ft8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        ft8Var.setShareEnabled(z2);
    }
}
