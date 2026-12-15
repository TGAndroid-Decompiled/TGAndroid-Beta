package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class cf5 extends nwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final vf5 e0;

    public cf5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = vf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vf5 vf5Var = this.e0;
        ed5 ed5Var = vf5Var.k1;
        nd5 nd5Var = vf5Var.a4;
        ef5 ef5Var = vf5Var.F1;
        rd5 rd5Var = vf5Var.P3;
        if (vf5Var.g4) {
            if (view == ef5Var) {
                int childCount = ef5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ef5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == rd5Var || view == ed5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (vf5.r5 || rd5Var.c != 1.0f || (view != vf5Var.D1 && view != vf5Var.V1 && view != vf5Var.C1 && view != vf5Var.T2 && view != vf5Var.q3)) {
            if (vf5Var.r4 && view == rd5Var) {
                canvas.save();
                canvas.translate(nd5Var.getX() + rd5Var.getX(), nd5Var.getY() + rd5Var.getY());
                nd5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != vf5Var.o4 && view != vf5Var.T3 && view != vf5Var.I4 && (!vf5Var.Z3 || !vf5Var.V3 || (view != ef5Var && view != ed5Var && view != vf5Var.R1 && view != vf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = bm.M(74.0f);
        vf5 vf5Var = this.e0;
        ImageReceiver imageReceiver = vf5Var.O1;
        Drawable drawable = vf5Var.U1;
        rd5 rd5Var = vf5Var.P3;
        float f2 = vf5Var.o2 - M2;
        int M3 = bm.M(15.0f) + getMeasuredHeight();
        int i = vf5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - vf5Var.r0) / ((M2 - vf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        vf5Var.J1();
        if (rd5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                eyb.q0.setColor(vf5Var.K3);
                float M4 = vf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(vf5Var.s0, vf5Var.r0 + paddingTop, getMeasuredWidth() - vf5Var.s0, M4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, eyb.q0);
            }
            eyb.q0.setColor(Color.argb((int) (vf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(vf5Var.K3) * 0.8f), (int) (Color.green(vf5Var.K3) * 0.8f), (int) (Color.blue(vf5Var.K3) * 0.8f)));
            canvas.drawRect(vf5Var.s0, 0.0f, getMeasuredWidth() - vf5Var.s0, (int) (vf5Var.f0 * 1.0f), eyb.q0);
            ne5 ne5Var = vf5Var.p2;
            if (ne5Var != null) {
                eyb.q0.setColor(ne5Var.getBackgroundColor());
                canvas.drawRect(vf5Var.s0, 0.0f, getMeasuredWidth() - vf5Var.s0, (int) (vf5Var.f0 * 1.0f), eyb.q0);
            }
        }
        if (rd5Var.c != 0.0f) {
            eyb.q0.setColor(hp2.o(eyb.v0(null, eyb.Pg, false), (int) (rd5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), eyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vf5 vf5Var = this.e0;
        vd5 vd5Var = vf5Var.o4;
        if (vf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = vf5Var.T3.getX();
            float y2 = vf5Var.T3.getY();
            float x3 = vf5Var.T3.getX() + vf5Var.T3.getMeasuredWidth();
            float y3 = vf5Var.T3.getY() + vf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(vd5Var.getX(), vd5Var.getY(), vd5Var.getX() + vd5Var.getMeasuredWidth(), vd5Var.getY() + vd5Var.getMeasuredWidth() + vf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                vf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && vf5Var.o2 != 0.0f && motionEvent.getY() < vf5Var.o2 - bm.M(37.0f) && vf5Var.D1.getAlpha() == 0.0f && !vf5Var.U3 && vf5Var.p2 == null && !vf5Var.P3.b) {
            vf5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        vf5 vf5Var = this.e0;
        if (vf5Var.I4 != null && i == 4) {
            vf5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        vf5 vf5Var = this.e0;
        View view = vf5Var.w4;
        View view2 = vf5Var.v4;
        ed5 ed5Var = vf5Var.k1;
        rd5 rd5Var = vf5Var.P3;
        ef5 ef5Var = vf5Var.F1;
        if (vf5.r5 && this.b0 != vf5Var.u4 && this.c0) {
            f = ef5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = vf5Var.u4;
        rd5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        rd5Var.s = false;
        vf5Var.A1();
        this.c0 = true;
        if (z2 && ef5Var.getLeft() != f) {
            float left = f - ef5Var.getLeft();
            ef5Var.setTranslationX(left);
            ed5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = ef5Var.animate().translationX(0.0f).setDuration(350L);
            f73 f73Var = f73.f;
            duration.setInterpolator(f73Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            ed5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int M;
        float f;
        float f2;
        int M2;
        int i3;
        int i4;
        int i5;
        int e;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        vf5 vf5Var = this.e0;
        de5 de5Var = vf5Var.v1;
        kd5 kd5Var = vf5Var.C1;
        LinearLayout linearLayout = vf5Var.q3;
        pe5 pe5Var = vf5Var.D1;
        di5 di5Var = vf5Var.c4;
        bg5 bg5Var = vf5Var.d4;
        sh4 sh4Var = vf5Var.N1;
        wwc wwcVar = vf5Var.r1;
        wva wvaVar = vf5Var.J1;
        View view = vf5Var.V1;
        View view2 = vf5Var.w4;
        View view3 = vf5Var.v4;
        ArrayList arrayList = vf5Var.N3;
        wva wvaVar2 = vf5Var.L1;
        be5 be5Var = vf5Var.w1;
        ArrayList arrayList2 = vf5Var.O3;
        eg9 eg9Var = vf5Var.b4;
        rd5 rd5Var = vf5Var.P3;
        ef5 ef5Var = vf5Var.F1;
        nd5 nd5Var = vf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        if (View.MeasureSpec.getSize(i) > size && !bm.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = vf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z = vf5.q5;
        }
        View.MeasureSpec.getSize(i);
        rd5Var.getClass();
        if (bm.R1() && View.MeasureSpec.getSize(i) > size && !vf5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (vf5.q5 != z) {
            vf5.q5 = z;
            if (wwcVar.getMeasuredWidth() == 0) {
                int i14 = wwcVar.getLayoutParams().width;
            }
            vf5Var.V = false;
            if (vf5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            sh4Var.x1(i12);
            ef5Var.d0();
            nd5Var.d0();
            this.a0 = true;
            TextView textView = vf5Var.H1;
            if (textView != null) {
                if (!vf5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (vf5.r5 != z2) {
            vf5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            eg9Var.setVisibility(i11);
            ef5Var.d0();
            nd5Var.d0();
            z3 = true;
            this.a0 = true;
        } else {
            z3 = true;
        }
        if (this.a0) {
            vf5Var.y0(z3);
            vf5Var.E1.f();
            bg5Var.G(eg9Var, false);
            if (vf5.r5) {
                di5Var.I(eg9Var, false);
            }
            if (vf5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            eg9Var.setVisibility(i7);
            if (vf5.r5 && !rd5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            di5Var.H(eg9Var, z4, true);
            boolean z7 = vf5.r5;
            if (z7 && !rd5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            vf5Var.B4 = z5;
            if (!z7 && rd5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            bg5Var.F(nd5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            nd5Var.setVisibility(i8);
            if (!vf5.r5 && rd5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            ef5Var.setVisibility(i9);
            if (vf5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            sh4Var.x1(i10);
            vf5Var.G1(false, false);
            ef5Var.d0();
            nd5Var.d0();
            bm.Y3(ef5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            rd5Var.setIsTablet(vf5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((wg5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (vf5Var.d1()) {
            M = bm.M(72.0f);
        } else {
            M = bm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rd5Var.getLayoutParams();
        if (vf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) vf5Var.Y1[i17].getLayoutParams();
            if (vf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (eg9Var != null) {
            ((FrameLayout.LayoutParams) eg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (be5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) be5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (vf5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ef5Var.getLayoutParams();
        if (vf5.r5) {
            if (vf5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = bm.M(320.0f);
            int M4 = bm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = bm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (vf5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = bm.M(14.0f);
                layoutParams3.rightMargin = bm.M(90.0f);
                layoutParams3.leftMargin = bm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = bm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = bm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = bm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (vf5.q5 && !vf5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (vf5.r5) {
                if (vf5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (vf5.r5) {
                if (vf5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (vf5.q5) {
            nd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            nd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) vf5Var.k1.getLayoutParams();
        if (vf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            if (vf5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (vf5.q5) {
            layoutParams6.width = bm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (vf5.q5 && !vf5.r5) {
            ((FrameLayout.LayoutParams) pe5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) kd5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) pe5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) kd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) nd5Var.getLayoutParams();
        if (vf5.q5) {
            if (!((ob6) nd5Var.getLayoutManager()).o) {
                ((ob6) nd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((ob6) nd5Var.getLayoutManager()).o) {
                ((ob6) nd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        de5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) de5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (be5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) be5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (i16 / 5) * 3);
        if (vf5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = e37.e(8.0f, i16 - max, 0);
        }
        if (ef5Var.getPaddingTop() != e || ef5Var.getPaddingBottom() != M2) {
            ef5Var.setPadding(i5, e, i5, M2);
        }
        if (wvaVar2 != null) {
            int M6 = ((bm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) wvaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) wvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) vf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    wvaVar.setVisibility(0);
                    wvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            wvaVar.setVisibility(4);
            wvaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - bm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((wg5) arrayList.get(i19)).g(rd5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            vf5Var.O0(false);
        }
        vf5Var.f4.f = getMeasuredWidth();
        vf5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.e0.J1();
    }
}
