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
public final class nae extends FrameLayout implements a38 {
    public fp9 H;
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
    public final krd T;
    public float U;
    public final Paint V;
    public final int a;
    public final kae b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final cae h;
    public final dae n;
    public final eae r;
    public final mae s;
    public final iob w;
    public final FrameLayout x;
    public e y;

    public nae(Context context, final kae kaeVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, krd krdVar) {
        super(context);
        int i = mfe.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = kaeVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = stickerSetCovered;
        this.T = krdVar;
        mae maeVar = new mae(this, context);
        this.s = maeVar;
        this.w = new iob(context, new bae(this, kaeVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, krdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        qsd.h(ord.b5, krdVar, frameLayout);
        cae caeVar = new cae(this, context, krdVar);
        this.h = caeVar;
        caeVar.setHint(qo6.M0(2131745267, null));
        frameLayout.addView(caeVar, tzg.e(-1, -1, 48));
        dae daeVar = new dae(this, context, kaeVar);
        this.n = daeVar;
        final ig9 ig9Var = new ig9(this, (byte) 29);
        daeVar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                ig9 ig9Var2 = ig9Var;
                return kaeVar.e(nae.this.n, ig9Var2, motionEvent);
            }
        });
        daeVar.setOverScrollMode(2);
        daeVar.setClipToPadding(false);
        daeVar.setItemAnimator(null);
        daeVar.setLayoutAnimation(null);
        eae eaeVar = new eae(this, an.M(58.0f), daeVar);
        this.r = eaeVar;
        daeVar.setLayoutManager(eaeVar);
        eaeVar.O = new fae(this);
        daeVar.setOnScrollListener(new gae(this));
        daeVar.setAdapter(maeVar);
        daeVar.setOnItemClickListener(ig9Var);
        addView(daeVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        qsd.h(ord.P5, krdVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1());
        layoutParams.topMargin = an.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, tzg.e(-1, 58, 51));
        d();
        e38 f = e38.f(i);
        f.b(this, e38.z0);
        f.b(this, e38.B0);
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
            g19.t(animate, f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (z) {
            if (getContentTopOffset() > 0 && this.P == null) {
                int contentTopOffset = getContentTopOffset();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.P = ofFloat;
                ofFloat.addUpdateListener(new jae(this, contentTopOffset));
                this.P.addListener(new wcb(this, (byte) 22));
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
        hae haeVar;
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            kae kaeVar = this.b;
            kaeVar.getClass();
            if (kaeVar instanceof f74) {
                haeVar = new hae(this);
            } else {
                haeVar = null;
            }
            bob bobVar = new bob(getContext(), this.y, inputStickerSet2, null, haeVar, this.T);
            bobVar.c2 = false;
            bobVar.V1 = new iae(this, inputStickerSet2);
            this.y.showDialog(bobVar);
        }
    }

    public final boolean c() {
        int i;
        boolean z;
        dae daeVar = this.n;
        int childCount = daeVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = daeVar.getPaddingTop();
            this.I = paddingTop;
            daeVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = daeVar.getChildAt(0);
        for (int i2 = 1; i2 < daeVar.getChildCount(); i2++) {
            View childAt2 = daeVar.getChildAt(i2);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        yn9 yn9Var = (yn9) daeVar.J(childAt);
        int top = childAt.getTop() - an.M(58.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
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
        daeVar.setTopGlowOffset(an.M(58.0f) + i);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        dae daeVar = this.n;
        to9 adapter = daeVar.getAdapter();
        mae maeVar = this.s;
        if (adapter == maeVar) {
            maeVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = daeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = daeVar.getChildAt(i);
            if (childAt instanceof dnb) {
                dnb dnbVar = (dnb) childAt;
                dnbVar.d();
                dnbVar.e();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z0;
        dae daeVar = this.n;
        mae maeVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.N) {
                    to9 adapter = daeVar.getAdapter();
                    if (adapter != null) {
                        adapter.n(0, adapter.b(), 0);
                        return;
                    }
                    return;
                }
                maeVar.G();
            }
        } else if (i == e38.B0) {
            if (this.O != q57.e0(this.a).a0()) {
                this.N = false;
            }
            if (this.N) {
                to9 adapter2 = daeVar.getAdapter();
                if (adapter2 != null) {
                    adapter2.n(0, adapter2.b(), 0);
                    return;
                }
                return;
            }
            maeVar.G();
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
                eae eaeVar = this.r;
                View m = eaeVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = eaeVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = ord.v0(null, ord.xi, false);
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
        to9 adapter = this.n.getAdapter();
        adapter.g(adapter.b() - 1);
        this.M = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.M) {
            this.M = true;
            mae maeVar = this.s;
            maeVar.G();
            TLRPC.StickerSetCovered stickerSetCovered = this.S;
            if (stickerSetCovered != null && (num = (Integer) maeVar.h.get(stickerSetCovered)) != null) {
                this.r.g1(num.intValue(), an.M(58.0f) + (-this.n.getPaddingTop()));
            }
        }
    }

    public void setContentViewPaddingTop(int i) {
        int M = an.M(58.0f) + i;
        dae daeVar = this.n;
        if (daeVar.getPaddingTop() != M) {
            this.L = true;
            daeVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(fp9 fp9Var) {
        this.H = fp9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
