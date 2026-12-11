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
public final class ee5 extends bva {
    public boolean T;
    public final RectF U;
    public int V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public final HashMap c0;
    public final xe5 d0;

    public ee5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.d0 = xe5Var;
        this.T = false;
        this.U = new RectF();
        this.c0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xe5 xe5Var = this.d0;
        gc5 gc5Var = xe5Var.k1;
        pc5 pc5Var = xe5Var.a4;
        ge5 ge5Var = xe5Var.F1;
        tc5 tc5Var = xe5Var.P3;
        if (xe5Var.g4) {
            if (view == ge5Var) {
                int childCount = ge5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ge5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == tc5Var || view == gc5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (xe5.r5 || tc5Var.c != 1.0f || (view != xe5Var.D1 && view != xe5Var.V1 && view != xe5Var.C1 && view != xe5Var.T2 && view != xe5Var.q3)) {
            if (xe5Var.r4 && view == tc5Var) {
                canvas.save();
                canvas.translate(pc5Var.getX() + tc5Var.getX(), pc5Var.getY() + tc5Var.getY());
                pc5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != xe5Var.o4 && view != xe5Var.T3 && view != xe5Var.I4 && (!xe5Var.Z3 || !xe5Var.V3 || (view != ge5Var && view != gc5Var && view != xe5Var.R1 && view != xe5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = am.M(74.0f);
        xe5 xe5Var = this.d0;
        ImageReceiver imageReceiver = xe5Var.O1;
        Drawable drawable = xe5Var.U1;
        tc5 tc5Var = xe5Var.P3;
        float f2 = xe5Var.o2 - M2;
        int M3 = am.M(15.0f) + getMeasuredHeight();
        int i = xe5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - xe5Var.r0) / ((M2 - xe5Var.r0) - am.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        xe5Var.J1();
        if (tc5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                jwb.s0.setColor(xe5Var.K3);
                float M4 = xe5Var.r0 + paddingTop + am.M(24.0f);
                RectF rectF = this.U;
                rectF.set(xe5Var.s0, xe5Var.r0 + paddingTop, getMeasuredWidth() - xe5Var.s0, M4);
                canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
            }
            jwb.s0.setColor(Color.argb((int) (xe5Var.D1.getAlpha() * 255.0f), (int) (Color.red(xe5Var.K3) * 0.8f), (int) (Color.green(xe5Var.K3) * 0.8f), (int) (Color.blue(xe5Var.K3) * 0.8f)));
            canvas.drawRect(xe5Var.s0, 0.0f, getMeasuredWidth() - xe5Var.s0, (int) (xe5Var.f0 * 1.0f), jwb.s0);
            pd5 pd5Var = xe5Var.p2;
            if (pd5Var != null) {
                jwb.s0.setColor(pd5Var.getBackgroundColor());
                canvas.drawRect(xe5Var.s0, 0.0f, getMeasuredWidth() - xe5Var.s0, (int) (xe5Var.f0 * 1.0f), jwb.s0);
            }
        }
        if (tc5Var.c != 0.0f) {
            jwb.s0.setColor(vo2.o(jwb.x0(null, jwb.Vg, false), (int) (tc5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jwb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - am.M(30.0f), (getMeasuredHeight() / 2.0f) - am.M(30.0f), am.M(60.0f), am.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xe5 xe5Var = this.d0;
        xc5 xc5Var = xe5Var.o4;
        if (xe5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = xe5Var.T3.getX();
            float y2 = xe5Var.T3.getY();
            float x3 = xe5Var.T3.getX() + xe5Var.T3.getMeasuredWidth();
            float y3 = xe5Var.T3.getY() + xe5Var.T3.getMeasuredHeight();
            RectF rectF = this.U;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xc5Var.getX(), xc5Var.getY(), xc5Var.getX() + xc5Var.getMeasuredWidth(), xc5Var.getY() + xc5Var.getMeasuredWidth() + xe5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                xe5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && xe5Var.o2 != 0.0f && motionEvent.getY() < xe5Var.o2 - am.M(37.0f) && xe5Var.D1.getAlpha() == 0.0f && !xe5Var.U3 && xe5Var.p2 == null && !xe5Var.P3.b) {
            xe5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        xe5 xe5Var = this.d0;
        if (xe5Var.I4 != null && i == 4) {
            xe5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        xe5 xe5Var = this.d0;
        View view = xe5Var.w4;
        View view2 = xe5Var.v4;
        gc5 gc5Var = xe5Var.k1;
        tc5 tc5Var = xe5Var.P3;
        ge5 ge5Var = xe5Var.F1;
        if (xe5.r5 && this.a0 != xe5Var.u4 && this.b0) {
            f = ge5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.a0 = xe5Var.u4;
        tc5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        tc5Var.s = false;
        xe5Var.A1();
        this.b0 = true;
        if (z2 && ge5Var.getLeft() != f) {
            float left = f - ge5Var.getLeft();
            ge5Var.setTranslationX(left);
            gc5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = ge5Var.animate().translationX(0.0f).setDuration(350L);
            r63 r63Var = r63.f;
            duration.setInterpolator(r63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
            gc5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(r63Var).start();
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
        xe5 xe5Var = this.d0;
        fd5 fd5Var = xe5Var.v1;
        mc5 mc5Var = xe5Var.C1;
        LinearLayout linearLayout = xe5Var.q3;
        rd5 rd5Var = xe5Var.D1;
        fh5 fh5Var = xe5Var.c4;
        df5 df5Var = xe5Var.d4;
        ch4 ch4Var = xe5Var.N1;
        suc sucVar = xe5Var.r1;
        kua kuaVar = xe5Var.J1;
        View view = xe5Var.V1;
        View view2 = xe5Var.w4;
        View view3 = xe5Var.v4;
        ArrayList arrayList = xe5Var.N3;
        kua kuaVar2 = xe5Var.L1;
        dd5 dd5Var = xe5Var.w1;
        ArrayList arrayList2 = xe5Var.O3;
        ye9 ye9Var = xe5Var.b4;
        tc5 tc5Var = xe5Var.P3;
        ge5 ge5Var = xe5Var.F1;
        pc5 pc5Var = xe5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.T = true;
        if (View.MeasureSpec.getSize(i) > size && !am.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = xe5Var.X1;
        if (launchActivity != null && am.I1(launchActivity)) {
            z = xe5.q5;
        }
        View.MeasureSpec.getSize(i);
        tc5Var.getClass();
        if (am.R1() && View.MeasureSpec.getSize(i) > size && !xe5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (xe5.q5 != z) {
            xe5.q5 = z;
            if (sucVar.getMeasuredWidth() == 0) {
                int i14 = sucVar.getLayoutParams().width;
            }
            xe5Var.V = false;
            if (xe5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            ch4Var.x1(i12);
            ge5Var.c0();
            pc5Var.c0();
            this.W = true;
            TextView textView = xe5Var.H1;
            if (textView != null) {
                if (!xe5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (xe5.r5 != z2) {
            xe5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ye9Var.setVisibility(i11);
            ge5Var.c0();
            pc5Var.c0();
            z3 = true;
            this.W = true;
        } else {
            z3 = true;
        }
        if (this.W) {
            xe5Var.y0(z3);
            xe5Var.E1.f();
            df5Var.G(ye9Var, false);
            if (xe5.r5) {
                fh5Var.I(ye9Var, false);
            }
            if (xe5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ye9Var.setVisibility(i7);
            if (xe5.r5 && !tc5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            fh5Var.H(ye9Var, z4, true);
            boolean z7 = xe5.r5;
            if (z7 && !tc5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            xe5Var.B4 = z5;
            if (!z7 && tc5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            df5Var.F(pc5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pc5Var.setVisibility(i8);
            if (!xe5.r5 && tc5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            ge5Var.setVisibility(i9);
            if (xe5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            ch4Var.x1(i10);
            xe5Var.G1(false, false);
            ge5Var.c0();
            pc5Var.c0();
            am.Y3(ge5Var);
            this.W = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            tc5Var.setIsTablet(xe5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((yf5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (xe5Var.d1()) {
            M = am.M(72.0f);
        } else {
            M = am.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tc5Var.getLayoutParams();
        if (xe5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xe5Var.Y1[i17].getLayoutParams();
            if (xe5.r5) {
                layoutParams2.rightMargin = am.M(328.0f);
            } else {
                layoutParams2.rightMargin = am.M(8.0f);
            }
        }
        if (ye9Var != null) {
            ((FrameLayout.LayoutParams) ye9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (dd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dd5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (xe5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = am.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ge5Var.getLayoutParams();
        if (xe5.r5) {
            if (xe5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = am.M(320.0f);
            int M4 = am.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = am.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (xe5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = am.M(14.0f);
                layoutParams3.rightMargin = am.M(90.0f);
                layoutParams3.leftMargin = am.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = am.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = am.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = am.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (xe5.q5 && !xe5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (xe5.r5) {
                if (xe5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = am.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (xe5.r5) {
                if (xe5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = am.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (xe5.q5) {
            pc5Var.setPadding(0, am.M(9.0f), 0, am.M(9.0f));
        } else {
            pc5Var.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) xe5Var.k1.getLayoutParams();
        if (xe5.r5) {
            layoutParams6.width = am.M(320.0f);
            layoutParams6.height = am.M(120.0f);
            if (xe5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (xe5.q5) {
            layoutParams6.width = am.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = am.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (xe5.q5 && !xe5.r5) {
            ((FrameLayout.LayoutParams) rd5Var.getLayoutParams()).rightMargin = am.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = am.M(f2);
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = am.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = am.M(f2);
        } else {
            ((FrameLayout.LayoutParams) rd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pc5Var.getLayoutParams();
        if (xe5.q5) {
            if (!((pa6) pc5Var.getLayoutManager()).o) {
                ((pa6) pc5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = am.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = am.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((pa6) pc5Var.getLayoutManager()).o) {
                ((pa6) pc5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = am.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = am.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fd5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fd5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (dd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dd5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(am.M(259.0f), (i16 / 5) * 3);
        if (xe5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = xz6.e(8.0f, i16 - max, 0);
        }
        if (ge5Var.getPaddingTop() != e || ge5Var.getPaddingBottom() != M2) {
            ge5Var.setPadding(i5, e, i5, M2);
        }
        if (kuaVar2 != null) {
            int M6 = ((am.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) kuaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - am.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) kuaVar2.getLayoutParams();
            layoutParams10.topMargin = am.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) xe5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (am.M(20.0f) + layoutParams10.topMargin <= size - am.M(231.0f)) {
                    kuaVar.setVisibility(0);
                    kuaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            kuaVar.setVisibility(4);
            kuaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - am.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((yf5) arrayList.get(i19)).g(tc5Var.b, true);
        }
        this.T = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.V) {
            this.V = measuredHeight;
            xe5Var.O0(false);
        }
        xe5Var.f4.f = getMeasuredWidth();
        xe5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.J1();
    }
}
