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
public final class vf5 extends zua {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final mg5 h0;

    public vf5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = mg5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mg5 mg5Var = this.h0;
        re5 re5Var = mg5Var.n1;
        ov ovVar = mg5Var.d4;
        qx qxVar = mg5Var.I1;
        we5 we5Var = mg5Var.S3;
        if (mg5Var.j4) {
            if (view == qxVar) {
                int childCount = qxVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = qxVar.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == we5Var || view == re5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (mg5.u5 || we5Var.c != 1.0f || (view != mg5Var.G1 && view != mg5Var.Y1 && view != mg5Var.F1 && view != mg5Var.W2 && view != mg5Var.t3)) {
            if (mg5Var.u4 && view == we5Var) {
                canvas.save();
                canvas.translate(ovVar.getX() + we5Var.getX(), ovVar.getY() + we5Var.getY());
                ovVar.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != mg5Var.r4 && view != mg5Var.W3 && view != mg5Var.L4 && (!mg5Var.c4 || !mg5Var.Y3 || (view != qxVar && view != re5Var && view != mg5Var.U1 && view != mg5Var.j3))) {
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
        int M2 = nm.M(74.0f);
        mg5 mg5Var = this.h0;
        ImageReceiver imageReceiver = mg5Var.R1;
        Drawable drawable = mg5Var.X1;
        we5 we5Var = mg5Var.S3;
        float f2 = mg5Var.r2 - M2;
        int M3 = nm.M(15.0f) + getMeasuredHeight();
        int i = mg5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - mg5Var.u0) / ((M2 - mg5Var.u0) - nm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        mg5Var.K1();
        if (we5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                aje.q0.setColor(mg5Var.N3);
                float M4 = mg5Var.u0 + paddingTop + nm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(mg5Var.v0, mg5Var.u0 + paddingTop, getMeasuredWidth() - mg5Var.v0, M4);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
            }
            aje.q0.setColor(Color.argb((int) (mg5Var.G1.getAlpha() * 255.0f), (int) (Color.red(mg5Var.N3) * 0.8f), (int) (Color.green(mg5Var.N3) * 0.8f), (int) (Color.blue(mg5Var.N3) * 0.8f)));
            canvas.drawRect(mg5Var.v0, 0.0f, getMeasuredWidth() - mg5Var.v0, (int) (mg5Var.i0 * 1.0f), aje.q0);
            jf5 jf5Var = mg5Var.s2;
            if (jf5Var != null) {
                aje.q0.setColor(jf5Var.getBackgroundColor());
                canvas.drawRect(mg5Var.v0, 0.0f, getMeasuredWidth() - mg5Var.v0, (int) (mg5Var.i0 * 1.0f), aje.q0);
            }
        }
        if (we5Var.c != 0.0f) {
            aje.q0.setColor(ro2.p(aje.v0(null, aje.Pg, false), (int) (we5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), aje.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - nm.M(30.0f), (getMeasuredHeight() / 2.0f) - nm.M(30.0f), nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mg5 mg5Var = this.h0;
        af5 af5Var = mg5Var.r4;
        if (mg5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = mg5Var.W3.getX();
            float y2 = mg5Var.W3.getY();
            float x3 = mg5Var.W3.getX() + mg5Var.W3.getMeasuredWidth();
            float y3 = mg5Var.W3.getY() + mg5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(af5Var.getX(), af5Var.getY(), af5Var.getX() + af5Var.getMeasuredWidth(), af5Var.getY() + af5Var.getMeasuredWidth() + mg5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                mg5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && mg5Var.r2 != 0.0f && motionEvent.getY() < mg5Var.r2 - nm.M(37.0f) && mg5Var.G1.getAlpha() == 0.0f && !mg5Var.X3 && mg5Var.s2 == null && !mg5Var.S3.b) {
            mg5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        mg5 mg5Var = this.h0;
        if (mg5Var.L4 != null && i == 4) {
            mg5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        mg5 mg5Var = this.h0;
        View view = mg5Var.z4;
        View view2 = mg5Var.y4;
        re5 re5Var = mg5Var.n1;
        we5 we5Var = mg5Var.S3;
        qx qxVar = mg5Var.I1;
        if (mg5.u5 && this.e0 != mg5Var.x4 && this.f0) {
            f = qxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = mg5Var.x4;
        we5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        we5Var.s = false;
        mg5Var.B1();
        this.f0 = true;
        if (z2 && qxVar.getLeft() != f) {
            float left = f - qxVar.getLeft();
            qxVar.setTranslationX(left);
            re5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = qxVar.animate().translationX(0.0f).setDuration(350L);
            h63 h63Var = h63.f;
            duration.setInterpolator(h63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
            re5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(h63Var).start();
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
        mg5 mg5Var = this.h0;
        df5 df5Var = mg5Var.y1;
        g82 g82Var = mg5Var.F1;
        LinearLayout linearLayout = mg5Var.t3;
        a01 a01Var = mg5Var.G1;
        li5 li5Var = mg5Var.f4;
        rg5 rg5Var = mg5Var.g4;
        li4 li4Var = mg5Var.Q1;
        mjf mjfVar = mg5Var.u1;
        hua huaVar = mg5Var.M1;
        View view = mg5Var.Y1;
        View view2 = mg5Var.z4;
        View view3 = mg5Var.y4;
        ArrayList arrayList = mg5Var.Q3;
        hua huaVar2 = mg5Var.O1;
        cf5 cf5Var = mg5Var.z1;
        ArrayList arrayList2 = mg5Var.R3;
        kf9 kf9Var = mg5Var.e4;
        we5 we5Var = mg5Var.S3;
        qx qxVar = mg5Var.I1;
        ov ovVar = mg5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !nm.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = mg5Var.a2;
        if (launchActivity != null && nm.J1(launchActivity)) {
            z = mg5.t5;
        }
        View.MeasureSpec.getSize(i);
        we5Var.getClass();
        if (nm.S1() && View.MeasureSpec.getSize(i) > size && !mg5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mg5.t5 != z) {
            mg5.t5 = z;
            if (mjfVar.getMeasuredWidth() == 0) {
                int i14 = mjfVar.getLayoutParams().width;
            }
            mg5Var.Y = false;
            if (mg5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            li4Var.x1(i12);
            qxVar.e0();
            ovVar.e0();
            this.d0 = true;
            TextView textView = mg5Var.K1;
            if (textView != null) {
                if (!mg5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (mg5.u5 != z2) {
            mg5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            kf9Var.setVisibility(i11);
            qxVar.e0();
            ovVar.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            mg5Var.z0(z3);
            mg5Var.H1.f();
            rg5Var.G(kf9Var, false);
            if (mg5.u5) {
                li5Var.I(kf9Var, false);
            }
            if (mg5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            kf9Var.setVisibility(i7);
            if (mg5.u5 && !we5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            li5Var.H(kf9Var, z4, true);
            boolean z7 = mg5.u5;
            if (z7 && !we5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            mg5Var.E4 = z5;
            if (!z7 && we5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            rg5Var.F(ovVar, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ovVar.setVisibility(i8);
            if (!mg5.u5 && we5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            qxVar.setVisibility(i9);
            if (mg5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            li4Var.x1(i10);
            mg5Var.H1(false, false);
            qxVar.e0();
            ovVar.e0();
            nm.a4(qxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            we5Var.setIsTablet(mg5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((lh5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (mg5Var.e1()) {
            M = nm.M(72.0f);
        } else {
            M = nm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) we5Var.getLayoutParams();
        if (mg5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mg5Var.b2[i17].getLayoutParams();
            if (mg5.u5) {
                layoutParams2.rightMargin = nm.M(328.0f);
            } else {
                layoutParams2.rightMargin = nm.M(8.0f);
            }
        }
        if (kf9Var != null) {
            ((FrameLayout.LayoutParams) kf9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (cf5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) cf5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (mg5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = nm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qxVar.getLayoutParams();
        if (mg5.u5) {
            if (mg5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = nm.M(320.0f);
            int M4 = nm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = nm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (mg5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = nm.M(14.0f);
                layoutParams3.rightMargin = nm.M(90.0f);
                layoutParams3.leftMargin = nm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = nm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = nm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = nm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (mg5.t5 && !mg5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (mg5.u5) {
                if (mg5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = nm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (mg5.u5) {
                if (mg5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = nm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (mg5.t5) {
            ovVar.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        } else {
            ovVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) mg5Var.n1.getLayoutParams();
        if (mg5.u5) {
            layoutParams6.width = nm.M(320.0f);
            layoutParams6.height = nm.M(120.0f);
            if (mg5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (mg5.t5) {
            layoutParams6.width = nm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (mg5.t5 && !mg5.u5) {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) g82Var.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = nm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) g82Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
        if (mg5.t5) {
            if (!((tb6) ovVar.getLayoutManager()).o) {
                ((tb6) ovVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = nm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = nm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((tb6) ovVar.getLayoutManager()).o) {
                ((tb6) ovVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = nm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = nm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        df5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) df5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (cf5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) cf5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(nm.M(259.0f), (i16 / 5) * 3);
        if (mg5.u5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = ss6.e(8.0f, i16 - max, 0);
        }
        if (qxVar.getPaddingTop() != e || qxVar.getPaddingBottom() != M2) {
            qxVar.setPadding(i5, e, i5, M2);
        }
        if (huaVar2 != null) {
            int M6 = ((nm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) huaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - nm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) huaVar2.getLayoutParams();
            layoutParams10.topMargin = nm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) mg5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (nm.M(20.0f) + layoutParams10.topMargin <= size - nm.M(231.0f)) {
                    huaVar.setVisibility(0);
                    huaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            huaVar.setVisibility(4);
            huaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - nm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((lh5) arrayList.get(i19)).g(we5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            mg5Var.P0(false);
        }
        mg5Var.i4.f = getMeasuredWidth();
        mg5Var.K0();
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
