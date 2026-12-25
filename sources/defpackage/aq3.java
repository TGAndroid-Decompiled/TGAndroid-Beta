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
public final class aq3 extends ro0 implements apb {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public ivc C3;
    public int D3;
    public final eq3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final dq3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public uo3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public aq3(eq3 eq3Var, Context context, dq3 dq3Var) {
        super(context, null);
        this.E3 = eq3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = dq3Var;
        this.l3 = cn.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int I1() {
        return cn.M(48.0f);
    }

    public final void K1(defpackage.uo3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq3.K1(uo3, float, boolean):void");
    }

    public final void L1(boolean z, am3 am3Var) {
        xwa.m1 = !xwa.m1;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putBoolean("archiveHidden", xwa.m1);
        edit.apply();
        eq3 eq3Var = this.E3;
        UndoView D3 = eq3Var.D3();
        if (xwa.m1) {
            if (am3Var != null) {
                eq3Var.j2 = true;
                eq3Var.g1 = true;
                int top = (am3Var.getTop() - getPaddingTop()) + am3Var.getMeasuredHeight();
                if (eq3Var.O && !eq3Var.I0.g()) {
                    eq3Var.V = true;
                    top += cn.M(81.0f);
                }
                C0(0, top, k93.g);
                if (z) {
                    eq3Var.i1 = true;
                } else {
                    M1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        M1();
        if (z && am3Var != null) {
            am3Var.Z();
            am3Var.invalidate();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof tr5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void M1() {
        byte b;
        boolean z = false;
        if (xwa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        dq3 dq3Var = this.q3;
        dq3Var.w = b;
        io3 io3Var = dq3Var.n;
        if (io3Var != null) {
            if (b != 0) {
                z = true;
            }
            io3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(eq3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.E3.R) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof am3) && ((am3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return eq3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dq3 dq3Var = this.q3;
        if (dq3Var.n != null && eq3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            dq3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.Z1) {
            eq3 eq3Var = this.E3;
            if (!eq3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) eq3Var).actionBar;
                    eq3Var.h1 = !aVar.E();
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
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        dq3[] dq3VarArr;
        AnimatorSet animatorSet;
        dq3 dq3Var = this.q3;
        int K0 = dq3Var.c.K0();
        float f2 = 0.0f;
        eq3 eq3Var = this.E3;
        if (K0 != -1 && dq3Var.e.H == 0 && dq3Var.c.y < 0 && dq3Var.a.getScrollState() != 1) {
            vo9 N = dq3Var.a.N(K0);
            if (N == null) {
                N = dq3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (dq3Var.s == 0 && eq3Var.F3() && dq3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                dq3Var.c.g1(K0, (int) ((top - this.r3) + eq3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            fo3 fo3Var = dq3Var.c;
            if (dq3Var.s == 0 && eq3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            fo3Var.g1(i3, (int) eq3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) eq3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = cn.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (eq3Var.O && !eq3Var.S) {
            i5 += cn.M(81.0f);
        }
        if (!eq3Var.S) {
            i5 += cn.M(48.0f);
        }
        this.D3 = 0;
        float w3 = eq3Var.w3(false);
        hq3 hq3Var = eq3Var.O1;
        if (hq3Var != null) {
            f = hq3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = cn.M(50.0f);
        sp3 sp3Var = eq3Var.D0;
        if (sp3Var != null) {
            f2 = sp3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        hq3 hq3Var2 = eq3Var.O1;
        if (hq3Var2 != null) {
            int c = (int) hq3Var2.c(cn.V1(cn.M(14.0f), cn.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - cn.M(Math.max(w3, f) * 5.0f);
        this.D3 -= cn.M(Math.max(w3, f) * 5.0f);
        int M22 = eq3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = eq3Var.O;
            nt4 nt4Var = dq3Var.x;
            if (z) {
                nt4Var.setPaddingTop(M2 - cn.M(81.0f));
            } else {
                nt4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof oq3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && eq3Var.getMessagesController().W1) {
            if (dq3Var.s == 0 && eq3Var.F3()) {
                this.p3 = true;
                ((bi6) getLayoutManager()).g1(1, (int) eq3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!eq3Var.q2 && M2 != 0 && (dq3VarArr = eq3Var.i0) != null && dq3VarArr.length > 1 && !eq3Var.r3 && (animatorSet = eq3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vo9 vo9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        if (!this.Z1) {
            eq3 eq3Var = this.E3;
            if (!eq3Var.g1 && !eq3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                dq3 dq3Var = this.q3;
                if (action == 1 || action == 3) {
                    j76 j76Var = dq3Var.e;
                    if (j76Var.H != 0) {
                        cq3 cq3Var = dq3Var.f;
                        if (cq3Var.f) {
                            cq3Var.g = true;
                            if (j76Var.i(null, 4) != 0 && (vo9Var = dq3Var.f.e) != null) {
                                View view = vo9Var.a;
                                if (view instanceof am3) {
                                    am3 am3Var = (am3) view;
                                    long dialogId = am3Var.getDialogId();
                                    if (im3.C(dialogId)) {
                                        L1(false, am3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (!fh2.Y(eq3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                i = ((e) eq3Var).currentAccount;
                                                if (xwa.m(i) != 1) {
                                                    i2 = ((e) eq3Var).currentAccount;
                                                    if (xwa.m(i2) != 3) {
                                                        i3 = ((e) eq3Var).currentAccount;
                                                        if (xwa.m(i3) != 0) {
                                                            i4 = ((e) eq3Var).currentAccount;
                                                            if (xwa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                eq3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            eq3Var.T2 = !eq3Var.P3(dialog);
                                                            eq3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!eq3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        t48.n(yuc.w0).T(dialogId, 3, 0L);
                                                        if (b61.a(eq3Var)) {
                                                            b61.z(eq3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) eq3Var).currentAccount;
                                                        eq3Var.U2 = !cq7.w1(i5).t2(dialogId, 0L, null);
                                                        if (eq3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        eq3Var.V2 = i6;
                                                        eq3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    eq3Var.S2 = i7;
                                                    eq3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                eq3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (dq3Var.s == 0 && ((action == 1 || action == 3) && dq3Var.w == 2 && eq3Var.F3() && ((bi6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    am3 u3 = eq3.u3(dq3Var);
                    if (u3 != null) {
                        if (xwa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (cn.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - eq3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (dq3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    eq3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, k93.h);
                                }
                                if (!eq3Var.k3) {
                                    eq3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    io3 io3Var = dq3Var.n;
                                    if (io3Var != null) {
                                        io3Var.a(true);
                                    }
                                }
                                u3.f0();
                                dq3Var.w = (byte) 1;
                                if (cn.E1()) {
                                    cn.k2(uo6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            eq3Var.j2 = true;
                            C0(0, measuredHeight, k93.h);
                            i8 = 2;
                            dq3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new av1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, bxb.x(getViewOffset(), cn.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(k93.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new xi2(this, (byte) 15));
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
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(zn9 zn9Var) {
        super.setAdapter(zn9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        eq3.L4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(m.getLeft(), (int) (m.getTop() + f), right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}
