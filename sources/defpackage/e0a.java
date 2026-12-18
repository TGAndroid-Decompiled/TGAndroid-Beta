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
public final class e0a extends yz9 {
    public final TL_iv.pageBlockDetails c0;
    public final c1a d0;
    public final c1a[] e0;
    public final AnimatedArrowDrawable f0;
    public final Paint g0;
    public v61 h0;
    public boolean i0;
    public float j0;
    public float k0;

    public e0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockDetails pageblockdetails, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i);
        int i2;
        float f;
        this.g0 = new Paint(1);
        this.c0 = pageblockdetails;
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, y40.d(16.0f, this.c - cm.M(53.0f), 0));
        this.d0 = c1aVar;
        this.e0 = new c1a[]{c1aVar};
        if (d1aVar.D()) {
            i2 = j6c.nl;
        } else {
            i2 = j6c.ml;
        }
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(j6c.u0(i2, d1aVar.D));
        this.f0 = animatedArrowDrawable;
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
        int i2 = ((int) this.S) + rect2.top;
        int i3 = rect2.left;
        d1a d1aVar = this.a;
        rect.set(i3 - d1aVar.S, i2, (d1aVar.C + d1aVar.T) - rect2.right, j0() + i2);
    }

    @Override
    public final int C() {
        return 1;
    }

    @Override
    public final CharSequence D() {
        int i;
        if (this.c0.open) {
            i = 2131754878;
        } else {
            i = 2131754888;
        }
        return on6.M0(i, null);
    }

    @Override
    public final CharSequence E(int i) {
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        StaticLayout staticLayout = this.d0.b;
        if (staticLayout != null) {
            charSequence = yz9.i0(staticLayout.getText());
        } else {
            charSequence = null;
        }
        String M0 = on6.M0(2131753972, null);
        if (this.c0.open) {
            i2 = 2131754878;
        } else {
            i2 = 2131754888;
        }
        String M02 = on6.M0(i2, null);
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
        int r = this.d0.r();
        return cm.M(16.0f) + r + cm.M(53.0f) + i + rect.right;
    }

    @Override
    public final u4c[] M() {
        return this.e0;
    }

    @Override
    public final void U() {
        this.d0.k(this.b0);
    }

    @Override
    public final boolean V(int i, View view) {
        k0();
        return true;
    }

    @Override
    public final void W() {
        this.d0.h(this.b0);
    }

    @Override
    public final void X(Canvas canvas) {
        float f;
        int i;
        int i2;
        v61 v61Var = this.h0;
        if (v61Var != null) {
            f = v61Var.a(0.02f);
        } else {
            f = 1.0f;
        }
        d1a d1aVar = this.a;
        float f2 = -d1aVar.S;
        int i3 = d1aVar.C + d1aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i4 != 0) {
            canvas.save();
            canvas.scale(f, f, (f2 + f3) / 2.0f, j0() / 2.0f);
        }
        if (d1aVar.D()) {
            i = j6c.nl;
        } else {
            i = j6c.ml;
        }
        int u0 = j6c.u0(i, d1aVar.D);
        AnimatedArrowDrawable animatedArrowDrawable = this.f0;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        canvas.save();
        canvas.translate(cm.O(22.6f) + f2, cm.O(21.66f));
        animatedArrowDrawable.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(cm.M(53.0f) + f2, cm.M(14.0f));
        c1a c1aVar = this.d0;
        c1aVar.d(canvas, c1aVar.W);
        canvas.restore();
        if (i4 != 0) {
            canvas.restore();
        }
        if (!this.c0.open && !d1aVar.s) {
            if (d1aVar.D()) {
                i2 = j6c.pl;
            } else {
                i2 = j6c.ol;
            }
            int u02 = j6c.u0(i2, d1aVar.D);
            Paint paint = this.g0;
            paint.setColor(u02);
            canvas.drawRect(f2, j0() - 1.0f, f3, j0(), paint);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view;
        int actionMasked = motionEvent.getActionMasked();
        d1a d1aVar = this.a;
        if (actionMasked == 0) {
            this.i0 = true;
            v61 v61Var = this.h0;
            if (v61Var == null && (view = d1aVar.Q) != null) {
                v61Var = new v61(view);
                this.h0 = v61Var;
            }
            if (v61Var != null) {
                v61Var.c(true);
            }
            return true;
        } else if (actionMasked == 1) {
            if (!this.i0) {
                return false;
            }
            this.i0 = false;
            v61 v61Var2 = this.h0;
            if (v61Var2 != null) {
                v61Var2.c(false);
            }
            View view2 = d1aVar.Q;
            if (view2 != null) {
                view2.playSoundEffect(0);
            }
            k0();
            return true;
        } else {
            if (actionMasked == 3) {
                this.i0 = false;
                v61 v61Var3 = this.h0;
                if (v61Var3 != null) {
                    v61Var3.c(false);
                }
            }
            return this.i0;
        }
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        int i4 = i - this.a.S;
        c1a c1aVar = this.d0;
        c1aVar.c = (cm.M(53.0f) + i4) - c1aVar.f;
        c1aVar.d = cm.M(14.0f) + i2;
        c1aVar.e = i3;
    }

    public final int j0() {
        return ny6.c(12.66f, this.d0.b.getHeight() + cm.M(14.0f), cm.M(27.82f));
    }

    public final void k0() {
        float f;
        d1a d1aVar = this.a;
        d1aVar.W();
        TL_iv.pageBlockDetails pageblockdetails = this.c0;
        boolean z = pageblockdetails.open;
        pageblockdetails.open = !z;
        if (!z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.f0.a(f);
        d1aVar.s = true;
        d1aVar.P();
        View view = d1aVar.Q;
        if (view != null) {
            view.invalidate();
        }
        bf2 bf2Var = d1aVar.E;
        ve2 ve2Var = d1aVar.F;
        if (bf2Var != null && ve2Var != null) {
            ve2Var.q1(bf2Var, true, true);
        }
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, this.d0, this.e0);
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        c1a c1aVar = this.d0;
        if (c1aVar.o(characterStyle, qz9Var)) {
            Rect rect = this.b;
            qz9Var.e = (cm.M(53.0f) + (rect.left - this.a.S)) - c1aVar.f;
            qz9Var.f = cm.M(14.0f) + i + rect.top;
            return true;
        }
        return false;
    }
}
