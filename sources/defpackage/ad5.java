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
public final class ad5 extends cqa {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final rd5 h0;

    public ad5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = rd5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rd5 rd5Var = this.h0;
        zb5 zb5Var = rd5Var.n1;
        pv pvVar = rd5Var.d4;
        mx mxVar = rd5Var.I1;
        dc5 dc5Var = rd5Var.S3;
        if (rd5Var.j4) {
            if (view == mxVar) {
                int childCount = mxVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = mxVar.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == dc5Var || view == zb5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (rd5.u5 || dc5Var.c != 1.0f || (view != rd5Var.G1 && view != rd5Var.Y1 && view != rd5Var.F1 && view != rd5Var.W2 && view != rd5Var.t3)) {
            if (rd5Var.u4 && view == dc5Var) {
                canvas.save();
                canvas.translate(pvVar.getX() + dc5Var.getX(), pvVar.getY() + dc5Var.getY());
                pvVar.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != rd5Var.r4 && view != rd5Var.W3 && view != rd5Var.L4 && (!rd5Var.c4 || !rd5Var.Y3 || (view != mxVar && view != zb5Var && view != rd5Var.U1 && view != rd5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = pm.M(74.0f);
        rd5 rd5Var = this.h0;
        ImageReceiver imageReceiver = rd5Var.R1;
        Drawable drawable = rd5Var.X1;
        dc5 dc5Var = rd5Var.S3;
        float f2 = rd5Var.r2 - M2;
        int M3 = pm.M(15.0f) + getMeasuredHeight();
        int i = rd5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - rd5Var.u0) / ((M2 - rd5Var.u0) - pm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        rd5Var.K1();
        if (dc5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                ave.q0.setColor(rd5Var.N3);
                float M4 = rd5Var.u0 + paddingTop + pm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(rd5Var.v0, rd5Var.u0 + paddingTop, getMeasuredWidth() - rd5Var.v0, M4);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
            }
            ave.q0.setColor(Color.argb((int) (rd5Var.G1.getAlpha() * 255.0f), (int) (Color.red(rd5Var.N3) * 0.8f), (int) (Color.green(rd5Var.N3) * 0.8f), (int) (Color.blue(rd5Var.N3) * 0.8f)));
            canvas.drawRect(rd5Var.v0, 0.0f, getMeasuredWidth() - rd5Var.v0, (int) (rd5Var.i0 * 1.0f), ave.q0);
            qc5 qc5Var = rd5Var.s2;
            if (qc5Var != null) {
                ave.q0.setColor(qc5Var.getBackgroundColor());
                canvas.drawRect(rd5Var.v0, 0.0f, getMeasuredWidth() - rd5Var.v0, (int) (rd5Var.i0 * 1.0f), ave.q0);
            }
        }
        if (dc5Var.c != 0.0f) {
            ave.q0.setColor(en2.p(ave.v0(null, ave.Pg, false), (int) (dc5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ave.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - pm.M(30.0f), (getMeasuredHeight() / 2.0f) - pm.M(30.0f), pm.M(60.0f), pm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        rd5 rd5Var = this.h0;
        hc5 hc5Var = rd5Var.r4;
        if (rd5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = rd5Var.W3.getX();
            float y2 = rd5Var.W3.getY();
            float x3 = rd5Var.W3.getX() + rd5Var.W3.getMeasuredWidth();
            float y3 = rd5Var.W3.getY() + rd5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(hc5Var.getX(), hc5Var.getY(), hc5Var.getX() + hc5Var.getMeasuredWidth(), hc5Var.getY() + hc5Var.getMeasuredWidth() + rd5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                rd5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && rd5Var.r2 != 0.0f && motionEvent.getY() < rd5Var.r2 - pm.M(37.0f) && rd5Var.G1.getAlpha() == 0.0f && !rd5Var.X3 && rd5Var.s2 == null && !rd5Var.S3.b) {
            rd5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        rd5 rd5Var = this.h0;
        if (rd5Var.L4 != null && i == 4) {
            rd5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        rd5 rd5Var = this.h0;
        View view = rd5Var.z4;
        View view2 = rd5Var.y4;
        zb5 zb5Var = rd5Var.n1;
        dc5 dc5Var = rd5Var.S3;
        mx mxVar = rd5Var.I1;
        if (rd5.u5 && this.e0 != rd5Var.x4 && this.f0) {
            f = mxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = rd5Var.x4;
        dc5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        dc5Var.s = false;
        rd5Var.B1();
        this.f0 = true;
        if (z2 && mxVar.getLeft() != f) {
            float left = f - mxVar.getLeft();
            mxVar.setTranslationX(left);
            zb5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = mxVar.animate().translationX(0.0f).setDuration(350L);
            t43 t43Var = t43.f;
            duration.setInterpolator(t43Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
            zb5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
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
        int f3;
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
        rd5 rd5Var = this.h0;
        kc5 kc5Var = rd5Var.y1;
        b72 b72Var = rd5Var.F1;
        LinearLayout linearLayout = rd5Var.t3;
        pz0 pz0Var = rd5Var.G1;
        of5 of5Var = rd5Var.f4;
        wd5 wd5Var = rd5Var.g4;
        ig4 ig4Var = rd5Var.Q1;
        kvf kvfVar = rd5Var.u1;
        kpa kpaVar = rd5Var.M1;
        View view = rd5Var.Y1;
        View view2 = rd5Var.z4;
        View view3 = rd5Var.y4;
        ArrayList arrayList = rd5Var.Q3;
        kpa kpaVar2 = rd5Var.O1;
        jc5 jc5Var = rd5Var.z1;
        ArrayList arrayList2 = rd5Var.R3;
        rb9 rb9Var = rd5Var.e4;
        dc5 dc5Var = rd5Var.S3;
        mx mxVar = rd5Var.I1;
        pv pvVar = rd5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !pm.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = rd5Var.a2;
        if (launchActivity != null && pm.J1(launchActivity)) {
            z = rd5.t5;
        }
        View.MeasureSpec.getSize(i);
        dc5Var.getClass();
        if (pm.S1() && View.MeasureSpec.getSize(i) > size && !rd5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (rd5.t5 != z) {
            rd5.t5 = z;
            if (kvfVar.getMeasuredWidth() == 0) {
                int i14 = kvfVar.getLayoutParams().width;
            }
            rd5Var.Y = false;
            if (rd5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            ig4Var.x1(i12);
            mxVar.e0();
            pvVar.e0();
            this.d0 = true;
            TextView textView = rd5Var.K1;
            if (textView != null) {
                if (!rd5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (rd5.u5 != z2) {
            rd5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            rb9Var.setVisibility(i11);
            mxVar.e0();
            pvVar.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            rd5Var.y0(z3);
            rd5Var.H1.f();
            wd5Var.G(rb9Var, false);
            if (rd5.u5) {
                of5Var.I(rb9Var, false);
            }
            if (rd5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            rb9Var.setVisibility(i7);
            if (rd5.u5 && !dc5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            of5Var.H(rb9Var, z4, true);
            boolean z7 = rd5.u5;
            if (z7 && !dc5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            rd5Var.E4 = z5;
            if (!z7 && dc5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            wd5Var.F(pvVar, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pvVar.setVisibility(i8);
            if (!rd5.u5 && dc5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            mxVar.setVisibility(i9);
            if (rd5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            ig4Var.x1(i10);
            rd5Var.H1(false, false);
            mxVar.e0();
            pvVar.e0();
            pm.a4(mxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            dc5Var.setIsTablet(rd5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((qe5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (rd5Var.e1()) {
            M = pm.M(72.0f);
        } else {
            M = pm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dc5Var.getLayoutParams();
        if (rd5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rd5Var.b2[i17].getLayoutParams();
            if (rd5.u5) {
                layoutParams2.rightMargin = pm.M(328.0f);
            } else {
                layoutParams2.rightMargin = pm.M(8.0f);
            }
        }
        if (rb9Var != null) {
            ((FrameLayout.LayoutParams) rb9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (jc5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jc5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (rd5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = pm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mxVar.getLayoutParams();
        if (rd5.u5) {
            if (rd5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = pm.M(320.0f);
            int M4 = pm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = pm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (rd5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = pm.M(14.0f);
                layoutParams3.rightMargin = pm.M(90.0f);
                layoutParams3.leftMargin = pm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = pm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = pm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = pm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (rd5.t5 && !rd5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (rd5.u5) {
                if (rd5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = pm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (rd5.u5) {
                if (rd5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = pm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (rd5.t5) {
            pvVar.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
        } else {
            pvVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) rd5Var.n1.getLayoutParams();
        if (rd5.u5) {
            layoutParams6.width = pm.M(320.0f);
            layoutParams6.height = pm.M(120.0f);
            if (rd5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (rd5.t5) {
            layoutParams6.width = pm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (rd5.t5 && !rd5.u5) {
            ((FrameLayout.LayoutParams) pz0Var.getLayoutParams()).rightMargin = pm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pm.M(f2);
            ((FrameLayout.LayoutParams) b72Var.getLayoutParams()).rightMargin = pm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) pz0Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) b72Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pvVar.getLayoutParams();
        if (rd5.t5) {
            if (!((l86) pvVar.getLayoutManager()).o) {
                ((l86) pvVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((l86) pvVar.getLayoutManager()).o) {
                ((l86) pvVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        kc5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) kc5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (jc5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) jc5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pm.M(259.0f), (i16 / 5) * 3);
        if (rd5.u5) {
            f3 = 0;
            i5 = 0;
        } else {
            i5 = 0;
            f3 = zo6.f(8.0f, i16 - max, 0);
        }
        if (mxVar.getPaddingTop() != f3 || mxVar.getPaddingBottom() != M2) {
            mxVar.setPadding(i5, f3, i5, M2);
        }
        if (kpaVar2 != null) {
            int M6 = ((pm.M(60.0f) + (i16 - f3)) / 2) + f3;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) kpaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - pm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) kpaVar2.getLayoutParams();
            layoutParams10.topMargin = pm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) rd5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pm.M(20.0f) + layoutParams10.topMargin <= size - pm.M(231.0f)) {
                    kpaVar.setVisibility(0);
                    kpaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            kpaVar.setVisibility(4);
            kpaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - pm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((qe5) arrayList.get(i19)).g(dc5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            rd5Var.P0(false);
        }
        rd5Var.i4.f = getMeasuredWidth();
        rd5Var.K0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.h0.K1();
    }
}
