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
public final class jc5 extends osa {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final dd5 x0;

    public jc5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = dd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dd5 dd5Var = this.x0;
        la5 la5Var = dd5Var.k1;
        ua5 ua5Var = dd5Var.a4;
        lc5 lc5Var = dd5Var.F1;
        ya5 ya5Var = dd5Var.P3;
        if (dd5Var.g4) {
            if (view == lc5Var) {
                int childCount = lc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = lc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ya5Var || view == la5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (dd5.r5 || ya5Var.c != 1.0f || (view != dd5Var.D1 && view != dd5Var.V1 && view != dd5Var.C1 && view != dd5Var.T2 && view != dd5Var.q3)) {
            if (dd5Var.r4 && view == ya5Var) {
                canvas.save();
                canvas.translate(ua5Var.getX() + ya5Var.getX(), ua5Var.getY() + ya5Var.getY());
                ua5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != dd5Var.o4 && view != dd5Var.T3 && view != dd5Var.I4 && (!dd5Var.Z3 || !dd5Var.V3 || (view != lc5Var && view != la5Var && view != dd5Var.R1 && view != dd5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = ol.M(74.0f);
        dd5 dd5Var = this.x0;
        ImageReceiver imageReceiver = dd5Var.O1;
        Drawable drawable = dd5Var.U1;
        ya5 ya5Var = dd5Var.P3;
        float f2 = dd5Var.o2 - M2;
        int M3 = ol.M(15.0f) + getMeasuredHeight();
        int i = dd5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - dd5Var.r0) / ((M2 - dd5Var.r0) - ol.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        dd5Var.J1();
        if (ya5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                wtb.s0.setColor(dd5Var.K3);
                float M4 = dd5Var.r0 + paddingTop + ol.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(dd5Var.s0, dd5Var.r0 + paddingTop, getMeasuredWidth() - dd5Var.s0, M4);
                canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
            }
            wtb.s0.setColor(Color.argb((int) (dd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(dd5Var.K3) * 0.8f), (int) (Color.green(dd5Var.K3) * 0.8f), (int) (Color.blue(dd5Var.K3) * 0.8f)));
            canvas.drawRect(dd5Var.s0, 0.0f, getMeasuredWidth() - dd5Var.s0, (int) (dd5Var.f0 * 1.0f), wtb.s0);
            ub5 ub5Var = dd5Var.p2;
            if (ub5Var != null) {
                wtb.s0.setColor(ub5Var.getBackgroundColor());
                canvas.drawRect(dd5Var.s0, 0.0f, getMeasuredWidth() - dd5Var.s0, (int) (dd5Var.f0 * 1.0f), wtb.s0);
            }
        }
        if (ya5Var.c != 0.0f) {
            wtb.s0.setColor(lo2.o(wtb.w0(null, wtb.Xg, false), (int) (ya5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wtb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - ol.M(30.0f), (getMeasuredHeight() / 2.0f) - ol.M(30.0f), ol.M(60.0f), ol.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dd5 dd5Var = this.x0;
        cb5 cb5Var = dd5Var.o4;
        if (dd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = dd5Var.T3.getX();
            float y2 = dd5Var.T3.getY();
            float x3 = dd5Var.T3.getX() + dd5Var.T3.getMeasuredWidth();
            float y3 = dd5Var.T3.getY() + dd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(cb5Var.getX(), cb5Var.getY(), cb5Var.getX() + cb5Var.getMeasuredWidth(), cb5Var.getY() + cb5Var.getMeasuredWidth() + dd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                dd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && dd5Var.o2 != 0.0f && motionEvent.getY() < dd5Var.o2 - ol.M(37.0f) && dd5Var.D1.getAlpha() == 0.0f && !dd5Var.U3 && dd5Var.p2 == null && !dd5Var.P3.b) {
            dd5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        dd5 dd5Var = this.x0;
        if (dd5Var.I4 != null && i == 4) {
            dd5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        dd5 dd5Var = this.x0;
        View view = dd5Var.w4;
        View view2 = dd5Var.v4;
        la5 la5Var = dd5Var.k1;
        ya5 ya5Var = dd5Var.P3;
        lc5 lc5Var = dd5Var.F1;
        if (dd5.r5 && this.u0 != dd5Var.u4 && this.v0) {
            f = lc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = dd5Var.u4;
        ya5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ya5Var.s = false;
        dd5Var.A1();
        this.v0 = true;
        if (z2 && lc5Var.getLeft() != f) {
            float left = f - lc5Var.getLeft();
            lc5Var.setTranslationX(left);
            la5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = lc5Var.animate().translationX(0.0f).setDuration(350L);
            j63 j63Var = j63.f;
            duration.setInterpolator(j63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
            la5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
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
        dd5 dd5Var = this.x0;
        kb5 kb5Var = dd5Var.v1;
        ra5 ra5Var = dd5Var.C1;
        LinearLayout linearLayout = dd5Var.q3;
        wb5 wb5Var = dd5Var.D1;
        mf5 mf5Var = dd5Var.c4;
        jd5 jd5Var = dd5Var.d4;
        kg4 kg4Var = dd5Var.N1;
        msc mscVar = dd5Var.r1;
        tra traVar = dd5Var.J1;
        View view = dd5Var.V1;
        View view2 = dd5Var.w4;
        View view3 = dd5Var.v4;
        ArrayList arrayList = dd5Var.N3;
        tra traVar2 = dd5Var.L1;
        ib5 ib5Var = dd5Var.w1;
        ArrayList arrayList2 = dd5Var.O3;
        lc9 lc9Var = dd5Var.b4;
        ya5 ya5Var = dd5Var.P3;
        lc5 lc5Var = dd5Var.F1;
        ua5 ua5Var = dd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        if (View.MeasureSpec.getSize(i) > size && !ol.P1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = dd5Var.X1;
        if (launchActivity != null && ol.G1(launchActivity)) {
            z = dd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ya5Var.getClass();
        if (ol.P1() && View.MeasureSpec.getSize(i) > size && !dd5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (dd5.q5 != z) {
            dd5.q5 = z;
            if (mscVar.getMeasuredWidth() == 0) {
                int i14 = mscVar.getLayoutParams().width;
            }
            dd5Var.V = false;
            if (dd5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            kg4Var.x1(i12);
            lc5Var.c0();
            ua5Var.c0();
            this.t0 = true;
            TextView textView = dd5Var.H1;
            if (textView != null) {
                if (!dd5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (dd5.r5 != z2) {
            dd5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            lc9Var.setVisibility(i11);
            lc5Var.c0();
            ua5Var.c0();
            z3 = true;
            this.t0 = true;
        } else {
            z3 = true;
        }
        if (this.t0) {
            dd5Var.y0(z3);
            dd5Var.E1.f();
            jd5Var.G(lc9Var, false);
            if (dd5.r5) {
                mf5Var.I(lc9Var, false);
            }
            if (dd5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            lc9Var.setVisibility(i7);
            if (dd5.r5 && !ya5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            mf5Var.H(lc9Var, z4, true);
            boolean z7 = dd5.r5;
            if (z7 && !ya5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            dd5Var.B4 = z5;
            if (!z7 && ya5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            jd5Var.F(ua5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ua5Var.setVisibility(i8);
            if (!dd5.r5 && ya5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            lc5Var.setVisibility(i9);
            if (dd5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            kg4Var.x1(i10);
            dd5Var.G1(false, false);
            lc5Var.c0();
            ua5Var.c0();
            ol.W3(lc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ya5Var.setIsTablet(dd5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((ee5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (dd5Var.d1()) {
            M = ol.M(72.0f);
        } else {
            M = ol.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ya5Var.getLayoutParams();
        if (dd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dd5Var.Y1[i17].getLayoutParams();
            if (dd5.r5) {
                layoutParams2.rightMargin = ol.M(328.0f);
            } else {
                layoutParams2.rightMargin = ol.M(8.0f);
            }
        }
        if (lc9Var != null) {
            ((FrameLayout.LayoutParams) lc9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ib5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ib5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (dd5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = ol.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) lc5Var.getLayoutParams();
        if (dd5.r5) {
            if (dd5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = ol.M(320.0f);
            int M4 = ol.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = ol.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (dd5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = ol.M(14.0f);
                layoutParams3.rightMargin = ol.M(90.0f);
                layoutParams3.leftMargin = ol.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = ol.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = ol.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = ol.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (dd5.q5 && !dd5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (dd5.r5) {
                if (dd5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = ol.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (dd5.r5) {
                if (dd5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = ol.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (dd5.q5) {
            ua5Var.setPadding(0, ol.M(9.0f), 0, ol.M(9.0f));
        } else {
            ua5Var.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) dd5Var.k1.getLayoutParams();
        if (dd5.r5) {
            layoutParams6.width = ol.M(320.0f);
            layoutParams6.height = ol.M(120.0f);
            if (dd5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (dd5.q5) {
            layoutParams6.width = ol.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = ol.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (dd5.q5 && !dd5.r5) {
            ((FrameLayout.LayoutParams) wb5Var.getLayoutParams()).rightMargin = ol.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = ol.M(f2);
            ((FrameLayout.LayoutParams) ra5Var.getLayoutParams()).rightMargin = ol.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = ol.M(f2);
        } else {
            ((FrameLayout.LayoutParams) wb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ra5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ua5Var.getLayoutParams();
        if (dd5.q5) {
            if (!((u86) ua5Var.getLayoutManager()).o) {
                ((u86) ua5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = ol.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = ol.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((u86) ua5Var.getLayoutManager()).o) {
                ((u86) ua5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = ol.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = ol.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        kb5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) kb5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ib5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ib5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(ol.M(259.0f), (i16 / 5) * 3);
        if (dd5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = my6.e(8.0f, i16 - max, 0);
        }
        if (lc5Var.getPaddingTop() != e || lc5Var.getPaddingBottom() != M2) {
            lc5Var.setPadding(i5, e, i5, M2);
        }
        if (traVar2 != null) {
            int M6 = ((ol.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) traVar.getLayoutParams();
            layoutParams9.topMargin = M6 - ol.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) traVar2.getLayoutParams();
            layoutParams10.topMargin = ol.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) dd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (ol.M(20.0f) + layoutParams10.topMargin <= size - ol.M(231.0f)) {
                    traVar.setVisibility(0);
                    traVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            traVar.setVisibility(4);
            traVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - ol.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((ee5) arrayList.get(i19)).g(ya5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            dd5Var.O0(false);
        }
        dd5Var.f4.f = getMeasuredWidth();
        dd5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.x0.J1();
    }
}
