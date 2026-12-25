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
public final class bl5 extends j5b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final ul5 h0;

    public bl5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = ul5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ul5 ul5Var = this.h0;
        cj5 cj5Var = ul5Var.n1;
        lj5 lj5Var = ul5Var.d4;
        dl5 dl5Var = ul5Var.I1;
        pj5 pj5Var = ul5Var.S3;
        if (ul5Var.j4) {
            if (view == dl5Var) {
                int childCount = dl5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = dl5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == pj5Var || view == cj5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (ul5.u5 || pj5Var.c != 1.0f || (view != ul5Var.G1 && view != ul5Var.Y1 && view != ul5Var.F1 && view != ul5Var.W2 && view != ul5Var.t3)) {
            if (ul5Var.u4 && view == pj5Var) {
                canvas.save();
                canvas.translate(lj5Var.getX() + pj5Var.getX(), lj5Var.getY() + pj5Var.getY());
                lj5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != ul5Var.r4 && view != ul5Var.W3 && view != ul5Var.L4 && (!ul5Var.c4 || !ul5Var.Y3 || (view != dl5Var && view != cj5Var && view != ul5Var.U1 && view != ul5Var.j3))) {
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
        int M2 = cn.M(74.0f);
        ul5 ul5Var = this.h0;
        ImageReceiver imageReceiver = ul5Var.R1;
        Drawable drawable = ul5Var.X1;
        pj5 pj5Var = ul5Var.S3;
        float f2 = ul5Var.r2 - M2;
        int M3 = cn.M(15.0f) + getMeasuredHeight();
        int i = ul5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - ul5Var.u0) / ((M2 - ul5Var.u0) - cn.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        ul5Var.K1();
        if (pj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                d7c.q0.setColor(ul5Var.N3);
                float M4 = ul5Var.u0 + paddingTop + cn.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(ul5Var.v0, ul5Var.u0 + paddingTop, getMeasuredWidth() - ul5Var.v0, M4);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, d7c.q0);
            }
            d7c.q0.setColor(Color.argb((int) (ul5Var.G1.getAlpha() * 255.0f), (int) (Color.red(ul5Var.N3) * 0.8f), (int) (Color.green(ul5Var.N3) * 0.8f), (int) (Color.blue(ul5Var.N3) * 0.8f)));
            canvas.drawRect(ul5Var.v0, 0.0f, getMeasuredWidth() - ul5Var.v0, (int) (ul5Var.i0 * 1.0f), d7c.q0);
            lk5 lk5Var = ul5Var.s2;
            if (lk5Var != null) {
                d7c.q0.setColor(lk5Var.getBackgroundColor());
                canvas.drawRect(ul5Var.v0, 0.0f, getMeasuredWidth() - ul5Var.v0, (int) (ul5Var.i0 * 1.0f), d7c.q0);
            }
        }
        if (pj5Var.c != 0.0f) {
            d7c.q0.setColor(mr2.p(d7c.v0(null, d7c.Pg, false), (int) (pj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), d7c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cn.M(30.0f), (getMeasuredHeight() / 2.0f) - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ul5 ul5Var = this.h0;
        tj5 tj5Var = ul5Var.r4;
        if (ul5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = ul5Var.W3.getX();
            float y2 = ul5Var.W3.getY();
            float x3 = ul5Var.W3.getX() + ul5Var.W3.getMeasuredWidth();
            float y3 = ul5Var.W3.getY() + ul5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(tj5Var.getX(), tj5Var.getY(), tj5Var.getX() + tj5Var.getMeasuredWidth(), tj5Var.getY() + tj5Var.getMeasuredWidth() + ul5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                ul5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && ul5Var.r2 != 0.0f && motionEvent.getY() < ul5Var.r2 - cn.M(37.0f) && ul5Var.G1.getAlpha() == 0.0f && !ul5Var.X3 && ul5Var.s2 == null && !ul5Var.S3.b) {
            ul5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ul5 ul5Var = this.h0;
        if (ul5Var.L4 != null && i == 4) {
            ul5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        ul5 ul5Var = this.h0;
        View view = ul5Var.z4;
        View view2 = ul5Var.y4;
        cj5 cj5Var = ul5Var.n1;
        pj5 pj5Var = ul5Var.S3;
        dl5 dl5Var = ul5Var.I1;
        if (ul5.u5 && this.e0 != ul5Var.x4 && this.f0) {
            f = dl5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = ul5Var.x4;
        pj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        pj5Var.s = false;
        ul5Var.B1();
        this.f0 = true;
        if (z2 && dl5Var.getLeft() != f) {
            float left = f - dl5Var.getLeft();
            dl5Var.setTranslationX(left);
            cj5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = dl5Var.animate().translationX(0.0f).setDuration(350L);
            k93 k93Var = k93.f;
            duration.setInterpolator(k93Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
            cj5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(k93Var).start();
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
        int d;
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
        ul5 ul5Var = this.h0;
        bk5 bk5Var = ul5Var.y1;
        ij5 ij5Var = ul5Var.F1;
        LinearLayout linearLayout = ul5Var.t3;
        nk5 nk5Var = ul5Var.G1;
        bo5 bo5Var = ul5Var.f4;
        am5 am5Var = ul5Var.g4;
        jm4 jm4Var = ul5Var.Q1;
        i8d i8dVar = ul5Var.u1;
        q4b q4bVar = ul5Var.M1;
        View view = ul5Var.Y1;
        View view2 = ul5Var.z4;
        View view3 = ul5Var.y4;
        ArrayList arrayList = ul5Var.Q3;
        q4b q4bVar2 = ul5Var.O1;
        zj5 zj5Var = ul5Var.z1;
        ArrayList arrayList2 = ul5Var.R3;
        un9 un9Var = ul5Var.e4;
        pj5 pj5Var = ul5Var.S3;
        dl5 dl5Var = ul5Var.I1;
        lj5 lj5Var = ul5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !cn.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = ul5Var.a2;
        if (launchActivity != null && cn.J1(launchActivity)) {
            z = ul5.t5;
        }
        View.MeasureSpec.getSize(i);
        pj5Var.getClass();
        if (cn.S1() && View.MeasureSpec.getSize(i) > size && !ul5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ul5.t5 != z) {
            ul5.t5 = z;
            if (i8dVar.getMeasuredWidth() == 0) {
                int i14 = i8dVar.getLayoutParams().width;
            }
            ul5Var.Y = false;
            if (ul5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            jm4Var.x1(i12);
            dl5Var.e0();
            lj5Var.e0();
            this.d0 = true;
            TextView textView = ul5Var.K1;
            if (textView != null) {
                if (!ul5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (ul5.u5 != z2) {
            ul5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            un9Var.setVisibility(i11);
            dl5Var.e0();
            lj5Var.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            ul5Var.z0(z3);
            ul5Var.H1.f();
            am5Var.G(un9Var, false);
            if (ul5.u5) {
                bo5Var.I(un9Var, false);
            }
            if (ul5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            un9Var.setVisibility(i7);
            if (ul5.u5 && !pj5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            bo5Var.H(un9Var, z4, true);
            boolean z7 = ul5.u5;
            if (z7 && !pj5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            ul5Var.E4 = z5;
            if (!z7 && pj5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            am5Var.F(lj5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            lj5Var.setVisibility(i8);
            if (!ul5.u5 && pj5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            dl5Var.setVisibility(i9);
            if (ul5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            jm4Var.x1(i10);
            ul5Var.H1(false, false);
            dl5Var.e0();
            lj5Var.e0();
            cn.Z3(dl5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            pj5Var.setIsTablet(ul5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((um5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (ul5Var.e1()) {
            M = cn.M(72.0f);
        } else {
            M = cn.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pj5Var.getLayoutParams();
        if (ul5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ul5Var.b2[i17].getLayoutParams();
            if (ul5.u5) {
                layoutParams2.rightMargin = cn.M(328.0f);
            } else {
                layoutParams2.rightMargin = cn.M(8.0f);
            }
        }
        if (un9Var != null) {
            ((FrameLayout.LayoutParams) un9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (zj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) zj5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (ul5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = cn.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) dl5Var.getLayoutParams();
        if (ul5.u5) {
            if (ul5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = cn.M(320.0f);
            int M4 = cn.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = cn.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (ul5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = cn.M(14.0f);
                layoutParams3.rightMargin = cn.M(90.0f);
                layoutParams3.leftMargin = cn.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = cn.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = cn.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = cn.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (ul5.t5 && !ul5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (ul5.u5) {
                if (ul5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = cn.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (ul5.u5) {
                if (ul5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = cn.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (ul5.t5) {
            lj5Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        } else {
            lj5Var.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ul5Var.n1.getLayoutParams();
        if (ul5.u5) {
            layoutParams6.width = cn.M(320.0f);
            layoutParams6.height = cn.M(120.0f);
            if (ul5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (ul5.t5) {
            layoutParams6.width = cn.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (ul5.t5 && !ul5.u5) {
            ((FrameLayout.LayoutParams) nk5Var.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) ij5Var.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cn.M(f2);
        } else {
            ((FrameLayout.LayoutParams) nk5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) ij5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) lj5Var.getLayoutParams();
        if (ul5.t5) {
            if (!((bi6) lj5Var.getLayoutManager()).o) {
                ((bi6) lj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cn.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cn.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((bi6) lj5Var.getLayoutManager()).o) {
                ((bi6) lj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cn.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cn.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        bk5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) bk5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (zj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) zj5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cn.M(259.0f), (i16 / 5) * 3);
        if (ul5.u5) {
            d = 0;
            i5 = 0;
        } else {
            i5 = 0;
            d = jz6.d(8.0f, i16 - max, 0);
        }
        if (dl5Var.getPaddingTop() != d || dl5Var.getPaddingBottom() != M2) {
            dl5Var.setPadding(i5, d, i5, M2);
        }
        if (q4bVar2 != null) {
            int M6 = ((cn.M(60.0f) + (i16 - d)) / 2) + d;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) q4bVar.getLayoutParams();
            layoutParams9.topMargin = M6 - cn.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) q4bVar2.getLayoutParams();
            layoutParams10.topMargin = cn.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) ul5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cn.M(20.0f) + layoutParams10.topMargin <= size - cn.M(231.0f)) {
                    q4bVar.setVisibility(0);
                    q4bVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            q4bVar.setVisibility(4);
            q4bVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - cn.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((um5) arrayList.get(i19)).g(pj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            ul5Var.P0(false);
        }
        ul5Var.i4.f = getMeasuredWidth();
        ul5Var.K0();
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
