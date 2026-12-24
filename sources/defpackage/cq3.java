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
public final class cq3 extends so0 implements aqb {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public rwc C3;
    public int D3;
    public final gq3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final fq3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public wo3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public cq3(gq3 gq3Var, Context context, fq3 fq3Var) {
        super(context, null);
        this.E3 = gq3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = fq3Var;
        this.l3 = cn.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int H1() {
        return cn.M(48.0f);
    }

    public final void J1(defpackage.wo3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.J1(wo3, float, boolean):void");
    }

    public final void K1(boolean z, cm3 cm3Var) {
        yxa.m1 = !yxa.m1;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putBoolean("archiveHidden", yxa.m1);
        edit.apply();
        gq3 gq3Var = this.E3;
        UndoView D3 = gq3Var.D3();
        if (yxa.m1) {
            if (cm3Var != null) {
                gq3Var.j2 = true;
                gq3Var.g1 = true;
                int top = (cm3Var.getTop() - getPaddingTop()) + cm3Var.getMeasuredHeight();
                if (gq3Var.O && !gq3Var.I0.g()) {
                    gq3Var.V = true;
                    top += cn.M(81.0f);
                }
                C0(0, top, m93.g);
                if (z) {
                    gq3Var.i1 = true;
                } else {
                    L1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        L1();
        if (z && cm3Var != null) {
            cm3Var.Y();
            cm3Var.invalidate();
        }
    }

    public final void L1() {
        byte b;
        boolean z = false;
        if (yxa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        fq3 fq3Var = this.q3;
        fq3Var.w = b;
        ko3 ko3Var = fq3Var.n;
        if (ko3Var != null) {
            if (b != 0) {
                z = true;
            }
            ko3Var.X = z;
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof xr5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(gq3.L4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof cm3) && ((cm3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return gq3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fq3 fq3Var = this.q3;
        if (fq3Var.n != null && gq3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            fq3Var.n.c(canvas, true);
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
            gq3 gq3Var = this.E3;
            if (!gq3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) gq3Var).actionBar;
                    gq3Var.h1 = !aVar.D();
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
        fq3[] fq3VarArr;
        AnimatorSet animatorSet;
        fq3 fq3Var = this.q3;
        int K0 = fq3Var.c.K0();
        float f2 = 0.0f;
        gq3 gq3Var = this.E3;
        if (K0 != -1 && fq3Var.e.H == 0 && fq3Var.c.y < 0 && fq3Var.a.getScrollState() != 1) {
            vp9 N = fq3Var.a.N(K0);
            if (N == null) {
                N = fq3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (fq3Var.s == 0 && gq3Var.F3() && fq3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                fq3Var.c.g1(K0, (int) ((top - this.r3) + gq3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            ho3 ho3Var = fq3Var.c;
            if (fq3Var.s == 0 && gq3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ho3Var.g1(i3, (int) gq3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) gq3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = cn.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (gq3Var.O && !gq3Var.S) {
            i5 += cn.M(81.0f);
        }
        if (!gq3Var.S) {
            i5 += cn.M(48.0f);
        }
        this.D3 = 0;
        float w3 = gq3Var.w3(false);
        jq3 jq3Var = gq3Var.O1;
        if (jq3Var != null) {
            f = jq3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = cn.M(50.0f);
        up3 up3Var = gq3Var.D0;
        if (up3Var != null) {
            f2 = up3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        jq3 jq3Var2 = gq3Var.O1;
        if (jq3Var2 != null) {
            int c = (int) jq3Var2.c(cn.V1(cn.M(14.0f), cn.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - cn.M(Math.max(w3, f) * 5.0f);
        this.D3 -= cn.M(Math.max(w3, f) * 5.0f);
        int M22 = gq3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = gq3Var.O;
            pt4 pt4Var = fq3Var.x;
            if (z) {
                pt4Var.setPaddingTop(M2 - cn.M(81.0f));
            } else {
                pt4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof qq3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && gq3Var.getMessagesController().W1) {
            if (fq3Var.s == 0 && gq3Var.F3()) {
                this.p3 = true;
                ((di6) getLayoutManager()).g1(1, (int) gq3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!gq3Var.q2 && M2 != 0 && (fq3VarArr = gq3Var.i0) != null && fq3VarArr.length > 1 && !gq3Var.r3 && (animatorSet = gq3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vp9 vp9Var;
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
            gq3 gq3Var = this.E3;
            if (!gq3Var.g1 && !gq3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                fq3 fq3Var = this.q3;
                if (action == 1 || action == 3) {
                    m76 m76Var = fq3Var.e;
                    if (m76Var.H != 0) {
                        eq3 eq3Var = fq3Var.f;
                        if (eq3Var.f) {
                            eq3Var.g = true;
                            if (m76Var.i(null, 4) != 0 && (vp9Var = fq3Var.f.e) != null) {
                                View view = vp9Var.a;
                                if (view instanceof cm3) {
                                    cm3 cm3Var = (cm3) view;
                                    long dialogId = cm3Var.getDialogId();
                                    if (km3.C(dialogId)) {
                                        K1(false, cm3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (!hh2.Y(gq3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                                i = ((e) gq3Var).currentAccount;
                                                if (yxa.m(i) != 1) {
                                                    i2 = ((e) gq3Var).currentAccount;
                                                    if (yxa.m(i2) != 3) {
                                                        i3 = ((e) gq3Var).currentAccount;
                                                        if (yxa.m(i3) != 0) {
                                                            i4 = ((e) gq3Var).currentAccount;
                                                            if (yxa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                gq3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            gq3Var.T2 = !gq3Var.P3(dialog);
                                                            gq3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!gq3Var.getMessagesController().s2(dialogId, 0L, null)) {
                                                        h58.n(hwc.w0).T(dialogId, 3, 0L);
                                                        if (d61.a(gq3Var)) {
                                                            d61.z(gq3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) gq3Var).currentAccount;
                                                        gq3Var.U2 = !pq7.v1(i5).s2(dialogId, 0L, null);
                                                        if (gq3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        gq3Var.V2 = i6;
                                                        gq3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    gq3Var.S2 = i7;
                                                    gq3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                gq3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (fq3Var.s == 0 && ((action == 1 || action == 3) && fq3Var.w == 2 && gq3Var.F3() && ((di6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    cm3 u3 = gq3.u3(fq3Var);
                    if (u3 != null) {
                        if (yxa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (cn.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - gq3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (fq3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    gq3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, m93.h);
                                }
                                if (!gq3Var.k3) {
                                    gq3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ko3 ko3Var = fq3Var.n;
                                    if (ko3Var != null) {
                                        ko3Var.a(true);
                                    }
                                }
                                u3.f0();
                                fq3Var.w = (byte) 1;
                                if (cn.E1()) {
                                    cn.k2(xo6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            gq3Var.j2 = true;
                            C0(0, measuredHeight, m93.h);
                            i8 = 2;
                            fq3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new cv1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, xyb.x(getViewOffset(), cn.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(m93.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new zi2(this, (byte) 15));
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
    public void setAdapter(zo9 zo9Var) {
        super.setAdapter(zo9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        gq3.L4 = f;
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
