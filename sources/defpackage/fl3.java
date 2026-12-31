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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class fl3 extends mn0 implements z8b {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public mo6 C3;
    public int D3;
    public final jl3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final il3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public ck3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public fl3(jl3 jl3Var, Context context, il3 il3Var) {
        super(context, null);
        this.E3 = jl3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = il3Var;
        this.l3 = pm.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int I1() {
        return pm.M(48.0f);
    }

    public final void K1(defpackage.ck3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl3.K1(ck3, float, boolean):void");
    }

    public final void L1(boolean z, hh3 hh3Var) {
        oia.m1 = !oia.m1;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putBoolean("archiveHidden", oia.m1);
        edit.apply();
        jl3 jl3Var = this.E3;
        UndoView D3 = jl3Var.D3();
        if (oia.m1) {
            if (hh3Var != null) {
                jl3Var.j2 = true;
                jl3Var.g1 = true;
                int top = (hh3Var.getTop() - getPaddingTop()) + hh3Var.getMeasuredHeight();
                if (jl3Var.O && !jl3Var.I0.g()) {
                    jl3Var.V = true;
                    top += pm.M(81.0f);
                }
                C0(0, top, t43.g);
                if (z) {
                    jl3Var.i1 = true;
                } else {
                    M1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        M1();
        if (z && hh3Var != null) {
            hh3Var.Z();
            hh3Var.invalidate();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof xi5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void M1() {
        byte b;
        boolean z = false;
        if (oia.m1) {
            b = 2;
        } else {
            b = 0;
        }
        il3 il3Var = this.q3;
        il3Var.w = b;
        qj3 qj3Var = il3Var.n;
        if (qj3Var != null) {
            if (b != 0) {
                z = true;
            }
            qj3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(jl3.L4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof hh3) && ((hh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return jl3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        il3 il3Var = this.q3;
        if (il3Var.n != null && jl3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            il3Var.n.c(canvas, true);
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
            jl3 jl3Var = this.E3;
            if (!jl3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) jl3Var).actionBar;
                    jl3Var.h1 = !aVar.D();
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
        il3[] il3VarArr;
        AnimatorSet animatorSet;
        il3 il3Var = this.q3;
        int K0 = il3Var.c.K0();
        float f2 = 0.0f;
        jl3 jl3Var = this.E3;
        if (K0 != -1 && il3Var.e.H == 0 && il3Var.c.y < 0 && il3Var.a.getScrollState() != 1) {
            rc9 N = il3Var.a.N(K0);
            if (N == null) {
                N = il3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (il3Var.s == 0 && jl3Var.F3() && il3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                il3Var.c.g1(K0, (int) ((top - this.r3) + jl3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            mj3 mj3Var = il3Var.c;
            if (il3Var.s == 0 && jl3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            mj3Var.g1(i3, (int) jl3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) jl3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = pm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (jl3Var.O && !jl3Var.S) {
            i5 += pm.M(81.0f);
        }
        if (!jl3Var.S) {
            i5 += pm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = jl3Var.w3(false);
        ml3 ml3Var = jl3Var.O1;
        if (ml3Var != null) {
            f = ml3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = pm.M(50.0f);
        yk3 yk3Var = jl3Var.D0;
        if (yk3Var != null) {
            f2 = yk3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        ml3 ml3Var2 = jl3Var.O1;
        if (ml3Var2 != null) {
            int c = (int) ml3Var2.c(pm.V1(pm.M(14.0f), pm.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - pm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= pm.M(Math.max(w3, f) * 5.0f);
        int M22 = jl3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = jl3Var.O;
            zm4 zm4Var = il3Var.x;
            if (z) {
                zm4Var.setPaddingTop(M2 - pm.M(81.0f));
            } else {
                zm4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof tl3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && jl3Var.getMessagesController().W1) {
            if (il3Var.s == 0 && jl3Var.F3()) {
                this.p3 = true;
                ((l86) getLayoutManager()).g1(1, (int) jl3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!jl3Var.q2 && M2 != 0 && (il3VarArr = jl3Var.i0) != null && il3VarArr.length > 1 && !jl3Var.r3 && (animatorSet = jl3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rc9 rc9Var;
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
            jl3 jl3Var = this.E3;
            if (!jl3Var.g1 && !jl3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                il3 il3Var = this.q3;
                if (action == 1 || action == 3) {
                    cy5 cy5Var = il3Var.e;
                    if (cy5Var.H != 0) {
                        hl3 hl3Var = il3Var.f;
                        if (hl3Var.f) {
                            hl3Var.g = true;
                            if (cy5Var.i(null, 4) != 0 && (rc9Var = il3Var.f.e) != null) {
                                View view = rc9Var.a;
                                if (view instanceof hh3) {
                                    hh3 hh3Var = (hh3) view;
                                    long dialogId = hh3Var.getDialogId();
                                    if (nth.C(dialogId)) {
                                        L1(false, hh3Var);
                                    } else {
                                        qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
                                        if (qubVar != null) {
                                            if (!gd2.Y(jl3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                i = ((e) jl3Var).currentAccount;
                                                if (oia.m(i) != 1) {
                                                    i2 = ((e) jl3Var).currentAccount;
                                                    if (oia.m(i2) != 3) {
                                                        i3 = ((e) jl3Var).currentAccount;
                                                        if (oia.m(i3) != 0) {
                                                            i4 = ((e) jl3Var).currentAccount;
                                                            if (oia.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                jl3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            jl3Var.T2 = !jl3Var.P3(qubVar);
                                                            jl3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!jl3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        vu7.o(zhf.w0).W(dialogId, 3, 0L);
                                                        if (j41.a(jl3Var)) {
                                                            j41.z(jl3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) jl3Var).currentAccount;
                                                        jl3Var.U2 = !gg7.w1(i5).t2(dialogId, 0L, null);
                                                        if (jl3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        jl3Var.V2 = i6;
                                                        jl3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (qubVar.unread_count <= 0 && !qubVar.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    jl3Var.S2 = i7;
                                                    jl3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                jl3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (il3Var.s == 0 && ((action == 1 || action == 3) && il3Var.w == 2 && jl3Var.F3() && ((l86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    hh3 u3 = jl3.u3(il3Var);
                    if (u3 != null) {
                        if (oia.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (pm.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - jl3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (il3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    jl3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, t43.h);
                                }
                                if (!jl3Var.k3) {
                                    jl3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    qj3 qj3Var = il3Var.n;
                                    if (qj3Var != null) {
                                        qj3Var.a(true);
                                    }
                                }
                                u3.g0();
                                il3Var.w = (byte) 1;
                                if (pm.E1()) {
                                    pm.k2(rf6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            jl3Var.j2 = true;
                            C0(0, measuredHeight, t43.h);
                            i8 = 2;
                            il3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ls1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, loa.x(getViewOffset(), pm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new qf2(this, (byte) 14));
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
    public void setAdapter(vb9 vb9Var) {
        super.setAdapter(vb9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        jl3.L4 = f;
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
