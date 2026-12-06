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
public abstract class oy0 extends FrameLayout implements kvb {
    public float E;
    public boolean F;
    public final Paint G;
    public final qy0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final n79 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public oy0(qy0 qy0Var, Context context) {
        super(context);
        this.H = qy0Var;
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
        this.n = new n79((byte) 3);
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
        this.H.y(hashSet);
    }

    public final void b(float f, float f2) {
        qy0 qy0Var = this.H;
        float translationY = qy0Var.b.getTranslationY();
        if ((translationY < ul.b1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new my0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(qy0Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / ul.b1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(n63.f);
            this.h.addListener(new ny0(this, (byte) 0));
            yt7.e().k(yt7.l1, 512);
            this.h.start();
            return;
        }
        qy0Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        qy0 qy0Var = this.H;
        if (i2 >= 26) {
            int i3 = qy0Var.E0;
            if (i3 >= 0) {
                paint.setColor(svb.w0(i3, qy0Var.H0));
            } else {
                paint.setColor(qy0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!qy0Var.T0 || qy0Var.b.getVisibility() == 0) {
            boolean z = qy0Var.h;
            float f2 = 0.0f;
            if ((z && qy0Var.R != 0) || qy0Var.D0 != 0.0f) {
                if (z) {
                    i = qy0Var.K();
                } else {
                    i = 0;
                }
                if (!qy0Var.s && (i2 < 29 || qy0Var.I() <= 0)) {
                    max = 0.0f;
                } else if (qy0Var.r) {
                    max = Math.max(0.0f, Math.min(i - qy0Var.D0, qy0Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, qy0Var.K() - (qy0Var.b.getMeasuredHeight() - qy0Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (qy0Var.T0) {
                    f *= qy0Var.b.getAlpha();
                }
                boolean z2 = qy0Var.T0;
                ViewGroup viewGroup = qy0Var.b;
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
                canvas.drawRect(qy0Var.s0 + i4, ((getMeasuredHeight() - i) + max) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = qy0Var.d1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float R0 = ul.R0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * R0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + qy0Var.s0, ((getMeasuredHeight() - i) + f2) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        qy0 qy0Var = this.H;
        hy0 hy0Var = qy0Var.c;
        int i = qy0Var.h0;
        if (!qy0Var.I) {
            if (!qy0Var.Z(motionEvent)) {
                if (!qy0Var.D(motionEvent) && !this.F) {
                    if (qy0Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (qy0Var.R(this.b, y)) {
                            qy0Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (qy0Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!qy0Var.C0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            qy0Var.b.setTranslationY(Math.max(max, 0.0f));
                            qy0Var.b0();
                            this.c = (int) motionEvent.getY();
                            hy0Var.invalidate();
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
                    if (!qy0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.E + x;
                        this.E = f2;
                        qy0Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        hy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.E < qy0Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.E, 0.0f);
                        this.E = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new my0(this, (byte) 1));
                        ofFloat.addListener(new ny0(this, (byte) 1));
                        ofFloat.setInterpolator(n63.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new my0(this, (byte) 2));
                        ofFloat2.addListener(new ny0(this, (byte) 2));
                        n63 n63Var = n63.h;
                        ofFloat2.setInterpolator(n63Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new my0(this, (byte) 3));
                        ofFloat3.setInterpolator(n63Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.F = false;
                }
                if ((z || !this.e) && !this.f && (qy0Var.A() || qy0Var.D(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.dispatchDraw(android.graphics.Canvas):void");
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
        qy0 qy0Var = this.H;
        int i4 = 0;
        if (alpha < 255 && qy0Var.h) {
            float f = 0.0f;
            if (qy0Var.s || (Build.VERSION.SDK_INT >= 29 && qy0Var.I() > 0)) {
                f = Math.max(0.0f, qy0Var.K() - (qy0Var.b.getMeasuredHeight() - qy0Var.b.getTranslationY()));
            }
            if (qy0Var.h) {
                i3 = qy0Var.K();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(qy0Var.b.getLeft() + qy0Var.s0, ((getMeasuredHeight() - i3) + f) - qy0Var.D0, qy0Var.b.getRight() - qy0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (qy0Var.h && qy0Var.f != null && qy0Var.e != 0) {
            int i5 = qy0Var.a0;
            if (i5 >= 0) {
                i = svb.w0(i5, qy0Var.H0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = qy0Var.b.getLeft() + qy0Var.s0;
            int measuredHeight = getMeasuredHeight() - qy0Var.e;
            if (qy0Var.h) {
                i2 = qy0Var.K();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = qy0Var.b.getRight() - qy0Var.s0;
            int measuredHeight2 = getMeasuredHeight();
            if (qy0Var.h) {
                i4 = qy0Var.K();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        qy0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qy0 qy0Var = this.H;
        if (!qy0Var.A() && !qy0Var.D(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.onMeasure(int, int):void");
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
        qy0 qy0Var = this.H;
        if (!qy0Var.I && qy0Var.p0) {
            a();
            float translationY = qy0Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                qy0Var.b.setTranslationY(f);
                qy0Var.b0();
                qy0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        qy0 qy0Var = this.H;
        if (!qy0Var.I && qy0Var.p0) {
            a();
            if (i4 != 0) {
                float translationY = qy0Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                qy0Var.b.setTranslationY(translationY);
                qy0Var.b0();
                qy0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        qy0 qy0Var = this.H;
        if (!qy0Var.I && qy0Var.p0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        qy0 qy0Var = this.H;
        if (!qy0Var.I && qy0Var.p0 && i == 2 && !qy0Var.A()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        qy0 qy0Var = this.H;
        if (!qy0Var.I && qy0Var.p0) {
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
        qy0 qy0Var = this.H;
        try {
            int i = qy0.g1;
            qy0Var.x0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        qy0Var.l0();
    }
}
