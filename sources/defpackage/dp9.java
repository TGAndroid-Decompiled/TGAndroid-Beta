package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class dp9 extends xo9 {
    public final TL_iv.pageBlockDetails Z;
    public final aq9 a0;
    public final aq9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public h51 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public dp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        aq9 aq9Var = new aq9(bq9Var, spannableStringBuilder, m00.d(16.0f, this.c - gl.M(53.0f), 0));
        this.a0 = aq9Var;
        this.b0 = new aq9[]{aq9Var};
        if (bq9Var.D()) {
            i2 = etb.vl;
        } else {
            i2 = etb.ul;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(etb.v0(i2, bq9Var.D));
        this.c0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void C(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.P) + rect2.top;
        int i3 = rect2.left;
        bq9 bq9Var = this.a;
        rect.set(i3 - bq9Var.S, i2, (bq9Var.C + bq9Var.T) - rect2.right, j0() + i2);
    }

    @Override
    public final int D() {
        return 1;
    }

    @Override
    public final CharSequence E() {
        int i;
        if (this.Z.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return ue6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = xo9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = ue6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = ue6.M0(i2, null);
        if (TextUtils.isEmpty(charSequence)) {
            concat = "";
        } else {
            concat = TextUtils.concat(", ", charSequence);
        }
        return TextUtils.concat(M0, ", ", M02, concat);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return j0() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.a0.r();
        return gl.M(16.0f) + r + gl.M(53.0f) + i + rect.right;
    }

    @Override
    public final qrb[] M() {
        return this.b0;
    }

    @Override
    public final void U() {
        this.a0.k(this.Y);
    }

    @Override
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override
    public final void W() {
        this.a0.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        int i;
        int i2;
        h51 h51Var = this.e0;
        if (h51Var != null) {
            f = h51Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        bq9 bq9Var = this.a;
        float f2 = -bq9Var.S;
        int i3 = bq9Var.C + bq9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (bq9Var.D()) {
            i = etb.vl;
        } else {
            i = etb.ul;
        }
        int v0 = etb.v0(i, bq9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(gl.O(22.6f) + f2, gl.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(gl.M(53.0f) + f2, gl.M(14.0f));
        aq9 aq9Var = this.a0;
        aq9Var.d(canvas, aq9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !bq9Var.s) {
            if (bq9Var.D()) {
                i2 = etb.xl;
            } else {
                i2 = etb.wl;
            }
            int v02 = etb.v0(i2, bq9Var.D);
            Paint paint = this.d0;
            paint.setColor(v02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        bq9 bq9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            h51 h51Var = this.e0;
            if (h51Var == null && (view = bq9Var.Q) != null) {
                h51Var = new h51(view);
                this.e0 = h51Var;
            }
            if (h51Var != null) {
                h51Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            h51 h51Var2 = this.e0;
            if (h51Var2 != null) {
                h51Var2.c(false);
            }
            View view2 = bq9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                h51 h51Var3 = this.e0;
                if (h51Var3 != null) {
                    h51Var3.c(false);
                }
            }
            return this.f0;
        }
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        int i4 = i - this.a.S;
        aq9 aq9Var = this.a0;
        aq9Var.c = (gl.M(53.0f) + i4) - aq9Var.f;
        aq9Var.d = gl.M(14.0f) + i2;
        aq9Var.e = i3;
    }

    public final int j0() {
        return rw6.e(12.66f, this.a0.b.getHeight() + gl.M(14.0f), gl.M(27.82f));
    }

    public final void k0() {
        float f;
        bq9 bq9Var = this.a;
        bq9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        bq9Var.s = true;
        bq9Var.P();
        View view = bq9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yc2 yc2Var = bq9Var.E;
        sc2 sc2Var = bq9Var.F;
        if (yc2Var != null && sc2Var != null) {
            sc2Var.u1(yc2Var, true, true);
        }
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        aq9 aq9Var = this.a0;
        if (aq9Var.o(characterStyle, po9Var)) {
            Rect rect = this.b;
            po9Var.e = (gl.M(53.0f) + (rect.left - this.a.S)) - aq9Var.f;
            po9Var.f = gl.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
