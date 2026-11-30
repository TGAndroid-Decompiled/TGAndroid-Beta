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
public final class ck3 extends sl0 implements fab {
    public static final int C3 = 0;
    public int A3;
    public final gk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final fk3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public vi3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public gfc z3;

    public ck3(gk3 gk3Var, Context context, fk3 fk3Var) {
        super(context, null);
        this.B3 = gk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = fk3Var;
        this.i3 = hl.M(200.0f);
    }

    @Override
    public final int C1() {
        return hl.M(48.0f);
    }

    public final void E1(defpackage.vi3 r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck3.E1(vi3, float, boolean):void");
    }

    public final void F1(boolean z, ag3 ag3Var) {
        qia.m1 = !qia.m1;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putBoolean("archiveHidden", qia.m1);
        edit.apply();
        gk3 gk3Var = this.B3;
        UndoView v3 = gk3Var.v3();
        if (qia.m1) {
            if (ag3Var != null) {
                gk3Var.g2 = true;
                gk3Var.d1 = true;
                int top = (ag3Var.getTop() - getPaddingTop()) + ag3Var.getMeasuredHeight();
                if (gk3Var.L && !gk3Var.F0.g()) {
                    gk3Var.S = true;
                    top += hl.M(81.0f);
                }
                z0(0, top, v43.g);
                if (z) {
                    gk3Var.f1 = true;
                } else {
                    G1();
                }
            }
            v3.l(0L, 6, null, null);
            return;
        }
        v3.l(0L, 7, null, null);
        G1();
        if (z && ag3Var != null) {
            ag3Var.d0();
            ag3Var.invalidate();
        }
    }

    public final void G1() {
        byte b;
        boolean z = false;
        if (qia.m1) {
            b = 2;
        } else {
            b = 0;
        }
        fk3 fk3Var = this.n3;
        fk3Var.w = b;
        ji3 ji3Var = fk3Var.n;
        if (ji3Var != null) {
            if (b != 0) {
                z = true;
            }
            ji3Var.X = z;
        }
    }

    @Override
    public final boolean I0(View view) {
        if ((view instanceof oh5) && !view.isClickable()) {
            return false;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(gk3.H4);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck3.dispatchDraw(android.graphics.Canvas):void");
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
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ag3) && ((ag3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return gk3.H4;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fk3 fk3Var = this.n3;
        if (fk3Var.n != null && gk3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            fk3Var.n.c(canvas, true);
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
            gk3 gk3Var = this.B3;
            if (!gk3Var.d1 && !this.n3.y.k()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) gk3Var).actionBar;
                    gk3Var.e1 = !aVar.y();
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
        fk3[] fk3VarArr;
        AnimatorSet animatorSet;
        fk3 fk3Var = this.n3;
        int K0 = fk3Var.c.K0();
        float f2 = 0.0f;
        gk3 gk3Var = this.B3;
        if (K0 != -1 && fk3Var.e.E == 0 && fk3Var.c.y < 0 && fk3Var.a.getScrollState() != 1) {
            ub9 L = fk3Var.a.L(K0);
            if (L == null) {
                L = fk3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (fk3Var.s == 0 && gk3Var.x3() && fk3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                fk3Var.c.g1(K0, (int) ((top - this.o3) + gk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            gi3 gi3Var = fk3Var.c;
            if (fk3Var.s == 0 && gk3Var.x3()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            gi3Var.g1(i3, (int) gk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) gk3Var).actionBar;
        if (aVar.getOccupyStatusBar()) {
            i4 = hl.m;
        } else {
            i4 = 0;
        }
        int i5 = currentActionBarHeight + i4;
        if (gk3Var.L && !gk3Var.P) {
            i5 += hl.M(81.0f);
        }
        if (!gk3Var.P) {
            i5 += hl.M(48.0f);
        }
        this.A3 = 0;
        float o3 = gk3Var.o3(false);
        jk3 jk3Var = gk3Var.L1;
        if (jk3Var != null) {
            f = jk3Var.getMetadata().c.a;
        } else {
            f = 0.0f;
        }
        float M = hl.M(50.0f);
        tj3 tj3Var = gk3Var.A0;
        if (tj3Var != null) {
            f2 = tj3Var.getUnreadOnlyBannerHeight();
        }
        int i6 = (int) ((M + f2) * o3);
        int i7 = i5 + i6;
        this.A3 += i6;
        jk3 jk3Var2 = gk3Var.L1;
        if (jk3Var2 != null) {
            int c = (int) jk3Var2.c(hl.S1(hl.M(14.0f), hl.M(7.0f), o3));
            i7 += c;
            this.A3 += c;
        }
        int M2 = i7 - hl.M(Math.max(o3, f) * 5.0f);
        this.A3 -= hl.M(Math.max(o3, f) * 5.0f);
        int E2 = gk3Var.E2();
        if (M2 != this.g3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = gk3Var.L;
            ul4 ul4Var = fk3Var.x;
            if (z) {
                ul4Var.setPaddingTop(M2 - hl.M(81.0f));
            } else {
                ul4Var.setPaddingTop(M2);
            }
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) instanceof qk3) {
                    getChildAt(i8).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && gk3Var.getMessagesController().R1) {
            if (fk3Var.s == 0 && gk3Var.x3()) {
                this.m3 = true;
                ((e76) getLayoutManager()).g1(1, (int) gk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (!gk3Var.n2 && M2 != 0 && (fk3VarArr = gk3Var.f0) != null && fk3VarArr.length > 1 && !gk3Var.o3 && (animatorSet = gk3Var.i3) != null) {
            animatorSet.isRunning();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ub9 ub9Var;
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
            gk3 gk3Var = this.B3;
            if (!gk3Var.d1 && !gk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                fk3 fk3Var = this.n3;
                if (action == 1 || action == 3) {
                    pw5 pw5Var = fk3Var.e;
                    if (pw5Var.E != 0) {
                        ek3 ek3Var = fk3Var.f;
                        if (ek3Var.f) {
                            ek3Var.g = true;
                            if (pw5Var.i(null, 4) != 0 && (ub9Var = fk3Var.f.e) != null) {
                                View view = ub9Var.a;
                                if (view instanceof ag3) {
                                    ag3 ag3Var = (ag3) view;
                                    long dialogId = ag3Var.getDialogId();
                                    if (ig3.C(dialogId)) {
                                        F1(false, ag3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (!gd2.Y(gk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                i = ((e) gk3Var).currentAccount;
                                                if (qia.m(i) != 1) {
                                                    i2 = ((e) gk3Var).currentAccount;
                                                    if (qia.m(i2) != 3) {
                                                        i3 = ((e) gk3Var).currentAccount;
                                                        if (qia.m(i3) != 0) {
                                                            i4 = ((e) gk3Var).currentAccount;
                                                            if (qia.m(i4) == 4) {
                                                                ArrayList arrayList = new ArrayList();
                                                                arrayList.add(Long.valueOf(dialogId));
                                                                gk3Var.J4(arrayList, 102, true, false, null);
                                                            }
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            arrayList2.add(Long.valueOf(dialogId));
                                                            gk3Var.Q2 = !gk3Var.G3(dialog);
                                                            gk3Var.J4(arrayList2, 100, true, false, null);
                                                        }
                                                    } else if (!gk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ls7.n(wec.t0).T(dialogId, 3, 0L);
                                                        if (e31.a(gk3Var)) {
                                                            e31.z(gk3Var, 3, 0, null).j();
                                                        }
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(Long.valueOf(dialogId));
                                                        i5 = ((e) gk3Var).currentAccount;
                                                        gk3Var.R2 = !ef7.s1(i5).p2(dialogId, 0L, null);
                                                        if (gk3Var.R2 > 0) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                        gk3Var.S2 = i6;
                                                        gk3Var.J4(arrayList3, 104, true, false, null);
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    arrayList4.add(Long.valueOf(dialogId));
                                                    if (dialog.unread_count <= 0 && !dialog.unread_mark) {
                                                        i7 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    gk3Var.P2 = i7;
                                                    gk3Var.J4(arrayList4, 101, true, false, null);
                                                }
                                            } else {
                                                ArrayList arrayList5 = new ArrayList();
                                                arrayList5.add(Long.valueOf(dialogId));
                                                gk3Var.J4(arrayList5, 111, true, false, null);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (fk3Var.s == 0 && ((action == 1 || action == 3) && fk3Var.w == 2 && gk3Var.x3() && ((e76) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ag3 m3 = gk3.m3(fk3Var);
                    if (m3 != null) {
                        if (qia.l1) {
                            f = 76.0f;
                        } else {
                            f = 70.0f;
                        }
                        int M = (int) (hl.M(f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - gk3Var.f3;
                        if (measuredHeight >= M && currentTimeMillis >= 200) {
                            if (fk3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    gk3Var.g2 = true;
                                    z0(0, m3.getTop() - paddingTop, v43.h);
                                }
                                if (!gk3Var.h3) {
                                    gk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ji3 ji3Var = fk3Var.n;
                                    if (ji3Var != null) {
                                        ji3Var.a(true);
                                    }
                                }
                                m3.j0();
                                fk3Var.w = (byte) 1;
                                if (hl.B1()) {
                                    hl.h2(xd6.M0(2131754919, null));
                                }
                            }
                            i8 = 2;
                        } else {
                            gk3Var.g2 = true;
                            z0(0, measuredHeight, v43.h);
                            i8 = 2;
                            fk3Var.w = (byte) 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i8];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new dz1(this, (byte) 17));
                            ofFloat.setDuration(Math.max(100L, jl9.x(getViewOffset(), hl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(v43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new mn2(this, (byte) 10));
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
    public void setAdapter(xa9 xa9Var) {
        super.setAdapter(xa9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        gk3.H4 = f;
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

    @Override
    public final boolean z1() {
        return true;
    }
}
