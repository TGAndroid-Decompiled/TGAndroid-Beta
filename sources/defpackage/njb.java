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
public final class njb extends od1 {
    private final Path U1;
    public final xjb V1;

    public njb(xjb xjbVar, Activity activity, FrameLayout frameLayout, zua zuaVar, FrameLayout frameLayout2, x73 x73Var, tn0 tn0Var) {
        super(activity, frameLayout, zuaVar, frameLayout2, x73Var, tn0Var);
        this.V1 = xjbVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        n41 n41Var;
        if (gj7.w1(this.b0).T3() || ((n41Var = n41.x) != null && n41Var.a == 2)) {
            return false;
        }
        int f = gj7.w1(this.b0).r4.z1.f();
        SpannableStringBuilder X2 = nm.X2(ki6.G(Math.round(f / gj7.w1(this.b0).r4.y1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new at4(aje.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new r41(this, (byte) 13), indexOf, indexOf2, 33);
            }
        }
        n41 I = new u41(this.V1.p0, this.a).I(2131623970, ki6.M0(2131752499, null), X2);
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
        qne qneVar;
        xjb xjbVar = this.V1;
        if (xjbVar.c1 != null && (qneVar = xjbVar.d1) != null && qneVar.getVisibility() == 0) {
            return xjbVar.d1.getTimelineHeight();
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
        xjb xjbVar = this.V1;
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null && bjbVar.v0 != null) {
            njb njbVar = xjbVar.g1;
            if (!njbVar.s0) {
                float x = njbVar.getX() + f;
                float y = xjbVar.g1.getY() + f2;
                float x2 = xjbVar.p0.getX() + x;
                float y2 = xjbVar.p0.getY() + y;
                float x3 = x2 - xjbVar.l0.getX();
                float y3 = y2 - xjbVar.l0.getY();
                for (int i = 0; i < xjbVar.z1.v0.getChildCount(); i++) {
                    View childAt = xjbVar.z1.v0.getChildAt(i);
                    if (childAt instanceof n74) {
                        ie9 selectionBounds = ((n74) childAt).getSelectionBounds();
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
        cu8 cu8Var = this.V1.x0;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        kgb kgbVar;
        xjb xjbVar = this.V1;
        wu8 wu8Var = xjbVar.f1;
        if (!xjbVar.R1 && !z) {
            deb S1 = gj7.w1(this.b0).S1();
            int A = xjbVar.A();
            iz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((kgbVar = xjbVar.O1) != null && kgbVar.g)) {
                z2 = true;
                wu8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        wu8Var.setShareEnabled(z2);
    }
}
