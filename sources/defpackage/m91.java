package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class m91 extends FrameLayout {
    public static final int E = 0;
    public final tta a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public SparseArray n;
    public SparseArray r;
    public final ad3 s;
    public final SparseArray w;
    public final SparseArray x;
    public final p91 y;

    public m91(p91 p91Var, Context context) {
        super(context);
        this.y = p91Var;
        this.n = new SparseArray();
        this.r = new SparseArray();
        this.w = new SparseArray();
        this.x = new SparseArray();
        setWillNotDraw(false);
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        if (p91Var.f0 == 0 && p91Var.e0) {
            ttaVar.setOnLongClickListener(new rt(this, (byte) 1));
            ttaVar.setOnClickListener(new h6(this, (byte) 2));
        }
        int i = svb.i6;
        kg0 f0 = svb.f0(svb.x0(null, i, false), 2, -1);
        mwb M = qwb.M(i);
        ttaVar.setBackground(f0);
        qwb.j(ttaVar, f0, null, M, null);
        ttaVar.setTextSize(15);
        ttaVar.setTypeface(ul.o());
        ttaVar.setGravity(17);
        qwb.W(ttaVar, svb.G6, null);
        addView(ttaVar, n0f.d(-1, 28.0f, 0, 0.0f, 12.0f, 0.0f, 4.0f));
        ad3 ad3Var = new ad3(context, new k91(this, context));
        this.s = ad3Var;
        ((GestureDetector) ad3Var.b).setIsLongpressEnabled(p91Var.f0 == 0);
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
        o91 o91Var = (o91) sparseArray2.get(i);
        float f6 = 0.0f;
        if (o91Var != null) {
            float f7 = o91Var.a;
            f2 = o91Var.b;
            f3 = o91Var.c;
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
            duration.setInterpolator(lv3.e);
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
                    float A = xg4.A(f14, f15, floatValue, f15);
                    o91 o91Var2 = obj;
                    o91Var2.a = A;
                    float f16 = f5;
                    float f17 = f12;
                    o91Var2.b = xg4.A(f16, f17, floatValue, f17);
                    float f18 = f13;
                    float f19 = f3;
                    o91Var2.c = xg4.A(f18, f19, floatValue, f19);
                    m91.this.invalidate();
                }
            });
            duration.addListener(new l91(this, obj, f10, f5, f13, i, z));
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
                n91 n91Var = (n91) this.n.get(i, null);
                if (n91Var != null) {
                    float f2 = n91Var.m;
                    n91Var.l = xg4.A(n91Var.n, f2, f, f2);
                    float f3 = n91Var.j;
                    n91Var.i = xg4.A(n91Var.k, f3, f, f3);
                }
            }
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        float f;
        if (this.n != null) {
            for (int i3 = 0; i3 < this.d; i3++) {
                n91 n91Var = (n91) this.n.get(i3, null);
                if (n91Var != null) {
                    n91Var.m = n91Var.l;
                    int i4 = n91Var.h;
                    if (i4 >= i && i4 <= i2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    n91Var.n = f;
                    n91Var.j = n91Var.i;
                    if (i4 != i && i4 != i2) {
                        n91Var.k = 0.0f;
                    } else {
                        n91Var.k = 1.0f;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m91.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M((this.f * 52) + 44), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ((GestureDetector) this.s.b).onTouchEvent(motionEvent);
    }
}
