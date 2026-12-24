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
public final class fl5 extends i6b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final yl5 h0;

    public fl5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = yl5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yl5 yl5Var = this.h0;
        gj5 gj5Var = yl5Var.n1;
        pj5 pj5Var = yl5Var.d4;
        hl5 hl5Var = yl5Var.I1;
        tj5 tj5Var = yl5Var.S3;
        if (yl5Var.j4) {
            if (view == hl5Var) {
                int childCount = hl5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = hl5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == tj5Var || view == gj5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (yl5.u5 || tj5Var.c != 1.0f || (view != yl5Var.G1 && view != yl5Var.Y1 && view != yl5Var.F1 && view != yl5Var.W2 && view != yl5Var.t3)) {
            if (yl5Var.u4 && view == tj5Var) {
                canvas.save();
                canvas.translate(pj5Var.getX() + tj5Var.getX(), pj5Var.getY() + tj5Var.getY());
                pj5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != yl5Var.r4 && view != yl5Var.W3 && view != yl5Var.L4 && (!yl5Var.c4 || !yl5Var.Y3 || (view != hl5Var && view != gj5Var && view != yl5Var.U1 && view != yl5Var.j3))) {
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
        yl5 yl5Var = this.h0;
        ImageReceiver imageReceiver = yl5Var.R1;
        Drawable drawable = yl5Var.X1;
        tj5 tj5Var = yl5Var.S3;
        float f2 = yl5Var.r2 - M2;
        int M3 = cn.M(15.0f) + getMeasuredHeight();
        int i = yl5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - yl5Var.u0) / ((M2 - yl5Var.u0) - cn.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        yl5Var.K1();
        if (tj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                l8c.q0.setColor(yl5Var.N3);
                float M4 = yl5Var.u0 + paddingTop + cn.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(yl5Var.v0, yl5Var.u0 + paddingTop, getMeasuredWidth() - yl5Var.v0, M4);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
            }
            l8c.q0.setColor(Color.argb((int) (yl5Var.G1.getAlpha() * 255.0f), (int) (Color.red(yl5Var.N3) * 0.8f), (int) (Color.green(yl5Var.N3) * 0.8f), (int) (Color.blue(yl5Var.N3) * 0.8f)));
            canvas.drawRect(yl5Var.v0, 0.0f, getMeasuredWidth() - yl5Var.v0, (int) (yl5Var.i0 * 1.0f), l8c.q0);
            pk5 pk5Var = yl5Var.s2;
            if (pk5Var != null) {
                l8c.q0.setColor(pk5Var.getBackgroundColor());
                canvas.drawRect(yl5Var.v0, 0.0f, getMeasuredWidth() - yl5Var.v0, (int) (yl5Var.i0 * 1.0f), l8c.q0);
            }
        }
        if (tj5Var.c != 0.0f) {
            l8c.q0.setColor(or2.p(l8c.v0(null, l8c.Pg, false), (int) (tj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), l8c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cn.M(30.0f), (getMeasuredHeight() / 2.0f) - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yl5 yl5Var = this.h0;
        xj5 xj5Var = yl5Var.r4;
        if (yl5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = yl5Var.W3.getX();
            float y2 = yl5Var.W3.getY();
            float x3 = yl5Var.W3.getX() + yl5Var.W3.getMeasuredWidth();
            float y3 = yl5Var.W3.getY() + yl5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xj5Var.getX(), xj5Var.getY(), xj5Var.getX() + xj5Var.getMeasuredWidth(), xj5Var.getY() + xj5Var.getMeasuredWidth() + yl5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                yl5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && yl5Var.r2 != 0.0f && motionEvent.getY() < yl5Var.r2 - cn.M(37.0f) && yl5Var.G1.getAlpha() == 0.0f && !yl5Var.X3 && yl5Var.s2 == null && !yl5Var.S3.b) {
            yl5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        yl5 yl5Var = this.h0;
        if (yl5Var.L4 != null && i == 4) {
            yl5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        yl5 yl5Var = this.h0;
        View view = yl5Var.z4;
        View view2 = yl5Var.y4;
        gj5 gj5Var = yl5Var.n1;
        tj5 tj5Var = yl5Var.S3;
        hl5 hl5Var = yl5Var.I1;
        if (yl5.u5 && this.e0 != yl5Var.x4 && this.f0) {
            f = hl5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = yl5Var.x4;
        tj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        tj5Var.s = false;
        yl5Var.B1();
        this.f0 = true;
        if (z2 && hl5Var.getLeft() != f) {
            float left = f - hl5Var.getLeft();
            hl5Var.setTranslationX(left);
            gj5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = hl5Var.animate().translationX(0.0f).setDuration(350L);
            m93 m93Var = m93.f;
            duration.setInterpolator(m93Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
            gj5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(m93Var).start();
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
        int c;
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
        yl5 yl5Var = this.h0;
        fk5 fk5Var = yl5Var.y1;
        mj5 mj5Var = yl5Var.F1;
        LinearLayout linearLayout = yl5Var.t3;
        rk5 rk5Var = yl5Var.G1;
        fo5 fo5Var = yl5Var.f4;
        em5 em5Var = yl5Var.g4;
        lm4 lm4Var = yl5Var.Q1;
        u9d u9dVar = yl5Var.u1;
        p5b p5bVar = yl5Var.M1;
        View view = yl5Var.Y1;
        View view2 = yl5Var.z4;
        View view3 = yl5Var.y4;
        ArrayList arrayList = yl5Var.Q3;
        p5b p5bVar2 = yl5Var.O1;
        dk5 dk5Var = yl5Var.z1;
        ArrayList arrayList2 = yl5Var.R3;
        uo9 uo9Var = yl5Var.e4;
        tj5 tj5Var = yl5Var.S3;
        hl5 hl5Var = yl5Var.I1;
        pj5 pj5Var = yl5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !cn.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = yl5Var.a2;
        if (launchActivity != null && cn.J1(launchActivity)) {
            z = yl5.t5;
        }
        View.MeasureSpec.getSize(i);
        tj5Var.getClass();
        if (cn.S1() && View.MeasureSpec.getSize(i) > size && !yl5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (yl5.t5 != z) {
            yl5.t5 = z;
            if (u9dVar.getMeasuredWidth() == 0) {
                int i14 = u9dVar.getLayoutParams().width;
            }
            yl5Var.Y = false;
            if (yl5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            lm4Var.x1(i12);
            hl5Var.e0();
            pj5Var.e0();
            this.d0 = true;
            TextView textView = yl5Var.K1;
            if (textView != null) {
                if (!yl5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (yl5.u5 != z2) {
            yl5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            uo9Var.setVisibility(i11);
            hl5Var.e0();
            pj5Var.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            yl5Var.z0(z3);
            yl5Var.H1.f();
            em5Var.G(uo9Var, false);
            if (yl5.u5) {
                fo5Var.I(uo9Var, false);
            }
            if (yl5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            uo9Var.setVisibility(i7);
            if (yl5.u5 && !tj5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            fo5Var.H(uo9Var, z4, true);
            boolean z7 = yl5.u5;
            if (z7 && !tj5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            yl5Var.E4 = z5;
            if (!z7 && tj5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            em5Var.F(pj5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pj5Var.setVisibility(i8);
            if (!yl5.u5 && tj5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            hl5Var.setVisibility(i9);
            if (yl5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            lm4Var.x1(i10);
            yl5Var.H1(false, false);
            hl5Var.e0();
            pj5Var.e0();
            cn.Z3(hl5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            tj5Var.setIsTablet(yl5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((ym5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (yl5Var.e1()) {
            M = cn.M(72.0f);
        } else {
            M = cn.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj5Var.getLayoutParams();
        if (yl5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yl5Var.b2[i17].getLayoutParams();
            if (yl5.u5) {
                layoutParams2.rightMargin = cn.M(328.0f);
            } else {
                layoutParams2.rightMargin = cn.M(8.0f);
            }
        }
        if (uo9Var != null) {
            ((FrameLayout.LayoutParams) uo9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (dk5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dk5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (yl5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = cn.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) hl5Var.getLayoutParams();
        if (yl5.u5) {
            if (yl5Var.x4) {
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
            if (yl5.t5) {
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
        if (yl5.t5 && !yl5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (yl5.u5) {
                if (yl5Var.x4) {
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
            if (yl5.u5) {
                if (yl5Var.x4) {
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
        if (yl5.t5) {
            pj5Var.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        } else {
            pj5Var.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) yl5Var.n1.getLayoutParams();
        if (yl5.u5) {
            layoutParams6.width = cn.M(320.0f);
            layoutParams6.height = cn.M(120.0f);
            if (yl5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (yl5.t5) {
            layoutParams6.width = cn.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cn.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (yl5.t5 && !yl5.u5) {
            ((FrameLayout.LayoutParams) rk5Var.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) mj5Var.getLayoutParams()).rightMargin = cn.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cn.M(f2);
        } else {
            ((FrameLayout.LayoutParams) rk5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) mj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pj5Var.getLayoutParams();
        if (yl5.t5) {
            if (!((di6) pj5Var.getLayoutManager()).o) {
                ((di6) pj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cn.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cn.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((di6) pj5Var.getLayoutManager()).o) {
                ((di6) pj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cn.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cn.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fk5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fk5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (dk5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) dk5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cn.M(259.0f), (i16 / 5) * 3);
        if (yl5.u5) {
            c = 0;
            i5 = 0;
        } else {
            i5 = 0;
            c = yz6.c(8.0f, i16 - max, 0);
        }
        if (hl5Var.getPaddingTop() != c || hl5Var.getPaddingBottom() != M2) {
            hl5Var.setPadding(i5, c, i5, M2);
        }
        if (p5bVar2 != null) {
            int M6 = ((cn.M(60.0f) + (i16 - c)) / 2) + c;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) p5bVar.getLayoutParams();
            layoutParams9.topMargin = M6 - cn.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) p5bVar2.getLayoutParams();
            layoutParams10.topMargin = cn.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) yl5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cn.M(20.0f) + layoutParams10.topMargin <= size - cn.M(231.0f)) {
                    p5bVar.setVisibility(0);
                    p5bVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            p5bVar.setVisibility(4);
            p5bVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - cn.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((ym5) arrayList.get(i19)).g(tj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            yl5Var.P0(false);
        }
        yl5Var.i4.f = getMeasuredWidth();
        yl5Var.K0();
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
