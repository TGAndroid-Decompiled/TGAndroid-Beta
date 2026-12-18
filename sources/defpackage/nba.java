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
public abstract class nba extends HorizontalScrollView {
    public static final int x0 = 0;
    public int H;
    public final hn I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final f6c S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public mba b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final y6c e;
    public float e0;
    public lba f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final kba i0;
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
    public final hn t0;
    public boolean u0;
    public long v0;
    public float w;
    public final kba w0;
    public boolean x;
    public int y;

    public nba(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = mba.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        i83 i83Var = i83.h;
        this.I = new hn(350L, this, i83Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = cm.M(33.0f);
        this.Q = cm.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new kba(this, (byte) 0);
        this.j0 = false;
        this.n0 = cm.M(64.0f);
        this.o0 = cm.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new hn(350L, this, i83Var);
        this.w0 = new kba(this, (byte) 1);
        this.S = f6cVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        y6c y6cVar = new y6c((byte) 15, context, this);
        this.e = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setPadding(cm.M(9.5f), 0, cm.M(9.5f), 0);
        addView(y6cVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(cm.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    public int getTabSize() {
        float f;
        if (this.k0) {
            f = 64.0f;
        } else {
            f = 33.0f;
        }
        return cm.M(f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String l = le9.l(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(l);
        boolean z = false;
        if (frameLayout != null) {
            g(l, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, zdf.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new iba(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(2131296463, Integer.valueOf(i2));
        if (i2 == this.H) {
            z = true;
        }
        frameLayout.setSelected(z);
        this.h.put(l, frameLayout);
        return frameLayout;
    }

    public final nlb c(int i, Drawable drawable) {
        String l = le9.l(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        nlb nlbVar = (nlb) this.n.get(l);
        boolean z = true;
        if (nlbVar != null) {
            g(l, nlbVar, i2);
        } else {
            nlbVar = new nlb(getContext(), 1);
            nlbVar.f.setImageDrawable(drawable);
            nlbVar.setFocusable(true);
            nlbVar.setOnClickListener(new iba(this, (byte) 1));
            nlbVar.setExpanded(this.j0);
            nlbVar.a(this.m0);
            this.e.addView(nlbVar, i2);
        }
        nlbVar.d = false;
        nlbVar.setTag(2131296463, Integer.valueOf(i2));
        if (i2 != this.H) {
            z = false;
        }
        nlbVar.setSelected(z);
        this.h.put(l, nlbVar);
        return nlbVar;
    }

    @Override
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        cm.r(this.i0);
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
            autoTransition.addTransition(new wr8(this, (byte) 1));
            TransitionManager.beginDelayedTransition(this.e, autoTransition);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nba.dispatchDraw(android.graphics.Canvas):void");
    }

    public final boolean e(int i) {
        if (this.W && i >= 0) {
            y6c y6cVar = this.e;
            if (i < y6cVar.getChildCount()) {
                View childAt = y6cVar.getChildAt(i);
                if (childAt instanceof nlb) {
                    nlb nlbVar = (nlb) childAt;
                    if (nlbVar.a == 0 && !nlbVar.d) {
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
        kba kbaVar = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            cm.g3(kbaVar, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                cm.r(kbaVar);
            }
        }
        int action2 = motionEvent.getAction();
        kba kbaVar2 = this.w0;
        y6c y6cVar = this.e;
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
                for (int i2 = 0; i2 < y6cVar.getChildCount(); i2++) {
                    if (i2 != this.b0) {
                        nlb nlbVar = (nlb) y6cVar.getChildAt(i2);
                        nlbVar.H = nlbVar.getLeft();
                        nlbVar.I = true;
                        nlbVar.invalidate();
                    }
                }
                this.c0 += (ceil - this.b0) * getTabSize();
                this.b0 = ceil;
                y6cVar.removeView(this.s);
                y6cVar.addView(this.s, this.b0);
                invalidate();
            }
            this.h0 = this.d0 - motionEvent.getX();
            float x = motionEvent.getX();
            if (x < this.s.getMeasuredWidth() / 2.0f) {
                this.u0 = false;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                cm.g3(kbaVar2, 16L);
            } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
                this.u0 = true;
                if (this.v0 <= 0) {
                    this.v0 = System.currentTimeMillis();
                }
                cm.g3(kbaVar2, 16L);
            } else {
                this.v0 = -1L;
                cm.r(kbaVar2);
            }
            y6cVar.invalidate();
            j();
            return true;
        } else if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        } else {
            this.v0 = -1L;
            cm.r(kbaVar2);
            cm.r(kbaVar);
            if (this.s != null) {
                int i3 = this.a0;
                int i4 = this.b0;
                if (i3 != i4) {
                    o(i3, i4);
                    for (int i5 = 0; i5 < y6cVar.getChildCount(); i5++) {
                        y6cVar.getChildAt(i5).setTag(2131296463, Integer.valueOf(i5));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new v79(this, (byte) 21));
                ofFloat.addListener(new t79(this, (byte) 10));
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
            return cm.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public mba getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        y6c y6cVar = this.e;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                y6cVar.removeView((View) entry.getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (y6cVar.indexOfChild(view) != keyAt) {
                y6cVar.removeView(view);
                y6cVar.addView(view, keyAt);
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
                    nba nbaVar = nba.this;
                    y6c y6cVar = nbaVar.e;
                    if (!z) {
                        float childCount = nbaVar.o0 * y6cVar.getChildCount();
                        float f4 = f;
                        float scrollX = (nbaVar.getScrollX() + f4) / (nbaVar.n0 * y6cVar.getChildCount());
                        float measuredWidth = (childCount - nbaVar.getMeasuredWidth()) / childCount;
                        if (scrollX > measuredWidth) {
                            scrollX = measuredWidth;
                            f4 = 0.0f;
                        }
                        float f5 = childCount * scrollX;
                        if (f5 - f4 < 0.0f) {
                            f5 = f4;
                        }
                        nbaVar.p0 = (nbaVar.getScrollX() + f4) - f5;
                    }
                    nbaVar.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < y6cVar.getChildCount(); i++) {
                        y6cVar.getChildAt(i).invalidate();
                    }
                    y6cVar.invalidate();
                    nbaVar.p();
                }
            });
            this.l0.addListener(new zc7(this, z, f, (byte) 1));
            this.l0.start();
            y6c y6cVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < y6cVar.getChildCount(); i++) {
                    View childAt = y6cVar.getChildAt(i);
                    if (childAt instanceof nlb) {
                        ((nlb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = cm.M(64.0f);
                }
                y6cVar.requestLayout();
                getLayoutParams().height = cm.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * y6cVar.getChildCount() * ((getScrollX() + f) / (this.o0 * y6cVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            y6c y6cVar = this.e;
            View childAt = y6cVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= y6cVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= y6cVar.getChildCount()) {
                    break;
                }
                View childAt2 = y6cVar.getChildAt(i4);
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
            y6c y6cVar = this.e;
            if (y6cVar.getChildAt(i) != null) {
                int left = y6cVar.getChildAt(i).getLeft();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nba.n():void");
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

    public void setDelegate(lba lbaVar) {
        this.f = lbaVar;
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

    public void setType(mba mbaVar) {
        if (mbaVar != null && this.b != mbaVar) {
            this.b = mbaVar;
            int ordinal = mbaVar.ordinal();
            GradientDrawable gradientDrawable = this.O;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    float O = cm.O(3.0f);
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
