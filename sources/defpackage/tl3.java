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
public final class tl3 extends vm0 implements beb {
    public static final int D3 = 0;
    public ejc A3;
    public int B3;
    public final xl3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final wl3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public nk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    public tl3(xl3 xl3Var, Context context, wl3 wl3Var) {
        super(context, null);
        this.C3 = xl3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = wl3Var;
        this.j3 = ul.M(200.0f);
    }

    @Override
    public final boolean D1() {
        return true;
    }

    @Override
    public final int G1() {
        return ul.M(48.0f);
    }

    public final void I1(defpackage.nk3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.I1(nk3, float, boolean):void");
    }

    public final void J1(boolean z, sh3 sh3Var) {
        fma.l1 = !fma.l1;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putBoolean("archiveHidden", fma.l1);
        edit.apply();
        xl3 xl3Var = this.C3;
        UndoView v3 = xl3Var.v3();
        if (fma.l1) {
            if (sh3Var != null) {
                xl3Var.g2 = true;
                xl3Var.d1 = true;
                int top = (sh3Var.getTop() - getPaddingTop()) + sh3Var.getMeasuredHeight();
                if (xl3Var.L && !xl3Var.F0.g()) {
                    xl3Var.S = true;
                    top += ul.M(81.0f);
                }
                A0(0, top, n63.g);
                if (z) {
                    xl3Var.f1 = true;
                } else {
                    K1();
                }
            }
            v3.l(0L, 6, null, null);
            return;
        }
        v3.l(0L, 7, null, null);
        K1();
        if (z && sh3Var != null) {
            sh3Var.c0();
            sh3Var.invalidate();
        }
    }

    @Override
    public final boolean K0(View view) {
        if ((view instanceof vj5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void K1() {
        byte b;
        boolean z = false;
        if (fma.l1) {
            b = 2;
        } else {
            b = 0;
        }
        wl3 wl3Var = this.o3;
        wl3Var.w = b;
        bk3 bk3Var = wl3Var.n;
        if (bk3Var != null) {
            if (b != 0) {
                z = true;
            }
            bk3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(xl3.I4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof sh3) && ((sh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return xl3.I4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wl3 wl3Var = this.o3;
        if (wl3Var.n != null && xl3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            wl3Var.n.c(canvas, true);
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
            xl3 xl3Var = this.C3;
            if (!xl3Var.d1 && !this.o3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) xl3Var).actionBar;
                    xl3Var.e1 = !aVar.C();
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
        wl3[] wl3VarArr;
        AnimatorSet animatorSet;
        wl3 wl3Var = this.o3;
        int K0 = wl3Var.c.K0();
        float f2 = 0.0f;
        xl3 xl3Var = this.C3;
        if (K0 != -1 && wl3Var.e.E == 0 && wl3Var.c.y < 0 && wl3Var.a.getScrollState() != 1) {
            ef9 L = wl3Var.a.L(K0);
            if (L == null) {
                L = wl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (wl3Var.s == 0 && xl3Var.x3() && wl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                wl3Var.c.g1(K0, (int) ((top - this.p3) + xl3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            yj3 yj3Var = wl3Var.c;
            if (wl3Var.s == 0 && xl3Var.x3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            yj3Var.g1(i3, (int) xl3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) xl3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = ul.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (xl3Var.L && !xl3Var.P) {
            i5 += ul.M(81.0f);
        }
        if (!xl3Var.P) {
            i5 += ul.M(48.0f);
        }
        this.B3 = 0;
        float o3 = xl3Var.o3(false);
        am3 am3Var = xl3Var.L1;
        if (am3Var != null) {
            f = am3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = ul.M(50.0f);
        ll3 ll3Var = xl3Var.A0;
        if (ll3Var != null) {
            f2 = ll3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * o3);
        int i7 = i5 + i6;
        this.B3 += i6;
        am3 am3Var2 = xl3Var.L1;
        if (am3Var2 != null) {
            int c = (int) am3Var2.c(ul.T1(ul.M(14.0f), ul.M(7.0f), o3));
            i7 += c;
            this.B3 += c;
        }
        int M2 = i7 - ul.M(Math.max(o3, f) * 5.0f);
        this.B3 -= ul.M(Math.max(o3, f) * 5.0f);
        int E2 = xl3Var.E2();
        if (M2 != this.h3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = xl3Var.L;
            wn4 wn4Var = wl3Var.x;
            if (z) {
                wn4Var.setPaddingTop(M2 - ul.M(81.0f));
            } else {
                wn4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof hm3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && xl3Var.getMessagesController().T1) {
            if (wl3Var.s == 0 && xl3Var.x3()) {
                this.n3 = true;
                ((l96) getLayoutManager()).g1(1, (int) xl3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (!xl3Var.n2 && M2 != 0 && (wl3VarArr = xl3Var.f0) != null && wl3VarArr.length > 1 && !xl3Var.o3 && (animatorSet = xl3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ef9 ef9Var;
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
            xl3 xl3Var = this.C3;
            if (!xl3Var.d1 && !xl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                wl3 wl3Var = this.o3;
                if (action == 1 || action == 3) {
                    yy5 yy5Var = wl3Var.e;
                    if (yy5Var.E != 0) {
                        vl3 vl3Var = wl3Var.f;
                        if (vl3Var.f) {
                            vl3Var.g = true;
                            if (yy5Var.i(null, 4) != 0 && (ef9Var = wl3Var.f.e) != null) {
                                View view = ef9Var.a;
                                if (view instanceof sh3) {
                                    sh3 sh3Var = (sh3) view;
                                    long dialogId = sh3Var.getDialogId();
                                    if (ai3.C(dialogId)) {
                                        J1(false, sh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (!se2.Y(xl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) xl3Var).currentAccount;
                                                if (fma.m(i) != 1) {
                                                    i2 = ((e) xl3Var).currentAccount;
                                                    if (fma.m(i2) != 3) {
                                                        i3 = ((e) xl3Var).currentAccount;
                                                        if (fma.m(i3) != 0) {
                                                            i4 = ((e) xl3Var).currentAccount;
                                                            if (fma.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                xl3Var.K4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            xl3Var.Q2 = !xl3Var.H3(dialog);
                                                            xl3Var.K4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!xl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        xv7.n(uic.t0).T(dialogId, 3, 0L);
                                                        if (h41.a(xl3Var)) {
                                                            h41.z(xl3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) xl3Var).currentAccount;
                                                        xl3Var.R2 = !qh7.s1(i5).p2(dialogId, 0L, null);
                                                        if (xl3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        xl3Var.S2 = i6;
                                                        xl3Var.K4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    xl3Var.P2 = i7;
                                                    xl3Var.K4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                xl3Var.K4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (wl3Var.s == 0 && ((action == 1 || action == 3) && wl3Var.w == 2 && xl3Var.x3() && ((l96) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    sh3 m3 = xl3.m3(wl3Var);
                    if (m3 != null) {
                        if (fma.k1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (ul.M(f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - xl3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (wl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    xl3Var.g2 = true;
                                    A0(0, m3.getTop() - paddingTop, n63.h);
                                }
                                if (!xl3Var.h3) {
                                    xl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    bk3 bk3Var = wl3Var.n;
                                    if (bk3Var != null) {
                                        bk3Var.a(true);
                                    }
                                }
                                m3.i0();
                                wl3Var.w = (byte) 1;
                                if (ul.C1()) {
                                    ul.i2(fg6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            xl3Var.g2 = true;
                            A0(0, measuredHeight, n63.h);
                            i8 = 2;
                            wl3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new lt1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, to9.x(getViewOffset(), ul.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(n63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ji2(this, (byte) 12));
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
    public void setAdapter(ie9 ie9Var) {
        super.setAdapter(ie9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        xl3.I4 = f;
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
