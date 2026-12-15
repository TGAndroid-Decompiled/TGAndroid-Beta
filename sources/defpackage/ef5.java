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
public final class ef5 extends pwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final xf5 e0;

    public ef5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = xf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xf5 xf5Var = this.e0;
        gd5 gd5Var = xf5Var.k1;
        pd5 pd5Var = xf5Var.a4;
        gf5 gf5Var = xf5Var.F1;
        td5 td5Var = xf5Var.P3;
        if (xf5Var.g4) {
            if (view == gf5Var) {
                int childCount = gf5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = gf5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == td5Var || view == gd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (xf5.r5 || td5Var.c != 1.0f || (view != xf5Var.D1 && view != xf5Var.V1 && view != xf5Var.C1 && view != xf5Var.T2 && view != xf5Var.q3)) {
            if (xf5Var.r4 && view == td5Var) {
                canvas.save();
                canvas.translate(pd5Var.getX() + td5Var.getX(), pd5Var.getY() + td5Var.getY());
                pd5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != xf5Var.o4 && view != xf5Var.T3 && view != xf5Var.I4 && (!xf5Var.Z3 || !xf5Var.V3 || (view != gf5Var && view != gd5Var && view != xf5Var.R1 && view != xf5Var.g3))) {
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
        xf5 xf5Var = this.e0;
        ImageReceiver imageReceiver = xf5Var.O1;
        Drawable drawable = xf5Var.U1;
        td5 td5Var = xf5Var.P3;
        float f2 = xf5Var.o2 - M2;
        int M3 = bm.M(15.0f) + getMeasuredHeight();
        int i = xf5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - xf5Var.r0) / ((M2 - xf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        xf5Var.J1();
        if (td5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                gyb.q0.setColor(xf5Var.K3);
                float M4 = xf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(xf5Var.s0, xf5Var.r0 + paddingTop, getMeasuredWidth() - xf5Var.s0, M4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, gyb.q0);
            }
            gyb.q0.setColor(Color.argb((int) (xf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(xf5Var.K3) * 0.8f), (int) (Color.green(xf5Var.K3) * 0.8f), (int) (Color.blue(xf5Var.K3) * 0.8f)));
            canvas.drawRect(xf5Var.s0, 0.0f, getMeasuredWidth() - xf5Var.s0, (int) (xf5Var.f0 * 1.0f), gyb.q0);
            pe5 pe5Var = xf5Var.p2;
            if (pe5Var != null) {
                gyb.q0.setColor(pe5Var.getBackgroundColor());
                canvas.drawRect(xf5Var.s0, 0.0f, getMeasuredWidth() - xf5Var.s0, (int) (xf5Var.f0 * 1.0f), gyb.q0);
            }
        }
        if (td5Var.c != 0.0f) {
            gyb.q0.setColor(hp2.o(gyb.v0(null, gyb.Pg, false), (int) (td5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), gyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xf5 xf5Var = this.e0;
        xd5 xd5Var = xf5Var.o4;
        if (xf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = xf5Var.T3.getX();
            float y2 = xf5Var.T3.getY();
            float x3 = xf5Var.T3.getX() + xf5Var.T3.getMeasuredWidth();
            float y3 = xf5Var.T3.getY() + xf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(xd5Var.getX(), xd5Var.getY(), xd5Var.getX() + xd5Var.getMeasuredWidth(), xd5Var.getY() + xd5Var.getMeasuredWidth() + xf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                xf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && xf5Var.o2 != 0.0f && motionEvent.getY() < xf5Var.o2 - bm.M(37.0f) && xf5Var.D1.getAlpha() == 0.0f && !xf5Var.U3 && xf5Var.p2 == null && !xf5Var.P3.b) {
            xf5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        xf5 xf5Var = this.e0;
        if (xf5Var.I4 != null && i == 4) {
            xf5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        xf5 xf5Var = this.e0;
        View view = xf5Var.w4;
        View view2 = xf5Var.v4;
        gd5 gd5Var = xf5Var.k1;
        td5 td5Var = xf5Var.P3;
        gf5 gf5Var = xf5Var.F1;
        if (xf5.r5 && this.b0 != xf5Var.u4 && this.c0) {
            f = gf5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = xf5Var.u4;
        td5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        td5Var.s = false;
        xf5Var.A1();
        this.c0 = true;
        if (z2 && gf5Var.getLeft() != f) {
            float left = f - gf5Var.getLeft();
            gf5Var.setTranslationX(left);
            gd5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = gf5Var.animate().translationX(0.0f).setDuration(350L);
            f73 f73Var = f73.f;
            duration.setInterpolator(f73Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            gd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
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
        xf5 xf5Var = this.e0;
        fe5 fe5Var = xf5Var.v1;
        md5 md5Var = xf5Var.C1;
        LinearLayout linearLayout = xf5Var.q3;
        re5 re5Var = xf5Var.D1;
        fi5 fi5Var = xf5Var.c4;
        dg5 dg5Var = xf5Var.d4;
        sh4 sh4Var = xf5Var.N1;
        ywc ywcVar = xf5Var.r1;
        yva yvaVar = xf5Var.J1;
        View view = xf5Var.V1;
        View view2 = xf5Var.w4;
        View view3 = xf5Var.v4;
        ArrayList arrayList = xf5Var.N3;
        yva yvaVar2 = xf5Var.L1;
        de5 de5Var = xf5Var.w1;
        ArrayList arrayList2 = xf5Var.O3;
        gg9 gg9Var = xf5Var.b4;
        td5 td5Var = xf5Var.P3;
        gf5 gf5Var = xf5Var.F1;
        pd5 pd5Var = xf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        if (View.MeasureSpec.getSize(i) > size && !bm.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = xf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z = xf5.q5;
        }
        View.MeasureSpec.getSize(i);
        td5Var.getClass();
        if (bm.R1() && View.MeasureSpec.getSize(i) > size && !xf5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (xf5.q5 != z) {
            xf5.q5 = z;
            if (ywcVar.getMeasuredWidth() == 0) {
                int i14 = ywcVar.getLayoutParams().width;
            }
            xf5Var.V = false;
            if (xf5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            sh4Var.x1(i12);
            gf5Var.d0();
            pd5Var.d0();
            this.a0 = true;
            TextView textView = xf5Var.H1;
            if (textView != null) {
                if (!xf5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (xf5.r5 != z2) {
            xf5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            gg9Var.setVisibility(i11);
            gf5Var.d0();
            pd5Var.d0();
            z3 = true;
            this.a0 = true;
        } else {
            z3 = true;
        }
        if (this.a0) {
            xf5Var.y0(z3);
            xf5Var.E1.f();
            dg5Var.G(gg9Var, false);
            if (xf5.r5) {
                fi5Var.I(gg9Var, false);
            }
            if (xf5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            gg9Var.setVisibility(i7);
            if (xf5.r5 && !td5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            fi5Var.H(gg9Var, z4, true);
            boolean z7 = xf5.r5;
            if (z7 && !td5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            xf5Var.B4 = z5;
            if (!z7 && td5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            dg5Var.F(pd5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pd5Var.setVisibility(i8);
            if (!xf5.r5 && td5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            gf5Var.setVisibility(i9);
            if (xf5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            sh4Var.x1(i10);
            xf5Var.G1(false, false);
            gf5Var.d0();
            pd5Var.d0();
            bm.Y3(gf5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            td5Var.setIsTablet(xf5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((yg5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (xf5Var.d1()) {
            M = bm.M(72.0f);
        } else {
            M = bm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) td5Var.getLayoutParams();
        if (xf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xf5Var.Y1[i17].getLayoutParams();
            if (xf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (gg9Var != null) {
            ((FrameLayout.LayoutParams) gg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (de5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) de5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (xf5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gf5Var.getLayoutParams();
        if (xf5.r5) {
            if (xf5Var.u4) {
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
            if (xf5.q5) {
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
        if (xf5.q5 && !xf5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (xf5.r5) {
                if (xf5Var.u4) {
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
            if (xf5.r5) {
                if (xf5Var.u4) {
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
        if (xf5.q5) {
            pd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            pd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) xf5Var.k1.getLayoutParams();
        if (xf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            if (xf5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (xf5.q5) {
            layoutParams6.width = bm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (xf5.q5 && !xf5.r5) {
            ((FrameLayout.LayoutParams) re5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) md5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) re5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) md5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) pd5Var.getLayoutParams();
        if (xf5.q5) {
            if (!((qb6) pd5Var.getLayoutManager()).o) {
                ((qb6) pd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((qb6) pd5Var.getLayoutManager()).o) {
                ((qb6) pd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        fe5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) fe5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (de5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) de5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (i16 / 5) * 3);
        if (xf5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = g37.e(8.0f, i16 - max, 0);
        }
        if (gf5Var.getPaddingTop() != e || gf5Var.getPaddingBottom() != M2) {
            gf5Var.setPadding(i5, e, i5, M2);
        }
        if (yvaVar2 != null) {
            int M6 = ((bm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) yvaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) yvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) xf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    yvaVar.setVisibility(0);
                    yvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            yvaVar.setVisibility(4);
            yvaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - bm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((yg5) arrayList.get(i19)).g(td5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            xf5Var.O0(false);
        }
        xf5Var.f4.f = getMeasuredWidth();
        xf5Var.J0();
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
