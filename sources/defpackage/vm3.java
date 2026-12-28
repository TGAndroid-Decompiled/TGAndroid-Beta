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
public final class vm3 extends sn0 implements jeb {
    public static final int F3 = 0;
    public float A3;
    public boolean B3;
    public gxe C3;
    public int D3;
    public final zm3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final ym3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public rl3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    public vm3(zm3 zm3Var, Context context, ym3 ym3Var) {
        super(context, null);
        this.E3 = zm3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = ym3Var;
        this.l3 = nm.M(200.0f);
    }

    @Override
    public final boolean E1() {
        return true;
    }

    @Override
    public final int I1() {
        return nm.M(48.0f);
    }

    public final void K1(defpackage.rl3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm3.K1(rl3, float, boolean):void");
    }

    public final void L1(boolean z, xi3 xi3Var) {
        fna.m1 = !fna.m1;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putBoolean("archiveHidden", fna.m1);
        edit.apply();
        zm3 zm3Var = this.E3;
        UndoView D3 = zm3Var.D3();
        if (fna.m1) {
            if (xi3Var != null) {
                zm3Var.j2 = true;
                zm3Var.g1 = true;
                int top = (xi3Var.getTop() - getPaddingTop()) + xi3Var.getMeasuredHeight();
                if (zm3Var.O && !zm3Var.I0.g()) {
                    zm3Var.V = true;
                    top += nm.M(81.0f);
                }
                C0(0, top, h63.g);
                if (z) {
                    zm3Var.i1 = true;
                } else {
                    M1();
                }
            }
            D3.l(0L, 6, null, null);
            return;
        }
        D3.l(0L, 7, null, null);
        M1();
        if (z && xi3Var != null) {
            xi3Var.b0();
            xi3Var.invalidate();
        }
    }

    @Override
    public final boolean M0(View view) {
        if ((view instanceof zl5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    public final void M1() {
        byte b;
        boolean z = false;
        if (fna.m1) {
            b = 2;
        } else {
            b = 0;
        }
        ym3 ym3Var = this.q3;
        ym3Var.w = b;
        fl3 fl3Var = ym3Var.n;
        if (fl3Var != null) {
            if (b != 0) {
                z = true;
            }
            fl3Var.X = z;
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(zm3.L4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof xi3) && ((xi3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return zm3.L4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ym3 ym3Var = this.q3;
        if (ym3Var.n != null && zm3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ym3Var.n.c(canvas, true);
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
            zm3 zm3Var = this.E3;
            if (!zm3Var.g1 && !this.q3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) zm3Var).actionBar;
                    zm3Var.h1 = !aVar.D();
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
        ym3[] ym3VarArr;
        AnimatorSet animatorSet;
        ym3 ym3Var = this.q3;
        int K0 = ym3Var.c.K0();
        float f2 = 0.0f;
        zm3 zm3Var = this.E3;
        if (K0 != -1 && ym3Var.e.H == 0 && ym3Var.c.y < 0 && ym3Var.a.getScrollState() != 1) {
            kg9 N = ym3Var.a.N(K0);
            if (N == null) {
                N = ym3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (ym3Var.s == 0 && zm3Var.F3() && ym3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                ym3Var.c.g1(K0, (int) ((top - this.r3) + zm3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            cl3 cl3Var = ym3Var.c;
            if (ym3Var.s == 0 && zm3Var.F3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            cl3Var.g1(i3, (int) zm3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) zm3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = nm.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (zm3Var.O && !zm3Var.S) {
            i5 += nm.M(81.0f);
        }
        if (!zm3Var.S) {
            i5 += nm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = zm3Var.w3(false);
        cn3 cn3Var = zm3Var.O1;
        if (cn3Var != null) {
            f = cn3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = nm.M(50.0f);
        nm3 nm3Var = zm3Var.D0;
        if (nm3Var != null) {
            f2 = nm3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * w3);
        int i7 = i5 + i6;
        this.D3 += i6;
        cn3 cn3Var2 = zm3Var.O1;
        if (cn3Var2 != null) {
            int c = (int) cn3Var2.c(nm.V1(nm.M(14.0f), nm.M(7.0f), w3));
            i7 += c;
            this.D3 += c;
        }
        int M2 = i7 - nm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= nm.M(Math.max(w3, f) * 5.0f);
        int M22 = zm3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = zm3Var.O;
            kp4 kp4Var = ym3Var.x;
            if (z) {
                kp4Var.setPaddingTop(M2 - nm.M(81.0f));
            } else {
                kp4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof jn3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && zm3Var.getMessagesController().W1) {
            if (ym3Var.s == 0 && zm3Var.F3()) {
                this.p3 = true;
                ((tb6) getLayoutManager()).g1(1, (int) zm3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (!zm3Var.q2 && M2 != 0 && (ym3VarArr = zm3Var.i0) != null && ym3VarArr.length > 1 && !zm3Var.r3 && (animatorSet = zm3Var.l3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kg9 kg9Var;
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
            zm3 zm3Var = this.E3;
            if (!zm3Var.g1 && !zm3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ym3 ym3Var = this.q3;
                if (action == 1 || action == 3) {
                    m16 m16Var = ym3Var.e;
                    if (m16Var.H != 0) {
                        xm3 xm3Var = ym3Var.f;
                        if (xm3Var.f) {
                            xm3Var.g = true;
                            if (m16Var.i(null, 4) != 0 && (kg9Var = ym3Var.f.e) != null) {
                                View view = kg9Var.a;
                                if (view instanceof xi3) {
                                    xi3 xi3Var = (xi3) view;
                                    long dialogId = xi3Var.getDialogId();
                                    if (fj3.C(dialogId)) {
                                        L1(false, xi3Var);
                                    } else {
                                        yxb yxbVar = (yxb) zm3Var.getMessagesController().W.f(dialogId);
                                        if (yxbVar != null) {
                                            if (!pe2.Y(zm3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                i = ((e) zm3Var).currentAccount;
                                                if (fna.m(i) != 1) {
                                                    i2 = ((e) zm3Var).currentAccount;
                                                    if (fna.m(i2) != 3) {
                                                        i3 = ((e) zm3Var).currentAccount;
                                                        if (fna.m(i3) != 0) {
                                                            i4 = ((e) zm3Var).currentAccount;
                                                            if (fna.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                zm3Var.S4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            zm3Var.T2 = !zm3Var.P3(yxbVar);
                                                            zm3Var.S4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!zm3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        xx7.n(b6f.w0).T(dialogId, 3, 0L);
                                                        if (u41.a(zm3Var)) {
                                                            u41.z(zm3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) zm3Var).currentAccount;
                                                        zm3Var.U2 = !gj7.w1(i5).t2(dialogId, 0L, null);
                                                        if (zm3Var.U2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        zm3Var.V2 = i6;
                                                        zm3Var.S4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (yxbVar.unread_count <= 0 && !yxbVar.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    zm3Var.S2 = i7;
                                                    zm3Var.S4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                zm3Var.S4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (ym3Var.s == 0 && ((action == 1 || action == 3) && ym3Var.w == 2 && zm3Var.F3() && ((tb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    xi3 u3 = zm3.u3(ym3Var);
                    if (u3 != null) {
                        if (fna.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (nm.M(f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - zm3Var.i3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (ym3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    zm3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, h63.h);
                                }
                                if (!zm3Var.k3) {
                                    zm3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    fl3 fl3Var = ym3Var.n;
                                    if (fl3Var != null) {
                                        fl3Var.a(true);
                                    }
                                }
                                u3.i0();
                                ym3Var.w = (byte) 1;
                                if (nm.E1()) {
                                    nm.k2(ki6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            zm3Var.j2 = true;
                            C0(0, measuredHeight, h63.h);
                            i8 = 2;
                            ym3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ht1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, emb.x(getViewOffset(), nm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(h63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ch2(this, (byte) 14));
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
    public void setAdapter(of9 of9Var) {
        super.setAdapter(of9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        zm3.L4 = f;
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
