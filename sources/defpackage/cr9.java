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
public final class cr9 extends rq9 {
    public final TL_iv.pageBlockMath Z;
    public final Bitmap a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public int g0;
    public float h0;
    public int i0;
    public boolean j0;
    public int k0;
    public final Paint l0;
    public int m0;
    public int n0;
    public VelocityTracker o0;
    public OverScroller p0;
    public final k97 q0;

    public cr9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockMath pageblockmath) {
        super(vr9Var, rect, i);
        x36 x36Var;
        this.l0 = new Paint(3);
        this.q0 = new k97(this, (byte) 20);
        this.Z = pageblockmath;
        int i2 = this.c;
        this.d0 = i2;
        if (!TextUtils.isEmpty(pageblockmath.source)) {
            x36Var = x36.a(pageblockmath.source, pl.M(vr9Var.M + 4), false);
        } else {
            x36Var = null;
        }
        if (x36Var != null) {
            this.a0 = x36Var.a;
            this.b0 = x36Var.b;
            this.c0 = x36Var.c;
        }
        int M = this.b0 + (pl.M(0.0f) << 1);
        this.e0 = M;
        this.f0 = Math.max(0, M - i2);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.c0 + (pl.M(8.0f) << 1) + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return Math.min(this.d0, this.e0) + rect.left + rect.right;
    }

    @Override
    public final boolean R() {
        if (!this.j0) {
            OverScroller overScroller = this.p0;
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
        Bitmap bitmap = this.a0;
        if (bitmap == null) {
            return;
        }
        vr9 vr9Var = this.a;
        boolean D = vr9Var.D();
        oo3 oo3Var = vr9Var.z;
        if (D) {
            i = lvb.Wc;
        } else {
            i = lvb.Vc;
        }
        int v0 = lvb.v0(i, vr9Var.D);
        Paint paint = this.l0;
        paint.setColor(v0);
        int M = this.c0 + (pl.M(8.0f) << 1);
        int i4 = this.f0;
        Rect rect = this.b;
        if (i4 > 0) {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(-vr9Var.S, 0.0f, ((vr9Var.C + vr9Var.T) - rect.left) - rect.right, M, 255, 31);
            canvas2.save();
            canvas2.translate(pl.M(0.0f) - this.g0, pl.M(8.0f));
        } else {
            f = 0.0f;
            canvas2 = canvas;
            canvas2.save();
            canvas2.translate(((vr9Var.C / 2.0f) - rect.left) - (this.b0 / 2.0f), pl.M(8.0f));
        }
        float f2 = f;
        canvas2.drawBitmap(bitmap, f2, f2, paint);
        if (i4 > 0) {
            canvas2.restore();
            RectF rectF = pl.P;
            float f3 = M;
            rectF.set(-vr9Var.S, f2, pl.M(12.0f) + i2, f3);
            oo3Var.r(canvas2, rectF, 0, 1.0f);
            rectF.set(i3 - pl.M(12.0f), f2, ((vr9Var.C + vr9Var.T) - rect.left) - rect.right, f3);
            oo3Var.r(canvas2, rectF, 2, 1.0f);
        }
        canvas2.restore();
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View view;
        int i = 0;
        int i2 = this.f0;
        if (i2 > 0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (this.k0 == 0 && (view = this.Y) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.k0 = viewConfiguration.getScaledTouchSlop();
                    this.m0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.n0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                OverScroller overScroller = this.p0;
                if (overScroller == null && this.Y != null) {
                    overScroller = new OverScroller(this.Y.getContext());
                    this.p0 = overScroller;
                }
                if (overScroller != null && !overScroller.isFinished()) {
                    this.p0.forceFinished(true);
                }
                this.h0 = motionEvent.getX();
                this.i0 = this.g0;
                this.j0 = false;
                VelocityTracker velocityTracker2 = this.o0;
                if (velocityTracker2 == null) {
                    this.o0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.o0.addMovement(motionEvent);
                return true;
            } else if (actionMasked == 2) {
                VelocityTracker velocityTracker3 = this.o0;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                float x = motionEvent.getX() - this.h0;
                if (!this.j0 && Math.abs(x) > this.k0) {
                    this.j0 = true;
                    b0(true);
                }
                if (this.j0) {
                    int i3 = (int) (this.i0 - x);
                    if (i3 >= 0) {
                        i = i3;
                    }
                    if (i <= i2) {
                        i2 = i;
                    }
                    if (i2 != this.g0) {
                        this.g0 = i2;
                        View view2 = this.Y;
                        if (view2 != null) {
                            view2.invalidate();
                            return true;
                        }
                    }
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                boolean z = this.j0;
                this.j0 = false;
                if (z) {
                    b0(false);
                    if (actionMasked == 1 && (velocityTracker = this.o0) != null && this.p0 != null && this.Y != null) {
                        velocityTracker.addMovement(motionEvent);
                        this.o0.computeCurrentVelocity(1000, this.n0);
                        float f = -this.o0.getXVelocity();
                        if (Math.abs(f) > this.m0) {
                            this.p0.fling(this.g0, 0, (int) f, 0, 0, this.f0, 0, 0);
                            this.Y.postOnAnimation(this.q0);
                        }
                    }
                }
                VelocityTracker velocityTracker4 = this.o0;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.o0 = null;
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
        TL_iv.pageBlockMath pageblockmath = this.Z;
        if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
            spannableStringBuilder.append((CharSequence) pageblockmath.source);
        }
    }
}
