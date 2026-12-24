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
public final class jvb extends df1 {
    private final Path U1;
    public final svb V1;

    public jvb(svb svbVar, Activity activity, FrameLayout frameLayout, i6b i6bVar, FrameLayout frameLayout2, cb3 cb3Var, to0 to0Var) {
        super(activity, frameLayout, i6bVar, frameLayout2, cb3Var, to0Var);
        this.V1 = svbVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        w51 w51Var;
        if (pq7.v1(this.b0).R3() || ((w51Var = w51.x) != null && w51Var.a == 2)) {
            return false;
        }
        int f = pq7.v1(this.b0).r4.y1.f();
        SpannableStringBuilder W2 = cn.W2(xo6.G(Math.round(f / pq7.v1(this.b0).r4.x1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = W2.toString().indexOf("__");
        if (indexOf >= 0) {
            W2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = W2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                W2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                W2.setSpan(new fx4(l8c.Rc, this.a), indexOf, indexOf2, 33);
                W2.setSpan(new a61(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        w51 I = new d61(this.V1.p0, this.a).I(2131623970, xo6.M0(2131752499, null), W2);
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
        kdc kdcVar;
        svb svbVar = this.V1;
        if (svbVar.c1 != null && (kdcVar = svbVar.d1) != null && kdcVar.getVisibility() == 0) {
            return svbVar.d1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(xo0 xo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.U1.rewind();
        this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.U1);
        canvas.translate(f2, f3);
        xo0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        svb svbVar = this.V1;
        xub xubVar = svbVar.z1;
        if (xubVar != null && xubVar.v0 != null) {
            jvb jvbVar = svbVar.g1;
            if (!jvbVar.s0) {
                float x = jvbVar.getX() + f;
                float y = svbVar.g1.getY() + f2;
                float x2 = svbVar.p0.getX() + x;
                float y2 = svbVar.p0.getY() + y;
                float x3 = x2 - svbVar.l0.getX();
                float y3 = y2 - svbVar.l0.getY();
                for (int i = 0; i < svbVar.z1.v0.getChildCount(); i++) {
                    View childAt = svbVar.z1.v0.getChildAt(i);
                    if (childAt instanceof jb4) {
                        sn9 selectionBounds = ((jb4) childAt).getSelectionBounds();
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
        x79 x79Var = this.V1.x0;
        if (x79Var != null) {
            x79Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        bsb bsbVar;
        svb svbVar = this.V1;
        n39 n39Var = svbVar.f1;
        if (!svbVar.R1 && !z) {
            upb R1 = pq7.v1(this.b0).R1();
            int A = svbVar.A();
            zz n = R1.n();
            if (n == null || !n.a(R1.a, A) || ((bsbVar = svbVar.O1) != null && bsbVar.g)) {
                z2 = true;
                n39Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        n39Var.setShareEnabled(z2);
    }
}
