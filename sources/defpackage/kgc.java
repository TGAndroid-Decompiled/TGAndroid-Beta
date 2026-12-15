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
public final class kgc extends FrameLayout implements nv7 {
    public ug9 E;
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
    public final yxb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final hgc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final zfc h;
    public final agc n;
    public final bgc r;
    public final jgc s;
    public final xeb w;
    public final FrameLayout x;
    public e y;

    public kgc(Context context, final hgc hgcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, yxb yxbVar) {
        super(context);
        int i = dlc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = hgcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = yxbVar;
        jgc jgcVar = new jgc(this, context);
        this.s = jgcVar;
        this.w = new xeb(context, new yfc(this, hgcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, yxbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        ezb.h(cyb.b5, yxbVar, frameLayout);
        zfc zfcVar = new zfc(this, context, yxbVar);
        this.h = zfcVar;
        zfcVar.setHint(hi6.M0(2131745345, null));
        frameLayout.addView(zfcVar, h3f.e(-1, -1, 48));
        agc agcVar = new agc(this, context, hgcVar);
        this.n = agcVar;
        final gc9 gc9Var = new gc9(this, (byte) 28);
        agcVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                gc9 gc9Var2 = gc9Var;
                return hgcVar.e(kgc.this.n, gc9Var2, motionEvent);
            }
        });
        agcVar.setOverScrollMode(2);
        agcVar.setClipToPadding(false);
        agcVar.setItemAnimator(null);
        agcVar.setLayoutAnimation(null);
        bgc bgcVar = new bgc(this, bm.M(58.0f), agcVar);
        this.r = bgcVar;
        agcVar.setLayoutManager(bgcVar);
        bgcVar.O = new cgc(this);
        agcVar.setOnScrollListener(new dgc(this));
        agcVar.setAdapter(jgcVar);
        agcVar.setOnItemClickListener(gc9Var);
        addView(agcVar, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        ezb.h(cyb.P5, yxbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, h3f.e(-1, 58, 51));
        d();
        rv7 f = rv7.f(i);
        f.b(this, rv7.z0);
        f.b(this, rv7.B0);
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
            ct8.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new ggc(this, contentTopOffset));
                this.M.addListener(new hcb(this, (byte) 19));
                this.M.setDuration(250L);
                this.M.setInterpolator(kb.w);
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
        egc egcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            hgc hgcVar = this.b;
            hgcVar.getClass();
            if (hgcVar instanceof j34) {
                egcVar = new egc(this);
            } else {
                egcVar = null;
            }
            peb pebVar = new peb(getContext(), this.y, inputStickerSet2, null, egcVar, this.Q);
            pebVar.Z1 = false;
            pebVar.S1 = new fgc(this, inputStickerSet2);
            this.y.showDialog(pebVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        agc agcVar = this.n;
        int childCount = agcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = agcVar.getPaddingTop();
            this.F = paddingTop;
            agcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = agcVar.getChildAt(0);
        for (int i2 = 1; i2 < agcVar.getChildCount(); i2++) {
            View childAt2 = agcVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        nf9 nf9Var = (nf9) agcVar.I(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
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
        agcVar.setTopGlowOffset(bm.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        agc agcVar = this.n;
        ig9 adapter = agcVar.getAdapter();
        jgc jgcVar = this.s;
        if (adapter == jgcVar) {
            jgcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = agcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = agcVar.getChildAt(i);
            if (childAt instanceof rdb) {
                rdb rdbVar = (rdb) childAt;
                rdbVar.d();
                rdbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.z0;
        agc agcVar = this.n;
        jgc jgcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    ig9 adapter = agcVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                jgcVar.G();
            }
        } else if (i == rv7.B0) {
            if (this.L != py6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                ig9 adapter2 = agcVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            jgcVar.G();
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
                bgc bgcVar = this.r;
                View m = bgcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = bgcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = cyb.v0(null, cyb.xi, false);
                    Paint paint = this.S;
                    paint.setColor(v0);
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
        ig9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            jgc jgcVar = this.s;
            jgcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) jgcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        agc agcVar = this.n;
        if (agcVar.getPaddingTop() != M) {
            this.I = true;
            agcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(ug9 ug9Var) {
        this.E = ug9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
