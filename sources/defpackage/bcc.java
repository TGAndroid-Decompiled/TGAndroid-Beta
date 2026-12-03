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
public final class bcc extends FrameLayout implements as7 {
    public fd9 E;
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
    public final stb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final ybc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final qbc h;
    public final rbc n;
    public final sbc r;
    public final acc s;
    public final uab w;
    public final FrameLayout x;
    public e y;

    public bcc(Context context, final ybc ybcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, stb stbVar) {
        super(context);
        int i = ygc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = ybcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = stbVar;
        acc accVar = new acc(this, context);
        this.s = accVar;
        this.w = new uab(context, new pbc(this, ybcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, stbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        uub.h(wtb.h5, stbVar, frameLayout);
        qbc qbcVar = new qbc(this, context, stbVar);
        this.h = qbcVar;
        qbcVar.setHint(qf6.M0(2131745417, null));
        frameLayout.addView(qbcVar, sye.e(-1, -1, 48));
        rbc rbcVar = new rbc(this, context, ybcVar);
        this.n = rbcVar;
        final d99 d99Var = new d99(this, (byte) 27);
        rbcVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                d99 d99Var2 = d99Var;
                return ybcVar.e(bcc.this.n, d99Var2, motionEvent);
            }
        });
        rbcVar.setOverScrollMode(2);
        rbcVar.setClipToPadding(false);
        rbcVar.setItemAnimator(null);
        rbcVar.setLayoutAnimation(null);
        sbc sbcVar = new sbc(this, pl.M(58.0f), rbcVar);
        this.r = sbcVar;
        rbcVar.setLayoutManager(sbcVar);
        sbcVar.O = new tbc(this);
        rbcVar.setOnScrollListener(new ubc(this));
        rbcVar.setAdapter(accVar);
        rbcVar.setOnItemClickListener(d99Var);
        addView(rbcVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        uub.h(wtb.V5, stbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1());
        layoutParams.topMargin = pl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, sye.e(-1, 58, 51));
        d();
        es7 f = es7.f(i);
        f.b(this, es7.x0);
        f.b(this, es7.z0);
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
            op8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new xbc(this, contentTopOffset));
                this.M.addListener(new kfb(this, (byte) 11));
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
        vbc vbcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            ybc ybcVar = this.b;
            ybcVar.getClass();
            if (ybcVar instanceof n24) {
                vbcVar = new vbc(this);
            } else {
                vbcVar = null;
            }
            nab nabVar = new nab(getContext(), this.y, inputStickerSet2, null, vbcVar, this.Q);
            nabVar.Z1 = false;
            nabVar.S1 = new wbc(this, inputStickerSet2);
            this.y.showDialog(nabVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        rbc rbcVar = this.n;
        int childCount = rbcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = rbcVar.getPaddingTop();
            this.F = paddingTop;
            rbcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = rbcVar.getChildAt(0);
        for (int i2 = 1; i2 < rbcVar.getChildCount(); i2++) {
            View childAt2 = rbcVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        wb9 wb9Var = (wb9) rbcVar.H(childAt);
        int top = childAt.getTop() - pl.M(58.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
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
        rbcVar.setTopGlowOffset(pl.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        rbc rbcVar = this.n;
        sc9 adapter = rbcVar.getAdapter();
        acc accVar = this.s;
        if (adapter == accVar) {
            accVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = rbcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rbcVar.getChildAt(i);
            if (childAt instanceof o9b) {
                o9b o9bVar = (o9b) childAt;
                o9bVar.d();
                o9bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.x0;
        rbc rbcVar = this.n;
        acc accVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    sc9 adapter = rbcVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                accVar.G();
            }
        } else if (i == es7.z0) {
            if (this.L != iw6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                sc9 adapter2 = rbcVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            accVar.G();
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
                sbc sbcVar = this.r;
                View m = sbcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = sbcVar.m(num.intValue() + 1);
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
        sc9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            acc accVar = this.s;
            accVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) accVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), pl.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = pl.M(58.0f) + i;
        rbc rbcVar = this.n;
        if (rbcVar.getPaddingTop() != M) {
            this.I = true;
            rbcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(fd9 fd9Var) {
        this.E = fd9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
