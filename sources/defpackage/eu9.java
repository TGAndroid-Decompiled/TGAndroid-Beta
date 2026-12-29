package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import org.telegram.tgnet.tl.TL_iv;
public final class eu9 extends tt9 {
    public final TL_iv.pageBlockMath c0;
    public final Bitmap d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public int j0;
    public float k0;
    public int l0;
    public boolean m0;
    public int n0;
    public final Paint o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public OverScroller s0;
    public final hw6 t0;

    public eu9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockMath pageblockmath) {
        super(xu9Var, rect, i);
        r66 r66Var;
        this.o0 = new Paint(3);
        this.t0 = new hw6(this, (byte) 23);
        this.c0 = pageblockmath;
        int i2 = this.c;
        this.g0 = i2;
        if (!TextUtils.isEmpty(pageblockmath.source)) {
            r66Var = r66.a(pageblockmath.source, nm.M(xu9Var.M + 4), false);
        } else {
            r66Var = null;
        }
        if (r66Var != null) {
            this.d0 = r66Var.a;
            this.e0 = r66Var.b;
            this.f0 = r66Var.c;
        }
        int M = this.e0 + (nm.M(0.0f) << 1);
        this.h0 = M;
        this.i0 = Math.max(0, M - i2);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.f0 + (nm.M(8.0f) << 1) + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.g0, this.h0) + rect.left + rect.right;
    }

    @Override
    public final boolean Q() {
        if (!this.m0) {
            OverScroller overScroller = this.s0;
            if (overScroller == null || overScroller.isFinished()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        float f;
        Canvas canvas2;
        int i2;
        int i3;
        Bitmap bitmap = this.d0;
        if (bitmap == null) {
            return;
        }
        xu9 xu9Var = this.a;
        boolean D = xu9Var.D();
        cl2 cl2Var = xu9Var.z;
        if (D) {
            i = yle.Qc;
        } else {
            i = yle.Pc;
        }
        int u0 = yle.u0(i, xu9Var.D);
        Paint paint = this.o0;
        paint.setColor(u0);
        int M = this.f0 + (nm.M(8.0f) << 1);
        int i4 = this.i0;
        Rect rect = this.b;
        if (i4 > 0) {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(-xu9Var.S, 0.0f, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, M, 255, 31);
            canvas2.save();
            canvas2.translate(nm.M(0.0f) - this.j0, nm.M(8.0f));
        } else {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.save();
            canvas2.translate(((xu9Var.C / 2.0f) - rect.left) - (this.e0 / 2.0f), nm.M(8.0f));
        }
        float f2 = f;
        canvas2.drawBitmap(bitmap, f2, f2, paint);
        if (i4 > 0) {
            canvas2.restore();
            RectF rectF = nm.P;
            float f3 = M;
            rectF.set(-xu9Var.S, f2, nm.M(12.0f) + i2, f3);
            cl2Var.l(canvas2, rectF, 0, 1.0f);
            rectF.set(i3 - nm.M(12.0f), f2, ((xu9Var.C + xu9Var.T) - rect.left) - rect.right, f3);
            cl2Var.l(canvas2, rectF, 2, 1.0f);
        }
        canvas2.restore();
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int i = 0;
        int i2 = this.i0;
        if (i2 > 0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (this.n0 == 0 && (view = this.b0) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.n0 = viewConfiguration.getScaledTouchSlop();
                    this.p0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.q0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                OverScroller overScroller = this.s0;
                if (overScroller == null && this.b0 != null) {
                    overScroller = new OverScroller(this.b0.getContext());
                    this.s0 = overScroller;
                }
                if (overScroller != null && !overScroller.isFinished()) {
                    this.s0.forceFinished(true);
                }
                this.k0 = motionEvent.getX();
                this.l0 = this.j0;
                this.m0 = false;
                VelocityTracker velocityTracker2 = this.r0;
                if (velocityTracker2 == null) {
                    this.r0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.r0.addMovement(motionEvent);
                return true;
            } else if (actionMasked == 2) {
                VelocityTracker velocityTracker3 = this.r0;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.k0;
                if (!this.m0 && Math.abs(x) > this.n0) {
                    this.m0 = true;
                    b0(true);
                }
                if (this.m0) {
                    int i3 = (int) (this.l0 - x);
                    if (i3 >= 0) {
                        i = i3;
                    }
                    if (i <= i2) {
                        i2 = i;
                    }
                    if (i2 != this.j0) {
                        this.j0 = i2;
                        View view2 = this.b0;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.m0;
                this.m0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.r0) != null && this.s0 != null && this.b0 != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.r0.computeCurrentVelocity(1000, this.q0);
                        float f = -this.r0.getXVelocity();
                        if (Math.abs(f) > this.p0) {
                            this.s0.fling(this.j0, 0, (int) f, 0, 0, this.i0, 0, 0);
                            this.b0.postOnAnimation(this.t0);
                        }
                    }
                }
                VelocityTracker velocityTracker4 = this.r0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.r0 = null;
                }
                if (z || actionMasked == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        TL_iv.pageBlockMath pageblockmath = this.c0;
        if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
            spannableStringBuilder.append((CharSequence) pageblockmath.source);
        }
    }
}
