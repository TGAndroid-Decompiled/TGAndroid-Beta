package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class edf extends FrameLayout implements ss7 {
    public hc9 H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public long O;
    public ValueAnimator P;
    public boolean Q;
    public boolean R;
    public final szc S;
    public final wue T;
    public float U;
    public final Paint V;
    public final int a;
    public final bdf b;
    public final szc[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final xcf h;
    public final mx n;
    public final ycf r;
    public final ddf s;
    public final p7b w;
    public final FrameLayout x;
    public e y;

    public edf(Context context, final bdf bdfVar, szc[] szcVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, szc szcVar, wue wueVar) {
        super(context);
        int i = zhf.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = bdfVar;
        this.c = szcVarArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = szcVar;
        this.T = wueVar;
        ddf ddfVar = new ddf(this, context);
        this.s = ddfVar;
        this.w = new p7b(context, new xc9(this, bdfVar, false, (byte) 15), szcVarArr, longSparseArray, longSparseArray2, wueVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        bwe.h(ave.b5, wueVar, frameLayout);
        xcf xcfVar = new xcf(this, context, wueVar);
        this.h = xcfVar;
        xcfVar.setHint(rf6.M0(2131745234, null));
        frameLayout.addView(xcfVar, g2i.e(-1, -1, 48));
        mx mxVar = new mx(this, context, bdfVar);
        this.n = mxVar;
        final t39 t39Var = new t39(this, (byte) 29);
        mxVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                t39 t39Var2 = t39Var;
                return bdfVar.e(edf.this.n, t39Var2, motionEvent);
            }
        });
        mxVar.setOverScrollMode(2);
        mxVar.setClipToPadding(false);
        mxVar.setItemAnimator(null);
        mxVar.setLayoutAnimation(null);
        ycf ycfVar = new ycf(this, pm.M(58.0f), mxVar);
        this.r = ycfVar;
        mxVar.setLayoutManager(ycfVar);
        ycfVar.O = new rv(this, (byte) 23);
        mxVar.setOnScrollListener(new pma(this, (byte) 16));
        mxVar.setAdapter(ddfVar);
        mxVar.setOnItemClickListener(t39Var);
        addView(mxVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        bwe.h(ave.P5, wueVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1());
        layoutParams.topMargin = pm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, g2i.e(-1, 58, 51));
        d();
        ws7 f = ws7.f(i);
        f.b(this, ws7.z0);
        f.b(this, ws7.B0);
    }

    private void setShadowVisible(boolean z) {
        float f;
        if (this.K != z) {
            this.K = z;
            ViewPropertyAnimator animate = this.f.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qp8.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.P == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.P = ofFloat;
                ofFloat.addUpdateListener(new adf(this, contentTopOffset));
                this.P.addListener(new msa(this, (byte) 23));
                this.P.setDuration(250L);
                this.P.setInterpolator(kb.w);
                this.P.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P.cancel();
            this.P = null;
        }
    }

    public final void b(defpackage.rzc r10, defpackage.q6c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.edf.b(rzc, q6c):void");
    }

    public final boolean c() {
        int i;
        boolean z;
        mx mxVar = this.n;
        int childCount = mxVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = mxVar.getPaddingTop();
            this.I = paddingTop;
            mxVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = mxVar.getChildAt(0);
        for (int i2 = 1; i2 < mxVar.getChildCount(); i2++) {
            View childAt2 = mxVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        bb9 bb9Var = (bb9) mxVar.J(childAt);
        int top = childAt.getTop() - pm.M(58.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        if (top < 0) {
            z = true;
        } else {
            z = false;
        }
        setShadowVisible(z);
        if (this.I == i) {
            return false;
        }
        this.I = i;
        mxVar.setTopGlowOffset(pm.M(58.0f) + i);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        mx mxVar = this.n;
        vb9 adapter = mxVar.getAdapter();
        ddf ddfVar = this.s;
        if (adapter == ddfVar) {
            ddfVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = mxVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof n6b) {
                n6b n6bVar = (n6b) childAt;
                n6bVar.d();
                n6bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z0;
        mx mxVar = this.n;
        ddf ddfVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.N) {
                    vb9 adapter = mxVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                ddfVar.G();
            }
        } else if (i == ws7.B0) {
            if (this.O != cw6.e0(this.a).a0()) {
                this.N = false;
            }
            if (this.N) {
                vb9 adapter2 = mxVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            ddfVar.G();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        szc szcVar;
        int i;
        int i2;
        float f;
        float f2 = this.U;
        if (f2 != 0.0f && (szcVar = this.S) != null) {
            float f3 = f2 - 0.0053333333f;
            this.U = f3;
            if (f3 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(szcVar);
            if (num != null) {
                int intValue = num.intValue();
                ycf ycfVar = this.r;
                View m = ycfVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = ycfVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = ave.v0(null, ave.xi, false);
                    Paint paint = this.V;
                    paint.setColor(v0);
                    float f4 = this.U;
                    if (f4 < 0.06f) {
                        f = f4 / 0.06f;
                    } else {
                        f = 1.0f;
                    }
                    paint.setAlpha((int) (f * 25.5f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                    super.dispatchDraw(canvas2);
                }
            }
        }
        canvas2 = canvas;
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.J = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.J) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.I;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        vb9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.M = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.M) {
            this.M = true;
            ddf ddfVar = this.s;
            ddfVar.G();
            szc szcVar = this.S;
            if (szcVar != null && (num = (Integer) ddfVar.h.get(szcVar)) != null) {
                this.r.g1(num.intValue(), pm.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = pm.M(58.0f) + i;
        mx mxVar = this.n;
        if (mxVar.getPaddingTop() != M) {
            this.L = true;
            mxVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(hc9 hc9Var) {
        this.H = hc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
