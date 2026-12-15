package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class v91 extends FrameLayout {
    public static final int E = 0;
    public final vva a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final wl4 s;
    public final SparseArray w;
    public final SparseArray x;
    public final y91 y;

    public v91(y91 y91Var, Context context) {
        super(context);
        this.y = y91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        if (y91Var.f0 == 0 && y91Var.e0) {
            vvaVar.setOnLongClickListener(new yt(this, (byte) 1));
            vvaVar.setOnClickListener(new h6(this, (byte) 2));
        }
        int i = cyb.c6;
        wv9 c0 = cyb.c0(cyb.v0(null, i, false), 2, -1);
        azb M = ezb.M(i);
        vvaVar.setBackground(c0);
        ezb.j(vvaVar, c0, null, M, null);
        vvaVar.setTextSize(15);
        vvaVar.setTypeface(bm.o());
        vvaVar.setGravity(17);
        ezb.W(vvaVar, cyb.A6, null);
        addView(vvaVar, h3f.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        wl4 wl4Var = new wl4(context, new t91(this, context));
        this.s = wl4Var;
        ((GestureDetector) wl4Var.b).setIsLongpressEnabled(y91Var.f0 == 0);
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
        x91 x91Var = (x91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (x91Var != null) {
            float f7 = x91Var.a;
            f2 = x91Var.b;
            f3 = x91Var.c;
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
            duration.setInterpolator(dw3.e);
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
                    float z3 = io4.z(f14, f15, floatValue, f15);
                    x91 x91Var2 = obj;
                    x91Var2.a = z3;
                    float f16 = f5;
                    float f17 = f12;
                    x91Var2.b = io4.z(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    x91Var2.c = io4.z(f18, f19, floatValue, f19);
                    v91.this.invalidate();
                }
            });
            duration.addListener(new u91(this, obj, f10, f5, f13, i, z));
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
                w91 w91Var = (w91) this.n.get(i, null);
                if (w91Var != null) {
                    float f2 = w91Var.m;
                    w91Var.l = io4.z(w91Var.n, f2, f, f2);
                    float f3 = w91Var.j;
                    w91Var.i = io4.z(w91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                w91 w91Var = (w91) this.n.get(i3, null);
                if (w91Var != null) {
                    w91Var.m = w91Var.l;
                    int i4 = w91Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    w91Var.n = f;
                    w91Var.j = w91Var.i;
                    if (i4 != i && i4 != i2) {
                        w91Var.k = 0.0f;
                    } else {
                        w91Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v91.onDraw(android.graphics.Canvas):void");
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
