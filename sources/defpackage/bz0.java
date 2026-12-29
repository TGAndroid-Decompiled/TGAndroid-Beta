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
public abstract class bz0 extends FrameLayout implements rle {
    public float H;
    public boolean I;
    public final Paint J;
    public final dz0 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final ua9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public bz0(dz0 dz0Var, Context context) {
        super(context);
        this.K = dz0Var;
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
        this.n = new ua9((byte) 3);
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
        dz0 dz0Var = this.K;
        float translationY = dz0Var.b.getTranslationY();
        if ((translationY < nm.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new zy0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(dz0Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / nm.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(i63.f);
            this.h.addListener(new az0(this, (byte) 0));
            ex7.e().k(ex7.l1, 512);
            this.h.start();
            return;
        }
        dz0Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        dz0 dz0Var = this.K;
        if (i2 >= 26) {
            int i3 = dz0Var.H0;
            if (i3 >= 0) {
                paint.setColor(yle.u0(i3, dz0Var.K0));
            } else {
                paint.setColor(dz0Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!dz0Var.W0 || dz0Var.b.getVisibility() == 0) {
            boolean z = dz0Var.h;
            float f2 = 0.0f;
            if ((z && dz0Var.U != 0) || dz0Var.G0 != 0.0f) {
                if (z) {
                    i = dz0Var.J();
                } else {
                    i = 0;
                }
                if (!dz0Var.s && (i2 < 29 || dz0Var.I() <= 0)) {
                    max = 0.0f;
                } else if (dz0Var.r) {
                    max = Math.max(0.0f, Math.min(i - dz0Var.G0, dz0Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, dz0Var.J() - (dz0Var.b.getMeasuredHeight() - dz0Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (dz0Var.W0) {
                    f *= dz0Var.b.getAlpha();
                }
                boolean z2 = dz0Var.W0;
                ViewGroup viewGroup = dz0Var.b;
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
                canvas.drawRect(dz0Var.v0 + i4, ((getMeasuredHeight() - i) + max) - dz0Var.G0, dz0Var.b.getRight() - dz0Var.v0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = dz0Var.g1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float T0 = nm.T0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * T0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + dz0Var.v0, ((getMeasuredHeight() - i) + f2) - dz0Var.G0, dz0Var.b.getRight() - dz0Var.v0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        dz0 dz0Var = this.K;
        uy0 uy0Var = dz0Var.c;
        int i = dz0Var.k0;
        if (!dz0Var.L) {
            if (!dz0Var.a0(motionEvent)) {
                if (!dz0Var.B(motionEvent) && !this.I) {
                    if (dz0Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (dz0Var.Q(this.b, y)) {
                            dz0Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (dz0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!dz0Var.F0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            dz0Var.b.setTranslationY(Math.max(max, 0.0f));
                            dz0Var.c0();
                            this.c = (int) motionEvent.getY();
                            uy0Var.invalidate();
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
                    if (!dz0Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.H + x;
                        this.H = f2;
                        dz0Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        uy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.H < dz0Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.H, 0.0f);
                        this.H = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new zy0(this, (byte) 1));
                        ofFloat.addListener(new az0(this, (byte) 1));
                        ofFloat.setInterpolator(i63.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new zy0(this, (byte) 2));
                        ofFloat2.addListener(new az0(this, (byte) 2));
                        i63 i63Var = i63.h;
                        ofFloat2.setInterpolator(i63Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new zy0(this, (byte) 3));
                        ofFloat3.setInterpolator(i63Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.I = false;
                }
                if ((z || !this.e) && !this.f && (dz0Var.z() || dz0Var.B(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.dispatchDraw(android.graphics.Canvas):void");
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
        dz0 dz0Var = this.K;
        int i4 = 0;
        if (alpha < 255 && dz0Var.h) {
            float f = 0.0f;
            if (dz0Var.s || (Build.VERSION.SDK_INT >= 29 && dz0Var.I() > 0)) {
                f = Math.max(0.0f, dz0Var.J() - (dz0Var.b.getMeasuredHeight() - dz0Var.b.getTranslationY()));
            }
            if (dz0Var.h) {
                i3 = dz0Var.J();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(dz0Var.b.getLeft() + dz0Var.v0, ((getMeasuredHeight() - i3) + f) - dz0Var.G0, dz0Var.b.getRight() - dz0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (dz0Var.h && dz0Var.f != null && dz0Var.e != 0) {
            int i5 = dz0Var.d0;
            if (i5 >= 0) {
                i = yle.u0(i5, dz0Var.K0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = dz0Var.b.getLeft() + dz0Var.v0;
            int measuredHeight = getMeasuredHeight() - dz0Var.e;
            if (dz0Var.h) {
                i2 = dz0Var.J();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = dz0Var.b.getRight() - dz0Var.v0;
            int measuredHeight2 = getMeasuredHeight();
            if (dz0Var.h) {
                i4 = dz0Var.J();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        dz0Var.Y();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dz0 dz0Var = this.K;
        if (!dz0Var.z() && !dz0Var.B(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz0.onMeasure(int, int):void");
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
        dz0 dz0Var = this.K;
        if (!dz0Var.L && dz0Var.s0) {
            a();
            float translationY = dz0Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                dz0Var.b.setTranslationY(f);
                dz0Var.c0();
                dz0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dz0 dz0Var = this.K;
        if (!dz0Var.L && dz0Var.s0) {
            a();
            if (i4 != 0) {
                float translationY = dz0Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                dz0Var.b.setTranslationY(translationY);
                dz0Var.c0();
                dz0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        dz0 dz0Var = this.K;
        if (!dz0Var.L && dz0Var.s0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        dz0 dz0Var = this.K;
        if (!dz0Var.L && dz0Var.s0 && i == 2 && !dz0Var.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        dz0 dz0Var = this.K;
        if (!dz0Var.L && dz0Var.s0) {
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
        dz0 dz0Var = this.K;
        try {
            int i = dz0.j1;
            dz0Var.y0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        dz0Var.m0();
    }
}
