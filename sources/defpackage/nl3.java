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
public final class nl3 extends qm0 implements sdb {
    public static final int C3 = 0;
    public int A3;
    public final rl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final ql3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public hk3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public xic z3;

    public nl3(rl3 rl3Var, Context context, ql3 ql3Var) {
        super(context, null);
        this.B3 = rl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = ql3Var;
        this.i3 = pl.M(200.0f);
    }

    @Override
    public final boolean C1() {
        return true;
    }

    @Override
    public final int F1() {
        return pl.M(48.0f);
    }

    public final void H1(defpackage.hk3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl3.H1(hk3, float, boolean):void");
    }

    public final void I1(boolean z, mh3 mh3Var) {
        tla.l1 = !tla.l1;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putBoolean("archiveHidden", tla.l1);
        edit.apply();
        rl3 rl3Var = this.B3;
        UndoView w3 = rl3Var.w3();
        if (tla.l1) {
            if (mh3Var != null) {
                rl3Var.g2 = true;
                rl3Var.d1 = true;
                int top = (mh3Var.getTop() - getPaddingTop()) + mh3Var.getMeasuredHeight();
                if (rl3Var.L && !rl3Var.F0.g()) {
                    rl3Var.S = true;
                    top += pl.M(81.0f);
                }
                A0(0, top, j63.g);
                if (z) {
                    rl3Var.f1 = true;
                } else {
                    J1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        J1();
        if (z && mh3Var != null) {
            mh3Var.c0();
            mh3Var.invalidate();
        }
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof pj5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void J1() {
        byte b;
        boolean z = false;
        if (tla.l1) {
            b = 2;
        } else {
            b = 0;
        }
        ql3 ql3Var = this.n3;
        ql3Var.w = b;
        vj3 vj3Var = ql3Var.n;
        if (vj3Var != null) {
            if (b != 0) {
                z = true;
            }
            vj3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(rl3.I4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof mh3) && ((mh3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return rl3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ql3 ql3Var = this.n3;
        if (ql3Var.n != null && rl3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ql3Var.n.c(canvas, true);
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
            rl3 rl3Var = this.B3;
            if (!rl3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) rl3Var).actionBar;
                    rl3Var.e1 = !aVar.C();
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
        ql3[] ql3VarArr;
        AnimatorSet animatorSet;
        ql3 ql3Var = this.n3;
        int K0 = ql3Var.c.K0();
        float f2 = 0.0f;
        rl3 rl3Var = this.B3;
        if (K0 != -1 && ql3Var.e.E == 0 && ql3Var.c.y < 0 && ql3Var.a.getScrollState() != 1) {
            ue9 L = ql3Var.a.L(K0);
            if (L == null) {
                L = ql3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (ql3Var.s == 0 && rl3Var.y3() && ql3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                ql3Var.c.g1(K0, (int) ((top - this.o3) + rl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            sj3 sj3Var = ql3Var.c;
            if (ql3Var.s == 0 && rl3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            sj3Var.g1(i3, (int) rl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) rl3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = pl.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (rl3Var.L && !rl3Var.P) {
            i5 += pl.M(81.0f);
        }
        if (!rl3Var.P) {
            i5 += pl.M(48.0f);
        }
        this.A3 = 0;
        float p3 = rl3Var.p3(false);
        ul3 ul3Var = rl3Var.L1;
        if (ul3Var != null) {
            f = ul3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = pl.M(50.0f);
        fl3 fl3Var = rl3Var.A0;
        if (fl3Var != null) {
            f2 = fl3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * p3);
        int i7 = i5 + i6;
        this.A3 += i6;
        ul3 ul3Var2 = rl3Var.L1;
        if (ul3Var2 != null) {
            int c = (int) ul3Var2.c(pl.T1(pl.M(14.0f), pl.M(7.0f), p3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - pl.M(Math.max(p3, f) * 5.0f);
        this.A3 -= pl.M(Math.max(p3, f) * 5.0f);
        int F2 = rl3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = rl3Var.L;
            vn4 vn4Var = ql3Var.x;
            if (z) {
                vn4Var.setPaddingTop(M2 - pl.M(81.0f));
            } else {
                vn4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof bm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && rl3Var.getMessagesController().T1) {
            if (ql3Var.s == 0 && rl3Var.y3()) {
                this.m3 = true;
                ((g96) getLayoutManager()).g1(1, (int) rl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!rl3Var.n2 && M2 != 0 && (ql3VarArr = rl3Var.f0) != null && ql3VarArr.length > 1 && !rl3Var.o3 && (animatorSet = rl3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ue9 ue9Var;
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
            rl3 rl3Var = this.B3;
            if (!rl3Var.d1 && !rl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ql3 ql3Var = this.n3;
                if (action == 1 || action == 3) {
                    ty5 ty5Var = ql3Var.e;
                    if (ty5Var.E != 0) {
                        pl3 pl3Var = ql3Var.f;
                        if (pl3Var.f) {
                            pl3Var.g = true;
                            if (ty5Var.i(null, 4) != 0 && (ue9Var = ql3Var.f.e) != null) {
                                View view = ue9Var.a;
                                if (view instanceof mh3) {
                                    mh3 mh3Var = (mh3) view;
                                    long dialogId = mh3Var.getDialogId();
                                    if (uh3.C(dialogId)) {
                                        I1(false, mh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!ne2.Y(rl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) rl3Var).currentAccount;
                                                if (tla.m(i) != 1) {
                                                    i2 = ((e) rl3Var).currentAccount;
                                                    if (tla.m(i2) != 3) {
                                                        i3 = ((e) rl3Var).currentAccount;
                                                        if (tla.m(i3) != 0) {
                                                            i4 = ((e) rl3Var).currentAccount;
                                                            if (tla.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                rl3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            rl3Var.Q2 = !rl3Var.H3(dialog);
                                                            rl3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!rl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        qv7.n(nic.t0).T(dialogId, 3, 0L);
                                                        if (c41.a(rl3Var)) {
                                                            c41.z(rl3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) rl3Var).currentAccount;
                                                        rl3Var.R2 = !kh7.s1(i5).p2(dialogId, 0L, null);
                                                        if (rl3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        rl3Var.S2 = i6;
                                                        rl3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    rl3Var.P2 = i7;
                                                    rl3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                rl3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (ql3Var.s == 0 && ((action == 1 || action == 3) && ql3Var.w == 2 && rl3Var.y3() && ((g96) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    mh3 n3 = rl3.n3(ql3Var);
                    if (n3 != null) {
                        if (tla.k1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (pl.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - rl3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (ql3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    rl3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, j63.h);
                                }
                                if (!rl3Var.h3) {
                                    rl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    vj3 vj3Var = ql3Var.n;
                                    if (vj3Var != null) {
                                        vj3Var.a(true);
                                    }
                                }
                                n3.i0();
                                ql3Var.w = (byte) 1;
                                if (pl.C1()) {
                                    pl.i2(ag6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            rl3Var.g2 = true;
                            A0(0, measuredHeight, j63.h);
                            i8 = 2;
                            ql3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new gt1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, io9.x(getViewOffset(), pl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(j63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ei2(this, (byte) 12));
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
    public void setAdapter(yd9 yd9Var) {
        super.setAdapter(yd9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        rl3.I4 = f;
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
