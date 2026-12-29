package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class ba1 extends FrameLayout {
    public static final int H = 0;
    public final bwa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final cf3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final ea1 y;

    public ba1(ea1 ea1Var, Context context) {
        super(context);
        this.y = ea1Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        if (ea1Var.i0 == 0 && ea1Var.h0) {
            bwaVar.setOnLongClickListener(new ku(this, (byte) 1));
            bwaVar.setOnClickListener(new g6(this, (byte) 2));
        }
        int i = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i, false), 2, -1);
        wme M = ane.M(i);
        bwaVar.setBackground(d0);
        ane.j(bwaVar, d0, null, M, null);
        bwaVar.setTextSize(15);
        bwaVar.setTypeface(nm.o());
        bwaVar.setGravity(17);
        ane.W(bwaVar, yle.A6, null);
        addView(bwaVar, euh.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        cf3 cf3Var = new cf3(context, new z91(this, context));
        this.s = cf3Var;
        ((GestureDetector) cf3Var.b).setIsLongpressEnabled(ea1Var.i0 == 0);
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
        da1 da1Var = (da1) sparseArray2.get(i);
        float f6 = 0.0f;
        if (da1Var != null) {
            float f7 = da1Var.a;
            f2 = da1Var.b;
            f3 = da1Var.c;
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
            duration.setInterpolator(tw3.e);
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
                    float z3 = sh4.z(f14, f15, floatValue, f15);
                    da1 da1Var2 = obj;
                    da1Var2.a = z3;
                    float f16 = f5;
                    float f17 = f12;
                    da1Var2.b = sh4.z(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    da1Var2.c = sh4.z(f18, f19, floatValue, f19);
                    ba1.this.invalidate();
                }
            });
            duration.addListener(new aa1(this, obj, f10, f5, f13, i, z));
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
                ca1 ca1Var = (ca1) this.n.get(i, null);
                if (ca1Var != null) {
                    float f2 = ca1Var.m;
                    ca1Var.l = sh4.z(ca1Var.n, f2, f, f2);
                    float f3 = ca1Var.j;
                    ca1Var.i = sh4.z(ca1Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                ca1 ca1Var = (ca1) this.n.get(i3, null);
                if (ca1Var != null) {
                    ca1Var.m = ca1Var.l;
                    int i4 = ca1Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ca1Var.n = f;
                    ca1Var.j = ca1Var.i;
                    if (i4 != i && i4 != i2) {
                        ca1Var.k = 0.0f;
                    } else {
                        ca1Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
