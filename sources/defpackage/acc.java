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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class acc extends FrameLayout implements zr7 {
    public ed9 E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public long L;
    public ValueAnimator M;
    public boolean N;
    public boolean O;
    public final TLRPC.StickerSetCovered P;
    public final rtb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final xbc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final pbc h;
    public final qbc n;
    public final rbc r;
    public final zbc s;
    public final tab w;
    public final FrameLayout x;
    public e y;

    public acc(Context context, final xbc xbcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, rtb rtbVar) {
        super(context);
        int i = xgc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = xbcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = rtbVar;
        zbc zbcVar = new zbc(this, context);
        this.s = zbcVar;
        this.w = new tab(context, new obc(this, xbcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, rtbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        uub.h(wtb.h5, rtbVar, frameLayout);
        pbc pbcVar = new pbc(this, context, rtbVar);
        this.h = pbcVar;
        pbcVar.setHint(of6.M0(2131745420, null));
        frameLayout.addView(pbcVar, sye.e(-1, -1, 48));
        qbc qbcVar = new qbc(this, context, xbcVar);
        this.n = qbcVar;
        final c99 c99Var = new c99(this, (byte) 27);
        qbcVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                c99 c99Var2 = c99Var;
                return xbcVar.e(acc.this.n, c99Var2, motionEvent);
            }
        });
        qbcVar.setOverScrollMode(2);
        qbcVar.setClipToPadding(false);
        qbcVar.setItemAnimator(null);
        qbcVar.setLayoutAnimation(null);
        rbc rbcVar = new rbc(this, ol.M(58.0f), qbcVar);
        this.r = rbcVar;
        qbcVar.setLayoutManager(rbcVar);
        rbcVar.O = new sbc(this);
        qbcVar.setOnScrollListener(new tbc(this));
        qbcVar.setAdapter(zbcVar);
        qbcVar.setOnItemClickListener(c99Var);
        addView(qbcVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        uub.h(wtb.V5, rtbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ol.f1());
        layoutParams.topMargin = ol.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, sye.e(-1, 58, 51));
        d();
        ds7 f = ds7.f(i);
        f.b(this, ds7.x0);
        f.b(this, ds7.z0);
    }

    private void setShadowVisible(boolean z) {
        float f;
        if (this.H != z) {
            this.H = z;
            ViewPropertyAnimator animate = this.f.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            np8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new wbc(this, contentTopOffset));
                this.M.addListener(new jfb(this, (byte) 11));
                this.M.setDuration(250L);
                this.M.setInterpolator(hb.w);
                this.M.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.M;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.M.cancel();
            this.M = null;
        }
    }

    public final void b(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet) {
        ubc ubcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            xbc xbcVar = this.b;
            xbcVar.getClass();
            if (xbcVar instanceof m24) {
                ubcVar = new ubc(this);
            } else {
                ubcVar = null;
            }
            mab mabVar = new mab(getContext(), this.y, inputStickerSet2, null, ubcVar, this.Q);
            mabVar.Z1 = false;
            mabVar.S1 = new vbc(this, inputStickerSet2);
            this.y.showDialog(mabVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        qbc qbcVar = this.n;
        int childCount = qbcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = qbcVar.getPaddingTop();
            this.F = paddingTop;
            qbcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = qbcVar.getChildAt(0);
        for (int i2 = 1; i2 < qbcVar.getChildCount(); i2++) {
            View childAt2 = qbcVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        vb9 vb9Var = (vb9) qbcVar.H(childAt);
        int top = childAt.getTop() - ol.M(58.0f);
        if (top > 0 && vb9Var != null && vb9Var.b() == 0) {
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
        if (this.F == i) {
            return false;
        }
        this.F = i;
        qbcVar.setTopGlowOffset(ol.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        qbc qbcVar = this.n;
        rc9 adapter = qbcVar.getAdapter();
        zbc zbcVar = this.s;
        if (adapter == zbcVar) {
            zbcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = qbcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qbcVar.getChildAt(i);
            if (childAt instanceof n9b) {
                n9b n9bVar = (n9b) childAt;
                n9bVar.d();
                n9bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.x0;
        qbc qbcVar = this.n;
        zbc zbcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    rc9 adapter = qbcVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                zbcVar.G();
            }
        } else if (i == ds7.z0) {
            if (this.L != gw6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                rc9 adapter2 = qbcVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            zbcVar.G();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i;
        int i2;
        float f;
        float f2 = this.R;
        if (f2 != 0.0f && (stickerSetCovered = this.P) != null) {
            float f3 = f2 - 0.0053333333f;
            this.R = f3;
            if (f3 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(stickerSetCovered);
            if (num != null) {
                int intValue = num.intValue();
                rbc rbcVar = this.r;
                View m = rbcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = rbcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = wtb.w0(null, wtb.Fi, false);
                    Paint paint = this.S;
                    paint.setColor(w0);
                    float f4 = this.R;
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
        this.G = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.G) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.F;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        rc9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            zbc zbcVar = this.s;
            zbcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) zbcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), ol.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = ol.M(58.0f) + i;
        qbc qbcVar = this.n;
        if (qbcVar.getPaddingTop() != M) {
            this.I = true;
            qbcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(ed9 ed9Var) {
        this.E = ed9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
