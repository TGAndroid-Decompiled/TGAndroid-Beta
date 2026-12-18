package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ma1 extends FrameLayout {
    public static final int H = 0;
    public final t3b a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final hn4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final pa1 y;

    public ma1(pa1 pa1Var, Context context) {
        super(context);
        this.y = pa1Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        if (pa1Var.i0 == 0 && pa1Var.h0) {
            t3bVar.setOnLongClickListener(new au(this, (byte) 1));
            t3bVar.setOnClickListener(new h6(this, (byte) 2));
        }
        int i = j6c.c6;
        w2a c0 = j6c.c0(j6c.v0(null, i, false), 2, -1);
        i7c M = m7c.M(i);
        t3bVar.setBackground(c0);
        m7c.j(t3bVar, c0, null, M, null);
        t3bVar.setTextSize(15);
        t3bVar.setTypeface(cm.o());
        t3bVar.setGravity(17);
        m7c.W(t3bVar, j6c.A6, null);
        addView(t3bVar, zdf.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        hn4 hn4Var = new hn4(context, new ka1(this, context));
        this.s = hn4Var;
        ((GestureDetector) hn4Var.b).setIsLongpressEnabled(pa1Var.i0 == 0);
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
        oa1 oa1Var = (oa1) sparseArray2.get(i);
        float f6 = 0.0f;
        if (oa1Var != null) {
            float f7 = oa1Var.a;
            f2 = oa1Var.b;
            f3 = oa1Var.c;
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
            duration.setInterpolator(ry3.e);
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
                    float z3 = nk4.z(f14, f15, floatValue, f15);
                    oa1 oa1Var2 = obj;
                    oa1Var2.a = z3;
                    float f16 = f5;
                    float f17 = f12;
                    oa1Var2.b = nk4.z(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    oa1Var2.c = nk4.z(f18, f19, floatValue, f19);
                    ma1.this.invalidate();
                }
            });
            duration.addListener(new la1(this, obj, f10, f5, f13, i, z));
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
                na1 na1Var = (na1) this.n.get(i, null);
                if (na1Var != null) {
                    float f2 = na1Var.m;
                    na1Var.l = nk4.z(na1Var.n, f2, f, f2);
                    float f3 = na1Var.j;
                    na1Var.i = nk4.z(na1Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                na1 na1Var = (na1) this.n.get(i3, null);
                if (na1Var != null) {
                    na1Var.m = na1Var.l;
                    int i4 = na1Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    na1Var.n = f;
                    na1Var.j = na1Var.i;
                    if (i4 != i && i4 != i2) {
                        na1Var.k = 0.0f;
                    } else {
                        na1Var.k = 1.0f;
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
                ((ImageReceiver) this.r.valueAt(i)).H();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r != null) {
            for (int i = 0; i < this.r.size(); i++) {
                ((ImageReceiver) this.r.valueAt(i)).J();
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
