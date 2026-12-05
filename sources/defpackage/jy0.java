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
public abstract class jy0 extends FrameLayout implements evb {
    public float E;
    public boolean F;
    public final Paint G;
    public final ly0 H;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public final e79 n;
    public final Rect r;
    public final Paint s;
    public boolean w;
    public int x;
    public float y;

    public jy0(ly0 ly0Var, Context context) {
        super(context);
        this.H = ly0Var;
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
        this.n = new e79((byte) 3);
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
        ly0 ly0Var = this.H;
        float translationY = ly0Var.b.getTranslationY();
        if ((translationY < pl.b1(false, 0.8f) && (f2 < 3500.0f || Math.abs(f2) < Math.abs(f))) || (f2 < 0.0f && Math.abs(f2) >= 3500.0f)) {
            this.e = false;
            this.h = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new hy0(this, (byte) 4));
            this.h.playTogether(ObjectAnimator.ofFloat(ly0Var.b, "translationY", 0.0f), ofFloat);
            this.h.setDuration((int) ((Math.max(0.0f, translationY) / pl.b1(false, 0.8f)) * 250.0f));
            this.h.setInterpolator(j63.f);
            this.h.addListener(new iy0(this, (byte) 0));
            rt7.e().k(rt7.l1, 512);
            this.h.start();
            return;
        }
        ly0Var.dismiss();
    }

    public final void c(Canvas canvas, float f) {
        int i;
        float max;
        int left;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.s;
        ly0 ly0Var = this.H;
        if (i2 >= 26) {
            int i3 = ly0Var.E0;
            if (i3 >= 0) {
                paint.setColor(lvb.v0(i3, ly0Var.H0));
            } else {
                paint.setColor(ly0Var.F0);
            }
        } else {
            paint.setColor(-16777216);
        }
        if (!ly0Var.T0 || ly0Var.b.getVisibility() == 0) {
            boolean z = ly0Var.h;
            float f2 = 0.0f;
            if ((z && ly0Var.R != 0) || ly0Var.D0 != 0.0f) {
                if (z) {
                    i = ly0Var.K();
                } else {
                    i = 0;
                }
                if (!ly0Var.s && (i2 < 29 || ly0Var.I() <= 0)) {
                    max = 0.0f;
                } else if (ly0Var.r) {
                    max = Math.max(0.0f, Math.min(i - ly0Var.D0, ly0Var.b.getTranslationY()));
                } else {
                    max = Math.max(0.0f, ly0Var.K() - (ly0Var.b.getMeasuredHeight() - ly0Var.b.getTranslationY()));
                }
                int alpha = paint.getAlpha();
                if (ly0Var.T0) {
                    f *= ly0Var.b.getAlpha();
                }
                boolean z2 = ly0Var.T0;
                ViewGroup viewGroup = ly0Var.b;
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
                canvas.drawRect(ly0Var.s0 + i4, ((getMeasuredHeight() - i) + max) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + max, paint);
                paint.setAlpha(alpha);
                int i6 = ly0Var.d1;
                if (i6 != 0) {
                    paint.setColor(i6);
                    int alpha2 = paint.getAlpha();
                    float R0 = pl.R0(i);
                    if (i5 < 0) {
                        paint.setAlpha((int) (alpha2 * f * R0));
                    } else {
                        f2 = max;
                    }
                    if (paint.getAlpha() > 0) {
                        canvas.drawRect(i4 + ly0Var.s0, ((getMeasuredHeight() - i) + f2) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + f2, paint);
                    }
                    paint.setAlpha(alpha2);
                }
            }
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z) {
        ly0 ly0Var = this.H;
        cy0 cy0Var = ly0Var.c;
        int i = ly0Var.h0;
        if (!ly0Var.I) {
            if (!ly0Var.Z(motionEvent)) {
                if (!ly0Var.D(motionEvent) && !this.F) {
                    if (ly0Var.B() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.f && !this.e && motionEvent.getPointerCount() == 1)) {
                        this.b = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        this.c = y;
                        if (ly0Var.R(this.b, y)) {
                            ly0Var.dismiss();
                            return true;
                        }
                        this.d = motionEvent.getPointerId(0);
                        this.e = true;
                        a();
                        VelocityTracker velocityTracker = this.a;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                    } else if (ly0Var.z() && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                        if (this.a == null) {
                            this.a = VelocityTracker.obtain();
                        }
                        float abs = Math.abs((int) (motionEvent.getX() - this.b));
                        float y2 = ((int) motionEvent.getY()) - this.c;
                        this.a.addMovement(motionEvent);
                        if (!ly0Var.C0 && this.e && !this.f && y2 > 0.0f && y2 / 3.0f > Math.abs(abs) && Math.abs(y2) >= i) {
                            this.c = (int) motionEvent.getY();
                            this.e = false;
                            this.f = true;
                            requestDisallowInterceptTouchEvent(true);
                        } else if (this.f) {
                            float f = this.y + y2;
                            this.y = f;
                            float max = Math.max(f, 0.0f);
                            this.y = max;
                            ly0Var.b.setTranslationY(Math.max(max, 0.0f));
                            ly0Var.b0();
                            this.c = (int) motionEvent.getY();
                            cy0Var.invalidate();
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
                    if (!ly0Var.C0 && this.e && !this.f && x > 0.0f && x / 3.0f > Math.abs(y3) && Math.abs(x) >= i) {
                        this.b = (int) motionEvent.getX();
                        this.e = false;
                        this.f = true;
                    } else if (this.f) {
                        float f2 = this.E + x;
                        this.E = f2;
                        ly0Var.b.setTranslationX(Math.max(f2, 0.0f));
                        this.b = (int) motionEvent.getX();
                        cy0Var.invalidate();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker5 = this.a;
                    if (velocityTracker5 == null) {
                        velocityTracker5 = VelocityTracker.obtain();
                        this.a = velocityTracker5;
                    }
                    float xVelocity = velocityTracker5.getXVelocity();
                    float yVelocity = this.a.getYVelocity();
                    if (this.E < ly0Var.b.getMeasuredWidth() / 3.0f && (xVelocity < 3500.0f || xVelocity < yVelocity)) {
                        float max2 = Math.max(this.E, 0.0f);
                        this.E = max2;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(max2, 0.0f);
                        ofFloat.addUpdateListener(new hy0(this, (byte) 1));
                        ofFloat.addListener(new iy0(this, (byte) 1));
                        ofFloat.setInterpolator(j63.f);
                        ofFloat.setDuration(220L);
                        ofFloat.start();
                    } else {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.E, getMeasuredWidth());
                        ofFloat2.addUpdateListener(new hy0(this, (byte) 2));
                        ofFloat2.addListener(new iy0(this, (byte) 2));
                        j63 j63Var = j63.h;
                        ofFloat2.setInterpolator(j63Var);
                        ofFloat2.setDuration(320L);
                        ofFloat2.start();
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        ofFloat3.addUpdateListener(new hy0(this, (byte) 3));
                        ofFloat3.setInterpolator(j63Var);
                        ofFloat3.setDuration(320L);
                        ofFloat3.start();
                    }
                    this.e = false;
                    this.f = false;
                    this.d = -1;
                    this.F = false;
                }
                if ((z || !this.e) && !this.f && (ly0Var.z() || ly0Var.D(motionEvent))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy0.dispatchDraw(android.graphics.Canvas):void");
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
        ly0 ly0Var = this.H;
        int i4 = 0;
        if (alpha < 255 && ly0Var.h) {
            float f = 0.0f;
            if (ly0Var.s || (Build.VERSION.SDK_INT >= 29 && ly0Var.I() > 0)) {
                f = Math.max(0.0f, ly0Var.K() - (ly0Var.b.getMeasuredHeight() - ly0Var.b.getTranslationY()));
            }
            if (ly0Var.h) {
                i3 = ly0Var.K();
            } else {
                i3 = 0;
            }
            canvas.save();
            canvas.clipRect(ly0Var.b.getLeft() + ly0Var.s0, ((getMeasuredHeight() - i3) + f) - ly0Var.D0, ly0Var.b.getRight() - ly0Var.s0, getMeasuredHeight() + f, Region.Op.DIFFERENCE);
            canvas2 = canvas;
            z = true;
        } else {
            canvas2 = canvas;
            z = false;
        }
        super.onDraw(canvas2);
        if (ly0Var.h && ly0Var.f != null && ly0Var.e != 0) {
            int i5 = ly0Var.a0;
            if (i5 >= 0) {
                i = lvb.v0(i5, ly0Var.H0);
            } else {
                i = 0;
            }
            paint.setColor(i);
            float left = ly0Var.b.getLeft() + ly0Var.s0;
            int measuredHeight = getMeasuredHeight() - ly0Var.e;
            if (ly0Var.h) {
                i2 = ly0Var.K();
            } else {
                i2 = 0;
            }
            float f2 = measuredHeight - i2;
            float right = ly0Var.b.getRight() - ly0Var.s0;
            int measuredHeight2 = getMeasuredHeight();
            if (ly0Var.h) {
                i4 = ly0Var.K();
            }
            canvas2.drawRect(left, f2, right, measuredHeight2 - i4, paint);
        }
        ly0Var.X();
        if (z) {
            canvas2.restore();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ly0 ly0Var = this.H;
        if (!ly0Var.z() && !ly0Var.D(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return d(motionEvent, true);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy0.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy0.onMeasure(int, int):void");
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
        ly0 ly0Var = this.H;
        if (!ly0Var.I && ly0Var.p0) {
            a();
            float translationY = ly0Var.b.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                ly0Var.b.setTranslationY(f);
                ly0Var.b0();
                ly0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ly0 ly0Var = this.H;
        if (!ly0Var.I && ly0Var.p0) {
            a();
            if (i4 != 0) {
                float translationY = ly0Var.b.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                ly0Var.b.setTranslationY(translationY);
                ly0Var.b0();
                ly0Var.c.invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.b = i;
        ly0 ly0Var = this.H;
        if (!ly0Var.I && ly0Var.p0) {
            a();
        }
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ly0 ly0Var = this.H;
        if (!ly0Var.I && ly0Var.p0 && i == 2 && !ly0Var.z()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.n.b = 0;
        ly0 ly0Var = this.H;
        if (!ly0Var.I && ly0Var.p0) {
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
        ly0 ly0Var = this.H;
        try {
            int i = ly0.g1;
            ly0Var.x0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        ly0Var.l0();
    }
}
