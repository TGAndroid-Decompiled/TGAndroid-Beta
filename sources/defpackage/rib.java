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
public final class rib extends zc1 {
    private final Path R1;
    public final bjb S1;

    public rib(bjb bjbVar, Activity activity, FrameLayout frameLayout, bua buaVar, FrameLayout frameLayout2, w73 w73Var, rm0 rm0Var) {
        super(activity, frameLayout, buaVar, frameLayout2, w73Var, rm0Var);
        this.S1 = bjbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        u31 u31Var;
        if (kh7.s1(this.V).N3() || ((u31Var = u31.x) != null && u31Var.a == 2)) {
            return false;
        }
        int f = kh7.s1(this.V).n4.u1.f();
        SpannableStringBuilder U2 = pl.U2(ag6.G(Math.round(f / kh7.s1(this.V).n4.t1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = U2.toString().indexOf("__");
        if (indexOf >= 0) {
            U2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = U2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                U2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                U2.setSpan(new jr4(lvb.Xc, this.a), indexOf, indexOf2, 33);
                U2.setSpan(new z31(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        u31 I = new c41(this.S1.m0, this.a).I(2131623970, ag6.M0(2131752529, null), U2);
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
        xzb xzbVar;
        bjb bjbVar = this.S1;
        if (bjbVar.Z0 != null && (xzbVar = bjbVar.a1) != null && xzbVar.getVisibility() == 0) {
            return bjbVar.a1.getTimelineHeight();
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
        bjb bjbVar = this.S1;
        fib fibVar = bjbVar.w1;
        if (fibVar != null && fibVar.L0 != null) {
            rib ribVar = bjbVar.d1;
            if (!ribVar.p0) {
                float x = ribVar.getX() + f;
                float y = bjbVar.d1.getY() + f2;
                float x2 = bjbVar.m0.getX() + x;
                float y2 = bjbVar.m0.getY() + y;
                float x3 = x2 - bjbVar.i0.getX();
                float y3 = y2 - bjbVar.i0.getY();
                for (int i = 0; i < bjbVar.w1.L0.getChildCount(); i++) {
                    View childAt = bjbVar.w1.L0.getChildAt(i);
                    if (childAt instanceof j64) {
                        rc9 selectionBounds = ((j64) childAt).getSelectionBounds();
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
        fx8 fx8Var = this.S1.u0;
        if (fx8Var != null) {
            fx8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        lfb lfbVar;
        bjb bjbVar = this.S1;
        ys8 ys8Var = bjbVar.c1;
        if (!bjbVar.O1 && !z) {
            mdb O1 = kh7.s1(this.V).O1();
            int A = bjbVar.A();
            ky n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((lfbVar = bjbVar.L1) != null && lfbVar.g)) {
                z2 = true;
                ys8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        ys8Var.setShareEnabled(z2);
    }
}
