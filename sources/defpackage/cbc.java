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
public final class cbc extends FrameLayout implements gr7 {
    public lc9 E;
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
    public final vsb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final zac b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final rac h;
    public final sac n;
    public final tac r;
    public final bbc s;
    public final x9b w;
    public final FrameLayout x;
    public e y;

    public cbc(Context context, final zac zacVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, vsb vsbVar) {
        super(context);
        int i = yfc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = zacVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = vsbVar;
        bbc bbcVar = new bbc(this, context);
        this.s = bbcVar;
        this.w = new x9b(context, new qac(this, zacVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, vsbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        xtb.h(zsb.h5, vsbVar, frameLayout);
        rac racVar = new rac(this, context, vsbVar);
        this.h = racVar;
        racVar.setHint(ue6.M0(2131745425, null));
        frameLayout.addView(racVar, rxe.e(-1, -1, 48));
        sac sacVar = new sac(this, context, zacVar);
        this.n = sacVar;
        final h89 h89Var = new h89(this, (byte) 27);
        sacVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                h89 h89Var2 = h89Var;
                return zacVar.e(cbc.this.n, h89Var2, motionEvent);
            }
        });
        sacVar.setOverScrollMode(2);
        sacVar.setClipToPadding(false);
        sacVar.setItemAnimator(null);
        sacVar.setLayoutAnimation(null);
        tac tacVar = new tac(this, gl.M(58.0f), sacVar);
        this.r = tacVar;
        sacVar.setLayoutManager(tacVar);
        tacVar.O = new uac(this);
        sacVar.setOnScrollListener(new vac(this));
        sacVar.setAdapter(bbcVar);
        sacVar.setOnItemClickListener(h89Var);
        addView(sacVar, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        xtb.h(zsb.V5, vsbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1());
        layoutParams.topMargin = gl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, rxe.e(-1, 58, 51));
        d();
        kr7 f = kr7.f(i);
        f.b(this, kr7.x0);
        f.b(this, kr7.z0);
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
            vo8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new yac(this, contentTopOffset));
                this.M.addListener(new neb(this, (byte) 11));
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
        wac wacVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            zac zacVar = this.b;
            zacVar.getClass();
            if (zacVar instanceof r14) {
                wacVar = new wac(this);
            } else {
                wacVar = null;
            }
            q9b q9bVar = new q9b(getContext(), this.y, inputStickerSet2, null, wacVar, this.Q);
            q9bVar.Z1 = false;
            q9bVar.S1 = new xac(this, inputStickerSet2);
            this.y.showDialog(q9bVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        sac sacVar = this.n;
        int childCount = sacVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = sacVar.getPaddingTop();
            this.F = paddingTop;
            sacVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = sacVar.getChildAt(0);
        for (int i2 = 1; i2 < sacVar.getChildCount(); i2++) {
            View childAt2 = sacVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        ab9 ab9Var = (ab9) sacVar.H(childAt);
        int top = childAt.getTop() - gl.M(58.0f);
        if (top > 0 && ab9Var != null && ab9Var.b() == 0) {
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
        sacVar.setTopGlowOffset(gl.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        sac sacVar = this.n;
        yb9 adapter = sacVar.getAdapter();
        bbc bbcVar = this.s;
        if (adapter == bbcVar) {
            bbcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = sacVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = sacVar.getChildAt(i);
            if (childAt instanceof r8b) {
                r8b r8bVar = (r8b) childAt;
                r8bVar.d();
                r8bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.x0;
        sac sacVar = this.n;
        bbc bbcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    yb9 adapter = sacVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                bbcVar.G();
            }
        } else if (i == kr7.z0) {
            if (this.L != nv6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                yb9 adapter2 = sacVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            bbcVar.G();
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
                tac tacVar = this.r;
                View m = tacVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = tacVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = zsb.w0(null, zsb.Fi, false);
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
        yb9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            bbc bbcVar = this.s;
            bbcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) bbcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), gl.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = gl.M(58.0f) + i;
        sac sacVar = this.n;
        if (sacVar.getPaddingTop() != M) {
            this.I = true;
            sacVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(lc9 lc9Var) {
        this.E = lc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
