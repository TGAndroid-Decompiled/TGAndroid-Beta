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
public final class nlb extends md1 {
    private final Path R1;
    public final xlb S1;

    public nlb(xlb xlbVar, Activity activity, FrameLayout frameLayout, nwa nwaVar, FrameLayout frameLayout2, s83 s83Var, cn0 cn0Var) {
        super(activity, frameLayout, nwaVar, frameLayout2, s83Var, cn0Var);
        this.S1 = xlbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        e41 e41Var;
        if (mj7.s1(this.V).N3() || ((e41Var = e41.x) != null && e41Var.a == 2)) {
            return false;
        }
        int f = mj7.s1(this.V).n4.s1.f();
        SpannableStringBuilder V2 = bm.V2(ii6.G(Math.round(f / mj7.s1(this.V).n4.r1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new fs4(eyb.Rc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new j41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        e41 I = new m41(this.S1.m0, this.a).I(2131623970, ii6.M0(2131752531, null), V2);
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
        u2c u2cVar;
        xlb xlbVar = this.S1;
        if (xlbVar.Z0 != null && (u2cVar = xlbVar.a1) != null && u2cVar.getVisibility() == 0) {
            return xlbVar.a1.getTimelineHeight();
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
        xlb xlbVar = this.S1;
        blb blbVar = xlbVar.w1;
        if (blbVar != null && blbVar.s0 != null) {
            nlb nlbVar = xlbVar.d1;
            if (!nlbVar.p0) {
                float x = nlbVar.getX() + f;
                float y = xlbVar.d1.getY() + f2;
                float x2 = xlbVar.m0.getX() + x;
                float y2 = xlbVar.m0.getY() + y;
                float x3 = x2 - xlbVar.i0.getX();
                float y3 = y2 - xlbVar.i0.getY();
                for (int i = 0; i < xlbVar.w1.s0.getChildCount(); i++) {
                    View childAt = xlbVar.w1.s0.getChildAt(i);
                    if (childAt instanceof h74) {
                        bf9 selectionBounds = ((h74) childAt).getSelectionBounds();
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
        qz8 qz8Var = this.S1.u0;
        if (qz8Var != null) {
            qz8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        gib gibVar;
        xlb xlbVar = this.S1;
        fv8 fv8Var = xlbVar.c1;
        if (!xlbVar.O1 && !z) {
            cgb O1 = mj7.s1(this.V).O1();
            int A = xlbVar.A();
            uy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((gibVar = xlbVar.L1) != null && gibVar.g)) {
                z2 = true;
                fv8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        fv8Var.setShareEnabled(z2);
    }
}
