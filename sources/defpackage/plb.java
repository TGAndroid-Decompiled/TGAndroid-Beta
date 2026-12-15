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
public final class plb extends md1 {
    private final Path R1;
    public final zlb S1;

    public plb(zlb zlbVar, Activity activity, FrameLayout frameLayout, pwa pwaVar, FrameLayout frameLayout2, s83 s83Var, cn0 cn0Var) {
        super(activity, frameLayout, pwaVar, frameLayout2, s83Var, cn0Var);
        this.S1 = zlbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        e41 e41Var;
        if (oj7.s1(this.V).N3() || ((e41Var = e41.x) != null && e41Var.a == 2)) {
            return false;
        }
        int f = oj7.s1(this.V).n4.s1.f();
        SpannableStringBuilder V2 = bm.V2(ki6.G(Math.round(f / oj7.s1(this.V).n4.r1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new fs4(gyb.Rc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new j41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        e41 I = new m41(this.S1.m0, this.a).I(2131623970, ki6.M0(2131752531, null), V2);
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
        w2c w2cVar;
        zlb zlbVar = this.S1;
        if (zlbVar.Z0 != null && (w2cVar = zlbVar.a1) != null && w2cVar.getVisibility() == 0) {
            return zlbVar.a1.getTimelineHeight();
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
        zlb zlbVar = this.S1;
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null && dlbVar.s0 != null) {
            plb plbVar = zlbVar.d1;
            if (!plbVar.p0) {
                float x = plbVar.getX() + f;
                float y = zlbVar.d1.getY() + f2;
                float x2 = zlbVar.m0.getX() + x;
                float y2 = zlbVar.m0.getY() + y;
                float x3 = x2 - zlbVar.i0.getX();
                float y3 = y2 - zlbVar.i0.getY();
                for (int i = 0; i < zlbVar.w1.s0.getChildCount(); i++) {
                    View childAt = zlbVar.w1.s0.getChildAt(i);
                    if (childAt instanceof h74) {
                        df9 selectionBounds = ((h74) childAt).getSelectionBounds();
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
        sz8 sz8Var = this.S1.u0;
        if (sz8Var != null) {
            sz8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        iib iibVar;
        zlb zlbVar = this.S1;
        hv8 hv8Var = zlbVar.c1;
        if (!zlbVar.O1 && !z) {
            egb O1 = oj7.s1(this.V).O1();
            int A = zlbVar.A();
            uy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((iibVar = zlbVar.L1) != null && iibVar.g)) {
                z2 = true;
                hv8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        hv8Var.setShareEnabled(z2);
    }
}
