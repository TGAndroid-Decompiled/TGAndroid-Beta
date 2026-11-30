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
public final class sa5 extends rqa {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final lb5 t0;

    public sa5(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = lb5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lb5 lb5Var = this.t0;
        u85 u85Var = lb5Var.o1;
        d95 d95Var = lb5Var.e4;
        ua5 ua5Var = lb5Var.J1;
        h95 h95Var = lb5Var.T3;
        if (lb5Var.k4) {
            if (view == ua5Var) {
                int childCount = ua5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ua5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == h95Var || view == u85Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (lb5.v5 || h95Var.c != 1.0f || (view != lb5Var.H1 && view != lb5Var.Z1 && view != lb5Var.G1 && view != lb5Var.X2 && view != lb5Var.u3)) {
            if (lb5Var.v4 && view == h95Var) {
                canvas.save();
                canvas.translate(d95Var.getX() + h95Var.getX(), d95Var.getY() + h95Var.getY());
                d95Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != lb5Var.s4 && view != lb5Var.X3 && view != lb5Var.M4 && (!lb5Var.d4 || !lb5Var.Z3 || (view != ua5Var && view != u85Var && view != lb5Var.V1 && view != lb5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.S1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.S1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = hl.M(74.0f);
        lb5 lb5Var = this.t0;
        ImageReceiver imageReceiver = lb5Var.S1;
        Drawable drawable = lb5Var.Y1;
        h95 h95Var = lb5Var.T3;
        float f2 = lb5Var.s2 - M2;
        int M3 = hl.M(15.0f) + getMeasuredHeight();
        int i = lb5Var.t0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - lb5Var.t0) / ((M2 - lb5Var.t0) - hl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        lb5Var.P1();
        if (h95Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                xrb.s0.setColor(lb5Var.O3);
                float M4 = lb5Var.t0 + paddingTop + hl.M(24.0f);
                RectF rectF = this.n0;
                rectF.set(lb5Var.u0, lb5Var.t0 + paddingTop, getMeasuredWidth() - lb5Var.u0, M4);
                canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
            }
            xrb.s0.setColor(Color.argb((int) (lb5Var.H1.getAlpha() * 255.0f), (int) (Color.red(lb5Var.O3) * 0.8f), (int) (Color.green(lb5Var.O3) * 0.8f), (int) (Color.blue(lb5Var.O3) * 0.8f)));
            canvas.drawRect(lb5Var.u0, 0.0f, getMeasuredWidth() - lb5Var.u0, (int) (lb5Var.h0 * 1.0f), xrb.s0);
            da5 da5Var = lb5Var.t2;
            if (da5Var != null) {
                xrb.s0.setColor(da5Var.getBackgroundColor());
                canvas.drawRect(lb5Var.u0, 0.0f, getMeasuredWidth() - lb5Var.u0, (int) (lb5Var.h0 * 1.0f), xrb.s0);
            }
        }
        if (h95Var.c != 0.0f) {
            xrb.s0.setColor(fn2.o(xrb.w0(null, xrb.Xg, false), (int) (h95Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xrb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - hl.M(30.0f), (getMeasuredHeight() / 2.0f) - hl.M(30.0f), hl.M(60.0f), hl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        lb5 lb5Var = this.t0;
        l95 l95Var = lb5Var.s4;
        if (lb5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = lb5Var.X3.getX();
            float y2 = lb5Var.X3.getY();
            float x3 = lb5Var.X3.getX() + lb5Var.X3.getMeasuredWidth();
            float y3 = lb5Var.X3.getY() + lb5Var.X3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(l95Var.getX(), l95Var.getY(), l95Var.getX() + l95Var.getMeasuredWidth(), l95Var.getY() + l95Var.getMeasuredWidth() + lb5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                lb5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && lb5Var.s2 != 0.0f && motionEvent.getY() < lb5Var.s2 - hl.M(37.0f) && lb5Var.H1.getAlpha() == 0.0f && !lb5Var.Y3 && lb5Var.t2 == null && !lb5Var.T3.b) {
            lb5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        lb5 lb5Var = this.t0;
        if (lb5Var.M4 != null && i == 4) {
            lb5Var.U0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        lb5 lb5Var = this.t0;
        View view = lb5Var.A4;
        View view2 = lb5Var.z4;
        u85 u85Var = lb5Var.o1;
        h95 h95Var = lb5Var.T3;
        ua5 ua5Var = lb5Var.J1;
        if (lb5.v5 && this.q0 != lb5Var.y4 && this.r0) {
            f = ua5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = lb5Var.y4;
        h95Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        h95Var.s = false;
        lb5Var.G1();
        this.r0 = true;
        if (z2 && ua5Var.getLeft() != f) {
            float left = f - ua5Var.getLeft();
            ua5Var.setTranslationX(left);
            u85Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = ua5Var.animate().translationX(0.0f).setDuration(350L);
            v43 v43Var = v43.f;
            duration.setInterpolator(v43Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
            u85Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(v43Var).start();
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
        lb5 lb5Var = this.t0;
        t95 t95Var = lb5Var.z1;
        a95 a95Var = lb5Var.G1;
        LinearLayout linearLayout = lb5Var.u3;
        fa5 fa5Var = lb5Var.H1;
        ud5 ud5Var = lb5Var.g4;
        rb5 rb5Var = lb5Var.h4;
        ue4 ue4Var = lb5Var.R1;
        nqc nqcVar = lb5Var.v1;
        xpa xpaVar = lb5Var.N1;
        View view = lb5Var.Z1;
        View view2 = lb5Var.A4;
        View view3 = lb5Var.z4;
        ArrayList arrayList = lb5Var.R3;
        xpa xpaVar2 = lb5Var.P1;
        r95 r95Var = lb5Var.A1;
        ArrayList arrayList2 = lb5Var.S3;
        ra9 ra9Var = lb5Var.f4;
        h95 h95Var = lb5Var.T3;
        ua5 ua5Var = lb5Var.J1;
        d95 d95Var = lb5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        if (View.MeasureSpec.getSize(i) > size && !hl.P1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = lb5Var.b2;
        if (launchActivity != null && hl.G1(launchActivity)) {
            z = lb5.u5;
        }
        View.MeasureSpec.getSize(i);
        h95Var.getClass();
        if (hl.P1() && View.MeasureSpec.getSize(i) > size && !lb5Var.j1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (lb5.u5 != z) {
            lb5.u5 = z;
            if (nqcVar.getMeasuredWidth() == 0) {
                int i14 = nqcVar.getLayoutParams().width;
            }
            lb5Var.W = false;
            if (lb5.u5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            ue4Var.x1(i12);
            ua5Var.c0();
            d95Var.c0();
            this.p0 = true;
            TextView textView = lb5Var.L1;
            if (textView != null) {
                if (!lb5.u5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (lb5.v5 != z2) {
            lb5.v5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ra9Var.setVisibility(i11);
            ua5Var.c0();
            d95Var.c0();
            z3 = true;
            this.p0 = true;
        } else {
            z3 = true;
        }
        if (this.p0) {
            lb5Var.E0(z3);
            lb5Var.I1.f();
            rb5Var.G(ra9Var, false);
            if (lb5.v5) {
                ud5Var.I(ra9Var, false);
            }
            if (lb5.v5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ra9Var.setVisibility(i7);
            if (lb5.v5 && !h95Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            ud5Var.H(ra9Var, z4, true);
            boolean z7 = lb5.v5;
            if (z7 && !h95Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            lb5Var.F4 = z5;
            if (!z7 && h95Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            rb5Var.F(d95Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            d95Var.setVisibility(i8);
            if (!lb5.v5 && h95Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            ua5Var.setVisibility(i9);
            if (lb5.u5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            ue4Var.x1(i10);
            lb5Var.M1(false, false);
            ua5Var.c0();
            d95Var.c0();
            hl.W3(ua5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            h95Var.setIsTablet(lb5.v5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((mc5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (lb5Var.j1()) {
            M = hl.M(72.0f);
        } else {
            M = hl.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h95Var.getLayoutParams();
        if (lb5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lb5Var.c2[i17].getLayoutParams();
            if (lb5.v5) {
                layoutParams2.rightMargin = hl.M(328.0f);
            } else {
                layoutParams2.rightMargin = hl.M(8.0f);
            }
        }
        if (ra9Var != null) {
            ((FrameLayout.LayoutParams) ra9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (r95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) r95Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (lb5Var.j1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = hl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ua5Var.getLayoutParams();
        if (lb5.v5) {
            if (lb5Var.y4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = hl.M(320.0f);
            int M4 = hl.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = hl.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (lb5.u5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = hl.M(14.0f);
                layoutParams3.rightMargin = hl.M(90.0f);
                layoutParams3.leftMargin = hl.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = hl.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = hl.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = hl.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (lb5.u5 && !lb5.v5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (lb5.v5) {
                if (lb5Var.y4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = hl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (lb5.v5) {
                if (lb5Var.y4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = hl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (lb5.u5) {
            d95Var.setPadding(0, hl.M(9.0f), 0, hl.M(9.0f));
        } else {
            d95Var.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) lb5Var.o1.getLayoutParams();
        if (lb5.v5) {
            layoutParams6.width = hl.M(320.0f);
            layoutParams6.height = hl.M(120.0f);
            if (lb5Var.y4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (lb5.u5) {
            layoutParams6.width = hl.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = hl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (lb5.u5 && !lb5.v5) {
            ((FrameLayout.LayoutParams) fa5Var.getLayoutParams()).rightMargin = hl.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = hl.M(f2);
            ((FrameLayout.LayoutParams) a95Var.getLayoutParams()).rightMargin = hl.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = hl.M(f2);
        } else {
            ((FrameLayout.LayoutParams) fa5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) a95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) d95Var.getLayoutParams();
        if (lb5.u5) {
            if (!((e76) d95Var.getLayoutManager()).o) {
                ((e76) d95Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = hl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = hl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((e76) d95Var.getLayoutManager()).o) {
                ((e76) d95Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = hl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = hl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        t95Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) t95Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (r95Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) r95Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(hl.M(259.0f), (i16 / 5) * 3);
        if (lb5.v5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = uv6.e(8.0f, i16 - max, 0);
        }
        if (ua5Var.getPaddingTop() != e || ua5Var.getPaddingBottom() != M2) {
            ua5Var.setPadding(i5, e, i5, M2);
        }
        if (xpaVar2 != null) {
            int M6 = ((hl.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) xpaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - hl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) xpaVar2.getLayoutParams();
            layoutParams10.topMargin = hl.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) lb5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (hl.M(20.0f) + layoutParams10.topMargin <= size - hl.M(231.0f)) {
                    xpaVar.setVisibility(0);
                    xpaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            xpaVar.setVisibility(4);
            xpaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - hl.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((mc5) arrayList.get(i19)).g(h95Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            lb5Var.U0(false);
        }
        lb5Var.j4.f = getMeasuredWidth();
        lb5Var.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.t0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.t0.P1();
    }
}
