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
public final class vdc extends FrameLayout implements ut7 {
    public ue9 E;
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
    public final nvb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final sdc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final kdc h;
    public final ldc n;
    public final mdc r;
    public final udc s;
    public final pcb w;
    public final FrameLayout x;
    public e y;

    public vdc(Context context, final sdc sdcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, nvb nvbVar) {
        super(context);
        int i = uic.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = sdcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = nvbVar;
        udc udcVar = new udc(this, context);
        this.s = udcVar;
        this.w = new pcb(context, new jdc(this, sdcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, nvbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        qwb.h(svb.h5, nvbVar, frameLayout);
        kdc kdcVar = new kdc(this, context, nvbVar);
        this.h = kdcVar;
        kdcVar.setHint(fg6.M0(2131745378, null));
        frameLayout.addView(kdcVar, n0f.e(-1, -1, 48));
        ldc ldcVar = new ldc(this, context, sdcVar);
        this.n = ldcVar;
        final ua9 ua9Var = new ua9(this, (byte) 27);
        ldcVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                ua9 ua9Var2 = ua9Var;
                return sdcVar.e(vdc.this.n, ua9Var2, motionEvent);
            }
        });
        ldcVar.setOverScrollMode(2);
        ldcVar.setClipToPadding(false);
        ldcVar.setItemAnimator(null);
        ldcVar.setLayoutAnimation(null);
        mdc mdcVar = new mdc(this, ul.M(58.0f), ldcVar);
        this.r = mdcVar;
        ldcVar.setLayoutManager(mdcVar);
        mdcVar.O = new ndc(this);
        ldcVar.setOnScrollListener(new odc(this));
        ldcVar.setAdapter(udcVar);
        ldcVar.setOnItemClickListener(ua9Var);
        addView(ldcVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        qwb.h(svb.V5, nvbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1());
        layoutParams.topMargin = ul.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, n0f.e(-1, 58, 51));
        d();
        yt7 f = yt7.f(i);
        f.b(this, yt7.z0);
        f.b(this, yt7.B0);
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
            er8.s(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.M == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new rdc(this, contentTopOffset));
                this.M.addListener(new tcb(this, (byte) 15));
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
        pdc pdcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            sdc sdcVar = this.b;
            sdcVar.getClass();
            if (sdcVar instanceof r24) {
                pdcVar = new pdc(this);
            } else {
                pdcVar = null;
            }
            icb icbVar = new icb(getContext(), this.y, inputStickerSet2, null, pdcVar, this.Q);
            icbVar.Z1 = false;
            icbVar.S1 = new qdc(this, inputStickerSet2);
            this.y.showDialog(icbVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        ldc ldcVar = this.n;
        int childCount = ldcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = ldcVar.getPaddingTop();
            this.F = paddingTop;
            ldcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = ldcVar.getChildAt(0);
        for (int i2 = 1; i2 < ldcVar.getChildCount(); i2++) {
            View childAt2 = ldcVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        md9 md9Var = (md9) ldcVar.H(childAt);
        int top = childAt.getTop() - ul.M(58.0f);
        if (top > 0 && md9Var != null && md9Var.b() == 0) {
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
        ldcVar.setTopGlowOffset(ul.M(58.0f) + i);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        ldc ldcVar = this.n;
        ie9 adapter = ldcVar.getAdapter();
        udc udcVar = this.s;
        if (adapter == udcVar) {
            udcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = ldcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ldcVar.getChildAt(i);
            if (childAt instanceof kbb) {
                kbb kbbVar = (kbb) childAt;
                kbbVar.d();
                kbbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.z0;
        ldc ldcVar = this.n;
        udc udcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.K) {
                    ie9 adapter = ldcVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                udcVar.G();
            }
        } else if (i == yt7.B0) {
            if (this.L != yw6.d0(this.a).Z()) {
                this.K = false;
            }
            if (this.K) {
                ie9 adapter2 = ldcVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            udcVar.G();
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
                mdc mdcVar = this.r;
                View m = mdcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = mdcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int x0 = svb.x0(null, svb.Di, false);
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
        ie9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.J = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.J) {
            this.J = true;
            udc udcVar = this.s;
            udcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.P;
            if (stickerSetCovered != null && (num = (Integer) udcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), ul.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = ul.M(58.0f) + i;
        ldc ldcVar = this.n;
        if (ldcVar.getPaddingTop() != M) {
            this.I = true;
            ldcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(ue9 ue9Var) {
        this.E = ue9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
