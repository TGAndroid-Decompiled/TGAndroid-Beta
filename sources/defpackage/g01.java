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
public abstract class g01 extends FrameLayout implements e8c {
    public float H;
    public boolean I;
    public final Paint J;
    public final i01 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final gi9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public g01(i01 i01Var, Context context) {
        super(context);
        this.K = i01Var;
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
        this.n = new gi9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        this.K.k0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        this.K.y(hashSet);
    }

    public final void b(float f, float f2) {
        i01 i01Var = this.K;
        float translationY = i01Var.b.getTranslationY();
        if ((translationY < cn.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new e01(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(i01Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / cn.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(m93.f);
            this.h.addListener(new f01(this, (byte) 0));
            j38.e().k(j38.l1, 512);
            this.h.start();
            return;
        }
        i01Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        i01 i01Var = this.K;
        if (i2 >= 26) {
            int i3 = i01Var.H0;
            if (i3 >= 0) {
                paint.setColor(l8c.u0(i3, i01Var.K0));
            } else {
                paint.setColor(i01Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!i01Var.W0 || i01Var.b.getVisibility() == 0) {
            boolean z = i01Var.h;
            float f2 = 0.0f;
            if ((z && i01Var.U != 0) || i01Var.G0 != 0.0f) {
                if (z) {
                    i = i01Var.J();
                } else {
                    i = 0;
                }
                if (!i01Var.s && (i2 < 29 || i01Var.I() <= 0)) {
                    max = 0.0f;
                } else if (i01Var.r) {
                    max = Math.max(0.0f, Math.min(i - i01Var.G0, i01Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, i01Var.J() - (i01Var.b.getMeasuredHeight() - i01Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (i01Var.W0) {
                    f *= i01Var.b.getAlpha();
                }
                boolean z2 = i01Var.W0;
                ViewGroup viewGroup = i01Var.b;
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
                canvas.drawRect(i01Var.v0 + i4, ((getMeasuredHeight() - i) + max) - i01Var.G0, i01Var.b.getRight() - i01Var.v0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = i01Var.g1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float T0 = cn.T0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * T0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + i01Var.v0, ((getMeasuredHeight() - i) + f2) - i01Var.G0, i01Var.b.getRight() - i01Var.v0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        i01 i01Var = this.K;
        zz0 zz0Var = i01Var.c;
        int i = i01Var.k0;
        if (!i01Var.L) {
            if (!i01Var.Z(motionEvent)) {
                if (!i01Var.C(motionEvent) && !this.I) {
                    if (i01Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (i01Var.Q(this.b, y)) {
                            i01Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (i01Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!i01Var.F0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            i01Var.b.setTranslationY(Math.max(max, 0.0f));
                            i01Var.b0();
                            this.c = (int) motionEvent.getY();
                            zz0Var.invalidate();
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
                    if (!i01Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.H + x;
                        this.H = f2;
                        i01Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        zz0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.H < i01Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.H, 0.0f);
                        this.H = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new e01(this, (byte) 1));
                        ofFloat.addListener(new f01(this, (byte) 1));
                        ofFloat.setInterpolator(m93.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new e01(this, (byte) 2));
                        ofFloat2.addListener(new f01(this, (byte) 2));
                        m93 m93Var = m93.h;
                        ofFloat2.setInterpolator(m93Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new e01(this, (byte) 3));
                        ofFloat3.setInterpolator(m93Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.I = false;
                }
                if ((z || !this.e) && !this.f && (i01Var.A() || i01Var.C(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g01.dispatchDraw(android.graphics.Canvas):void");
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
        i01 i01Var = this.K;
        int i4 = 0;
        if (alpha < 255 && i01Var.h) {
            float f = 0.0f;
            if (i01Var.s || (Build.VERSION.SDK_INT >= 29 && i01Var.I() > 0)) {
                f = Math.max(0.0f, i01Var.J() - (i01Var.b.getMeasuredHeight() - i01Var.b.getTranslationY()));
            }
            if (i01Var.h) {
                i3 = i01Var.J();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(i01Var.b.getLeft() + i01Var.v0, ((getMeasuredHeight() - i3) + f) - i01Var.G0, i01Var.b.getRight() - i01Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (i01Var.h && i01Var.f != null && i01Var.e != 0) {
            int i5 = i01Var.d0;
            if (i5 >= 0) {
                i = l8c.u0(i5, i01Var.K0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = i01Var.b.getLeft() + i01Var.v0;
            int measuredHeight = getMeasuredHeight() - i01Var.e;
            if (i01Var.h) {
                i2 = i01Var.J();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = i01Var.b.getRight() - i01Var.v0;
            int measuredHeight2 = getMeasuredHeight();
            if (i01Var.h) {
                i4 = i01Var.J();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        i01Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i01 i01Var = this.K;
        if (!i01Var.A() && !i01Var.C(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g01.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g01.onMeasure(int, int):void");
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
        i01 i01Var = this.K;
        if (!i01Var.L && i01Var.s0) {
            a();
            float translationY = i01Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                i01Var.b.setTranslationY(f);
                i01Var.b0();
                i01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        i01 i01Var = this.K;
        if (!i01Var.L && i01Var.s0) {
            a();
            if (i4 != 0) {
                float translationY = i01Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                i01Var.b.setTranslationY(translationY);
                i01Var.b0();
                i01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        i01 i01Var = this.K;
        if (!i01Var.L && i01Var.s0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        i01 i01Var = this.K;
        if (!i01Var.L && i01Var.s0 && i == 2 && !i01Var.A()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        i01 i01Var = this.K;
        if (!i01Var.L && i01Var.s0) {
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
        i01 i01Var = this.K;
        try {
            int i = i01.j1;
            i01Var.y0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        i01Var.l0();
    }
}
