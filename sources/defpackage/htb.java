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
public final class htb extends de1 {
    private final Path U1;
    public final qtb V1;

    public htb(qtb qtbVar, Activity activity, FrameLayout frameLayout, l4b l4bVar, FrameLayout frameLayout2, y93 y93Var, tn0 tn0Var) {
        super(activity, frameLayout, l4bVar, frameLayout2, y93Var, tn0Var);
        this.V1 = qtbVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        w41 w41Var;
        if (ep7.s1(this.b0).N3() || ((w41Var = w41.x) != null && w41Var.a == 2)) {
            return false;
        }
        int f = ep7.s1(this.b0).q4.t1.f();
        SpannableStringBuilder V2 = cm.V2(on6.G(Math.round(f / ep7.s1(this.b0).q4.s1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = V2.toString().indexOf("__");
        if (indexOf >= 0) {
            V2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = V2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                V2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                V2.setSpan(new bw4(j6c.Rc, this.a), indexOf, indexOf2, 33);
                V2.setSpan(new a51(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        w41 I = new d51(this.V1.p0, this.a).I(2131623970, on6.M0(2131752531, null), V2);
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
        fbc fbcVar;
        qtb qtbVar = this.V1;
        if (qtbVar.c1 != null && (fbcVar = qtbVar.d1) != null && fbcVar.getVisibility() == 0) {
            return qtbVar.d1.getTimelineHeight();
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
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        qtb qtbVar = this.V1;
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null && vsbVar.v0 != null) {
            htb htbVar = qtbVar.g1;
            if (!htbVar.s0) {
                float x = htbVar.getX() + f;
                float y = qtbVar.g1.getY() + f2;
                float x2 = qtbVar.p0.getX() + x;
                float y2 = qtbVar.p0.getY() + y;
                float x3 = x2 - qtbVar.l0.getX();
                float y3 = y2 - qtbVar.l0.getY();
                for (int i = 0; i < qtbVar.z1.v0.getChildCount(); i++) {
                    View childAt = qtbVar.z1.v0.getChildAt(i);
                    if (childAt instanceof ca4) {
                        yl9 selectionBounds = ((ca4) childAt).getSelectionBounds();
                        RectF rectF = cm.P;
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
        l69 l69Var = this.V1.x0;
        if (l69Var != null) {
            l69Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        aqb aqbVar;
        qtb qtbVar = this.V1;
        a29 a29Var = qtbVar.f1;
        if (!qtbVar.R1 && !z) {
            vnb O1 = ep7.s1(this.b0).O1();
            int A = qtbVar.A();
            zy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((aqbVar = qtbVar.O1) != null && aqbVar.g)) {
                z2 = true;
                a29Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        a29Var.setShareEnabled(z2);
    }
}
