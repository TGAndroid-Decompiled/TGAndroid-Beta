package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class s91 extends FrameLayout {
    public static final int E = 0;
    public final xxa a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final pr4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final v91 y;

    public s91(v91 v91Var, Context context) {
        super(context);
        this.y = v91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        if (v91Var.f0 == 0 && v91Var.e0) {
            xxaVar.setOnLongClickListener(new yt(this, (byte) 1));
            xxaVar.setOnClickListener(new h6(this, (byte) 2));
        }
        int i = p0c.c6;
        tx9 d0 = p0c.d0(p0c.v0(null, i, false), 2, -1);
        n1c M = r1c.M(i);
        xxaVar.setBackground(d0);
        r1c.j(xxaVar, d0, null, M, null);
        xxaVar.setTextSize(15);
        xxaVar.setTypeface(bm.o());
        xxaVar.setGravity(17);
        r1c.W(xxaVar, p0c.A6, null);
        addView(xxaVar, n6f.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        pr4 pr4Var = new pr4(context, new q91(this, context));
        this.s = pr4Var;
        ((GestureDetector) pr4Var.b).setIsLongpressEnabled(v91Var.f0 == 0);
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
        u91 u91Var = (u91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (u91Var != null) {
            float f7 = u91Var.a;
            f2 = u91Var.b;
            f3 = u91Var.c;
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
            duration.setInterpolator(fw3.e);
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
                    float z3 = ho4.z(f14, f15, floatValue, f15);
                    u91 u91Var2 = obj;
                    u91Var2.a = z3;
                    float f16 = f5;
                    float f17 = f12;
                    u91Var2.b = ho4.z(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    u91Var2.c = ho4.z(f18, f19, floatValue, f19);
                    s91.this.invalidate();
                }
            });
            duration.addListener(new r91(this, obj, f10, f5, f13, i, z));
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
                t91 t91Var = (t91) this.n.get(i, null);
                if (t91Var != null) {
                    float f2 = t91Var.m;
                    t91Var.l = ho4.z(t91Var.n, f2, f, f2);
                    float f3 = t91Var.j;
                    t91Var.i = ho4.z(t91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                t91 t91Var = (t91) this.n.get(i3, null);
                if (t91Var != null) {
                    t91Var.m = t91Var.l;
                    int i4 = t91Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    t91Var.n = f;
                    t91Var.j = t91Var.i;
                    if (i4 != i && i4 != i2) {
                        t91Var.k = 0.0f;
                    } else {
                        t91Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s91.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
