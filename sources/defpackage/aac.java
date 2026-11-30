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
public final class aac extends FrameLayout implements hq7 {
    public kb9 E;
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
    public final trb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final x9c b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final p9c h;
    public final q9c n;
    public final r9c r;
    public final z9c s;
    public final w8b w;
    public final FrameLayout x;
    public e y;

    public aac(Context context, final x9c x9cVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, trb trbVar) {
        super(context);
        int i = wec.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = x9cVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = trbVar;
        z9c z9cVar = new z9c(this, context);
        this.s = z9cVar;
        this.w = new w8b(context, new o9c(this, x9cVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, trbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        vsb.h(xrb.h5, trbVar, frameLayout);
        p9c p9cVar = new p9c(this, context, trbVar);
        this.h = p9cVar;
        p9cVar.setHint(xd6.M0(2131745425, null));
        frameLayout.addView(p9cVar, rwe.e(-1, -1, 48));
        q9c q9cVar = new q9c(this, context, x9cVar);
        this.n = q9cVar;
        final h79 h79Var = new h79(this, (byte) 27);
        q9cVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                h79 h79Var2 = h79Var;
                return x9cVar.e(aac.this.n, h79Var2, motionEvent);
            }
        });
        q9cVar.setOverScrollMode(2);
        q9cVar.setClipToPadding(false);
        q9cVar.setItemAnimator(null);
        q9cVar.setLayoutAnimation(null);
        r9c r9cVar = new r9c(this, hl.M(58.0f), q9cVar);
        this.r = r9cVar;
        q9cVar.setLayoutManager(r9cVar);
        r9cVar.O = new s9c(this);
        q9cVar.setOnScrollListener(new t9c(this));
        q9cVar.setAdapter(z9cVar);
        q9cVar.setOnItemClickListener(h79Var);
        addView(q9cVar, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        vsb.h(xrb.V5, trbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hl.f1());
        layoutParams.topMargin = hl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, rwe.e(-1, 58, 51));
        d();
        lq7 f = lq7.f(i);
        f.b(this, lq7.x0);
        f.b(this, lq7.z0);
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
            tn8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new w9c(this, contentTopOffset));
                this.M.addListener(new mqb(this, (byte) 9));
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
        u9c u9cVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            x9c x9cVar = this.b;
            x9cVar.getClass();
            if (x9cVar instanceof v04) {
                u9cVar = new u9c(this);
            } else {
                u9cVar = null;
            }
            p8b p8bVar = new p8b(getContext(), this.y, inputStickerSet2, null, u9cVar, this.Q);
            p8bVar.d2 = false;
            p8bVar.W1 = new v9c(this, inputStickerSet2);
            this.y.showDialog(p8bVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        q9c q9cVar = this.n;
        int childCount = q9cVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = q9cVar.getPaddingTop();
            this.F = paddingTop;
            q9cVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = q9cVar.getChildAt(0);
        for (int i2 = 1; i2 < q9cVar.getChildCount(); i2++) {
            View childAt2 = q9cVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        ba9 ba9Var = (ba9) q9cVar.H(childAt);
        int top = childAt.getTop() - hl.M(58.0f);
        if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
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
        q9cVar.setTopGlowOffset(hl.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        q9c q9cVar = this.n;
        xa9 adapter = q9cVar.getAdapter();
        z9c z9cVar = this.s;
        if (adapter == z9cVar) {
            z9cVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = q9cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q9cVar.getChildAt(i);
            if (childAt instanceof p7b) {
                p7b p7bVar = (p7b) childAt;
                p7bVar.d();
                p7bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.x0;
        q9c q9cVar = this.n;
        z9c z9cVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    xa9 adapter = q9cVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                z9cVar.G();
            }
        } else if (i == lq7.z0) {
            if (this.L != qu6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                xa9 adapter2 = q9cVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            z9cVar.G();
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
                r9c r9cVar = this.r;
                View m = r9cVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = r9cVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = xrb.w0(null, xrb.Fi, false);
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
        xa9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            z9c z9cVar = this.s;
            z9cVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) z9cVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), hl.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = hl.M(58.0f) + i;
        q9c q9cVar = this.n;
        if (q9cVar.getPaddingTop() != M) {
            this.I = true;
            q9cVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(kb9 kb9Var) {
        this.E = kb9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
