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
public final class km3 extends zm0 implements eib {
    public static final int C3 = 0;
    public int A3;
    public final om3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final nm3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public dl3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public joc z3;

    public km3(om3 om3Var, Context context, nm3 nm3Var) {
        super(context, null);
        this.B3 = om3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = nm3Var;
        this.i3 = bm.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int H1() {
        return bm.M(48.0f);
    }

    public final void J1(defpackage.dl3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.J1(dl3, float, boolean):void");
    }

    public final void K1(boolean z, ii3 ii3Var) {
        hqa.n1 = !hqa.n1;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("archiveHidden", hqa.n1);
        edit.apply();
        om3 om3Var = this.B3;
        UndoView w3 = om3Var.w3();
        if (hqa.n1) {
            if (ii3Var != null) {
                om3Var.g2 = true;
                om3Var.d1 = true;
                int top = (ii3Var.getTop() - getPaddingTop()) + ii3Var.getMeasuredHeight();
                if (om3Var.L && !om3Var.F0.g()) {
                    om3Var.S = true;
                    top += bm.M(81.0f);
                }
                C0(0, top, a73.g);
                if (z) {
                    om3Var.f1 = true;
                } else {
                    L1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        L1();
        if (z && ii3Var != null) {
            ii3Var.a0();
            ii3Var.invalidate();
        }
    }

    public final void L1() {
        byte b;
        boolean z = false;
        if (hqa.n1) {
            b = 2;
        } else {
            b = 0;
        }
        nm3 nm3Var = this.n3;
        nm3Var.w = b;
        rk3 rk3Var = nm3Var.n;
        if (rk3Var != null) {
            if (b != 0) {
                z = true;
            }
            rk3Var.X = z;
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof jm5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(om3.I4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ii3) && ((ii3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return om3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nm3 nm3Var = this.n3;
        if (nm3Var.n != null && om3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            nm3Var.n.c(canvas, true);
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
            om3 om3Var = this.B3;
            if (!om3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) om3Var).actionBar;
                    om3Var.e1 = !aVar.C();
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
        nm3[] nm3VarArr;
        AnimatorSet animatorSet;
        nm3 nm3Var = this.n3;
        int K0 = nm3Var.c.K0();
        float f2 = 0.0f;
        om3 om3Var = this.B3;
        if (K0 != -1 && nm3Var.e.E == 0 && nm3Var.c.y < 0 && nm3Var.a.getScrollState() != 1) {
            cj9 N = nm3Var.a.N(K0);
            if (N == null) {
                N = nm3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (nm3Var.s == 0 && om3Var.y3() && nm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                nm3Var.c.g1(K0, (int) ((top - this.o3) + om3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            ok3 ok3Var = nm3Var.c;
            if (nm3Var.s == 0 && om3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ok3Var.g1(i3, (int) om3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) om3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = bm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (om3Var.L && !om3Var.P) {
            i5 += bm.M(81.0f);
        }
        if (!om3Var.P) {
            i5 += bm.M(48.0f);
        }
        this.A3 = 0;
        float p3 = om3Var.p3(false);
        rm3 rm3Var = om3Var.L1;
        if (rm3Var != null) {
            f = rm3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = bm.M(50.0f);
        bm3 bm3Var = om3Var.A0;
        if (bm3Var != null) {
            f2 = bm3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * p3);
        int i7 = i5 + i6;
        this.A3 += i6;
        rm3 rm3Var2 = om3Var.L1;
        if (rm3Var2 != null) {
            int c = (int) rm3Var2.c(bm.V1(bm.M(14.0f), bm.M(7.0f), p3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - bm.M(Math.max(p3, f) * 5.0f);
        this.A3 -= bm.M(Math.max(p3, f) * 5.0f);
        int F2 = om3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = om3Var.L;
            po4 po4Var = nm3Var.x;
            if (z) {
                po4Var.setPaddingTop(M2 - bm.M(81.0f));
            } else {
                po4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof xm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && om3Var.getMessagesController().T1) {
            if (nm3Var.s == 0 && om3Var.y3()) {
                this.m3 = true;
                ((cc6) getLayoutManager()).g1(1, (int) om3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!om3Var.n2 && M2 != 0 && (nm3VarArr = om3Var.f0) != null && nm3VarArr.length > 1 && !om3Var.o3 && (animatorSet = om3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cj9 cj9Var;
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
            om3 om3Var = this.B3;
            if (!om3Var.d1 && !om3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                nm3 nm3Var = this.n3;
                if (action == 1 || action == 3) {
                    m16 m16Var = nm3Var.e;
                    if (m16Var.E != 0) {
                        mm3 mm3Var = nm3Var.f;
                        if (mm3Var.f) {
                            mm3Var.g = true;
                            if (m16Var.i(null, 4) != 0 && (cj9Var = nm3Var.f.e) != null) {
                                View view = cj9Var.a;
                                if (view instanceof ii3) {
                                    ii3 ii3Var = (ii3) view;
                                    long dialogId = ii3Var.getDialogId();
                                    if (qi3.C(dialogId)) {
                                        K1(false, ii3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!bf2.Y(om3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) om3Var).currentAccount;
                                                if (hqa.m(i) != 1) {
                                                    i2 = ((e) om3Var).currentAccount;
                                                    if (hqa.m(i2) != 3) {
                                                        i3 = ((e) om3Var).currentAccount;
                                                        if (hqa.m(i3) != 0) {
                                                            i4 = ((e) om3Var).currentAccount;
                                                            if (hqa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                om3Var.L4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            om3Var.Q2 = !om3Var.I3(dialog);
                                                            om3Var.L4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!om3Var.getMessagesController().r2(dialogId, 0L, null)) {
                                                        vy7.n(znc.t0).T(dialogId, 3, 0L);
                                                        if (j41.a(om3Var)) {
                                                            j41.z(om3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) om3Var).currentAccount;
                                                        om3Var.R2 = !pk7.u1(i5).r2(dialogId, 0L, null);
                                                        if (om3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        om3Var.S2 = i6;
                                                        om3Var.L4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    om3Var.P2 = i7;
                                                    om3Var.L4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                om3Var.L4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (nm3Var.s == 0 && ((action == 1 || action == 3) && nm3Var.w == 2 && om3Var.y3() && ((cc6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ii3 n3 = om3.n3(nm3Var);
                    if (n3 != null) {
                        if (hqa.m1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (bm.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - om3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (nm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    om3Var.g2 = true;
                                    C0(0, n3.getTop() - paddingTop, a73.h);
                                }
                                if (!om3Var.h3) {
                                    om3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    rk3 rk3Var = nm3Var.n;
                                    if (rk3Var != null) {
                                        rk3Var.a(true);
                                    }
                                }
                                n3.g0();
                                nm3Var.w = (byte) 1;
                                if (bm.E1()) {
                                    bm.k2(wi6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            om3Var.g2 = true;
                            C0(0, measuredHeight, a73.h);
                            i8 = 2;
                            nm3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new a02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, nu9.x(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(a73.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new zi2(this, (byte) 12));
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
    public void setAdapter(gi9 gi9Var) {
        super.setAdapter(gi9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        om3.I4 = f;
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
