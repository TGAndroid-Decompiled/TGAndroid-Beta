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
public final class kub extends bf1 {
    private final Path U1;
    public final uub V1;

    public kub(uub uubVar, Activity activity, FrameLayout frameLayout, j5b j5bVar, FrameLayout frameLayout2, ab3 ab3Var, so0 so0Var) {
        super(activity, frameLayout, j5bVar, frameLayout2, ab3Var, so0Var);
        this.V1 = uubVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        u51 u51Var;
        if (cq7.w1(this.b0).S3() || ((u51Var = u51.x) != null && u51Var.a == 2)) {
            return false;
        }
        int f = cq7.w1(this.b0).r4.y1.f();
        SpannableStringBuilder W2 = cn.W2(uo6.G(Math.round(f / cq7.w1(this.b0).r4.x1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = W2.toString().indexOf("__");
        if (indexOf >= 0) {
            W2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = W2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                W2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                W2.setSpan(new dx4(d7c.Rc, this.a), indexOf, indexOf2, 33);
                W2.setSpan(new y51(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        u51 I = new b61(this.V1.p0, this.a).I(2131623970, uo6.M0(2131752499, null), W2);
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
        acc accVar;
        uub uubVar = this.V1;
        if (uubVar.c1 != null && (accVar = uubVar.d1) != null && accVar.getVisibility() == 0) {
            return uubVar.d1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(wo0 wo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.U1.rewind();
        this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.U1);
        canvas.translate(f2, f3);
        wo0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        uub uubVar = this.V1;
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null && ytbVar.v0 != null) {
            kub kubVar = uubVar.g1;
            if (!kubVar.s0) {
                float x = kubVar.getX() + f;
                float y = uubVar.g1.getY() + f2;
                float x2 = uubVar.p0.getX() + x;
                float y2 = uubVar.p0.getY() + y;
                float x3 = x2 - uubVar.l0.getX();
                float y3 = y2 - uubVar.l0.getY();
                for (int i = 0; i < uubVar.z1.v0.getChildCount(); i++) {
                    View childAt = uubVar.z1.v0.getChildAt(i);
                    if (childAt instanceof hb4) {
                        sm9 selectionBounds = ((hb4) childAt).getSelectionBounds();
                        RectF rectF = cn.P;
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
        a79 a79Var = this.V1.x0;
        if (a79Var != null) {
            a79Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        crb crbVar;
        uub uubVar = this.V1;
        n29 n29Var = uubVar.f1;
        if (!uubVar.R1 && !z) {
            uob S1 = cq7.w1(this.b0).S1();
            int A = uubVar.A();
            zz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((crbVar = uubVar.O1) != null && crbVar.g)) {
                z2 = true;
                n29Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        n29Var.setShareEnabled(z2);
    }
}
