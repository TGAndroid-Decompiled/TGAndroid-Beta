package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class i81 extends FrameLayout {
    public static final int E = 0;
    public final qoa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final hk4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final l81 y;

    public i81(l81 l81Var, Context context) {
        super(context);
        this.y = l81Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        if (l81Var.f0 == 0 && l81Var.e0) {
            qoaVar.setOnLongClickListener(new ys(this, (byte) 1));
            qoaVar.setOnClickListener(new g6(this, (byte) 2));
        }
        int i = pqb.i6;
        hf0 f0 = pqb.f0(pqb.w0(null, i, false), 2, -1);
        jrb M = nrb.M(i);
        qoaVar.setBackground(f0);
        nrb.j(qoaVar, f0, null, M, null);
        qoaVar.setTextSize(15);
        qoaVar.setTypeface(gl.o());
        qoaVar.setGravity(17);
        nrb.W(qoaVar, pqb.G6, null);
        addView(qoaVar, que.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        hk4 hk4Var = new hk4(context, new g81(this, context));
        this.s = hk4Var;
        ((GestureDetector) hk4Var.b).setIsLongpressEnabled(l81Var.f0 == 0);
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
        k81 k81Var = (k81) sparseArray2.get(i);
        float f6 = 0.0f;
        if (k81Var != null) {
            float f7 = k81Var.a;
            f2 = k81Var.b;
            f3 = k81Var.c;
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
            duration.setInterpolator(nt3.e);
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
                    float A = me4.A(f14, f15, floatValue, f15);
                    k81 k81Var2 = obj;
                    k81Var2.a = A;
                    float f16 = f5;
                    float f17 = f12;
                    k81Var2.b = me4.A(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    k81Var2.c = me4.A(f18, f19, floatValue, f19);
                    i81.this.invalidate();
                }
            });
            duration.addListener(new h81(this, obj, f10, f5, f13, i, z));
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
                j81 j81Var = (j81) this.n.get(i, null);
                if (j81Var != null) {
                    float f2 = j81Var.m;
                    j81Var.l = me4.A(j81Var.n, f2, f, f2);
                    float f3 = j81Var.j;
                    j81Var.i = me4.A(j81Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                j81 j81Var = (j81) this.n.get(i3, null);
                if (j81Var != null) {
                    j81Var.m = j81Var.l;
                    int i4 = j81Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    j81Var.n = f;
                    j81Var.j = j81Var.i;
                    if (i4 != i && i4 != i2) {
                        j81Var.k = 0.0f;
                    } else {
                        j81Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
