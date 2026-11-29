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
public final class ieb extends bd1 {
    private final Path R1;
    public final seb S1;

    public ieb(seb sebVar, Activity activity, FrameLayout frameLayout, rpa rpaVar, FrameLayout frameLayout2, f73 f73Var, tm0 tm0Var) {
        super(activity, frameLayout, rpaVar, frameLayout2, f73Var, tm0Var);
        this.S1 = sebVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        v31 v31Var;
        if (ye7.t1(this.V).N3() || ((v31Var = v31.x) != null && v31Var.a == 2)) {
            return false;
        }
        int f = ye7.t1(this.V).m4.r1.f();
        SpannableStringBuilder S2 = hm.S2(nd6.G(Math.round(f / ye7.t1(this.V).m4.q1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = S2.toString().indexOf("__");
        if (indexOf >= 0) {
            S2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = S2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                S2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                S2.setSpan(new kp4(brb.Xc, this.a), indexOf, indexOf2, 33);
                S2.setSpan(new a41(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        v31 I = new d41(this.S1.m0, this.a).I(2131623970, nd6.M0(2131752505, null), S2);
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
        mvb mvbVar;
        seb sebVar = this.S1;
        if (sebVar.Z0 != null && (mvbVar = sebVar.a1) != null && mvbVar.getVisibility() == 0) {
            return sebVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(xm0 xm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        xm0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.X(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        seb sebVar = this.S1;
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null && wdbVar.H0 != null) {
            ieb iebVar = sebVar.d1;
            if (!iebVar.p0) {
                float x = iebVar.getX() + f;
                float y = sebVar.d1.getY() + f2;
                float x2 = sebVar.m0.getX() + x;
                float y2 = sebVar.m0.getY() + y;
                float x3 = x2 - sebVar.i0.getX();
                float y3 = y2 - sebVar.i0.getY();
                for (int i = 0; i < sebVar.w1.H0.getChildCount(); i++) {
                    View childAt = sebVar.w1.H0.getChildAt(i);
                    if (childAt instanceof m54) {
                        p89 selectionBounds = ((m54) childAt).getSelectionBounds();
                        RectF rectF = hm.P;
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
        fi9 fi9Var = this.S1.u0;
        if (fi9Var != null) {
            fi9Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        zab zabVar;
        seb sebVar = this.S1;
        wo8 wo8Var = sebVar.c1;
        if (!sebVar.O1 && !z) {
            z8b P1 = ye7.t1(this.V).P1();
            int A = sebVar.A();
            xy n = P1.n();
            if (n == null || !n.a(P1.a, A) || ((zabVar = sebVar.L1) != null && zabVar.g)) {
                z2 = true;
                wo8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        wo8Var.setShareEnabled(z2);
    }
}
