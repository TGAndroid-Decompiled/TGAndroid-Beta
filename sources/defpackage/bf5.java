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
public final class bf5 extends mwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final uf5 e0;

    public bf5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = uf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uf5 uf5Var = this.e0;
        dd5 dd5Var = uf5Var.k1;
        md5 md5Var = uf5Var.a4;
        df5 df5Var = uf5Var.F1;
        qd5 qd5Var = uf5Var.P3;
        if (uf5Var.g4) {
            if (view == df5Var) {
                int childCount = df5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = df5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == qd5Var || view == dd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (uf5.r5 || qd5Var.c != 1.0f || (view != uf5Var.D1 && view != uf5Var.V1 && view != uf5Var.C1 && view != uf5Var.T2 && view != uf5Var.q3)) {
            if (uf5Var.r4 && view == qd5Var) {
                canvas.save();
                canvas.translate(md5Var.getX() + qd5Var.getX(), md5Var.getY() + qd5Var.getY());
                md5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != uf5Var.o4 && view != uf5Var.T3 && view != uf5Var.I4 && (!uf5Var.Z3 || !uf5Var.V3 || (view != df5Var && view != dd5Var && view != uf5Var.R1 && view != uf5Var.g3))) {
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
        uf5 uf5Var = this.e0;
        ImageReceiver imageReceiver = uf5Var.O1;
        Drawable drawable = uf5Var.U1;
        qd5 qd5Var = uf5Var.P3;
        float f2 = uf5Var.o2 - M2;
        int M3 = bm.M(15.0f) + getMeasuredHeight();
        int i = uf5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - uf5Var.r0) / ((M2 - uf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        uf5Var.J1();
        if (qd5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                cyb.q0.setColor(uf5Var.K3);
                float M4 = uf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(uf5Var.s0, uf5Var.r0 + paddingTop, getMeasuredWidth() - uf5Var.s0, M4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, cyb.q0);
            }
            cyb.q0.setColor(Color.argb((int) (uf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(uf5Var.K3) * 0.8f), (int) (Color.green(uf5Var.K3) * 0.8f), (int) (Color.blue(uf5Var.K3) * 0.8f)));
            canvas.drawRect(uf5Var.s0, 0.0f, getMeasuredWidth() - uf5Var.s0, (int) (uf5Var.f0 * 1.0f), cyb.q0);
            me5 me5Var = uf5Var.p2;
            if (me5Var != null) {
                cyb.q0.setColor(me5Var.getBackgroundColor());
                canvas.drawRect(uf5Var.s0, 0.0f, getMeasuredWidth() - uf5Var.s0, (int) (uf5Var.f0 * 1.0f), cyb.q0);
            }
        }
        if (qd5Var.c != 0.0f) {
            cyb.q0.setColor(hp2.o(cyb.v0(null, cyb.Pg, false), (int) (qd5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), cyb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        uf5 uf5Var = this.e0;
        ud5 ud5Var = uf5Var.o4;
        if (uf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = uf5Var.T3.getX();
            float y2 = uf5Var.T3.getY();
            float x3 = uf5Var.T3.getX() + uf5Var.T3.getMeasuredWidth();
            float y3 = uf5Var.T3.getY() + uf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(ud5Var.getX(), ud5Var.getY(), ud5Var.getX() + ud5Var.getMeasuredWidth(), ud5Var.getY() + ud5Var.getMeasuredWidth() + uf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                uf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && uf5Var.o2 != 0.0f && motionEvent.getY() < uf5Var.o2 - bm.M(37.0f) && uf5Var.D1.getAlpha() == 0.0f && !uf5Var.U3 && uf5Var.p2 == null && !uf5Var.P3.b) {
            uf5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        uf5 uf5Var = this.e0;
        if (uf5Var.I4 != null && i == 4) {
            uf5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        uf5 uf5Var = this.e0;
        View view = uf5Var.w4;
        View view2 = uf5Var.v4;
        dd5 dd5Var = uf5Var.k1;
        qd5 qd5Var = uf5Var.P3;
        df5 df5Var = uf5Var.F1;
        if (uf5.r5 && this.b0 != uf5Var.u4 && this.c0) {
            f = df5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = uf5Var.u4;
        qd5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        qd5Var.s = false;
        uf5Var.A1();
        this.c0 = true;
        if (z2 && df5Var.getLeft() != f) {
            float left = f - df5Var.getLeft();
            df5Var.setTranslationX(left);
            dd5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = df5Var.animate().translationX(0.0f).setDuration(350L);
            f73 f73Var = f73.f;
            duration.setInterpolator(f73Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            dd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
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
        uf5 uf5Var = this.e0;
        ce5 ce5Var = uf5Var.v1;
        jd5 jd5Var = uf5Var.C1;
        LinearLayout linearLayout = uf5Var.q3;
        oe5 oe5Var = uf5Var.D1;
        ci5 ci5Var = uf5Var.c4;
        ag5 ag5Var = uf5Var.d4;
        rh4 rh4Var = uf5Var.N1;
        twc twcVar = uf5Var.r1;
        vva vvaVar = uf5Var.J1;
        View view = uf5Var.V1;
        View view2 = uf5Var.w4;
        View view3 = uf5Var.v4;
        ArrayList arrayList = uf5Var.N3;
        vva vvaVar2 = uf5Var.L1;
        ae5 ae5Var = uf5Var.w1;
        ArrayList arrayList2 = uf5Var.O3;
        dg9 dg9Var = uf5Var.b4;
        qd5 qd5Var = uf5Var.P3;
        df5 df5Var = uf5Var.F1;
        md5 md5Var = uf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        if (View.MeasureSpec.getSize(i) > size && !bm.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = uf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z = uf5.q5;
        }
        View.MeasureSpec.getSize(i);
        qd5Var.getClass();
        if (bm.R1() && View.MeasureSpec.getSize(i) > size && !uf5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uf5.q5 != z) {
            uf5.q5 = z;
            if (twcVar.getMeasuredWidth() == 0) {
                int i14 = twcVar.getLayoutParams().width;
            }
            uf5Var.V = false;
            if (uf5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            rh4Var.x1(i12);
            df5Var.d0();
            md5Var.d0();
            this.a0 = true;
            TextView textView = uf5Var.H1;
            if (textView != null) {
                if (!uf5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (uf5.r5 != z2) {
            uf5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            dg9Var.setVisibility(i11);
            df5Var.d0();
            md5Var.d0();
            z3 = true;
            this.a0 = true;
        } else {
            z3 = true;
        }
        if (this.a0) {
            uf5Var.y0(z3);
            uf5Var.E1.f();
            ag5Var.G(dg9Var, false);
            if (uf5.r5) {
                ci5Var.I(dg9Var, false);
            }
            if (uf5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            dg9Var.setVisibility(i7);
            if (uf5.r5 && !qd5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            ci5Var.H(dg9Var, z4, true);
            boolean z7 = uf5.r5;
            if (z7 && !qd5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            uf5Var.B4 = z5;
            if (!z7 && qd5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            ag5Var.F(md5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            md5Var.setVisibility(i8);
            if (!uf5.r5 && qd5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            df5Var.setVisibility(i9);
            if (uf5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            rh4Var.x1(i10);
            uf5Var.G1(false, false);
            df5Var.d0();
            md5Var.d0();
            bm.Y3(df5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            qd5Var.setIsTablet(uf5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((vg5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (uf5Var.d1()) {
            M = bm.M(72.0f);
        } else {
            M = bm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qd5Var.getLayoutParams();
        if (uf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uf5Var.Y1[i17].getLayoutParams();
            if (uf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (dg9Var != null) {
            ((FrameLayout.LayoutParams) dg9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ae5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ae5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (uf5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) df5Var.getLayoutParams();
        if (uf5.r5) {
            if (uf5Var.u4) {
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
            if (uf5.q5) {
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
        if (uf5.q5 && !uf5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (uf5.r5) {
                if (uf5Var.u4) {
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
            if (uf5.r5) {
                if (uf5Var.u4) {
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
        if (uf5.q5) {
            md5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            md5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) uf5Var.k1.getLayoutParams();
        if (uf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            if (uf5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (uf5.q5) {
            layoutParams6.width = bm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (uf5.q5 && !uf5.r5) {
            ((FrameLayout.LayoutParams) oe5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) jd5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) oe5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) jd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) md5Var.getLayoutParams();
        if (uf5.q5) {
            if (!((nb6) md5Var.getLayoutManager()).o) {
                ((nb6) md5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((nb6) md5Var.getLayoutManager()).o) {
                ((nb6) md5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ce5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ce5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ae5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ae5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (i16 / 5) * 3);
        if (uf5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = d37.e(8.0f, i16 - max, 0);
        }
        if (df5Var.getPaddingTop() != e || df5Var.getPaddingBottom() != M2) {
            df5Var.setPadding(i5, e, i5, M2);
        }
        if (vvaVar2 != null) {
            int M6 = ((bm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) vvaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) vvaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) uf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    vvaVar.setVisibility(0);
                    vvaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            vvaVar.setVisibility(4);
            vvaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - bm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((vg5) arrayList.get(i19)).g(qd5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            uf5Var.O0(false);
        }
        uf5Var.f4.f = getMeasuredWidth();
        uf5Var.J0();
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
