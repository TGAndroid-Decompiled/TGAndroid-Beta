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
public final class cvb extends xe1 {
    private final Path U1;
    public final lvb V1;

    public cvb(lvb lvbVar, Activity activity, FrameLayout frameLayout, b6b b6bVar, FrameLayout frameLayout2, ua3 ua3Var, po0 po0Var) {
        super(activity, frameLayout, b6bVar, frameLayout2, ua3Var, po0Var);
        this.V1 = lvbVar;
        this.U1 = new Path();
    }

    @Override
    public final boolean e() {
        q51 q51Var;
        if (kq7.w1(this.b0).T3() || ((q51Var = q51.x) != null && q51Var.a == 2)) {
            return false;
        }
        int f = kq7.w1(this.b0).r4.A1.f();
        SpannableStringBuilder X2 = an.X2(qo6.G(Math.round(f / kq7.w1(this.b0).r4.z1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new zw4(ord.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new u51(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        q51 I = new x51(this.V1.p0, this.a).I(2131623970, qo6.M0(2131752499, null), X2);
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
        owd owdVar;
        lvb lvbVar = this.V1;
        if (lvbVar.c1 != null && (owdVar = lvbVar.d1) != null && owdVar.getVisibility() == 0) {
            return lvbVar.d1.getTimelineHeight();
        }
        return 0;
    }

    @Override
    public final void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.U1.rewind();
        this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.U1);
        canvas.translate(f2, f3);
        to0Var.b(canvas, true);
        canvas.restore();
    }

    @Override
    public final void i(Bitmap bitmap) {
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override
    public final boolean l(float f, float f2) {
        lvb lvbVar = this.V1;
        qub qubVar = lvbVar.z1;
        if (qubVar != null && qubVar.v0 != null) {
            cvb cvbVar = lvbVar.g1;
            if (!cvbVar.s0) {
                float x = cvbVar.getX() + f;
                float y = lvbVar.g1.getY() + f2;
                float x2 = lvbVar.p0.getX() + x;
                float y2 = lvbVar.p0.getY() + y;
                float x3 = x2 - lvbVar.l0.getX();
                float y3 = y2 - lvbVar.l0.getY();
                for (int i = 0; i < lvbVar.z1.v0.getChildCount(); i++) {
                    View childAt = lvbVar.z1.v0.getChildAt(i);
                    if (childAt instanceof db4) {
                        mn9 selectionBounds = ((db4) childAt).getSelectionBounds();
                        RectF rectF = an.P;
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
        u79 u79Var = this.V1.x0;
        if (u79Var != null) {
            u79Var.invalidate();
        }
    }

    @Override
    public final void q(boolean z) {
        boolean z2;
        urb urbVar;
        lvb lvbVar = this.V1;
        j39 j39Var = lvbVar.f1;
        if (!lvbVar.R1 && !z) {
            npb S1 = kq7.w1(this.b0).S1();
            int A = lvbVar.A();
            xz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((urbVar = lvbVar.O1) != null && urbVar.g)) {
                z2 = true;
                j39Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        j39Var.setShareEnabled(z2);
    }
}
