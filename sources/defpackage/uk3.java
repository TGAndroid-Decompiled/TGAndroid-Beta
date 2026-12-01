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
public final class uk3 extends dm0 implements kbb {
    public static final int C3 = 0;
    public int A3;
    public final yk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final xk3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public oj3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public ngc z3;

    public uk3(yk3 yk3Var, Context context, xk3 xk3Var) {
        super(context, null);
        this.B3 = yk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = xk3Var;
        this.i3 = gl.M(200.0f);
    }

    @Override
    public final boolean C1() {
        return true;
    }

    @Override
    public final int F1() {
        return gl.M(48.0f);
    }

    public final void H1(defpackage.oj3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.H1(oj3, float, boolean):void");
    }

    public final void I1(boolean z, tg3 tg3Var) {
        wja.m1 = !wja.m1;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putBoolean("archiveHidden", wja.m1);
        edit.apply();
        yk3 yk3Var = this.B3;
        UndoView w3 = yk3Var.w3();
        if (wja.m1) {
            if (tg3Var != null) {
                yk3Var.g2 = true;
                yk3Var.d1 = true;
                int top = (tg3Var.getTop() - getPaddingTop()) + tg3Var.getMeasuredHeight();
                if (yk3Var.L && !yk3Var.F0.g()) {
                    yk3Var.S = true;
                    top += gl.M(81.0f);
                }
                A0(0, top, q53.g);
                if (z) {
                    yk3Var.f1 = true;
                } else {
                    J1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        J1();
        if (z && tg3Var != null) {
            tg3Var.c0();
            tg3Var.invalidate();
        }
    }

    @Override
    public final boolean J0(View view) {
        if ((view instanceof li5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void J1() {
        byte b;
        boolean z = false;
        if (wja.m1) {
            b = 2;
        } else {
            b = 0;
        }
        xk3 xk3Var = this.n3;
        xk3Var.w = b;
        cj3 cj3Var = xk3Var.n;
        if (cj3Var != null) {
            if (b != 0) {
                z = true;
            }
            cj3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(yk3.H4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof tg3) && ((tg3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return yk3.H4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xk3 xk3Var = this.n3;
        if (xk3Var.n != null && yk3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            xk3Var.n.c(canvas, true);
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
            yk3 yk3Var = this.B3;
            if (!yk3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) yk3Var).actionBar;
                    yk3Var.e1 = !aVar.C();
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
        xk3[] xk3VarArr;
        AnimatorSet animatorSet;
        xk3 xk3Var = this.n3;
        int K0 = xk3Var.c.K0();
        float f2 = 0.0f;
        yk3 yk3Var = this.B3;
        if (K0 != -1 && xk3Var.e.E == 0 && xk3Var.c.y < 0 && xk3Var.a.getScrollState() != 1) {
            zc9 L = xk3Var.a.L(K0);
            if (L == null) {
                L = xk3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (xk3Var.s == 0 && yk3Var.y3() && xk3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                xk3Var.c.g1(K0, (int) ((top - this.o3) + yk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            zi3 zi3Var = xk3Var.c;
            if (xk3Var.s == 0 && yk3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            zi3Var.g1(i3, (int) yk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) yk3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = gl.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (yk3Var.L && !yk3Var.P) {
            i5 += gl.M(81.0f);
        }
        if (!yk3Var.P) {
            i5 += gl.M(48.0f);
        }
        this.A3 = 0;
        float p3 = yk3Var.p3(false);
        bl3 bl3Var = yk3Var.L1;
        if (bl3Var != null) {
            f = bl3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = gl.M(50.0f);
        mk3 mk3Var = yk3Var.A0;
        if (mk3Var != null) {
            f2 = mk3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * p3);
        int i7 = i5 + i6;
        this.A3 += i6;
        bl3 bl3Var2 = yk3Var.L1;
        if (bl3Var2 != null) {
            int c = (int) bl3Var2.c(gl.S1(gl.M(14.0f), gl.M(7.0f), p3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - gl.M(Math.max(p3, f) * 5.0f);
        this.A3 -= gl.M(Math.max(p3, f) * 5.0f);
        int F2 = yk3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = yk3Var.L;
            rm4 rm4Var = xk3Var.x;
            if (z) {
                rm4Var.setPaddingTop(M2 - gl.M(81.0f));
            } else {
                rm4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof il3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && yk3Var.getMessagesController().R1) {
            if (xk3Var.s == 0 && yk3Var.y3()) {
                this.m3 = true;
                ((a86) getLayoutManager()).g1(1, (int) yk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!yk3Var.n2 && M2 != 0 && (xk3VarArr = yk3Var.f0) != null && xk3VarArr.length > 1 && !yk3Var.o3 && (animatorSet = yk3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zc9 zc9Var;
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
            yk3 yk3Var = this.B3;
            if (!yk3Var.d1 && !yk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                xk3 xk3Var = this.n3;
                if (action == 1 || action == 3) {
                    nx5 nx5Var = xk3Var.e;
                    if (nx5Var.E != 0) {
                        wk3 wk3Var = xk3Var.f;
                        if (wk3Var.f) {
                            wk3Var.g = true;
                            if (nx5Var.i(null, 4) != 0 && (zc9Var = xk3Var.f.e) != null) {
                                View view = zc9Var.a;
                                if (view instanceof tg3) {
                                    tg3 tg3Var = (tg3) view;
                                    long dialogId = tg3Var.getDialogId();
                                    if (bh3.C(dialogId)) {
                                        I1(false, tg3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (!ae2.Y(yk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) yk3Var).currentAccount;
                                                if (wja.m(i) != 1) {
                                                    i2 = ((e) yk3Var).currentAccount;
                                                    if (wja.m(i2) != 3) {
                                                        i3 = ((e) yk3Var).currentAccount;
                                                        if (wja.m(i3) != 0) {
                                                            i4 = ((e) yk3Var).currentAccount;
                                                            if (wja.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                yk3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            yk3Var.Q2 = !yk3Var.H3(dialog);
                                                            yk3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!yk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        pt7.n(dgc.t0).T(dialogId, 3, 0L);
                                                        if (p31.a(yk3Var)) {
                                                            p31.z(yk3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) yk3Var).currentAccount;
                                                        yk3Var.R2 = !fg7.s1(i5).p2(dialogId, 0L, null);
                                                        if (yk3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        yk3Var.S2 = i6;
                                                        yk3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    yk3Var.P2 = i7;
                                                    yk3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                yk3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (xk3Var.s == 0 && ((action == 1 || action == 3) && xk3Var.w == 2 && yk3Var.y3() && ((a86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    tg3 n3 = yk3.n3(xk3Var);
                    if (n3 != null) {
                        if (wja.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (gl.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - yk3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (xk3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    yk3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, q53.h);
                                }
                                if (!yk3Var.h3) {
                                    yk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    cj3 cj3Var = xk3Var.n;
                                    if (cj3Var != null) {
                                        cj3Var.a(true);
                                    }
                                }
                                n3.i0();
                                xk3Var.w = (byte) 1;
                                if (gl.B1()) {
                                    gl.h2(ue6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            yk3Var.g2 = true;
                            A0(0, measuredHeight, q53.h);
                            i8 = 2;
                            xk3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ts1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, nm9.x(getViewOffset(), gl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(q53.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new rh2(this, (byte) 12));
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
    public void setAdapter(cc9 cc9Var) {
        super.setAdapter(cc9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        yk3.H4 = f;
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
