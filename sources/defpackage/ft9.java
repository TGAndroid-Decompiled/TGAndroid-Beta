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
public final class ft9 extends zs9 {
    public final TL_iv.pageBlockDetails Z;
    public final cu9 a0;
    public final cu9[] b0;
    public final AnimatedArrowDrawable c0;
    public final Paint d0;
    public e61 e0;
    public boolean f0;
    public float g0;
    public float h0;

    public ft9(du9 du9Var, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(du9Var, rect, i);
        int i2;
        float f;
        this.d0 = new Paint(1);
        this.Z = pageblockdetails;
        cu9 cu9Var = new cu9(du9Var, spannableStringBuilder, o40.d(16.0f, this.c - bm.M(53.0f), 0));
        this.a0 = cu9Var;
        this.b0 = new cu9[]{cu9Var};
        if (du9Var.D()) {
            i2 = eyb.nl;
        } else {
            i2 = eyb.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(eyb.u0(i2, du9Var.D));
        this.c0 = animatedArrowDrawable;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        animatedArrowDrawable.setAnimationProgress(f);
    }

    @Override
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = ((int) this.P) + rect2.top;
        int i3 = rect2.left;
        du9 du9Var = this.a;
        rect.set(i3 - du9Var.S, i2, (du9Var.C + du9Var.T) - rect2.right, j0() + i2);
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
        return ii6.M0(i, null);
    }

    @Override
    public final CharSequence F(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.a0.b;
        if (staticLayout != null) {
            charSequence = zs9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = ii6.M0(2131753972, null);
        if (this.Z.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = ii6.M0(i2, null);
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
        return bm.M(16.0f) + r + bm.M(53.0f) + i + rect.right;
    }

    @Override
    public final rwb[] M() {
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
        e61 e61Var = this.e0;
        if (e61Var != null) {
            f = e61Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        du9 du9Var = this.a;
        float f2 = -du9Var.S;
        int i3 = du9Var.C + du9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (du9Var.D()) {
            i = eyb.nl;
        } else {
            i = eyb.ml;
        }
        int u0 = eyb.u0(i, du9Var.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.c0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(bm.O(22.6f) + f2, bm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(bm.M(53.0f) + f2, bm.M(14.0f));
        cu9 cu9Var = this.a0;
        cu9Var.d(canvas, cu9Var.T);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.Z.open && !du9Var.s) {
            if (du9Var.D()) {
                i2 = eyb.pl;
            } else {
                i2 = eyb.ol;
            }
            int u02 = eyb.u0(i2, du9Var.D);
            Paint paint = this.d0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        du9 du9Var = this.a;
        if (actionMasked == 0) {
            this.f0 = true;
            e61 e61Var = this.e0;
            if (e61Var == null && (view = du9Var.Q) != null) {
                e61Var = new e61(view);
                this.e0 = e61Var;
            }
            if (e61Var != null) {
                e61Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.f0) {
                return false;
            }
            this.f0 = false;
            e61 e61Var2 = this.e0;
            if (e61Var2 != null) {
                e61Var2.c(false);
            }
            View view2 = du9Var.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.f0 = false;
                e61 e61Var3 = this.e0;
                if (e61Var3 != null) {
                    e61Var3.c(false);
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
        cu9 cu9Var = this.a0;
        cu9Var.c = (bm.M(53.0f) + i4) - cu9Var.f;
        cu9Var.d = bm.M(14.0f) + i2;
        cu9Var.e = i3;
    }

    public final int j0() {
        return e37.e(12.66f, this.a0.b.getHeight() + bm.M(14.0f), bm.M(27.82f));
    }

    public final void k0() {
        float f;
        du9 du9Var = this.a;
        du9Var.W();
        TL_iv.pageBlockDetails pageblockdetails = this.Z;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.c0.a(f);
        du9Var.s = true;
        du9Var.P();
        View view = du9Var.Q;
        if (view != null) {
            view.invalidate();
        }
        yd2 yd2Var = du9Var.E;
        sd2 sd2Var = du9Var.F;
        if (yd2Var != null && sd2Var != null) {
            sd2Var.H1(yd2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        zs9.n(spannableStringBuilder, this.a0, this.b0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, rs9 rs9Var) {
        cu9 cu9Var = this.a0;
        if (cu9Var.o(characterStyle, rs9Var)) {
            Rect rect = this.b;
            rs9Var.e = (bm.M(53.0f) + (rect.left - this.a.S)) - cu9Var.f;
            rs9Var.f = bm.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
