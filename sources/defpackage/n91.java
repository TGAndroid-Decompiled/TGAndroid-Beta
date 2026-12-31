package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class n91 extends FrameLayout {
    public static final int H = 0;
    public final kpa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final lh3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final q91 y;

    public n91(q91 q91Var, Context context) {
        super(context);
        this.y = q91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        if (q91Var.i0 == 0 && q91Var.h0) {
            kpaVar.setOnLongClickListener(new lu(this, (byte) 1));
            kpaVar.setOnClickListener(new i6(this, (byte) 2));
        }
        int i = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i, false), 2, -1);
        xve M = bwe.M(i);
        kpaVar.setBackground(d0);
        bwe.j(kpaVar, d0, null, M, null);
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        kpaVar.setGravity(17);
        bwe.W(kpaVar, ave.A6, null);
        addView(kpaVar, g2i.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        lh3 lh3Var = new lh3(context, new r31(this, context, (byte) 1));
        this.s = lh3Var;
        ((GestureDetector) lh3Var.b).setIsLongpressEnabled(q91Var.i0 == 0);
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
        p91 p91Var = (p91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (p91Var != null) {
            float f7 = p91Var.a;
            f2 = p91Var.b;
            f3 = p91Var.c;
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
            duration.setInterpolator(dv3.e);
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
                    float A = of4.A(f14, f15, floatValue, f15);
                    p91 p91Var2 = obj;
                    p91Var2.a = A;
                    float f16 = f5;
                    float f17 = f12;
                    p91Var2.b = of4.A(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    p91Var2.c = of4.A(f18, f19, floatValue, f19);
                    n91.this.invalidate();
                }
            });
            duration.addListener(new m91(this, obj, f10, f5, f13, i, z));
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
                o91 o91Var = (o91) this.n.get(i, null);
                if (o91Var != null) {
                    float f2 = o91Var.m;
                    o91Var.l = of4.A(o91Var.n, f2, f, f2);
                    float f3 = o91Var.j;
                    o91Var.i = of4.A(o91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                o91 o91Var = (o91) this.n.get(i3, null);
                if (o91Var != null) {
                    o91Var.m = o91Var.l;
                    int i4 = o91Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    o91Var.n = f;
                    o91Var.j = o91Var.i;
                    if (i4 != i && i4 != i2) {
                        o91Var.k = 0.0f;
                    } else {
                        o91Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n91.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
