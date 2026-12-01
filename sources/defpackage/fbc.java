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
public final class fbc extends FrameLayout implements jr7 {
    public oc9 E;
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
    public final ysb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final cbc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final uac h;
    public final vac n;
    public final wac r;
    public final ebc s;
    public final aab w;
    public final FrameLayout x;
    public e y;

    public fbc(Context context, final cbc cbcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, ysb ysbVar) {
        super(context);
        int i = bgc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = cbcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = ysbVar;
        ebc ebcVar = new ebc(this, context);
        this.s = ebcVar;
        this.w = new aab(context, new tac(this, cbcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, ysbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        aub.h(ctb.h5, ysbVar, frameLayout);
        uac uacVar = new uac(this, context, ysbVar);
        this.h = uacVar;
        uacVar.setHint(ve6.M0(2131745425, null));
        frameLayout.addView(uacVar, uxe.e(-1, -1, 48));
        vac vacVar = new vac(this, context, cbcVar);
        this.n = vacVar;
        final k89 k89Var = new k89(this, (byte) 27);
        vacVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                k89 k89Var2 = k89Var;
                return cbcVar.e(fbc.this.n, k89Var2, motionEvent);
            }
        });
        vacVar.setOverScrollMode(2);
        vacVar.setClipToPadding(false);
        vacVar.setItemAnimator(null);
        vacVar.setLayoutAnimation(null);
        wac wacVar = new wac(this, gl.M(58.0f), vacVar);
        this.r = wacVar;
        vacVar.setLayoutManager(wacVar);
        wacVar.O = new xac(this);
        vacVar.setOnScrollListener(new yac(this));
        vacVar.setAdapter(ebcVar);
        vacVar.setOnItemClickListener(k89Var);
        addView(vacVar, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        aub.h(ctb.V5, ysbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1());
        layoutParams.topMargin = gl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, uxe.e(-1, 58, 51));
        d();
        nr7 f = nr7.f(i);
        f.b(this, nr7.x0);
        f.b(this, nr7.z0);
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
            yo8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new bbc(this, contentTopOffset));
                this.M.addListener(new qeb(this, (byte) 11));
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
        zac zacVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            cbc cbcVar = this.b;
            cbcVar.getClass();
            if (cbcVar instanceof s14) {
                zacVar = new zac(this);
            } else {
                zacVar = null;
            }
            t9b t9bVar = new t9b(getContext(), this.y, inputStickerSet2, null, zacVar, this.Q);
            t9bVar.Z1 = false;
            t9bVar.S1 = new abc(this, inputStickerSet2);
            this.y.showDialog(t9bVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        vac vacVar = this.n;
        int childCount = vacVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = vacVar.getPaddingTop();
            this.F = paddingTop;
            vacVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = vacVar.getChildAt(0);
        for (int i2 = 1; i2 < vacVar.getChildCount(); i2++) {
            View childAt2 = vacVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        db9 db9Var = (db9) vacVar.H(childAt);
        int top = childAt.getTop() - gl.M(58.0f);
        if (top > 0 && db9Var != null && db9Var.b() == 0) {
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
        vacVar.setTopGlowOffset(gl.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        vac vacVar = this.n;
        bc9 adapter = vacVar.getAdapter();
        ebc ebcVar = this.s;
        if (adapter == ebcVar) {
            ebcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = vacVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vacVar.getChildAt(i);
            if (childAt instanceof u8b) {
                u8b u8bVar = (u8b) childAt;
                u8bVar.d();
                u8bVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.x0;
        vac vacVar = this.n;
        ebc ebcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    bc9 adapter = vacVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                ebcVar.G();
            }
        } else if (i == nr7.z0) {
            if (this.L != ov6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                bc9 adapter2 = vacVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            ebcVar.G();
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
                wac wacVar = this.r;
                View m = wacVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = wacVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = ctb.w0(null, ctb.Fi, false);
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
        bc9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            ebc ebcVar = this.s;
            ebcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) ebcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), gl.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = gl.M(58.0f) + i;
        vac vacVar = this.n;
        if (vacVar.getPaddingTop() != M) {
            this.I = true;
            vacVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(oc9 oc9Var) {
        this.E = oc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
