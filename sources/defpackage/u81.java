package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class u81 extends FrameLayout {
    public static final int E = 0;
    public final era a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final sq3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final x81 y;

    public u81(x81 x81Var, Context context) {
        super(context);
        this.y = x81Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        era eraVar = new era(context);
        this.a = eraVar;
        if (x81Var.f0 == 0 && x81Var.e0) {
            eraVar.setOnLongClickListener(new xs(this, (byte) 1));
            eraVar.setOnClickListener(new g6(this, (byte) 2));
        }
        int i = etb.i6;
        rf0 f0 = etb.f0(etb.w0(null, i, false), 2, -1);
        ytb M = cub.M(i);
        eraVar.setBackground(f0);
        cub.j(eraVar, f0, null, M, null);
        eraVar.setTextSize(15);
        eraVar.setTypeface(gl.o());
        eraVar.setGravity(17);
        cub.W(eraVar, etb.G6, null);
        addView(eraVar, vxe.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        sq3 sq3Var = new sq3(context, new s81(this, context));
        this.s = sq3Var;
        ((GestureDetector) sq3Var.a).setIsLongpressEnabled(x81Var.f0 == 0);
    }

    public final void a(int i, int i2, int i3, boolean z, boolean z2) {
        float f;
        float f2;
        final float f3;
        float f4;
        final float f5;
        SparseArray sparseArray = this.w;
        ValueAnimator valueAnimator = (ValueAnimator) sparseArray.get(i);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float measuredWidth = getMeasuredWidth() / 7.0f;
        SparseArray sparseArray2 = this.x;
        w81 w81Var = (w81) sparseArray2.get(i);
        float f6 = 0.0f;
        if (w81Var != null) {
            float f7 = w81Var.a;
            f2 = w81Var.b;
            f3 = w81Var.c;
            f = f7;
        } else {
            f = (measuredWidth / 2.0f) + (i2 * measuredWidth);
            f2 = f;
            f3 = 0.0f;
        }
        if (z) {
            float f8 = measuredWidth / 2.0f;
            f4 = (i2 * measuredWidth) + f8;
            float f9 = (measuredWidth * i3) + f8;
            f6 = 1.0f;
            f5 = f9;
        } else {
            f4 = f;
            f5 = f2;
        }
        final ?? obj = new Object();
        obj.a = f;
        obj.b = f2;
        sparseArray2.put(i, obj);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            duration.setInterpolator(lu3.e);
            final float f10 = f4;
            final float f11 = f;
            final float f12 = f2;
            final float f13 = f6;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f14 = f10;
                    float f15 = f11;
                    float A = nf4.A(f14, f15, floatValue, f15);
                    w81 w81Var2 = obj;
                    w81Var2.a = A;
                    float f16 = f5;
                    float f17 = f12;
                    w81Var2.b = nf4.A(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    w81Var2.c = nf4.A(f18, f19, floatValue, f19);
                    u81.this.invalidate();
                }
            });
            duration.addListener(new t81(this, obj, f10, f5, f13, i, z));
            duration.start();
            sparseArray.put(i, duration);
            return;
        }
        obj.a = f4;
        obj.b = f5;
        obj.c = f6;
        invalidate();
    }

    public final void b(float f) {
        if (this.n != null) {
            for (int i = 0; i < this.d; i++) {
                v81 v81Var = (v81) this.n.get(i, null);
                if (v81Var != null) {
                    float f2 = v81Var.m;
                    v81Var.l = nf4.A(v81Var.n, f2, f, f2);
                    float f3 = v81Var.j;
                    v81Var.i = nf4.A(v81Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                v81 v81Var = (v81) this.n.get(i3, null);
                if (v81Var != null) {
                    v81Var.m = v81Var.l;
                    int i4 = v81Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    v81Var.n = f;
                    v81Var.j = v81Var.i;
                    if (i4 != i && i4 != i2) {
                        v81Var.k = 0.0f;
                    } else {
                        v81Var.k = 1.0f;
                    }
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).I();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).K();
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.a).onTouchEvent(motionEvent);
    }
}
