package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashMap;
import java.util.Map;
public abstract class tca extends HorizontalScrollView {
    public static final int x0 = 0;
    public int H;
    public final go I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final krd S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public sca b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final csd e;
    public float e0;
    public rca f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final qca i0;
    public boolean j0;
    public boolean k0;
    public ValueAnimator l0;
    public float m0;
    public HashMap n;
    public final float n0;
    public final float o0;
    public float p0;
    public int q0;
    public final SparseArray r;
    public final Paint r0;
    public View s;
    public boolean s0;
    public final go t0;
    public boolean u0;
    public long v0;
    public float w;
    public final qca w0;
    public boolean x;
    public int y;

    public tca(krd krdVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = sca.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        d93 d93Var = d93.h;
        this.I = new go(350L, this, d93Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = an.M(33.0f);
        this.Q = an.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new qca(this, (byte) 0);
        this.j0 = false;
        this.n0 = an.M(64.0f);
        this.o0 = an.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new go(350L, this, d93Var);
        this.w0 = new qca(this, (byte) 1);
        this.S = krdVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        csd csdVar = new csd((byte) 15, context, this);
        this.e = csdVar;
        csdVar.setOrientation(0);
        csdVar.setPadding(an.M(9.5f), 0, an.M(9.5f), 0);
        addView(csdVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(an.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    public int getTabSize() {
        float f;
        if (this.k0) {
            f = 64.0f;
        } else {
            f = 33.0f;
        }
        return an.M(f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String i2 = ayb.i(i, "tab");
        int i3 = this.y;
        this.y = i3 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(i2);
        boolean z = false;
        if (frameLayout != null) {
            g(i2, frameLayout, i3);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, tzg.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new oca(this, (byte) 0));
            this.e.addView(frameLayout, i3);
        }
        frameLayout.setTag(2131296463, Integer.valueOf(i3));
        if (i3 == this.H) {
            z = true;
        }
        frameLayout.setSelected(z);
        this.h.put(i2, frameLayout);
        return frameLayout;
    }

    public final enb c(int i, Drawable drawable) {
        String i2 = ayb.i(i, "tab");
        int i3 = this.y;
        this.y = i3 + 1;
        enb enbVar = (enb) this.n.get(i2);
        boolean z = true;
        if (enbVar != null) {
            g(i2, enbVar, i3);
        } else {
            enbVar = new enb(getContext(), 1);
            enbVar.f.setImageDrawable(drawable);
            enbVar.setFocusable(true);
            enbVar.setOnClickListener(new oca(this, (byte) 1));
            enbVar.setExpanded(this.j0);
            enbVar.a(this.m0);
            this.e.addView(enbVar, i3);
        }
        enbVar.d = false;
        enbVar.setTag(2131296463, Integer.valueOf(i3));
        if (i3 != this.H) {
            z = false;
        }
        enbVar.setSelected(z);
        this.h.put(i2, enbVar);
        return enbVar;
    }

    @Override
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        an.r(this.i0);
    }

    public final void d(boolean z) {
        this.n = this.h;
        this.h = new HashMap();
        this.r.clear();
        this.y = 0;
        if (z) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(250L);
            autoTransition.setOrdering(0);
            autoTransition.addTransition(new ft8(this, (byte) 1));
            TransitionManager.beginDelayedTransition(this.e, autoTransition);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tca.dispatchDraw(android.graphics.Canvas):void");
    }

    public final boolean e(int i) {
        if (this.W && i >= 0) {
            csd csdVar = this.e;
            if (i < csdVar.getChildCount()) {
                View childAt = csdVar.getChildAt(i);
                if (childAt instanceof enb) {
                    enb enbVar = (enb) childAt;
                    if (enbVar.a == 0 && !enbVar.d) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        qca qcaVar = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            an.i3(qcaVar, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                an.r(qcaVar);
            }
        }
        int action2 = motionEvent.getAction();
        qca qcaVar2 = this.w0;
        csd csdVar = this.e;
        if (action2 == 2 && this.s != null) {
            int ceil = ((int) Math.ceil((motionEvent.getX() + getScrollX()) / getTabSize())) - 1;
            int i = this.b0;
            if (ceil != i) {
                if (ceil < i) {
                    while (!e(ceil) && ceil != this.b0) {
                        ceil++;
                    }
                } else {
                    while (!e(ceil) && ceil != this.b0) {
                        ceil--;
                    }
                }
            }
            if (this.b0 != ceil && e(ceil)) {
                for (int i2 = 0; i2 < csdVar.getChildCount(); i2++) {
                    if (i2 != this.b0) {
                        enb enbVar = (enb) csdVar.getChildAt(i2);
                        enbVar.H = enbVar.getLeft();
                        enbVar.I = true;
                        enbVar.invalidate();
                    }
                }
                this.c0 += (ceil - this.b0) * getTabSize();
                this.b0 = ceil;
                csdVar.removeView(this.s);
                csdVar.addView(this.s, this.b0);
                invalidate();
            }
            this.h0 = this.d0 - motionEvent.getX();
            float x = motionEvent.getX();
            if (x < this.s.getMeasuredWidth() / 2.0f) {
                this.u0 = false;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                an.i3(qcaVar2, 16L);
            } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
                this.u0 = true;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                an.i3(qcaVar2, 16L);
            } else {
                this.v0 = -1L;
                an.r(qcaVar2);
            }
            csdVar.invalidate();
            j();
            return true;
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        } else {
            this.v0 = -1L;
            an.r(qcaVar2);
            an.r(qcaVar);
            if (this.s != null) {
                int i3 = this.a0;
                int i4 = this.b0;
                if (i3 != i4) {
                    o(i3, i4);
                    for (int i5 = 0; i5 < csdVar.getChildCount(); i5++) {
                        csdVar.getChildAt(i5).setTag(2131296463, Integer.valueOf(i5));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new d79(this, (byte) 23));
                ofFloat.addListener(new e59(this, (byte) 13));
                ofFloat.start();
            }
            this.f0 = false;
            j();
            return false;
        }
    }

    public final void g(String str, FrameLayout frameLayout, int i) {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        this.r.put(i, frameLayout);
    }

    public int getCurrentPosition() {
        return this.H;
    }

    public float getExpandedOffset() {
        if (this.k0) {
            return an.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public sca getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        csd csdVar = this.e;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                csdVar.removeView((View) entry.getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (csdVar.indexOfChild(view) != keyAt) {
                csdVar.removeView(view);
                csdVar.addView(view, keyAt);
            }
        }
        sparseArray.clear();
    }

    public final void i(final boolean z, final float f) {
        float f2;
        if (this.j0 != z) {
            this.j0 = z;
            if (!z) {
                fling(0);
            }
            ValueAnimator valueAnimator = this.l0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.l0.cancel();
            }
            float f3 = this.m0;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    tca tcaVar = tca.this;
                    csd csdVar = tcaVar.e;
                    if (!z) {
                        float childCount = tcaVar.o0 * csdVar.getChildCount();
                        float f4 = f;
                        float scrollX = (tcaVar.getScrollX() + f4) / (tcaVar.n0 * csdVar.getChildCount());
                        float measuredWidth = (childCount - tcaVar.getMeasuredWidth()) / childCount;
                        if (scrollX > measuredWidth) {
                            scrollX = measuredWidth;
                            f4 = 0.0f;
                        }
                        float f5 = childCount * scrollX;
                        if (f5 - f4 < 0.0f) {
                            f5 = f4;
                        }
                        tcaVar.p0 = (tcaVar.getScrollX() + f4) - f5;
                    }
                    tcaVar.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < csdVar.getChildCount(); i++) {
                        csdVar.getChildAt(i).invalidate();
                    }
                    csdVar.invalidate();
                    tcaVar.p();
                }
            });
            this.l0.addListener(new fe7(this, z, f, (byte) 1));
            this.l0.start();
            csd csdVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < csdVar.getChildCount(); i++) {
                    View childAt = csdVar.getChildAt(i);
                    if (childAt instanceof enb) {
                        ((enb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = an.M(64.0f);
                }
                csdVar.requestLayout();
                getLayoutParams().height = an.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * csdVar.getChildCount() * ((getScrollX() + f) / (this.o0 * csdVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            csd csdVar = this.e;
            View childAt = csdVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= csdVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= csdVar.getChildCount()) {
                    break;
                }
                View childAt2 = csdVar.getChildAt(i4);
                if (i4 != i) {
                    z = false;
                }
                childAt2.setSelected(z);
                i4++;
            }
            if (this.l0 == null) {
                if (i2 == i && i > 1) {
                    l(i - 1);
                } else {
                    l(i);
                }
            }
            invalidate();
        }
    }

    public final void l(int i) {
        if (this.y != 0) {
            csd csdVar = this.e;
            if (csdVar.getChildAt(i) != null) {
                int left = csdVar.getChildAt(i).getLeft();
                int i2 = this.P;
                if (i > 0) {
                    left -= i2;
                }
                int scrollX = getScrollX();
                if (left != this.R) {
                    if (left < scrollX) {
                        this.R = left;
                        smoothScrollTo(left, 0);
                    } else if (left + i2 > (getWidth() + scrollX) - (i2 << 1)) {
                        int width = (i2 * 3) + (left - getWidth());
                        this.R = width;
                        smoothScrollTo(width, 0);
                    }
                }
            }
        }
    }

    public final void m(int i) {
        if (i >= 0 && i < this.y) {
            this.e.getChildAt(i).performClick();
        }
    }

    public final void n() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tca.n():void");
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!f(motionEvent) && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n();
        int i5 = this.q0;
        if (i5 >= 0) {
            scrollTo(i5, 0);
            this.q0 = -1;
        }
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        n();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!f(motionEvent) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public final void q() {
        for (int i = 0; i < this.y; i++) {
            View childAt = this.e.getChildAt(i);
            if (this.x) {
                childAt.setLayoutParams(this.d);
            } else {
                childAt.setLayoutParams(this.c);
            }
        }
    }

    public void setCurrentPosition(int i) {
        this.H = i;
    }

    public void setDelegate(rca rcaVar) {
        this.f = rcaVar;
    }

    public void setDragEnabled(boolean z) {
        this.W = z;
    }

    public void setImageReceiversLayerNum(int i) {
        this.a = i;
    }

    public void setIndicatorColor(int i) {
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.N = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        requestLayout();
    }

    public void setType(sca scaVar) {
        if (scaVar != null && this.b != scaVar) {
            this.b = scaVar;
            int ordinal = scaVar.ordinal();
            GradientDrawable gradientDrawable = this.O;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    float O = an.O(3.0f);
                    gradientDrawable.setCornerRadii(new float[]{O, O, O, O, 0.0f, 0.0f, 0.0f, 0.0f});
                    return;
                }
                return;
            }
            gradientDrawable.setCornerRadius(0.0f);
        }
    }

    public void setUnderlineColor(int i) {
        this.M = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.M = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        if (this.Q != i) {
            this.Q = i;
            invalidate();
        }
    }

    public void j() {
    }

    public void p() {
    }

    public void o(int i, int i2) {
    }
}
