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
public final class jm3 extends bn0 implements egb {
    public static final int D3 = 0;
    public hlc A3;
    public int B3;
    public final nm3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final mm3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public dl3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    public jm3(nm3 nm3Var, Context context, mm3 mm3Var) {
        super(context, null);
        this.C3 = nm3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = mm3Var;
        this.j3 = bm.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return bm.M(48.0f);
    }

    public final void I1(defpackage.dl3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm3.I1(dl3, float, boolean):void");
    }

    public final void J1(boolean z, ji3 ji3Var) {
        doa.m1 = !doa.m1;
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putBoolean("archiveHidden", doa.m1);
        edit.apply();
        nm3 nm3Var = this.C3;
        UndoView w3 = nm3Var.w3();
        if (doa.m1) {
            if (ji3Var != null) {
                nm3Var.g2 = true;
                nm3Var.d1 = true;
                int top = (ji3Var.getTop() - getPaddingTop()) + ji3Var.getMeasuredHeight();
                if (nm3Var.L && !nm3Var.F0.g()) {
                    nm3Var.S = true;
                    top += bm.M(81.0f);
                }
                B0(0, top, f73.g);
                if (z) {
                    nm3Var.f1 = true;
                } else {
                    K1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        K1();
        if (z && ji3Var != null) {
            ji3Var.b0();
            ji3Var.invalidate();
        }
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (doa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        mm3 mm3Var = this.o3;
        mm3Var.w = b;
        rk3 rk3Var = mm3Var.n;
        if (rk3Var != null) {
            if (b != 0) {
                z = true;
            }
            rk3Var.X = z;
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof tl5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(nm3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < getPaddingTop() + this.C3.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ji3) && ((ji3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return nm3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mm3 mm3Var = this.o3;
        if (mm3Var.n != null && nm3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            mm3Var.n.c(canvas, true);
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
            nm3 nm3Var = this.C3;
            if (!nm3Var.d1 && !this.o3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) nm3Var).actionBar;
                    nm3Var.e1 = !aVar.C();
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
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int i4;
        float f;
        mm3[] mm3VarArr;
        AnimatorSet animatorSet;
        mm3 mm3Var = this.o3;
        int K0 = mm3Var.c.K0();
        float f2 = 0.0f;
        nm3 nm3Var = this.C3;
        if (K0 != -1 && mm3Var.e.E == 0 && mm3Var.c.y < 0 && mm3Var.a.getScrollState() != 1) {
            bh9 M = mm3Var.a.M(K0);
            if (M == null) {
                M = mm3Var.a.N(K0, false);
            }
            if (M != null) {
                int top = M.a.getTop();
                if (mm3Var.s == 0 && nm3Var.y3() && mm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                mm3Var.c.g1(K0, (int) ((top - this.p3) + nm3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            ok3 ok3Var = mm3Var.c;
            if (mm3Var.s == 0 && nm3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            ok3Var.g1(i3, (int) nm3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) nm3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = bm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (nm3Var.L && !nm3Var.P) {
            i5 += bm.M(81.0f);
        }
        if (!nm3Var.P) {
            i5 += bm.M(48.0f);
        }
        this.B3 = 0;
        float p3 = nm3Var.p3(false);
        qm3 qm3Var = nm3Var.L1;
        if (qm3Var != null) {
            f = qm3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M2 = bm.M(50.0f);
        bm3 bm3Var = nm3Var.A0;
        if (bm3Var != null) {
            f2 = bm3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M2 + f2) * p3);
        int i7 = i5 + i6;
        this.B3 += i6;
        qm3 qm3Var2 = nm3Var.L1;
        if (qm3Var2 != null) {
            int c = (int) qm3Var2.c(bm.U1(bm.M(14.0f), bm.M(7.0f), p3));
            i7 += c;
            this.B3 += c;
        }
        int M3 = i7 - bm.M(Math.max(p3, f) * 5.0f);
        this.B3 -= bm.M(Math.max(p3, f) * 5.0f);
        int F2 = nm3Var.F2();
        if (M3 != this.h3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M3);
            setPadding(0, M3, 0, F2);
            boolean z = nm3Var.L;
            oo4 oo4Var = mm3Var.x;
            if (z) {
                oo4Var.setPaddingTop(M3 - bm.M(81.0f));
            } else {
                oo4Var.setPaddingTop(M3);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof xm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && nm3Var.getMessagesController().T1) {
            if (mm3Var.s == 0 && nm3Var.y3()) {
                this.n3 = true;
                ((lb6) getLayoutManager()).g1(1, (int) nm3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (!nm3Var.n2 && M3 != 0 && (mm3VarArr = nm3Var.f0) != null && mm3VarArr.length > 1 && !nm3Var.o3 && (animatorSet = nm3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bh9 bh9Var;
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
            nm3 nm3Var = this.C3;
            if (!nm3Var.d1 && !nm3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                mm3 mm3Var = this.o3;
                if (action == 1 || action == 3) {
                    w06 w06Var = mm3Var.e;
                    if (w06Var.E != 0) {
                        lm3 lm3Var = mm3Var.f;
                        if (lm3Var.f) {
                            lm3Var.g = true;
                            if (w06Var.i(null, 4) != 0 && (bh9Var = mm3Var.f.e) != null) {
                                View view = bh9Var.a;
                                if (view instanceof ji3) {
                                    ji3 ji3Var = (ji3) view;
                                    long dialogId = ji3Var.getDialogId();
                                    if (ri3.C(dialogId)) {
                                        J1(false, ji3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!bf2.Y(nm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) nm3Var).currentAccount;
                                                if (doa.m(i) != 1) {
                                                    i2 = ((e) nm3Var).currentAccount;
                                                    if (doa.m(i2) != 3) {
                                                        i3 = ((e) nm3Var).currentAccount;
                                                        if (doa.m(i3) != 0) {
                                                            i4 = ((e) nm3Var).currentAccount;
                                                            if (doa.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                nm3Var.L4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            nm3Var.Q2 = !nm3Var.I3(dialog);
                                                            nm3Var.L4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!nm3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        mx7.n(wkc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(nm3Var)) {
                                                            m41.z(nm3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) nm3Var).currentAccount;
                                                        nm3Var.R2 = !ij7.s1(i5).p2(dialogId, 0L, null);
                                                        if (nm3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        nm3Var.S2 = i6;
                                                        nm3Var.L4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    nm3Var.P2 = i7;
                                                    nm3Var.L4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                nm3Var.L4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (mm3Var.s == 0 && ((action == 1 || action == 3) && mm3Var.w == 2 && nm3Var.y3() && ((lb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ji3 n3 = nm3.n3(mm3Var);
                    if (n3 != null) {
                        if (doa.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (bm.M(f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - nm3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (mm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    nm3Var.g2 = true;
                                    B0(0, n3.getTop() - paddingTop, f73.h);
                                }
                                if (!nm3Var.h3) {
                                    nm3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    rk3 rk3Var = mm3Var.n;
                                    if (rk3Var != null) {
                                        rk3Var.a(true);
                                    }
                                }
                                n3.h0();
                                mm3Var.w = (byte) 1;
                                if (bm.D1()) {
                                    bm.j2(fi6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            nm3Var.g2 = true;
                            B0(0, measuredHeight, f73.h);
                            i8 = 2;
                            mm3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, ms9.w(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(f73.h);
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
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setAdapter(fg9 fg9Var) {
        super.setAdapter(fg9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        nm3.I4 = f;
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
