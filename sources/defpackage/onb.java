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
public final class onb extends jd1 {
    private final Path R1;
    public final xnb S1;

    public onb(xnb xnbVar, Activity activity, FrameLayout frameLayout, oya oyaVar, FrameLayout frameLayout2, n83 n83Var, an0 an0Var) {
        super(activity, frameLayout, oyaVar, frameLayout2, n83Var, an0Var);
        this.S1 = xnbVar;
        this.R1 = new Path();
    }

    @Override
    public final boolean e() {
        b41 b41Var;
        if (pk7.u1(this.V).P3() || ((b41Var = b41.x) != null && b41Var.a == 2)) {
            return false;
        }
        int f = pk7.u1(this.V).n4.y1.f();
        SpannableStringBuilder W2 = bm.W2(wi6.G(Math.round(f / pk7.u1(this.V).n4.x1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = W2.toString().indexOf("__");
        if (indexOf >= 0) {
            W2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = W2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                W2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                W2.setSpan(new fs4(p0c.Rc, this.a), indexOf, indexOf2, 33);
                W2.setSpan(new g41(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        b41 I = new j41(this.S1.m0, this.a).I(2131623970, wi6.M0(2131752531, null), W2);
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
        m5c m5cVar;
        xnb xnbVar = this.S1;
        if (xnbVar.Z0 != null && (m5cVar = xnbVar.a1) != null && m5cVar.getVisibility() == 0) {
            return xnbVar.a1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(en0 en0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R1.rewind();
        this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R1);
        canvas.translate(f2, f3);
        en0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.S1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        xnb xnbVar = this.S1;
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null && bnbVar.s0 != null) {
            onb onbVar = xnbVar.d1;
            if (!onbVar.p0) {
                float x = onbVar.getX() + f;
                float y = xnbVar.d1.getY() + f2;
                float x2 = xnbVar.m0.getX() + x;
                float y2 = xnbVar.m0.getY() + y;
                float x3 = x2 - xnbVar.i0.getX();
                float y3 = y2 - xnbVar.i0.getY();
                for (int i = 0; i < xnbVar.w1.s0.getChildCount(); i++) {
                    View childAt = xnbVar.w1.s0.getChildAt(i);
                    if (childAt instanceof e74) {
                        yg9 selectionBounds = ((e74) childAt).getSelectionBounds();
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
        g19 g19Var = this.S1.u0;
        if (g19Var != null) {
            g19Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        hkb hkbVar;
        xnb xnbVar = this.S1;
        yw8 yw8Var = xnbVar.c1;
        if (!xnbVar.O1 && !z) {
            yhb Q1 = pk7.u1(this.V).Q1();
            int A = xnbVar.A();
            uy n = Q1.n();
            if (n == null || !n.a(Q1.a, A) || ((hkbVar = xnbVar.L1) != null && hkbVar.g)) {
                z2 = true;
                yw8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        yw8Var.setShareEnabled(z2);
    }
}
