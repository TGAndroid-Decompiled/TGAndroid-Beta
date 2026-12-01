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
public final class pb5 extends wra {
    public boolean m0;
    public final RectF n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final HashMap s0;
    public final jc5 t0;

    public pb5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.t0 = jc5Var;
        this.m0 = false;
        this.n0 = new RectF();
        this.s0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jc5 jc5Var = this.t0;
        r95 r95Var = jc5Var.k1;
        aa5 aa5Var = jc5Var.a4;
        rb5 rb5Var = jc5Var.F1;
        ea5 ea5Var = jc5Var.P3;
        if (jc5Var.g4) {
            if (view == rb5Var) {
                int childCount = rb5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = rb5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ea5Var || view == r95Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (jc5.r5 || ea5Var.c != 1.0f || (view != jc5Var.D1 && view != jc5Var.V1 && view != jc5Var.C1 && view != jc5Var.T2 && view != jc5Var.q3)) {
            if (jc5Var.r4 && view == ea5Var) {
                canvas.save();
                canvas.translate(aa5Var.getX() + ea5Var.getX(), aa5Var.getY() + ea5Var.getY());
                aa5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != jc5Var.o4 && view != jc5Var.T3 && view != jc5Var.I4 && (!jc5Var.Z3 || !jc5Var.V3 || (view != rb5Var && view != r95Var && view != jc5Var.R1 && view != jc5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.t0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.t0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = gl.M(74.0f);
        jc5 jc5Var = this.t0;
        ImageReceiver imageReceiver = jc5Var.O1;
        Drawable drawable = jc5Var.U1;
        ea5 ea5Var = jc5Var.P3;
        float f2 = jc5Var.o2 - M2;
        int M3 = gl.M(15.0f) + getMeasuredHeight();
        int i = jc5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - jc5Var.r0) / ((M2 - jc5Var.r0) - gl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        jc5Var.J1();
        if (ea5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                etb.s0.setColor(jc5Var.K3);
                float M4 = jc5Var.r0 + paddingTop + gl.M(24.0f);
                RectF rectF = this.n0;
                rectF.set(jc5Var.s0, jc5Var.r0 + paddingTop, getMeasuredWidth() - jc5Var.s0, M4);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
            }
            etb.s0.setColor(Color.argb((int) (jc5Var.D1.getAlpha() * 255.0f), (int) (Color.red(jc5Var.K3) * 0.8f), (int) (Color.green(jc5Var.K3) * 0.8f), (int) (Color.blue(jc5Var.K3) * 0.8f)));
            canvas.drawRect(jc5Var.s0, 0.0f, getMeasuredWidth() - jc5Var.s0, (int) (jc5Var.f0 * 1.0f), etb.s0);
            ab5 ab5Var = jc5Var.p2;
            if (ab5Var != null) {
                etb.s0.setColor(ab5Var.getBackgroundColor());
                canvas.drawRect(jc5Var.s0, 0.0f, getMeasuredWidth() - jc5Var.s0, (int) (jc5Var.f0 * 1.0f), etb.s0);
            }
        }
        if (ea5Var.c != 0.0f) {
            etb.s0.setColor(yn2.o(etb.w0(null, etb.Xg, false), (int) (ea5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), etb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - gl.M(30.0f), (getMeasuredHeight() / 2.0f) - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jc5 jc5Var = this.t0;
        ia5 ia5Var = jc5Var.o4;
        if (jc5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = jc5Var.T3.getX();
            float y2 = jc5Var.T3.getY();
            float x3 = jc5Var.T3.getX() + jc5Var.T3.getMeasuredWidth();
            float y3 = jc5Var.T3.getY() + jc5Var.T3.getMeasuredHeight();
            RectF rectF = this.n0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(ia5Var.getX(), ia5Var.getY(), ia5Var.getX() + ia5Var.getMeasuredWidth(), ia5Var.getY() + ia5Var.getMeasuredWidth() + jc5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                jc5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && jc5Var.o2 != 0.0f && motionEvent.getY() < jc5Var.o2 - gl.M(37.0f) && jc5Var.D1.getAlpha() == 0.0f && !jc5Var.U3 && jc5Var.p2 == null && !jc5Var.P3.b) {
            jc5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        jc5 jc5Var = this.t0;
        if (jc5Var.I4 != null && i == 4) {
            jc5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        jc5 jc5Var = this.t0;
        View view = jc5Var.w4;
        View view2 = jc5Var.v4;
        r95 r95Var = jc5Var.k1;
        ea5 ea5Var = jc5Var.P3;
        rb5 rb5Var = jc5Var.F1;
        if (jc5.r5 && this.q0 != jc5Var.u4 && this.r0) {
            f = rb5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.q0 = jc5Var.u4;
        ea5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ea5Var.s = false;
        jc5Var.A1();
        this.r0 = true;
        if (z2 && rb5Var.getLeft() != f) {
            float left = f - rb5Var.getLeft();
            rb5Var.setTranslationX(left);
            r95Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = rb5Var.animate().translationX(0.0f).setDuration(350L);
            q53 q53Var = q53.f;
            duration.setInterpolator(q53Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
            r95Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(q53Var).start();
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
        jc5 jc5Var = this.t0;
        qa5 qa5Var = jc5Var.v1;
        x95 x95Var = jc5Var.C1;
        LinearLayout linearLayout = jc5Var.q3;
        cb5 cb5Var = jc5Var.D1;
        se5 se5Var = jc5Var.c4;
        pc5 pc5Var = jc5Var.d4;
        pf4 pf4Var = jc5Var.N1;
        src srcVar = jc5Var.r1;
        era eraVar = jc5Var.J1;
        View view = jc5Var.V1;
        View view2 = jc5Var.w4;
        View view3 = jc5Var.v4;
        ArrayList arrayList = jc5Var.N3;
        era eraVar2 = jc5Var.L1;
        oa5 oa5Var = jc5Var.w1;
        ArrayList arrayList2 = jc5Var.O3;
        ub9 ub9Var = jc5Var.b4;
        ea5 ea5Var = jc5Var.P3;
        rb5 rb5Var = jc5Var.F1;
        aa5 aa5Var = jc5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.m0 = true;
        if (View.MeasureSpec.getSize(i) > size && !gl.P1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = jc5Var.X1;
        if (launchActivity != null && gl.G1(launchActivity)) {
            z = jc5.q5;
        }
        View.MeasureSpec.getSize(i);
        ea5Var.getClass();
        if (gl.P1() && View.MeasureSpec.getSize(i) > size && !jc5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (jc5.q5 != z) {
            jc5.q5 = z;
            if (srcVar.getMeasuredWidth() == 0) {
                int i14 = srcVar.getLayoutParams().width;
            }
            jc5Var.V = false;
            if (jc5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            pf4Var.x1(i12);
            rb5Var.c0();
            aa5Var.c0();
            this.p0 = true;
            TextView textView = jc5Var.H1;
            if (textView != null) {
                if (!jc5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (jc5.r5 != z2) {
            jc5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ub9Var.setVisibility(i11);
            rb5Var.c0();
            aa5Var.c0();
            z3 = true;
            this.p0 = true;
        } else {
            z3 = true;
        }
        if (this.p0) {
            jc5Var.y0(z3);
            jc5Var.E1.f();
            pc5Var.G(ub9Var, false);
            if (jc5.r5) {
                se5Var.I(ub9Var, false);
            }
            if (jc5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ub9Var.setVisibility(i7);
            if (jc5.r5 && !ea5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            se5Var.H(ub9Var, z4, true);
            boolean z7 = jc5.r5;
            if (z7 && !ea5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            jc5Var.B4 = z5;
            if (!z7 && ea5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            pc5Var.F(aa5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            aa5Var.setVisibility(i8);
            if (!jc5.r5 && ea5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            rb5Var.setVisibility(i9);
            if (jc5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            pf4Var.x1(i10);
            jc5Var.G1(false, false);
            rb5Var.c0();
            aa5Var.c0();
            gl.W3(rb5Var);
            this.p0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ea5Var.setIsTablet(jc5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((kd5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (jc5Var.d1()) {
            M = gl.M(72.0f);
        } else {
            M = gl.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ea5Var.getLayoutParams();
        if (jc5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jc5Var.Y1[i17].getLayoutParams();
            if (jc5.r5) {
                layoutParams2.rightMargin = gl.M(328.0f);
            } else {
                layoutParams2.rightMargin = gl.M(8.0f);
            }
        }
        if (ub9Var != null) {
            ((FrameLayout.LayoutParams) ub9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (oa5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) oa5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (jc5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = gl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) rb5Var.getLayoutParams();
        if (jc5.r5) {
            if (jc5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = gl.M(320.0f);
            int M4 = gl.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = gl.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (jc5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = gl.M(14.0f);
                layoutParams3.rightMargin = gl.M(90.0f);
                layoutParams3.leftMargin = gl.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = gl.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = gl.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = gl.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (jc5.q5 && !jc5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (jc5.r5) {
                if (jc5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = gl.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (jc5.r5) {
                if (jc5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = gl.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (jc5.q5) {
            aa5Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        } else {
            aa5Var.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) jc5Var.k1.getLayoutParams();
        if (jc5.r5) {
            layoutParams6.width = gl.M(320.0f);
            layoutParams6.height = gl.M(120.0f);
            if (jc5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (jc5.q5) {
            layoutParams6.width = gl.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (jc5.q5 && !jc5.r5) {
            ((FrameLayout.LayoutParams) cb5Var.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) x95Var.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = gl.M(f2);
        } else {
            ((FrameLayout.LayoutParams) cb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) x95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) aa5Var.getLayoutParams();
        if (jc5.q5) {
            if (!((a86) aa5Var.getLayoutManager()).o) {
                ((a86) aa5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = gl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = gl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((a86) aa5Var.getLayoutManager()).o) {
                ((a86) aa5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = gl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = gl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        qa5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) qa5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (oa5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) oa5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(gl.M(259.0f), (i16 / 5) * 3);
        if (jc5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = rw6.e(8.0f, i16 - max, 0);
        }
        if (rb5Var.getPaddingTop() != e || rb5Var.getPaddingBottom() != M2) {
            rb5Var.setPadding(i5, e, i5, M2);
        }
        if (eraVar2 != null) {
            int M6 = ((gl.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) eraVar.getLayoutParams();
            layoutParams9.topMargin = M6 - gl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) eraVar2.getLayoutParams();
            layoutParams10.topMargin = gl.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) jc5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (gl.M(20.0f) + layoutParams10.topMargin <= size - gl.M(231.0f)) {
                    eraVar.setVisibility(0);
                    eraVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            eraVar.setVisibility(4);
            eraVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - gl.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((kd5) arrayList.get(i19)).g(ea5Var.b, true);
        }
        this.m0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.o0) {
            this.o0 = measuredHeight;
            jc5Var.O0(false);
        }
        jc5Var.f4.f = getMeasuredWidth();
        jc5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.t0.I && super.onTouchEvent(motionEvent)) {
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
        this.t0.J1();
    }
}
