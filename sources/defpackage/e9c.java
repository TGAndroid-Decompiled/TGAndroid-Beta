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
public final class e9c extends FrameLayout implements kp7 {
    public na9 E;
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
    public final wqb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final a9c b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final s8c h;
    public final t8c n;
    public final u8c r;
    public final d9c s;
    public final w7b w;
    public final FrameLayout x;
    public e y;

    public e9c(Context context, final a9c a9cVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, wqb wqbVar) {
        super(context);
        int i = aec.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = a9cVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = wqbVar;
        d9c d9cVar = new d9c(this, context);
        this.s = d9cVar;
        this.w = new w7b(context, new r8c(this, a9cVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, wqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        asb.h(brb.h5, wqbVar, frameLayout);
        s8c s8cVar = new s8c(this, context, wqbVar);
        this.h = s8cVar;
        s8cVar.setHint(nd6.M0(2131745401, null));
        frameLayout.addView(s8cVar, dve.e(-1, -1, 48));
        t8c t8cVar = new t8c(this, context, a9cVar);
        this.n = t8cVar;
        final u59 u59Var = new u59(this, (byte) 28);
        t8cVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                u59 u59Var2 = u59Var;
                return a9cVar.e(e9c.this.n, u59Var2, motionEvent);
            }
        });
        t8cVar.setOverScrollMode(2);
        t8cVar.setClipToPadding(false);
        t8cVar.setItemAnimator(null);
        t8cVar.setLayoutAnimation(null);
        u8c u8cVar = new u8c(this, hm.L(58.0f), t8cVar);
        this.r = u8cVar;
        t8cVar.setLayoutManager(u8cVar);
        u8cVar.O = new v8c(this);
        t8cVar.setOnScrollListener(new w8c(this));
        t8cVar.setAdapter(d9cVar);
        t8cVar.setOnItemClickListener(u59Var);
        addView(t8cVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        asb.h(brb.V5, wqbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.e1());
        layoutParams.topMargin = hm.L(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, dve.e(-1, 58, 51));
        d();
        op7 f = op7.f(i);
        f.b(this, op7.x0);
        f.b(this, op7.z0);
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
            um8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new z8c(this, contentTopOffset));
                this.M.addListener(new ocb(this, (byte) 11));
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
        x8c x8cVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            a9c a9cVar = this.b;
            a9cVar.getClass();
            if (a9cVar instanceof o14) {
                x8cVar = new x8c(this);
            } else {
                x8cVar = null;
            }
            p7b p7bVar = new p7b(getContext(), this.y, inputStickerSet2, null, x8cVar, this.Q);
            p7bVar.d2 = false;
            p7bVar.W1 = new y8c(this, inputStickerSet2);
            this.y.showDialog(p7bVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        t8c t8cVar = this.n;
        int childCount = t8cVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = t8cVar.getPaddingTop();
            this.F = paddingTop;
            t8cVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = t8cVar.getChildAt(0);
        for (int i2 = 1; i2 < t8cVar.getChildCount(); i2++) {
            View childAt2 = t8cVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        e99 e99Var = (e99) t8cVar.H(childAt);
        int top = childAt.getTop() - hm.L(58.0f);
        if (top > 0 && e99Var != null && e99Var.b() == 0) {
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
        t8cVar.setTopGlowOffset(hm.L(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        t8c t8cVar = this.n;
        aa9 adapter = t8cVar.getAdapter();
        d9c d9cVar = this.s;
        if (adapter == d9cVar) {
            d9cVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = t8cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t8cVar.getChildAt(i);
            if (childAt instanceof q6b) {
                q6b q6bVar = (q6b) childAt;
                q6bVar.d();
                q6bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.x0;
        t8c t8cVar = this.n;
        d9c d9cVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    aa9 adapter = t8cVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                d9cVar.G();
            }
        } else if (i == op7.z0) {
            if (this.L != iu6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                aa9 adapter2 = t8cVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            d9cVar.G();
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
                u8c u8cVar = this.r;
                View m = u8cVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = u8cVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = brb.w0(null, brb.Fi, false);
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
        aa9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            d9c d9cVar = this.s;
            d9cVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) d9cVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), hm.L(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int L = hm.L(58.0f) + i;
        t8c t8cVar = this.n;
        if (t8cVar.getPaddingTop() != L) {
            this.I = true;
            t8cVar.setPadding(0, L, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(na9 na9Var) {
        this.E = na9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
