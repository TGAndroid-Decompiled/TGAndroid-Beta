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
public final class dlb extends md1 {
    private final Path R1;
    public final nlb S1;

    public dlb(nlb nlbVar, Activity activity, FrameLayout frameLayout, jwa jwaVar, FrameLayout frameLayout2, s83 s83Var, cn0 cn0Var) {
        super(activity, frameLayout, jwaVar, frameLayout2, s83Var, cn0Var);
        this.S1 = nlbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        e41 e41Var;
        if (ij7.s1(this.V).N3() || ((e41Var = e41.x) != null && e41Var.a == 2)) {
            return false;
        }
        int f = ij7.s1(this.V).n4.s1.f();
        SpannableStringBuilder V2 = bm.V2(fi6.G(Math.round(f / ij7.s1(this.V).n4.r1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new cs4(vxb.Rc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new j41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        e41 I = new m41(this.S1.m0, this.a).I(2131623970, fi6.M0(2131752531, null), V2);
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
        k2c k2cVar;
        nlb nlbVar = this.S1;
        if (nlbVar.Z0 != null && (k2cVar = nlbVar.a1) != null && k2cVar.getVisibility() == 0) {
            return nlbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(gn0 gn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        gn0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        nlb nlbVar = this.S1;
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null && rkbVar.s0 != null) {
            dlb dlbVar = nlbVar.d1;
            if (!dlbVar.p0) {
                float x = dlbVar.getX() + f;
                float y = nlbVar.d1.getY() + f2;
                float x2 = nlbVar.m0.getX() + x;
                float y2 = nlbVar.m0.getY() + y;
                float x3 = x2 - nlbVar.i0.getX();
                float y3 = y2 - nlbVar.i0.getY();
                for (int i = 0; i < nlbVar.w1.s0.getChildCount(); i++) {
                    View childAt = nlbVar.w1.s0.getChildAt(i);
                    if (childAt instanceof e74) {
                        xe9 selectionBounds = ((e74) childAt).getSelectionBounds();
                        RectF rectF = bm.P;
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
        lz8 lz8Var = this.S1.u0;
        if (lz8Var != null) {
            lz8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        whb whbVar;
        nlb nlbVar = this.S1;
        bv8 bv8Var = nlbVar.c1;
        if (!nlbVar.O1 && !z) {
            yfb O1 = ij7.s1(this.V).O1();
            int A = nlbVar.A();
            uy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((whbVar = nlbVar.L1) != null && whbVar.g)) {
                z2 = true;
                bv8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        bv8Var.setShareEnabled(z2);
    }
}
