package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.camera.CameraView;
public abstract class py0 extends FrameLayout implements h0c {
    public float E;
    public boolean F;
    public final Paint G;
    public final ry0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final mb9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public py0(ry0 ry0Var, Context context) {
        super(context);
        this.H = ry0Var;
        this.a = null;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.h = null;
        this.r = new Rect();
        this.s = new Paint();
        this.y = 0.0f;
        this.E = 0.0f;
        this.G = new Paint(1);
        this.n = new mb9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.H.k0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        this.H.x(hashSet);
    }

    public final void b(float f, float f2) {
        ry0 ry0Var = this.H;
        float translationY = ry0Var.b.getTranslationY();
        if ((translationY < bm.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ny0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(ry0Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / bm.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(a73.f);
            this.h.addListener(new oy0(this, (byte) 0));
            xw7.e().k(xw7.l1, 512);
            this.h.start();
            return;
        }
        ry0Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        ry0 ry0Var = this.H;
        if (i2 >= 26) {
            int i3 = ry0Var.E0;
            if (i3 >= 0) {
                paint.setColor(p0c.u0(i3, ry0Var.H0));
            } else {
                paint.setColor(ry0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!ry0Var.T0 || ry0Var.b.getVisibility() == 0) {
            boolean z = ry0Var.h;
            float f2 = 0.0f;
            if ((z && ry0Var.R != 0) || ry0Var.D0 != 0.0f) {
                if (z) {
                    i = ry0Var.J();
                } else {
                    i = 0;
                }
                if (!ry0Var.s && (i2 < 29 || ry0Var.I() <= 0)) {
                    max = 0.0f;
                } else if (ry0Var.r) {
                    max = Math.max(0.0f, Math.min(i - ry0Var.D0, ry0Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, ry0Var.J() - (ry0Var.b.getMeasuredHeight() - ry0Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (ry0Var.T0) {
                    f *= ry0Var.b.getAlpha();
                }
                boolean z2 = ry0Var.T0;
                ViewGroup viewGroup = ry0Var.b;
                if (z2) {
                    left = (int) viewGroup.getX();
                } else {
                    left = viewGroup.getLeft();
                }
                int i4 = left;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 < 0) {
                    paint.setAlpha((int) (alpha * f));
                }
                canvas.drawRect(ry0Var.s0 + i4, ((getMeasuredHeight() - i) + max) - ry0Var.D0, ry0Var.b.getRight() - ry0Var.s0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = ry0Var.d1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float T0 = bm.T0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * T0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + ry0Var.s0, ((getMeasuredHeight() - i) + f2) - ry0Var.D0, ry0Var.b.getRight() - ry0Var.s0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        ry0 ry0Var = this.H;
        iy0 iy0Var = ry0Var.c;
        int i = ry0Var.h0;
        if (!ry0Var.I) {
            if (!ry0Var.Z(motionEvent)) {
                if (!ry0Var.D(motionEvent) && !this.F) {
                    if (ry0Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (ry0Var.R(this.b, y)) {
                            ry0Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (ry0Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!ry0Var.C0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            ry0Var.b.setTranslationY(Math.max(max, 0.0f));
                            ry0Var.b0();
                            this.c = (int) motionEvent.getY();
                            iy0Var.invalidate();
                        }
                    } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                        VelocityTracker velocityTracker2 = this.a;
                        if (velocityTracker2 == null) {
                            velocityTracker2 = VelocityTracker.obtain();
                            this.a = velocityTracker2;
                        }
                        velocityTracker2.computeCurrentVelocity(1000);
                        if (!this.f && this.y <= 0.0f) {
                            this.e = false;
                        } else {
                            b(this.a.getXVelocity(), this.a.getYVelocity());
                        }
                        this.f = false;
                        VelocityTracker velocityTracker3 = this.a;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.a = null;
                        }
                        this.d = -1;
                    }
                } else if (motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                    this.F = true;
                    this.b = (int) motionEvent.getX();
                    this.c = (int) motionEvent.getY();
                    this.d = motionEvent.getPointerId(0);
                    this.e = true;
                    a();
                } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    float x = motionEvent.getX() - this.b;
                    float y3 = motionEvent.getY() - this.c;
                    VelocityTracker velocityTracker4 = this.a;
                    if (velocityTracker4 == null) {
                        velocityTracker4 = VelocityTracker.obtain();
                        this.a = velocityTracker4;
                    }
                    velocityTracker4.addMovement(motionEvent);
                    if (!ry0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.E + x;
                        this.E = f2;
                        ry0Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        iy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.E < ry0Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.E, 0.0f);
                        this.E = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new ny0(this, (byte) 1));
                        ofFloat.addListener(new oy0(this, (byte) 1));
                        ofFloat.setInterpolator(a73.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new ny0(this, (byte) 2));
                        ofFloat2.addListener(new oy0(this, (byte) 2));
                        a73 a73Var = a73.h;
                        ofFloat2.setInterpolator(a73Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new ny0(this, (byte) 3));
                        ofFloat3.setInterpolator(a73Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.F = false;
                }
                if ((z || !this.e) && !this.f && (ry0Var.A() || ry0Var.D(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py0.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view instanceof CameraView) {
            return super.drawChild(canvas, view, j);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public int getNestedScrollAxes() {
        return this.n.b();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        int i;
        int i2;
        int i3;
        Paint paint = this.s;
        int alpha = paint.getAlpha();
        ry0 ry0Var = this.H;
        int i4 = 0;
        if (alpha < 255 && ry0Var.h) {
            float f = 0.0f;
            if (ry0Var.s || (Build.VERSION.SDK_INT >= 29 && ry0Var.I() > 0)) {
                f = Math.max(0.0f, ry0Var.J() - (ry0Var.b.getMeasuredHeight() - ry0Var.b.getTranslationY()));
            }
            if (ry0Var.h) {
                i3 = ry0Var.J();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(ry0Var.b.getLeft() + ry0Var.s0, ((getMeasuredHeight() - i3) + f) - ry0Var.D0, ry0Var.b.getRight() - ry0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (ry0Var.h && ry0Var.f != null && ry0Var.e != 0) {
            int i5 = ry0Var.a0;
            if (i5 >= 0) {
                i = p0c.u0(i5, ry0Var.H0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = ry0Var.b.getLeft() + ry0Var.s0;
            int measuredHeight = getMeasuredHeight() - ry0Var.e;
            if (ry0Var.h) {
                i2 = ry0Var.J();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = ry0Var.b.getRight() - ry0Var.s0;
            int measuredHeight2 = getMeasuredHeight();
            if (ry0Var.h) {
                i4 = ry0Var.J();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        ry0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ry0 ry0Var = this.H;
        if (!ry0Var.A() && !ry0Var.D(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py0.onMeasure(int, int):void");
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ry0 ry0Var = this.H;
        if (!ry0Var.I && ry0Var.p0) {
            a();
            float translationY = ry0Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                ry0Var.b.setTranslationY(f);
                ry0Var.b0();
                ry0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ry0 ry0Var = this.H;
        if (!ry0Var.I && ry0Var.p0) {
            a();
            if (i4 != 0) {
                float translationY = ry0Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                ry0Var.b.setTranslationY(translationY);
                ry0Var.b0();
                ry0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        ry0 ry0Var = this.H;
        if (!ry0Var.I && ry0Var.p0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ry0 ry0Var = this.H;
        if (!ry0Var.I && ry0Var.p0 && i == 2 && !ry0Var.A()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        ry0 ry0Var = this.H;
        if (!ry0Var.I && ry0Var.p0) {
            b(0.0f, 0.0f);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent, false);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.e && !this.f) {
            d(null, false);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public final void updateColors() {
        ry0 ry0Var = this.H;
        try {
            int i = ry0.g1;
            ry0Var.y0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        ry0Var.l0();
    }
}
