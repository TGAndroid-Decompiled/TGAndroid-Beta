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
public final class vp3 extends oo0 implements tpb {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public wfe C3;
    public int D3;
    public final zp3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final yp3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public po3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public vp3(zp3 zp3Var, Context context, yp3 yp3Var) {
        super(context, null);
        this.E3 = zp3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = yp3Var;
        this.l3 = an.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int I1() {
        return an.M(48.0f);
    }

    public final void K1(defpackage.po3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp3.K1(po3, float, boolean):void");
    }

    public final void L1(boolean z, vl3 vl3Var) {
        pxa.m1 = !pxa.m1;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putBoolean("archiveHidden", pxa.m1);
        edit.apply();
        zp3 zp3Var = this.E3;
        UndoView D3 = zp3Var.D3();
        if (pxa.m1) {
            if (vl3Var != null) {
                zp3Var.j2 = true;
                zp3Var.g1 = true;
                int top = (vl3Var.getTop() - getPaddingTop()) + vl3Var.getMeasuredHeight();
                if (zp3Var.O && !zp3Var.I0.g()) {
                    zp3Var.V = true;
                    top += an.M(81.0f);
                }
                C0(0, top, d93.g);
                if (z) {
                    zp3Var.i1 = true;
                } else {
                    M1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        M1();
        if (z && vl3Var != null) {
            vl3Var.Z();
            vl3Var.invalidate();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof or5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void M1() {
        byte b;
        boolean z = false;
        if (pxa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        yp3 yp3Var = this.q3;
        yp3Var.w = b;
        do3 do3Var = yp3Var.n;
        if (do3Var != null) {
            if (b != 0) {
                z = true;
            }
            do3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(zp3.L4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof vl3) && ((vl3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return zp3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yp3 yp3Var = this.q3;
        if (yp3Var.n != null && zp3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            yp3Var.n.c(canvas, true);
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
            zp3 zp3Var = this.E3;
            if (!zp3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) zp3Var).actionBar;
                    zp3Var.h1 = !aVar.D();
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
        yp3[] yp3VarArr;
        AnimatorSet animatorSet;
        yp3 yp3Var = this.q3;
        int K0 = yp3Var.c.K0();
        float f2 = 0.0f;
        zp3 zp3Var = this.E3;
        if (K0 != -1 && yp3Var.e.H == 0 && yp3Var.c.y < 0 && yp3Var.a.getScrollState() != 1) {
            pp9 N = yp3Var.a.N(K0);
            if (N == null) {
                N = yp3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (yp3Var.s == 0 && zp3Var.F3() && yp3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                yp3Var.c.g1(K0, (int) ((top - this.r3) + zp3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            ao3 ao3Var = yp3Var.c;
            if (yp3Var.s == 0 && zp3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ao3Var.g1(i3, (int) zp3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) zp3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = an.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (zp3Var.O && !zp3Var.S) {
            i5 += an.M(81.0f);
        }
        if (!zp3Var.S) {
            i5 += an.M(48.0f);
        }
        this.D3 = 0;
        float w3 = zp3Var.w3(false);
        cq3 cq3Var = zp3Var.O1;
        if (cq3Var != null) {
            f = cq3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = an.M(50.0f);
        np3 np3Var = zp3Var.D0;
        if (np3Var != null) {
            f2 = np3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        cq3 cq3Var2 = zp3Var.O1;
        if (cq3Var2 != null) {
            int c = (int) cq3Var2.c(an.V1(an.M(14.0f), an.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - an.M(Math.max(w3, f) * 5.0f);
        this.D3 -= an.M(Math.max(w3, f) * 5.0f);
        int M22 = zp3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = zp3Var.O;
            it4 it4Var = yp3Var.x;
            if (z) {
                it4Var.setPaddingTop(M2 - an.M(81.0f));
            } else {
                it4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof jq3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && zp3Var.getMessagesController().W1) {
            if (yp3Var.s == 0 && zp3Var.F3()) {
                this.p3 = true;
                ((xh6) getLayoutManager()).g1(1, (int) zp3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!zp3Var.q2 && M2 != 0 && (yp3VarArr = zp3Var.i0) != null && yp3VarArr.length > 1 && !zp3Var.r3 && (animatorSet = zp3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pp9 pp9Var;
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
            zp3 zp3Var = this.E3;
            if (!zp3Var.g1 && !zp3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                yp3 yp3Var = this.q3;
                if (action == 1 || action == 3) {
                    e76 e76Var = yp3Var.e;
                    if (e76Var.H != 0) {
                        xp3 xp3Var = yp3Var.f;
                        if (xp3Var.f) {
                            xp3Var.g = true;
                            if (e76Var.i(null, 4) != 0 && (pp9Var = yp3Var.f.e) != null) {
                                View view = pp9Var.a;
                                if (view instanceof vl3) {
                                    vl3 vl3Var = (vl3) view;
                                    long dialogId = vl3Var.getDialogId();
                                    if (dm3.C(dialogId)) {
                                        L1(false, vl3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (!yg2.Y(zp3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                i = ((e) zp3Var).currentAccount;
                                                if (pxa.m(i) != 1) {
                                                    i2 = ((e) zp3Var).currentAccount;
                                                    if (pxa.m(i2) != 3) {
                                                        i3 = ((e) zp3Var).currentAccount;
                                                        if (pxa.m(i3) != 0) {
                                                            i4 = ((e) zp3Var).currentAccount;
                                                            if (pxa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                zp3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            zp3Var.T2 = !zp3Var.P3(dialog);
                                                            zp3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!zp3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        c58.n(mfe.w0).T(dialogId, 3, 0L);
                                                        if (x51.a(zp3Var)) {
                                                            x51.z(zp3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) zp3Var).currentAccount;
                                                        zp3Var.U2 = !kq7.w1(i5).t2(dialogId, 0L, null);
                                                        if (zp3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        zp3Var.V2 = i6;
                                                        zp3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    zp3Var.S2 = i7;
                                                    zp3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                zp3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (yp3Var.s == 0 && ((action == 1 || action == 3) && yp3Var.w == 2 && zp3Var.F3() && ((xh6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    vl3 u3 = zp3.u3(yp3Var);
                    if (u3 != null) {
                        if (pxa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (an.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - zp3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (yp3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    zp3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, d93.h);
                                }
                                if (!zp3Var.k3) {
                                    zp3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    do3 do3Var = yp3Var.n;
                                    if (do3Var != null) {
                                        do3Var.a(true);
                                    }
                                }
                                u3.h0();
                                yp3Var.w = (byte) 1;
                                if (an.E1()) {
                                    an.k2(qo6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            zp3Var.j2 = true;
                            C0(0, measuredHeight, d93.h);
                            i8 = 2;
                            yp3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new vu1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, ayb.x(getViewOffset(), an.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(d93.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new qi2(this, (byte) 15));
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
    public void setAdapter(to9 to9Var) {
        super.setAdapter(to9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        zp3.L4 = f;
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
