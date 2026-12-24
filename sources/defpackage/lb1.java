package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class lb1 extends FrameLayout {
    public static final int H = 0;
    public final p5b a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final lo4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final ob1 y;

    public lb1(ob1 ob1Var, Context context) {
        super(context);
        this.y = ob1Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        if (ob1Var.i0 == 0 && ob1Var.h0) {
            p5bVar.setOnLongClickListener(new av(this, (byte) 1));
            p5bVar.setOnClickListener(new h6(this, (byte) 2));
        }
        int i = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i, false), 2, -1);
        j9c M = n9c.M(i);
        p5bVar.setBackground(d0);
        n9c.j(p5bVar, d0, null, M, null);
        p5bVar.setTextSize(15);
        p5bVar.setTypeface(cn.o());
        p5bVar.setGravity(17);
        n9c.W(p5bVar, l8c.A6, null);
        addView(p5bVar, mgf.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        lo4 lo4Var = new lo4(context, new jb1(this, context));
        this.s = lo4Var;
        ((GestureDetector) lo4Var.b).setIsLongpressEnabled(ob1Var.i0 == 0);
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
        nb1 nb1Var = (nb1) sparseArray2.get(i);
        float f6 = 0.0f;
        if (nb1Var != null) {
            float f7 = nb1Var.a;
            f2 = nb1Var.b;
            f3 = nb1Var.c;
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
            duration.setInterpolator(zz3.e);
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
                    float z3 = rl4.z(f14, f15, floatValue, f15);
                    nb1 nb1Var2 = obj;
                    nb1Var2.a = z3;
                    float f16 = f5;
                    float f17 = f12;
                    nb1Var2.b = rl4.z(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    nb1Var2.c = rl4.z(f18, f19, floatValue, f19);
                    lb1.this.invalidate();
                }
            });
            duration.addListener(new kb1(this, obj, f10, f5, f13, i, z));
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
                mb1 mb1Var = (mb1) this.n.get(i, null);
                if (mb1Var != null) {
                    float f2 = mb1Var.m;
                    mb1Var.l = rl4.z(mb1Var.n, f2, f, f2);
                    float f3 = mb1Var.j;
                    mb1Var.i = rl4.z(mb1Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                mb1 mb1Var = (mb1) this.n.get(i3, null);
                if (mb1Var != null) {
                    mb1Var.m = mb1Var.l;
                    int i4 = mb1Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    mb1Var.n = f;
                    mb1Var.j = mb1Var.i;
                    if (i4 != i && i4 != i2) {
                        mb1Var.k = 0.0f;
                    } else {
                        mb1Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
