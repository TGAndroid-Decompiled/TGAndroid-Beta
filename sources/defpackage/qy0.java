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
public abstract class qy0 extends FrameLayout implements tue {
    public float H;
    public boolean I;
    public final Paint J;
    public final sy0 K;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final n59 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public qy0(sy0 sy0Var, Context context) {
        super(context);
        this.K = sy0Var;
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
        this.n = new n59((byte) 3);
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
        this.K.x(hashSet);
    }

    public final void b(float f, float f2) {
        sy0 sy0Var = this.K;
        float translationY = sy0Var.b.getTranslationY();
        if ((translationY < pm.d1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new oy0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(sy0Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / pm.d1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(t43.f);
            this.h.addListener(new py0(this, (byte) 0));
            ws7.e().k(ws7.l1, 512);
            this.h.start();
            return;
        }
        sy0Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        sy0 sy0Var = this.K;
        if (i2 >= 26) {
            int i3 = sy0Var.H0;
            if (i3 >= 0) {
                paint.setColor(ave.u0(i3, sy0Var.K0));
            } else {
                paint.setColor(sy0Var.I0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!sy0Var.W0 || sy0Var.b.getVisibility() == 0) {
            boolean z = sy0Var.h;
            float f2 = 0.0f;
            if ((z && sy0Var.U != 0) || sy0Var.G0 != 0.0f) {
                if (z) {
                    i = sy0Var.I();
                } else {
                    i = 0;
                }
                if (!sy0Var.s && (i2 < 29 || sy0Var.H() <= 0)) {
                    max = 0.0f;
                } else if (sy0Var.r) {
                    max = Math.max(0.0f, Math.min(i - sy0Var.G0, sy0Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, sy0Var.I() - (sy0Var.b.getMeasuredHeight() - sy0Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (sy0Var.W0) {
                    f *= sy0Var.b.getAlpha();
                }
                boolean z2 = sy0Var.W0;
                ViewGroup viewGroup = sy0Var.b;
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
                canvas.drawRect(sy0Var.v0 + i4, ((getMeasuredHeight() - i) + max) - sy0Var.G0, sy0Var.b.getRight() - sy0Var.v0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = sy0Var.g1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float T0 = pm.T0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * T0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + sy0Var.v0, ((getMeasuredHeight() - i) + f2) - sy0Var.G0, sy0Var.b.getRight() - sy0Var.v0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        sy0 sy0Var = this.K;
        jy0 jy0Var = sy0Var.c;
        int i = sy0Var.k0;
        if (!sy0Var.L) {
            if (!sy0Var.Z(motionEvent)) {
                if (!sy0Var.B(motionEvent) && !this.I) {
                    if (sy0Var.A() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (sy0Var.P(this.b, y)) {
                            sy0Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (sy0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!sy0Var.F0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            sy0Var.b.setTranslationY(Math.max(max, 0.0f));
                            sy0Var.b0();
                            this.c = (int) motionEvent.getY();
                            jy0Var.invalidate();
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
                    if (!sy0Var.F0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.H + x;
                        this.H = f2;
                        sy0Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        jy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.H < sy0Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.H, 0.0f);
                        this.H = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new oy0(this, (byte) 1));
                        ofFloat.addListener(new py0(this, (byte) 1));
                        ofFloat.setInterpolator(t43.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.H, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new oy0(this, (byte) 2));
                        ofFloat2.addListener(new py0(this, (byte) 2));
                        t43 t43Var = t43.h;
                        ofFloat2.setInterpolator(t43Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new oy0(this, (byte) 3));
                        ofFloat3.setInterpolator(t43Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.I = false;
                }
                if ((z || !this.e) && !this.f && (sy0Var.z() || sy0Var.B(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy0.dispatchDraw(android.graphics.Canvas):void");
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
        sy0 sy0Var = this.K;
        int i4 = 0;
        if (alpha < 255 && sy0Var.h) {
            float f = 0.0f;
            if (sy0Var.s || (Build.VERSION.SDK_INT >= 29 && sy0Var.H() > 0)) {
                f = Math.max(0.0f, sy0Var.I() - (sy0Var.b.getMeasuredHeight() - sy0Var.b.getTranslationY()));
            }
            if (sy0Var.h) {
                i3 = sy0Var.I();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(sy0Var.b.getLeft() + sy0Var.v0, ((getMeasuredHeight() - i3) + f) - sy0Var.G0, sy0Var.b.getRight() - sy0Var.v0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (sy0Var.h && sy0Var.f != null && sy0Var.e != 0) {
            int i5 = sy0Var.d0;
            if (i5 >= 0) {
                i = ave.u0(i5, sy0Var.K0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = sy0Var.b.getLeft() + sy0Var.v0;
            int measuredHeight = getMeasuredHeight() - sy0Var.e;
            if (sy0Var.h) {
                i2 = sy0Var.I();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = sy0Var.b.getRight() - sy0Var.v0;
            int measuredHeight2 = getMeasuredHeight();
            if (sy0Var.h) {
                i4 = sy0Var.I();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        sy0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        sy0 sy0Var = this.K;
        if (!sy0Var.z() && !sy0Var.B(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy0.onMeasure(int, int):void");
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
        sy0 sy0Var = this.K;
        if (!sy0Var.L && sy0Var.s0) {
            a();
            float translationY = sy0Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                sy0Var.b.setTranslationY(f);
                sy0Var.b0();
                sy0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        sy0 sy0Var = this.K;
        if (!sy0Var.L && sy0Var.s0) {
            a();
            if (i4 != 0) {
                float translationY = sy0Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                sy0Var.b.setTranslationY(translationY);
                sy0Var.b0();
                sy0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        sy0 sy0Var = this.K;
        if (!sy0Var.L && sy0Var.s0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        sy0 sy0Var = this.K;
        if (!sy0Var.L && sy0Var.s0 && i == 2 && !sy0Var.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        sy0 sy0Var = this.K;
        if (!sy0Var.L && sy0Var.s0) {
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
        sy0 sy0Var = this.K;
        try {
            int i = sy0.j1;
            sy0Var.x0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        sy0Var.l0();
    }
}
