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
public final class pec extends FrameLayout implements zu7 {
    public yf9 E;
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
    public final iwb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final mec b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final eec h;
    public final fec n;
    public final gec r;
    public final oec s;
    public final mdb w;
    public final FrameLayout x;
    public e y;

    public pec(Context context, final mec mecVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, iwb iwbVar) {
        super(context);
        int i = njc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = mecVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = iwbVar;
        oec oecVar = new oec(this, context);
        this.s = oecVar;
        this.w = new mdb(context, new dec(this, mecVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, iwbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        lxb.h(nwb.h5, iwbVar, frameLayout);
        eec eecVar = new eec(this, context, iwbVar);
        this.h = eecVar;
        eecVar.setHint(kh6.M0(2131745369, null));
        frameLayout.addView(eecVar, k1f.e(-1, -1, 48));
        fec fecVar = new fec(this, context, mecVar);
        this.n = fecVar;
        final lb9 lb9Var = new lb9(this, (byte) 28);
        fecVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                lb9 lb9Var2 = lb9Var;
                return mecVar.e(pec.this.n, lb9Var2, motionEvent);
            }
        });
        fecVar.setOverScrollMode(2);
        fecVar.setClipToPadding(false);
        fecVar.setItemAnimator(null);
        fecVar.setLayoutAnimation(null);
        gec gecVar = new gec(this, bm.M(58.0f), fecVar);
        this.r = gecVar;
        fecVar.setLayoutManager(gecVar);
        gecVar.O = new hec(this);
        fecVar.setOnScrollListener(new iec(this));
        fecVar.setAdapter(oecVar);
        fecVar.setOnItemClickListener(lb9Var);
        addView(fecVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        lxb.h(nwb.V5, iwbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, k1f.e(-1, 58, 51));
        d();
        dv7 f = dv7.f(i);
        f.b(this, dv7.z0);
        f.b(this, dv7.B0);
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
            js8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new lec(this, contentTopOffset));
                this.M.addListener(new tcb(this, (byte) 17));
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
        jec jecVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            mec mecVar = this.b;
            mecVar.getClass();
            if (mecVar instanceof v24) {
                jecVar = new jec(this);
            } else {
                jecVar = null;
            }
            fdb fdbVar = new fdb(getContext(), this.y, inputStickerSet2, null, jecVar, this.Q);
            fdbVar.Z1 = false;
            fdbVar.S1 = new kec(this, inputStickerSet2);
            this.y.showDialog(fdbVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        fec fecVar = this.n;
        int childCount = fecVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = fecVar.getPaddingTop();
            this.F = paddingTop;
            fecVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = fecVar.getChildAt(0);
        for (int i2 = 1; i2 < fecVar.getChildCount(); i2++) {
            View childAt2 = fecVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        re9 re9Var = (re9) fecVar.H(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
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
        fecVar.setTopGlowOffset(bm.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        fec fecVar = this.n;
        mf9 adapter = fecVar.getAdapter();
        oec oecVar = this.s;
        if (adapter == oecVar) {
            oecVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = fecVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fecVar.getChildAt(i);
            if (childAt instanceof fcb) {
                fcb fcbVar = (fcb) childAt;
                fcbVar.d();
                fcbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.z0;
        fec fecVar = this.n;
        oec oecVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    mf9 adapter = fecVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                oecVar.G();
            }
        } else if (i == dv7.B0) {
            if (this.L != dy6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                mf9 adapter2 = fecVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            oecVar.G();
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
                gec gecVar = this.r;
                View m = gecVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = gecVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int x0 = nwb.x0(null, nwb.Di, false);
                    Paint paint = this.S;
                    paint.setColor(x0);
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
        mf9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            oec oecVar = this.s;
            oecVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) oecVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        fec fecVar = this.n;
        if (fecVar.getPaddingTop() != M) {
            this.I = true;
            fecVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(yf9 yf9Var) {
        this.E = yf9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
