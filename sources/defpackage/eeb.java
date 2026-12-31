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
public final class eeb extends ad1 {
    private final Path U1;
    public final neb V1;

    public eeb(neb nebVar, Activity activity, FrameLayout frameLayout, cqa cqaVar, FrameLayout frameLayout2, j63 j63Var, nn0 nn0Var) {
        super(activity, frameLayout, cqaVar, frameLayout2, j63Var, nn0Var);
        this.V1 = nebVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        c41 c41Var;
        if (gg7.w1(this.b0).R3() || ((c41Var = c41.x) != null && c41Var.a == 2)) {
            return false;
        }
        int f = gg7.w1(this.b0).r4.B1.f();
        SpannableStringBuilder X2 = pm.X2(rf6.G(Math.round(f / gg7.w1(this.b0).r4.A1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new nq4(ave.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new g41(this, (byte) 14), indexOf, indexOf2, 33);
            }
        }
        c41 I = new j41(this.V1.p0, this.a).I(2131623970, rf6.M0(2131752499, null), X2);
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
        oze ozeVar;
        neb nebVar = this.V1;
        if (nebVar.c1 != null && (ozeVar = nebVar.d1) != null && ozeVar.getVisibility() == 0) {
            return nebVar.d1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(rn0 rn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.U1.rewind();
        this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.U1);
        canvas.translate(f2, f3);
        rn0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        neb nebVar = this.V1;
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null && sdbVar.v0 != null) {
            eeb eebVar = nebVar.g1;
            if (!eebVar.s0) {
                float x = eebVar.getX() + f;
                float y = nebVar.g1.getY() + f2;
                float x2 = nebVar.p0.getX() + x;
                float y2 = nebVar.p0.getY() + y;
                float x3 = x2 - nebVar.l0.getX();
                float y3 = y2 - nebVar.l0.getY();
                for (int i = 0; i < nebVar.z1.v0.getChildCount(); i++) {
                    View childAt = nebVar.z1.v0.getChildAt(i);
                    if (childAt instanceof p54) {
                        pa9 selectionBounds = ((p54) childAt).getSelectionBounds();
                        RectF rectF = pm.P;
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
        ti8 ti8Var = this.V1.x0;
        if (ti8Var != null) {
            ti8Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        bbb bbbVar;
        neb nebVar = this.V1;
        qr8 qr8Var = nebVar.f1;
        if (!nebVar.R1 && !z) {
            t8b S1 = gg7.w1(this.b0).S1();
            int A = nebVar.A();
            ez n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((bbbVar = nebVar.O1) != null && bbbVar.g)) {
                z2 = true;
                qr8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        qr8Var.setShareEnabled(z2);
    }
}
