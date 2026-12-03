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
public final class lc5 extends psa {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final fd5 x0;

    public lc5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = fd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fd5 fd5Var = this.x0;
        na5 na5Var = fd5Var.k1;
        wa5 wa5Var = fd5Var.a4;
        nc5 nc5Var = fd5Var.F1;
        ab5 ab5Var = fd5Var.P3;
        if (fd5Var.g4) {
            if (view == nc5Var) {
                int childCount = nc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = nc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ab5Var || view == na5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (fd5.r5 || ab5Var.c != 1.0f || (view != fd5Var.D1 && view != fd5Var.V1 && view != fd5Var.C1 && view != fd5Var.T2 && view != fd5Var.q3)) {
            if (fd5Var.r4 && view == ab5Var) {
                canvas.save();
                canvas.translate(wa5Var.getX() + ab5Var.getX(), wa5Var.getY() + ab5Var.getY());
                wa5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != fd5Var.o4 && view != fd5Var.T3 && view != fd5Var.I4 && (!fd5Var.Z3 || !fd5Var.V3 || (view != nc5Var && view != na5Var && view != fd5Var.R1 && view != fd5Var.g3))) {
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
        int M2 = pl.M(74.0f);
        fd5 fd5Var = this.x0;
        ImageReceiver imageReceiver = fd5Var.O1;
        Drawable drawable = fd5Var.U1;
        ab5 ab5Var = fd5Var.P3;
        float f2 = fd5Var.o2 - M2;
        int M3 = pl.M(15.0f) + getMeasuredHeight();
        int i = fd5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - fd5Var.r0) / ((M2 - fd5Var.r0) - pl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        fd5Var.J1();
        if (ab5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                wtb.s0.setColor(fd5Var.K3);
                float M4 = fd5Var.r0 + paddingTop + pl.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(fd5Var.s0, fd5Var.r0 + paddingTop, getMeasuredWidth() - fd5Var.s0, M4);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, wtb.s0);
            }
            wtb.s0.setColor(Color.argb((int) (fd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(fd5Var.K3) * 0.8f), (int) (Color.green(fd5Var.K3) * 0.8f), (int) (Color.blue(fd5Var.K3) * 0.8f)));
            canvas.drawRect(fd5Var.s0, 0.0f, getMeasuredWidth() - fd5Var.s0, (int) (fd5Var.f0 * 1.0f), wtb.s0);
            wb5 wb5Var = fd5Var.p2;
            if (wb5Var != null) {
                wtb.s0.setColor(wb5Var.getBackgroundColor());
                canvas.drawRect(fd5Var.s0, 0.0f, getMeasuredWidth() - fd5Var.s0, (int) (fd5Var.f0 * 1.0f), wtb.s0);
            }
        }
        if (ab5Var.c != 0.0f) {
            wtb.s0.setColor(mo2.o(wtb.w0(null, wtb.Xg, false), (int) (ab5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), wtb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - pl.M(30.0f), (getMeasuredHeight() / 2.0f) - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        fd5 fd5Var = this.x0;
        eb5 eb5Var = fd5Var.o4;
        if (fd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = fd5Var.T3.getX();
            float y2 = fd5Var.T3.getY();
            float x3 = fd5Var.T3.getX() + fd5Var.T3.getMeasuredWidth();
            float y3 = fd5Var.T3.getY() + fd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(eb5Var.getX(), eb5Var.getY(), eb5Var.getX() + eb5Var.getMeasuredWidth(), eb5Var.getY() + eb5Var.getMeasuredWidth() + fd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                fd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && fd5Var.o2 != 0.0f && motionEvent.getY() < fd5Var.o2 - pl.M(37.0f) && fd5Var.D1.getAlpha() == 0.0f && !fd5Var.U3 && fd5Var.p2 == null && !fd5Var.P3.b) {
            fd5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        fd5 fd5Var = this.x0;
        if (fd5Var.I4 != null && i == 4) {
            fd5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        fd5 fd5Var = this.x0;
        View view = fd5Var.w4;
        View view2 = fd5Var.v4;
        na5 na5Var = fd5Var.k1;
        ab5 ab5Var = fd5Var.P3;
        nc5 nc5Var = fd5Var.F1;
        if (fd5.r5 && this.u0 != fd5Var.u4 && this.v0) {
            f = nc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = fd5Var.u4;
        ab5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ab5Var.s = false;
        fd5Var.A1();
        this.v0 = true;
        if (z2 && nc5Var.getLeft() != f) {
            float left = f - nc5Var.getLeft();
            nc5Var.setTranslationX(left);
            na5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = nc5Var.animate().translationX(0.0f).setDuration(350L);
            k63 k63Var = k63.f;
            duration.setInterpolator(k63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
            na5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(k63Var).start();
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
        fd5 fd5Var = this.x0;
        mb5 mb5Var = fd5Var.v1;
        ta5 ta5Var = fd5Var.C1;
        LinearLayout linearLayout = fd5Var.q3;
        yb5 yb5Var = fd5Var.D1;
        of5 of5Var = fd5Var.c4;
        ld5 ld5Var = fd5Var.d4;
        lg4 lg4Var = fd5Var.N1;
        nsc nscVar = fd5Var.r1;
        ura uraVar = fd5Var.J1;
        View view = fd5Var.V1;
        View view2 = fd5Var.w4;
        View view3 = fd5Var.v4;
        ArrayList arrayList = fd5Var.N3;
        ura uraVar2 = fd5Var.L1;
        kb5 kb5Var = fd5Var.w1;
        ArrayList arrayList2 = fd5Var.O3;
        mc9 mc9Var = fd5Var.b4;
        ab5 ab5Var = fd5Var.P3;
        nc5 nc5Var = fd5Var.F1;
        wa5 wa5Var = fd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        if (View.MeasureSpec.getSize(i) > size && !pl.Q1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = fd5Var.X1;
        if (launchActivity != null && pl.H1(launchActivity)) {
            z = fd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ab5Var.getClass();
        if (pl.Q1() && View.MeasureSpec.getSize(i) > size && !fd5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fd5.q5 != z) {
            fd5.q5 = z;
            if (nscVar.getMeasuredWidth() == 0) {
                int i14 = nscVar.getLayoutParams().width;
            }
            fd5Var.V = false;
            if (fd5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            lg4Var.x1(i12);
            nc5Var.c0();
            wa5Var.c0();
            this.t0 = true;
            TextView textView = fd5Var.H1;
            if (textView != null) {
                if (!fd5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (fd5.r5 != z2) {
            fd5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            mc9Var.setVisibility(i11);
            nc5Var.c0();
            wa5Var.c0();
            z3 = true;
            this.t0 = true;
        } else {
            z3 = true;
        }
        if (this.t0) {
            fd5Var.y0(z3);
            fd5Var.E1.f();
            ld5Var.G(mc9Var, false);
            if (fd5.r5) {
                of5Var.I(mc9Var, false);
            }
            if (fd5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            mc9Var.setVisibility(i7);
            if (fd5.r5 && !ab5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            of5Var.H(mc9Var, z4, true);
            boolean z7 = fd5.r5;
            if (z7 && !ab5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            fd5Var.B4 = z5;
            if (!z7 && ab5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            ld5Var.F(wa5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            wa5Var.setVisibility(i8);
            if (!fd5.r5 && ab5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            nc5Var.setVisibility(i9);
            if (fd5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            lg4Var.x1(i10);
            fd5Var.G1(false, false);
            nc5Var.c0();
            wa5Var.c0();
            pl.X3(nc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ab5Var.setIsTablet(fd5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((ge5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (fd5Var.d1()) {
            M = pl.M(72.0f);
        } else {
            M = pl.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ab5Var.getLayoutParams();
        if (fd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fd5Var.Y1[i17].getLayoutParams();
            if (fd5.r5) {
                layoutParams2.rightMargin = pl.M(328.0f);
            } else {
                layoutParams2.rightMargin = pl.M(8.0f);
            }
        }
        if (mc9Var != null) {
            ((FrameLayout.LayoutParams) mc9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (kb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) kb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (fd5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = pl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) nc5Var.getLayoutParams();
        if (fd5.r5) {
            if (fd5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = pl.M(320.0f);
            int M4 = pl.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = pl.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (fd5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = pl.M(14.0f);
                layoutParams3.rightMargin = pl.M(90.0f);
                layoutParams3.leftMargin = pl.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = pl.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = pl.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = pl.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (fd5.q5 && !fd5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (fd5.r5) {
                if (fd5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = pl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (fd5.r5) {
                if (fd5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = pl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (fd5.q5) {
            wa5Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        } else {
            wa5Var.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) fd5Var.k1.getLayoutParams();
        if (fd5.r5) {
            layoutParams6.width = pl.M(320.0f);
            layoutParams6.height = pl.M(120.0f);
            if (fd5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (fd5.q5) {
            layoutParams6.width = pl.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (fd5.q5 && !fd5.r5) {
            ((FrameLayout.LayoutParams) yb5Var.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) ta5Var.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pl.M(f2);
        } else {
            ((FrameLayout.LayoutParams) yb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ta5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) wa5Var.getLayoutParams();
        if (fd5.q5) {
            if (!((w86) wa5Var.getLayoutManager()).o) {
                ((w86) wa5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((w86) wa5Var.getLayoutManager()).o) {
                ((w86) wa5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        mb5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) mb5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (kb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) kb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pl.M(259.0f), (i16 / 5) * 3);
        if (fd5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = x07.e(8.0f, i16 - max, 0);
        }
        if (nc5Var.getPaddingTop() != e || nc5Var.getPaddingBottom() != M2) {
            nc5Var.setPadding(i5, e, i5, M2);
        }
        if (uraVar2 != null) {
            int M6 = ((pl.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) uraVar.getLayoutParams();
            layoutParams9.topMargin = M6 - pl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) uraVar2.getLayoutParams();
            layoutParams10.topMargin = pl.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) fd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pl.M(20.0f) + layoutParams10.topMargin <= size - pl.M(231.0f)) {
                    uraVar.setVisibility(0);
                    uraVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            uraVar.setVisibility(4);
            uraVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - pl.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((ge5) arrayList.get(i19)).g(ab5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            fd5Var.O0(false);
        }
        fd5Var.f4.f = getMeasuredWidth();
        fd5Var.J0();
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
