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
public final class epc extends FrameLayout implements r18 {
    public sn9 H;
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
    public final f6c T;
    public float U;
    public final Paint V;
    public final int a;
    public final bpc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final toc h;
    public final uoc n;
    public final voc r;
    public final dpc s;
    public final smb w;
    public final FrameLayout x;
    public e y;

    public epc(Context context, final bpc bpcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, f6c f6cVar) {
        super(context);
        int i = ztc.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = bpcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = stickerSetCovered;
        this.T = f6cVar;
        dpc dpcVar = new dpc(this, context);
        this.s = dpcVar;
        this.w = new smb(context, new soc(this, bpcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, f6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        m7c.h(j6c.b5, f6cVar, frameLayout);
        toc tocVar = new toc(this, context, f6cVar);
        this.h = tocVar;
        tocVar.setHint(on6.M0(2131745309, null));
        frameLayout.addView(tocVar, zdf.e(-1, -1, 48));
        uoc uocVar = new uoc(this, context, bpcVar);
        this.n = uocVar;
        final fj9 fj9Var = new fj9(this, (byte) 28);
        uocVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                fj9 fj9Var2 = fj9Var;
                return bpcVar.e(epc.this.n, fj9Var2, motionEvent);
            }
        });
        uocVar.setOverScrollMode(2);
        uocVar.setClipToPadding(false);
        uocVar.setItemAnimator(null);
        uocVar.setLayoutAnimation(null);
        voc vocVar = new voc(this, cm.M(58.0f), uocVar);
        this.r = vocVar;
        uocVar.setLayoutManager(vocVar);
        vocVar.O = new woc(this);
        uocVar.setOnScrollListener(new xoc(this));
        uocVar.setAdapter(dpcVar);
        uocVar.setOnItemClickListener(fj9Var);
        addView(uocVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        m7c.h(j6c.P5, f6cVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1());
        layoutParams.topMargin = cm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, zdf.e(-1, 58, 51));
        d();
        v18 f = v18.f(i);
        f.b(this, v18.z0);
        f.b(this, v18.B0);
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
            wz8.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.P == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.P = ofFloat;
                ofFloat.addUpdateListener(new apc(this, contentTopOffset));
                this.P.addListener(new ckb(this, (byte) 19));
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
        yoc yocVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            bpc bpcVar = this.b;
            bpcVar.getClass();
            if (bpcVar instanceof e64) {
                yocVar = new yoc(this);
            } else {
                yocVar = null;
            }
            lmb lmbVar = new lmb(getContext(), this.y, inputStickerSet2, null, yocVar, this.T);
            lmbVar.c2 = false;
            lmbVar.V1 = new zoc(this, inputStickerSet2);
            this.y.showDialog(lmbVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        uoc uocVar = this.n;
        int childCount = uocVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = uocVar.getPaddingTop();
            this.I = paddingTop;
            uocVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = uocVar.getChildAt(0);
        for (int i2 = 1; i2 < uocVar.getChildCount(); i2++) {
            View childAt2 = uocVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        lm9 lm9Var = (lm9) uocVar.J(childAt);
        int top = childAt.getTop() - cm.M(58.0f);
        if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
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
        uocVar.setTopGlowOffset(cm.M(58.0f) + i);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        uoc uocVar = this.n;
        gn9 adapter = uocVar.getAdapter();
        dpc dpcVar = this.s;
        if (adapter == dpcVar) {
            dpcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = uocVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uocVar.getChildAt(i);
            if (childAt instanceof mlb) {
                mlb mlbVar = (mlb) childAt;
                mlbVar.d();
                mlbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.z0;
        uoc uocVar = this.n;
        dpc dpcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.N) {
                    gn9 adapter = uocVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                dpcVar.G();
            }
        } else if (i == v18.B0) {
            if (this.O != l47.d0(this.a).Z()) {
                this.N = false;
            }
            if (this.N) {
                gn9 adapter2 = uocVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            dpcVar.G();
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
                voc vocVar = this.r;
                View m = vocVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = vocVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = j6c.v0(null, j6c.xi, false);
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
        gn9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.M = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.M) {
            this.M = true;
            dpc dpcVar = this.s;
            dpcVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.S;
            if (stickerSetCovered != null && (num = (Integer) dpcVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), cm.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = cm.M(58.0f) + i;
        uoc uocVar = this.n;
        if (uocVar.getPaddingTop() != M) {
            this.L = true;
            uocVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(sn9 sn9Var) {
        this.H = sn9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
