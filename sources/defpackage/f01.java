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
public abstract class f01 extends FrameLayout implements w6c {
    public float H;
    public boolean I;
    public final Paint J;
    public final h01 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final gh9 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public f01(h01 h01Var, Context context) {
        super(context);
        this.K = h01Var;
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
        this.n = new gh9((byte) 3);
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
        h01 h01Var = this.K;
        float translationY = h01Var.b.getTranslationY();
        if ((translationY < cn.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new d01(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(h01Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / cn.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(k93.f);
            this.h.addListener(new e01(this, (byte) 0));
            v28.e().k(v28.l1, 512);
            this.h.start();
            return;
        }
        h01Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        h01 h01Var = this.K;
        if (i2 >= 26) {
            int i3 = h01Var.H0;
            if (i3 >= 0) {
                paint.setColor(d7c.u0(i3, h01Var.K0));
            } else {
                paint.setColor(h01Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!h01Var.W0 || h01Var.b.getVisibility() == 0) {
            boolean z = h01Var.h;
            float f2 = 0.0f;
            if ((z && h01Var.U != 0) || h01Var.G0 != 0.0f) {
                if (z) {
                    i = h01Var.J();
                } else {
                    i = 0;
                }
                if (!h01Var.s && (i2 < 29 || h01Var.I() <= 0)) {
                    max = 0.0f;
                } else if (h01Var.r) {
                    max = Math.max(0.0f, Math.min(i - h01Var.G0, h01Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, h01Var.J() - (h01Var.b.getMeasuredHeight() - h01Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (h01Var.W0) {
                    f *= h01Var.b.getAlpha();
                }
                boolean z2 = h01Var.W0;
                ViewGroup viewGroup = h01Var.b;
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
                canvas.drawRect(h01Var.v0 + i4, ((getMeasuredHeight() - i) + max) - h01Var.G0, h01Var.b.getRight() - h01Var.v0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = h01Var.g1;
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
                        canvas.drawRect(i4 + h01Var.v0, ((getMeasuredHeight() - i) + f2) - h01Var.G0, h01Var.b.getRight() - h01Var.v0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        h01 h01Var = this.K;
        yz0 yz0Var = h01Var.c;
        int i = h01Var.k0;
        if (!h01Var.L) {
            if (!h01Var.Z(motionEvent)) {
                if (!h01Var.C(motionEvent) && !this.I) {
                    if (h01Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (h01Var.Q(this.b, y)) {
                            h01Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (h01Var.A() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!h01Var.F0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            h01Var.b.setTranslationY(Math.max(max, 0.0f));
                            h01Var.b0();
                            this.c = (int) motionEvent.getY();
                            yz0Var.invalidate();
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
                    if (!h01Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.H + x;
                        this.H = f2;
                        h01Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        yz0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.H < h01Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.H, 0.0f);
                        this.H = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new d01(this, (byte) 1));
                        ofFloat.addListener(new e01(this, (byte) 1));
                        ofFloat.setInterpolator(k93.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new d01(this, (byte) 2));
                        ofFloat2.addListener(new e01(this, (byte) 2));
                        k93 k93Var = k93.h;
                        ofFloat2.setInterpolator(k93Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new d01(this, (byte) 3));
                        ofFloat3.setInterpolator(k93Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.I = false;
                }
                if ((z || !this.e) && !this.f && (h01Var.A() || h01Var.C(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.dispatchDraw(android.graphics.Canvas):void");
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
        h01 h01Var = this.K;
        int i4 = 0;
        if (alpha < 255 && h01Var.h) {
            float f = 0.0f;
            if (h01Var.s || (Build.VERSION.SDK_INT >= 29 && h01Var.I() > 0)) {
                f = Math.max(0.0f, h01Var.J() - (h01Var.b.getMeasuredHeight() - h01Var.b.getTranslationY()));
            }
            if (h01Var.h) {
                i3 = h01Var.J();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(h01Var.b.getLeft() + h01Var.v0, ((getMeasuredHeight() - i3) + f) - h01Var.G0, h01Var.b.getRight() - h01Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (h01Var.h && h01Var.f != null && h01Var.e != 0) {
            int i5 = h01Var.d0;
            if (i5 >= 0) {
                i = d7c.u0(i5, h01Var.K0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = h01Var.b.getLeft() + h01Var.v0;
            int measuredHeight = getMeasuredHeight() - h01Var.e;
            if (h01Var.h) {
                i2 = h01Var.J();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = h01Var.b.getRight() - h01Var.v0;
            int measuredHeight2 = getMeasuredHeight();
            if (h01Var.h) {
                i4 = h01Var.J();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        h01Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h01 h01Var = this.K;
        if (!h01Var.A() && !h01Var.C(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.onMeasure(int, int):void");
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
        h01 h01Var = this.K;
        if (!h01Var.L && h01Var.s0) {
            a();
            float translationY = h01Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                h01Var.b.setTranslationY(f);
                h01Var.b0();
                h01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        h01 h01Var = this.K;
        if (!h01Var.L && h01Var.s0) {
            a();
            if (i4 != 0) {
                float translationY = h01Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                h01Var.b.setTranslationY(translationY);
                h01Var.b0();
                h01Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        h01 h01Var = this.K;
        if (!h01Var.L && h01Var.s0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        h01 h01Var = this.K;
        if (!h01Var.L && h01Var.s0 && i == 2 && !h01Var.A()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        h01 h01Var = this.K;
        if (!h01Var.L && h01Var.s0) {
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
        h01 h01Var = this.K;
        try {
            int i = h01.j1;
            h01Var.y0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        h01Var.l0();
    }
}
