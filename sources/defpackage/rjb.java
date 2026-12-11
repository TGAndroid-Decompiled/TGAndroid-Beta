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
public final class rjb extends jd1 {
    private final Path R1;
    public final bkb S1;

    public rjb(bkb bkbVar, Activity activity, FrameLayout frameLayout, bva bvaVar, FrameLayout frameLayout2, e83 e83Var, cn0 cn0Var) {
        super(activity, frameLayout, bvaVar, frameLayout2, e83Var, cn0Var);
        this.S1 = bkbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        e41 e41Var;
        if (li7.s1(this.V).N3() || ((e41Var = e41.x) != null && e41Var.a == 2)) {
            return false;
        }
        int f = li7.s1(this.V).n4.t1.f();
        SpannableStringBuilder V2 = am.V2(jh6.G(Math.round(f / li7.s1(this.V).n4.s1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new pr4(jwb.Xc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new j41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        e41 I = new m41(this.S1.m0, this.a).I(2131623970, jh6.M0(2131752531, null), V2);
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
        t0c t0cVar;
        bkb bkbVar = this.S1;
        if (bkbVar.Z0 != null && (t0cVar = bkbVar.a1) != null && t0cVar.getVisibility() == 0) {
            return bkbVar.a1.getTimelineHeight();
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
        bkb bkbVar = this.S1;
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null && fjbVar.r0 != null) {
            rjb rjbVar = bkbVar.d1;
            if (!rjbVar.p0) {
                float x = rjbVar.getX() + f;
                float y = bkbVar.d1.getY() + f2;
                float x2 = bkbVar.m0.getX() + x;
                float y2 = bkbVar.m0.getY() + y;
                float x3 = x2 - bkbVar.i0.getX();
                float y3 = y2 - bkbVar.i0.getY();
                for (int i = 0; i < bkbVar.w1.r0.getChildCount(); i++) {
                    View childAt = bkbVar.w1.r0.getChildAt(i);
                    if (childAt instanceof p64) {
                        vd9 selectionBounds = ((p64) childAt).getSelectionBounds();
                        RectF rectF = am.P;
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
        ly8 ly8Var = this.S1.u0;
        if (ly8Var != null) {
            ly8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        kgb kgbVar;
        bkb bkbVar = this.S1;
        bu8 bu8Var = bkbVar.c1;
        if (!bkbVar.O1 && !z) {
            meb O1 = li7.s1(this.V).O1();
            int A = bkbVar.A();
            ty n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((kgbVar = bkbVar.L1) != null && kgbVar.g)) {
                z2 = true;
                bu8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        bu8Var.setShareEnabled(z2);
    }
}
