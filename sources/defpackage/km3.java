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
public final class km3 extends bn0 implements hgb {
    public static final int D3 = 0;
    public olc A3;
    public int B3;
    public final om3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final nm3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public el3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    public km3(om3 om3Var, Context context, nm3 nm3Var) {
        super(context, null);
        this.C3 = om3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = nm3Var;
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

    public final void I1(defpackage.el3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.I1(el3, float, boolean):void");
    }

    public final void J1(boolean z, ki3 ki3Var) {
        goa.m1 = !goa.m1;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putBoolean("archiveHidden", goa.m1);
        edit.apply();
        om3 om3Var = this.C3;
        UndoView w3 = om3Var.w3();
        if (goa.m1) {
            if (ki3Var != null) {
                om3Var.g2 = true;
                om3Var.d1 = true;
                int top = (ki3Var.getTop() - getPaddingTop()) + ki3Var.getMeasuredHeight();
                if (om3Var.L && !om3Var.F0.g()) {
                    om3Var.S = true;
                    top += bm.M(81.0f);
                }
                B0(0, top, f73.g);
                if (z) {
                    om3Var.f1 = true;
                } else {
                    K1();
                }
            }
            w3.l(0L, 6, null, null);
            return;
        }
        w3.l(0L, 7, null, null);
        K1();
        if (z && ki3Var != null) {
            ki3Var.b0();
            ki3Var.invalidate();
        }
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (goa.m1) {
            b = 2;
        } else {
            b = 0;
        }
        nm3 nm3Var = this.o3;
        nm3Var.w = b;
        sk3 sk3Var = nm3Var.n;
        if (sk3Var != null) {
            if (b != 0) {
                z = true;
            }
            sk3Var.X = z;
        }
    }

    @Override
    public final boolean L0(View view) {
        if ((view instanceof vl5) && !view.isClickable()) {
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
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ki3) && ((ki3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return om3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        nm3 nm3Var = this.o3;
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
            om3 om3Var = this.C3;
            if (!om3Var.d1 && !this.o3.y.k()) {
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
        nm3[] nm3VarArr;
        AnimatorSet animatorSet;
        nm3 nm3Var = this.o3;
        int K0 = nm3Var.c.K0();
        float f2 = 0.0f;
        om3 om3Var = this.C3;
        if (K0 != -1 && nm3Var.e.E == 0 && nm3Var.c.y < 0 && nm3Var.a.getScrollState() != 1) {
            eh9 M = nm3Var.a.M(K0);
            if (M == null) {
                M = nm3Var.a.N(K0, false);
            }
            if (M != null) {
                int top = M.a.getTop();
                if (nm3Var.s == 0 && om3Var.y3() && nm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                nm3Var.c.g1(K0, (int) ((top - this.p3) + om3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            pk3 pk3Var = nm3Var.c;
            if (nm3Var.s == 0 && om3Var.y3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            pk3Var.g1(i3, (int) om3Var.O);
        }
        this.n3 = true;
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
        this.B3 = 0;
        float p3 = om3Var.p3(false);
        rm3 rm3Var = om3Var.L1;
        if (rm3Var != null) {
            f = rm3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M2 = bm.M(50.0f);
        cm3 cm3Var = om3Var.A0;
        if (cm3Var != null) {
            f2 = cm3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M2 + f2) * p3);
        int i7 = i5 + i6;
        this.B3 += i6;
        rm3 rm3Var2 = om3Var.L1;
        if (rm3Var2 != null) {
            int c = (int) rm3Var2.c(bm.U1(bm.M(14.0f), bm.M(7.0f), p3));
            i7 += c;
            this.B3 += c;
        }
        int M3 = i7 - bm.M(Math.max(p3, f) * 5.0f);
        this.B3 -= bm.M(Math.max(p3, f) * 5.0f);
        int F2 = om3Var.F2();
        if (M3 != this.h3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M3);
            setPadding(0, M3, 0, F2);
            boolean z = om3Var.L;
            qo4 qo4Var = nm3Var.x;
            if (z) {
                qo4Var.setPaddingTop(M3 - bm.M(81.0f));
            } else {
                qo4Var.setPaddingTop(M3);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof xm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && om3Var.getMessagesController().T1) {
            if (nm3Var.s == 0 && om3Var.y3()) {
                this.n3 = true;
                ((nb6) getLayoutManager()).g1(1, (int) om3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (!om3Var.n2 && M3 != 0 && (nm3VarArr = om3Var.f0) != null && nm3VarArr.length > 1 && !om3Var.o3 && (animatorSet = om3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        eh9 eh9Var;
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
            om3 om3Var = this.C3;
            if (!om3Var.d1 && !om3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                nm3 nm3Var = this.o3;
                if (action == 1 || action == 3) {
                    y06 y06Var = nm3Var.e;
                    if (y06Var.E != 0) {
                        mm3 mm3Var = nm3Var.f;
                        if (mm3Var.f) {
                            mm3Var.g = true;
                            if (y06Var.i(null, 4) != 0 && (eh9Var = nm3Var.f.e) != null) {
                                View view = eh9Var.a;
                                if (view instanceof ki3) {
                                    ki3 ki3Var = (ki3) view;
                                    long dialogId = ki3Var.getDialogId();
                                    if (si3.C(dialogId)) {
                                        J1(false, ki3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!bf2.Y(om3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) om3Var).currentAccount;
                                                if (goa.m(i) != 1) {
                                                    i2 = ((e) om3Var).currentAccount;
                                                    if (goa.m(i2) != 3) {
                                                        i3 = ((e) om3Var).currentAccount;
                                                        if (goa.m(i3) != 0) {
                                                            i4 = ((e) om3Var).currentAccount;
                                                            if (goa.m(i4) == 4) {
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
                                                    } else if (!om3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        px7.n(dlc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(om3Var)) {
                                                            m41.z(om3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) om3Var).currentAccount;
                                                        om3Var.R2 = !lj7.s1(i5).p2(dialogId, 0L, null);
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
                if (nm3Var.s == 0 && ((action == 1 || action == 3) && nm3Var.w == 2 && om3Var.y3() && ((nb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ki3 n3 = om3.n3(nm3Var);
                    if (n3 != null) {
                        if (goa.l1) {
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
                                    B0(0, n3.getTop() - paddingTop, f73.h);
                                }
                                if (!om3Var.h3) {
                                    om3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    sk3 sk3Var = nm3Var.n;
                                    if (sk3Var != null) {
                                        sk3Var.a(true);
                                    }
                                }
                                n3.h0();
                                nm3Var.w = (byte) 1;
                                if (bm.D1()) {
                                    bm.j2(hi6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            om3Var.g2 = true;
                            B0(0, measuredHeight, f73.h);
                            i8 = 2;
                            nm3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, ps9.w(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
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
    public void setAdapter(ig9 ig9Var) {
        super.setAdapter(ig9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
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
