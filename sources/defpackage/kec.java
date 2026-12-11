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
public final class kec extends FrameLayout implements nu7 {
    public pf9 E;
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
    public final ewb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final hec b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final zdc h;
    public final aec n;
    public final bec r;
    public final jec s;
    public final hdb w;
    public final FrameLayout x;
    public e y;

    public kec(Context context, final hec hecVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, ewb ewbVar) {
        super(context);
        int i = djc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = hecVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = ewbVar;
        jec jecVar = new jec(this, context);
        this.s = jecVar;
        this.w = new hdb(context, new ydc(this, hecVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, ewbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        hxb.h(jwb.h5, ewbVar, frameLayout);
        zdc zdcVar = new zdc(this, context, ewbVar);
        this.h = zdcVar;
        zdcVar.setHint(jh6.M0(2131745361, null));
        frameLayout.addView(zdcVar, b1f.e(-1, -1, 48));
        aec aecVar = new aec(this, context, hecVar);
        this.n = aecVar;
        final cb9 cb9Var = new cb9(this, (byte) 28);
        aecVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                cb9 cb9Var2 = cb9Var;
                return hecVar.e(kec.this.n, cb9Var2, motionEvent);
            }
        });
        aecVar.setOverScrollMode(2);
        aecVar.setClipToPadding(false);
        aecVar.setItemAnimator(null);
        aecVar.setLayoutAnimation(null);
        bec becVar = new bec(this, am.M(58.0f), aecVar);
        this.r = becVar;
        aecVar.setLayoutManager(becVar);
        becVar.O = new cec(this);
        aecVar.setOnScrollListener(new dec(this));
        aecVar.setAdapter(jecVar);
        aecVar.setOnItemClickListener(cb9Var);
        addView(aecVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        hxb.h(jwb.V5, ewbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1());
        layoutParams.topMargin = am.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, b1f.e(-1, 58, 51));
        d();
        ru7 f = ru7.f(i);
        f.b(this, ru7.z0);
        f.b(this, ru7.B0);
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
            zr8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new gec(this, contentTopOffset));
                this.M.addListener(new ocb(this, (byte) 17));
                this.M.setDuration(250L);
                this.M.setInterpolator(jb.w);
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
        eec eecVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            hec hecVar = this.b;
            hecVar.getClass();
            if (hecVar instanceof t24) {
                eecVar = new eec(this);
            } else {
                eecVar = null;
            }
            adb adbVar = new adb(getContext(), this.y, inputStickerSet2, null, eecVar, this.Q);
            adbVar.Z1 = false;
            adbVar.S1 = new fec(this, inputStickerSet2);
            this.y.showDialog(adbVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        aec aecVar = this.n;
        int childCount = aecVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = aecVar.getPaddingTop();
            this.F = paddingTop;
            aecVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = aecVar.getChildAt(0);
        for (int i2 = 1; i2 < aecVar.getChildCount(); i2++) {
            View childAt2 = aecVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        ie9 ie9Var = (ie9) aecVar.H(childAt);
        int top = childAt.getTop() - am.M(58.0f);
        if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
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
        aecVar.setTopGlowOffset(am.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        aec aecVar = this.n;
        df9 adapter = aecVar.getAdapter();
        jec jecVar = this.s;
        if (adapter == jecVar) {
            jecVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = aecVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = aecVar.getChildAt(i);
            if (childAt instanceof bcb) {
                bcb bcbVar = (bcb) childAt;
                bcbVar.d();
                bcbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.z0;
        aec aecVar = this.n;
        jec jecVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    df9 adapter = aecVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                jecVar.G();
            }
        } else if (i == ru7.B0) {
            if (this.L != rx6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                df9 adapter2 = aecVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            jecVar.G();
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
                bec becVar = this.r;
                View m = becVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = becVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int x0 = jwb.x0(null, jwb.Di, false);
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
        df9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            jec jecVar = this.s;
            jecVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) jecVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), am.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = am.M(58.0f) + i;
        aec aecVar = this.n;
        if (aecVar.getPaddingTop() != M) {
            this.I = true;
            aecVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(pf9 pf9Var) {
        this.E = pf9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
