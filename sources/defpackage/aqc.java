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
public final class aqc extends FrameLayout implements r28 {
    public lo9 H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public long O;
    public ValueAnimator P;
    public boolean Q;
    public boolean R;
    public final TLRPC.StickerSetCovered S;
    public final z6c T;
    public float U;
    public final Paint V;
    public final int a;
    public final xpc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final ppc h;
    public final qpc n;
    public final rpc r;
    public final zpc s;
    public final qnb w;
    public final FrameLayout x;
    public e y;

    public aqc(Context context, final xpc xpcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, z6c z6cVar) {
        super(context);
        int i = yuc.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = xpcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = stickerSetCovered;
        this.T = z6cVar;
        zpc zpcVar = new zpc(this, context);
        this.s = zpcVar;
        this.w = new qnb(context, new opc(this, xpcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, z6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        f8c.h(d7c.b5, z6cVar, frameLayout);
        ppc ppcVar = new ppc(this, context, z6cVar);
        this.h = ppcVar;
        ppcVar.setHint(uo6.M0(2131745267, null));
        frameLayout.addView(ppcVar, eff.e(-1, -1, 48));
        qpc qpcVar = new qpc(this, context, xpcVar);
        this.n = qpcVar;
        final nf9 nf9Var = new nf9(this, (byte) 29);
        qpcVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                nf9 nf9Var2 = nf9Var;
                return xpcVar.e(aqc.this.n, nf9Var2, motionEvent);
            }
        });
        qpcVar.setOverScrollMode(2);
        qpcVar.setClipToPadding(false);
        qpcVar.setItemAnimator(null);
        qpcVar.setLayoutAnimation(null);
        rpc rpcVar = new rpc(this, cn.M(58.0f), qpcVar);
        this.r = rpcVar;
        qpcVar.setLayoutManager(rpcVar);
        rpcVar.O = new spc(this);
        qpcVar.setOnScrollListener(new tpc(this));
        qpcVar.setAdapter(zpcVar);
        qpcVar.setOnItemClickListener(nf9Var);
        addView(qpcVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        f8c.h(d7c.P5, z6cVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1());
        layoutParams.topMargin = cn.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, eff.e(-1, 58, 51));
        d();
        v28 f = v28.f(i);
        f.b(this, v28.z0);
        f.b(this, v28.B0);
    }

    private void setShadowVisible(boolean z) {
        float f;
        if (this.K != z) {
            this.K = z;
            ViewPropertyAnimator animate = this.f.animate();
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            k09.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.P == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.P = ofFloat;
                ofFloat.addUpdateListener(new wpc(this, contentTopOffset));
                this.P.addListener(new rhb(this, (byte) 21));
                this.P.setDuration(250L);
                this.P.setInterpolator(kb.w);
                this.P.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P.cancel();
            this.P = null;
        }
    }

    public final void b(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet) {
        upc upcVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            xpc xpcVar = this.b;
            xpcVar.getClass();
            if (xpcVar instanceof j74) {
                upcVar = new upc(this);
            } else {
                upcVar = null;
            }
            jnb jnbVar = new jnb(getContext(), this.y, inputStickerSet2, null, upcVar, this.T);
            jnbVar.c2 = false;
            jnbVar.V1 = new vpc(this, inputStickerSet2);
            this.y.showDialog(jnbVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        qpc qpcVar = this.n;
        int childCount = qpcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = qpcVar.getPaddingTop();
            this.I = paddingTop;
            qpcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = qpcVar.getChildAt(0);
        for (int i2 = 1; i2 < qpcVar.getChildCount(); i2++) {
            View childAt2 = qpcVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        en9 en9Var = (en9) qpcVar.J(childAt);
        int top = childAt.getTop() - cn.M(58.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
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
        if (this.I == i) {
            return false;
        }
        this.I = i;
        qpcVar.setTopGlowOffset(cn.M(58.0f) + i);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        qpc qpcVar = this.n;
        zn9 adapter = qpcVar.getAdapter();
        zpc zpcVar = this.s;
        if (adapter == zpcVar) {
            zpcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = qpcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qpcVar.getChildAt(i);
            if (childAt instanceof lmb) {
                lmb lmbVar = (lmb) childAt;
                lmbVar.d();
                lmbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z0;
        qpc qpcVar = this.n;
        zpc zpcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.N) {
                    zn9 adapter = qpcVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                zpcVar.G();
            }
        } else if (i == v28.B0) {
            if (this.O != i57.e0(this.a).a0()) {
                this.N = false;
            }
            if (this.N) {
                zn9 adapter2 = qpcVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            zpcVar.G();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i;
        int i2;
        float f;
        float f2 = this.U;
        if (f2 != 0.0f && (stickerSetCovered = this.S) != null) {
            float f3 = f2 - 0.0053333333f;
            this.U = f3;
            if (f3 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(stickerSetCovered);
            if (num != null) {
                int intValue = num.intValue();
                rpc rpcVar = this.r;
                View m = rpcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = rpcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = d7c.v0(null, d7c.xi, false);
                    Paint paint = this.V;
                    paint.setColor(v0);
                    float f4 = this.U;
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
        this.J = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.J) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.I;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zn9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.M = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.M) {
            this.M = true;
            zpc zpcVar = this.s;
            zpcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.S;
            if (stickerSetCovered != null && (num = (Integer) zpcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), cn.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = cn.M(58.0f) + i;
        qpc qpcVar = this.n;
        if (qpcVar.getPaddingTop() != M) {
            this.L = true;
            qpcVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(lo9 lo9Var) {
        this.H = lo9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
