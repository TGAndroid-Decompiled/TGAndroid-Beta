package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ol3 extends qm0 implements dcb {
    public static final int C3 = 0;
    public int A3;
    public final sl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final rl3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public ik3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public ihc z3;

    public ol3(sl3 sl3Var, Context context, rl3 rl3Var) {
        super(context, null);
        this.B3 = sl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = rl3Var;
        this.i3 = pl.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return pl.M(48.0f);
    }

    public final void I1(defpackage.ik3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol3.I1(ik3, float, boolean):void");
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof hj5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void J1(boolean z, nh3 nh3Var) {
        mka.l1 = !mka.l1;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putBoolean("archiveHidden", mka.l1);
        edit.apply();
        sl3 sl3Var = this.B3;
        UndoView w3 = sl3Var.w3();
        if (mka.l1) {
            if (nh3Var != null) {
                sl3Var.g2 = true;
                sl3Var.d1 = true;
                int top = (nh3Var.getTop() - getPaddingTop()) + nh3Var.getMeasuredHeight();
                if (sl3Var.L && !sl3Var.F0.g()) {
                    sl3Var.S = true;
                    top += pl.M(81.0f);
                }
                A0(0, top, k63.g);
                if (z) {
                    sl3Var.f1 = true;
                } else {
                    K1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        K1();
        if (z && nh3Var != null) {
            nh3Var.d0();
            nh3Var.invalidate();
        }
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (mka.l1) {
            b = 2;
        } else {
            b = 0;
        }
        rl3 rl3Var = this.n3;
        rl3Var.w = b;
        wj3 wj3Var = rl3Var.n;
        if (wj3Var != null) {
            if (b != 0) {
                z = true;
            }
            wj3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(sl3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.B3.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof nh3) && ((nh3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return sl3.H4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rl3 rl3Var = this.n3;
        if (rl3Var.n != null && sl3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            rl3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            sl3 sl3Var = this.B3;
            if (!sl3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) sl3Var).actionBar;
                    sl3Var.e1 = !aVar.B();
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        rl3[] rl3VarArr;
        AnimatorSet animatorSet;
        rl3 rl3Var = this.n3;
        int K0 = rl3Var.c.K0();
        float f2 = 0.0f;
        sl3 sl3Var = this.B3;
        if (K0 != -1 && rl3Var.e.E == 0 && rl3Var.c.y < 0 && rl3Var.a.getScrollState() != 1) {
            pd9 L = rl3Var.a.L(K0);
            if (L == null) {
                L = rl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (rl3Var.s == 0 && sl3Var.y3() && rl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                rl3Var.c.g1(K0, (int) ((top - this.o3) + sl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            tj3 tj3Var = rl3Var.c;
            if (rl3Var.s == 0 && sl3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            tj3Var.g1(i3, (int) sl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) sl3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = pl.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (sl3Var.L && !sl3Var.P) {
            i5 += pl.M(81.0f);
        }
        if (!sl3Var.P) {
            i5 += pl.M(48.0f);
        }
        this.A3 = 0;
        float p3 = sl3Var.p3(false);
        vl3 vl3Var = sl3Var.L1;
        if (vl3Var != null) {
            f = vl3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = pl.M(50.0f);
        gl3 gl3Var = sl3Var.A0;
        if (gl3Var != null) {
            f2 = gl3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * p3);
        int i7 = i5 + i6;
        this.A3 += i6;
        vl3 vl3Var2 = sl3Var.L1;
        if (vl3Var2 != null) {
            int c = (int) vl3Var2.c(pl.T1(pl.M(14.0f), pl.M(7.0f), p3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - pl.M(Math.max(p3, f) * 5.0f);
        this.A3 -= pl.M(Math.max(p3, f) * 5.0f);
        int F2 = sl3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = sl3Var.L;
            mn4 mn4Var = rl3Var.x;
            if (z) {
                mn4Var.setPaddingTop(M2 - pl.M(81.0f));
            } else {
                mn4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof cm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && sl3Var.getMessagesController().T1) {
            if (rl3Var.s == 0 && sl3Var.y3()) {
                this.m3 = true;
                ((w86) getLayoutManager()).g1(1, (int) sl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!sl3Var.n2 && M2 != 0 && (rl3VarArr = sl3Var.f0) != null && rl3VarArr.length > 1 && !sl3Var.o3 && (animatorSet = sl3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd9 pd9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        if (!this.W1) {
            sl3 sl3Var = this.B3;
            if (!sl3Var.d1 && !sl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                rl3 rl3Var = this.n3;
                if (action == 1 || action == 3) {
                    jy5 jy5Var = rl3Var.e;
                    if (jy5Var.E != 0) {
                        ql3 ql3Var = rl3Var.f;
                        if (ql3Var.f) {
                            ql3Var.g = true;
                            if (jy5Var.i(null, 4) != 0 && (pd9Var = rl3Var.f.e) != null) {
                                View view = pd9Var.a;
                                if (view instanceof nh3) {
                                    nh3 nh3Var = (nh3) view;
                                    long dialogId = nh3Var.getDialogId();
                                    if (vh3.C(dialogId)) {
                                        J1(false, nh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!oe2.Y(sl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) sl3Var).currentAccount;
                                                if (mka.m(i) != 1) {
                                                    i2 = ((e) sl3Var).currentAccount;
                                                    if (mka.m(i2) != 3) {
                                                        i3 = ((e) sl3Var).currentAccount;
                                                        if (mka.m(i3) != 0) {
                                                            i4 = ((e) sl3Var).currentAccount;
                                                            if (mka.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                sl3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            sl3Var.Q2 = !sl3Var.H3(dialog);
                                                            sl3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!sl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        fu7.n(ygc.t0).T(dialogId, 3, 0L);
                                                        if (c41.a(sl3Var)) {
                                                            c41.z(sl3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) sl3Var).currentAccount;
                                                        sl3Var.R2 = !ah7.s1(i5).p2(dialogId, 0L, null);
                                                        if (sl3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        sl3Var.S2 = i6;
                                                        sl3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    sl3Var.P2 = i7;
                                                    sl3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                sl3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (rl3Var.s == 0 && ((action == 1 || action == 3) && rl3Var.w == 2 && sl3Var.y3() && ((w86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    nh3 n3 = sl3.n3(rl3Var);
                    if (n3 != null) {
                        if (mka.k1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (pl.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - sl3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (rl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    sl3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, k63.h);
                                }
                                if (!sl3Var.h3) {
                                    sl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    wj3 wj3Var = rl3Var.n;
                                    if (wj3Var != null) {
                                        wj3Var.a(true);
                                    }
                                }
                                n3.j0();
                                rl3Var.w = (byte) 1;
                                if (pl.C1()) {
                                    pl.i2(qf6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            sl3Var.g2 = true;
                            A0(0, measuredHeight, k63.h);
                            i8 = 2;
                            rl3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ht1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, ep9.w(getViewOffset(), pl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(k63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new fi2(this, (byte) 12));
                            ofFloat.start();
                        }
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(sc9 sc9Var) {
        super.setAdapter(sc9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        sl3.H4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}
