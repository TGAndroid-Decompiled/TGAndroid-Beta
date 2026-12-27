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
public abstract class b01 extends FrameLayout implements hrd {
    public float H;
    public boolean I;
    public final Paint J;
    public final d01 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final ai9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public b01(d01 d01Var, Context context) {
        super(context);
        this.K = d01Var;
        this.a = null;
        this.d = -1;
        this.e = false;
        this.f = false;
        this.h = null;
        this.r = new Rect();
        this.s = new Paint();
        this.y = 0.0f;
        this.H = 0.0f;
        this.J = new Paint(1);
        this.n = new ai9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.K.l0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        this.K.x(hashSet);
    }

    public final void b(float f, float f2) {
        d01 d01Var = this.K;
        float translationY = d01Var.b.getTranslationY();
        if ((translationY < an.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new zz0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(d01Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / an.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(d93.f);
            this.h.addListener(new a01(this, (byte) 0));
            e38.e().k(e38.l1, 512);
            this.h.start();
            return;
        }
        d01Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        d01 d01Var = this.K;
        if (i2 >= 26) {
            int i3 = d01Var.H0;
            if (i3 >= 0) {
                paint.setColor(ord.u0(i3, d01Var.K0));
            } else {
                paint.setColor(d01Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!d01Var.W0 || d01Var.b.getVisibility() == 0) {
            boolean z = d01Var.h;
            float f2 = 0.0f;
            if ((z && d01Var.U != 0) || d01Var.G0 != 0.0f) {
                if (z) {
                    i = d01Var.I();
                } else {
                    i = 0;
                }
                if (!d01Var.s && (i2 < 29 || d01Var.H() <= 0)) {
                    max = 0.0f;
                } else if (d01Var.r) {
                    max = Math.max(0.0f, Math.min(i - d01Var.G0, d01Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, d01Var.I() - (d01Var.b.getMeasuredHeight() - d01Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (d01Var.W0) {
                    f *= d01Var.b.getAlpha();
                }
                boolean z2 = d01Var.W0;
                ViewGroup viewGroup = d01Var.b;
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
                canvas.drawRect(d01Var.v0 + i4, ((getMeasuredHeight() - i) + max) - d01Var.G0, d01Var.b.getRight() - d01Var.v0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = d01Var.g1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float T0 = an.T0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * T0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + d01Var.v0, ((getMeasuredHeight() - i) + f2) - d01Var.G0, d01Var.b.getRight() - d01Var.v0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        d01 d01Var = this.K;
        uz0 uz0Var = d01Var.c;
        int i = d01Var.k0;
        if (!d01Var.L) {
            if (!d01Var.Z(motionEvent)) {
                if (!d01Var.B(motionEvent) && !this.I) {
                    if (d01Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (d01Var.Q(this.b, y)) {
                            d01Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (d01Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!d01Var.F0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            d01Var.b.setTranslationY(Math.max(max, 0.0f));
                            d01Var.b0();
                            this.c = (int) motionEvent.getY();
                            uz0Var.invalidate();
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
                    this.I = true;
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
                    if (!d01Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.H + x;
                        this.H = f2;
                        d01Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        uz0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.H < d01Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.H, 0.0f);
                        this.H = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new zz0(this, (byte) 1));
                        ofFloat.addListener(new a01(this, (byte) 1));
                        ofFloat.setInterpolator(d93.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new zz0(this, (byte) 2));
                        ofFloat2.addListener(new a01(this, (byte) 2));
                        d93 d93Var = d93.h;
                        ofFloat2.setInterpolator(d93Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new zz0(this, (byte) 3));
                        ofFloat3.setInterpolator(d93Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.I = false;
                }
                if ((z || !this.e) && !this.f && (d01Var.z() || d01Var.B(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b01.dispatchDraw(android.graphics.Canvas):void");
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
        d01 d01Var = this.K;
        int i4 = 0;
        if (alpha < 255 && d01Var.h) {
            float f = 0.0f;
            if (d01Var.s || (Build.VERSION.SDK_INT >= 29 && d01Var.H() > 0)) {
                f = Math.max(0.0f, d01Var.I() - (d01Var.b.getMeasuredHeight() - d01Var.b.getTranslationY()));
            }
            if (d01Var.h) {
                i3 = d01Var.I();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(d01Var.b.getLeft() + d01Var.v0, ((getMeasuredHeight() - i3) + f) - d01Var.G0, d01Var.b.getRight() - d01Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (d01Var.h && d01Var.f != null && d01Var.e != 0) {
            int i5 = d01Var.d0;
            if (i5 >= 0) {
                i = ord.u0(i5, d01Var.K0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = d01Var.b.getLeft() + d01Var.v0;
            int measuredHeight = getMeasuredHeight() - d01Var.e;
            if (d01Var.h) {
                i2 = d01Var.I();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = d01Var.b.getRight() - d01Var.v0;
            int measuredHeight2 = getMeasuredHeight();
            if (d01Var.h) {
                i4 = d01Var.I();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        d01Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d01 d01Var = this.K;
        if (!d01Var.z() && !d01Var.B(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b01.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b01.onMeasure(int, int):void");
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
        d01 d01Var = this.K;
        if (!d01Var.L && d01Var.s0) {
            a();
            float translationY = d01Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                d01Var.b.setTranslationY(f);
                d01Var.b0();
                d01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        d01 d01Var = this.K;
        if (!d01Var.L && d01Var.s0) {
            a();
            if (i4 != 0) {
                float translationY = d01Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                d01Var.b.setTranslationY(translationY);
                d01Var.b0();
                d01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        d01 d01Var = this.K;
        if (!d01Var.L && d01Var.s0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        d01 d01Var = this.K;
        if (!d01Var.L && d01Var.s0 && i == 2 && !d01Var.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        d01 d01Var = this.K;
        if (!d01Var.L && d01Var.s0) {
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
        d01 d01Var = this.K;
        try {
            int i = d01.j1;
            d01Var.y0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        d01Var.m0();
    }
}
