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
public final class ibc extends FrameLayout implements kr7 {
    public pc9 E;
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
    public final atb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final fbc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final xac h;
    public final yac n;
    public final zac r;
    public final hbc s;
    public final bab w;
    public final FrameLayout x;
    public e y;

    public ibc(Context context, final fbc fbcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, atb atbVar) {
        super(context);
        int i = dgc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = fbcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = atbVar;
        hbc hbcVar = new hbc(this, context);
        this.s = hbcVar;
        this.w = new bab(context, new wac(this, fbcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, atbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        cub.h(etb.h5, atbVar, frameLayout);
        xac xacVar = new xac(this, context, atbVar);
        this.h = xacVar;
        xacVar.setHint(ue6.M0(2131745423, null));
        frameLayout.addView(xacVar, vxe.e(-1, -1, 48));
        yac yacVar = new yac(this, context, fbcVar);
        this.n = yacVar;
        final l89 l89Var = new l89(this, (byte) 27);
        yacVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                l89 l89Var2 = l89Var;
                return fbcVar.e(ibc.this.n, l89Var2, motionEvent);
            }
        });
        yacVar.setOverScrollMode(2);
        yacVar.setClipToPadding(false);
        yacVar.setItemAnimator(null);
        yacVar.setLayoutAnimation(null);
        zac zacVar = new zac(this, gl.M(58.0f), yacVar);
        this.r = zacVar;
        yacVar.setLayoutManager(zacVar);
        zacVar.O = new abc(this);
        yacVar.setOnScrollListener(new bbc(this));
        yacVar.setAdapter(hbcVar);
        yacVar.setOnItemClickListener(l89Var);
        addView(yacVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        cub.h(etb.V5, atbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1());
        layoutParams.topMargin = gl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, vxe.e(-1, 58, 51));
        d();
        or7 f = or7.f(i);
        f.b(this, or7.x0);
        f.b(this, or7.z0);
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
            zo8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new ebc(this, contentTopOffset));
                this.M.addListener(new reb(this, (byte) 11));
                this.M.setDuration(250L);
                this.M.setInterpolator(gb.w);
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
        cbc cbcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            fbc fbcVar = this.b;
            fbcVar.getClass();
            if (fbcVar instanceof r14) {
                cbcVar = new cbc(this);
            } else {
                cbcVar = null;
            }
            u9b u9bVar = new u9b(getContext(), this.y, inputStickerSet2, null, cbcVar, this.Q);
            u9bVar.Z1 = false;
            u9bVar.S1 = new dbc(this, inputStickerSet2);
            this.y.showDialog(u9bVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        yac yacVar = this.n;
        int childCount = yacVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = yacVar.getPaddingTop();
            this.F = paddingTop;
            yacVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = yacVar.getChildAt(0);
        for (int i2 = 1; i2 < yacVar.getChildCount(); i2++) {
            View childAt2 = yacVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        eb9 eb9Var = (eb9) yacVar.H(childAt);
        int top = childAt.getTop() - gl.M(58.0f);
        if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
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
        yacVar.setTopGlowOffset(gl.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        yac yacVar = this.n;
        cc9 adapter = yacVar.getAdapter();
        hbc hbcVar = this.s;
        if (adapter == hbcVar) {
            hbcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = yacVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yacVar.getChildAt(i);
            if (childAt instanceof v8b) {
                v8b v8bVar = (v8b) childAt;
                v8bVar.d();
                v8bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.x0;
        yac yacVar = this.n;
        hbc hbcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    cc9 adapter = yacVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                hbcVar.G();
            }
        } else if (i == or7.z0) {
            if (this.L != nv6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                cc9 adapter2 = yacVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            hbcVar.G();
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
                zac zacVar = this.r;
                View m = zacVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = zacVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = etb.w0(null, etb.Fi, false);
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
        cc9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            hbc hbcVar = this.s;
            hbcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) hbcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), gl.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = gl.M(58.0f) + i;
        yac yacVar = this.n;
        if (yacVar.getPaddingTop() != M) {
            this.I = true;
            yacVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(pc9 pc9Var) {
        this.E = pc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
