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
public final class o95 extends jpa {
    public boolean g0;
    public final RectF h0;
    public int i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final HashMap m0;
    public final ha5 n0;

    public o95(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.n0 = ha5Var;
        this.g0 = false;
        this.h0 = new RectF();
        this.m0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o95.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ha5 ha5Var = this.n0;
        q75 q75Var = ha5Var.o1;
        z75 z75Var = ha5Var.e4;
        q95 q95Var = ha5Var.J1;
        d85 d85Var = ha5Var.T3;
        if (ha5Var.k4) {
            if (view == q95Var) {
                int childCount = q95Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = q95Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == d85Var || view == q75Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (ha5.v5 || d85Var.c != 1.0f || (view != ha5Var.H1 && view != ha5Var.Z1 && view != ha5Var.G1 && view != ha5Var.X2 && view != ha5Var.u3)) {
            if (ha5Var.v4 && view == d85Var) {
                canvas.save();
                canvas.translate(z75Var.getX() + d85Var.getX(), z75Var.getY() + d85Var.getY());
                z75Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != ha5Var.s4 && view != ha5Var.X3 && view != ha5Var.M4 && (!ha5Var.d4 || !ha5Var.Z3 || (view != q95Var && view != q75Var && view != ha5Var.V1 && view != ha5Var.k3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n0.S1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n0.S1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = gl.M(74.0f);
        ha5 ha5Var = this.n0;
        ImageReceiver imageReceiver = ha5Var.S1;
        Drawable drawable = ha5Var.Y1;
        d85 d85Var = ha5Var.T3;
        float f2 = ha5Var.s2 - M2;
        int M3 = gl.M(15.0f) + getMeasuredHeight();
        int i = ha5Var.t0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - ha5Var.t0) / ((M2 - ha5Var.t0) - gl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        ha5Var.P1();
        if (d85Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                pqb.s0.setColor(ha5Var.O3);
                float M4 = ha5Var.t0 + paddingTop + gl.M(24.0f);
                RectF rectF = this.h0;
                rectF.set(ha5Var.u0, ha5Var.t0 + paddingTop, getMeasuredWidth() - ha5Var.u0, M4);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
            }
            pqb.s0.setColor(Color.argb((int) (ha5Var.H1.getAlpha() * 255.0f), (int) (Color.red(ha5Var.O3) * 0.8f), (int) (Color.green(ha5Var.O3) * 0.8f), (int) (Color.blue(ha5Var.O3) * 0.8f)));
            canvas.drawRect(ha5Var.u0, 0.0f, getMeasuredWidth() - ha5Var.u0, (int) (ha5Var.h0 * 1.0f), pqb.s0);
            z85 z85Var = ha5Var.t2;
            if (z85Var != null) {
                pqb.s0.setColor(z85Var.getBackgroundColor());
                canvas.drawRect(ha5Var.u0, 0.0f, getMeasuredWidth() - ha5Var.u0, (int) (ha5Var.h0 * 1.0f), pqb.s0);
            }
        }
        if (d85Var.c != 0.0f) {
            pqb.s0.setColor(en2.o(pqb.w0(null, pqb.Xg, false), (int) (d85Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), pqb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - gl.M(30.0f), (getMeasuredHeight() / 2.0f) - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ha5 ha5Var = this.n0;
        h85 h85Var = ha5Var.s4;
        if (ha5Var.M4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = ha5Var.X3.getX();
            float y2 = ha5Var.X3.getY();
            float x3 = ha5Var.X3.getX() + ha5Var.X3.getMeasuredWidth();
            float y3 = ha5Var.X3.getY() + ha5Var.X3.getMeasuredHeight();
            RectF rectF = this.h0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(h85Var.getX(), h85Var.getY(), h85Var.getX() + h85Var.getMeasuredWidth(), h85Var.getY() + h85Var.getMeasuredWidth() + ha5Var.M4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                ha5Var.U0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && ha5Var.s2 != 0.0f && motionEvent.getY() < ha5Var.s2 - gl.M(37.0f) && ha5Var.H1.getAlpha() == 0.0f && !ha5Var.Y3 && ha5Var.t2 == null && !ha5Var.T3.b) {
            ha5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ha5 ha5Var = this.n0;
        if (ha5Var.M4 != null && i == 4) {
            ha5Var.U0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        ha5 ha5Var = this.n0;
        View view = ha5Var.A4;
        View view2 = ha5Var.z4;
        q75 q75Var = ha5Var.o1;
        d85 d85Var = ha5Var.T3;
        q95 q95Var = ha5Var.J1;
        if (ha5.v5 && this.k0 != ha5Var.y4 && this.l0) {
            f = q95Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.k0 = ha5Var.y4;
        d85Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        d85Var.s = false;
        ha5Var.G1();
        this.l0 = true;
        if (z2 && q95Var.getLeft() != f) {
            float left = f - q95Var.getLeft();
            q95Var.setTranslationX(left);
            q75Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = q95Var.animate().translationX(0.0f).setDuration(350L);
            t43 t43Var = t43.f;
            duration.setInterpolator(t43Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
            q75Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(t43Var).start();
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
        ha5 ha5Var = this.n0;
        p85 p85Var = ha5Var.z1;
        w75 w75Var = ha5Var.G1;
        LinearLayout linearLayout = ha5Var.u3;
        b95 b95Var = ha5Var.H1;
        qc5 qc5Var = ha5Var.g4;
        na5 na5Var = ha5Var.h4;
        oe4 oe4Var = ha5Var.R1;
        dpc dpcVar = ha5Var.v1;
        qoa qoaVar = ha5Var.N1;
        View view = ha5Var.Z1;
        View view2 = ha5Var.A4;
        View view3 = ha5Var.z4;
        ArrayList arrayList = ha5Var.R3;
        qoa qoaVar2 = ha5Var.P1;
        n85 n85Var = ha5Var.A1;
        ArrayList arrayList2 = ha5Var.S3;
        l99 l99Var = ha5Var.f4;
        d85 d85Var = ha5Var.T3;
        q95 q95Var = ha5Var.J1;
        z75 z75Var = ha5Var.e4;
        int size = View.MeasureSpec.getSize(i2);
        this.g0 = true;
        if (View.MeasureSpec.getSize(i) > size && !gl.P1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = ha5Var.b2;
        if (launchActivity != null && gl.G1(launchActivity)) {
            z = ha5.u5;
        }
        View.MeasureSpec.getSize(i);
        d85Var.getClass();
        if (gl.P1() && View.MeasureSpec.getSize(i) > size && !ha5Var.j1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ha5.u5 != z) {
            ha5.u5 = z;
            if (dpcVar.getMeasuredWidth() == 0) {
                int i14 = dpcVar.getLayoutParams().width;
            }
            ha5Var.W = false;
            if (ha5.u5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            oe4Var.x1(i12);
            q95Var.c0();
            z75Var.c0();
            this.j0 = true;
            TextView textView = ha5Var.L1;
            if (textView != null) {
                if (!ha5.u5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (ha5.v5 != z2) {
            ha5.v5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            l99Var.setVisibility(i11);
            q95Var.c0();
            z75Var.c0();
            z3 = true;
            this.j0 = true;
        } else {
            z3 = true;
        }
        if (this.j0) {
            ha5Var.E0(z3);
            ha5Var.I1.f();
            na5Var.G(l99Var, false);
            if (ha5.v5) {
                qc5Var.I(l99Var, false);
            }
            if (ha5.v5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            l99Var.setVisibility(i7);
            if (ha5.v5 && !d85Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            qc5Var.H(l99Var, z4, true);
            boolean z7 = ha5.v5;
            if (z7 && !d85Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            ha5Var.F4 = z5;
            if (!z7 && d85Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            na5Var.F(z75Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            z75Var.setVisibility(i8);
            if (!ha5.v5 && d85Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            q95Var.setVisibility(i9);
            if (ha5.u5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            oe4Var.x1(i10);
            ha5Var.M1(false, false);
            q95Var.c0();
            z75Var.c0();
            gl.W3(q95Var);
            this.j0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            d85Var.setIsTablet(ha5.v5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((hb5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (ha5Var.j1()) {
            M = gl.M(72.0f);
        } else {
            M = gl.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d85Var.getLayoutParams();
        if (ha5.v5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ha5Var.c2[i17].getLayoutParams();
            if (ha5.v5) {
                layoutParams2.rightMargin = gl.M(328.0f);
            } else {
                layoutParams2.rightMargin = gl.M(8.0f);
            }
        }
        if (l99Var != null) {
            ((FrameLayout.LayoutParams) l99Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (n85Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) n85Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (ha5Var.j1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = gl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) q95Var.getLayoutParams();
        if (ha5.v5) {
            if (ha5Var.y4) {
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
            if (ha5.u5) {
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
        if (ha5.u5 && !ha5.v5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (ha5.v5) {
                if (ha5Var.y4) {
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
            if (ha5.v5) {
                if (ha5Var.y4) {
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
        if (ha5.u5) {
            z75Var.setPadding(0, gl.M(9.0f), 0, gl.M(9.0f));
        } else {
            z75Var.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ha5Var.o1.getLayoutParams();
        if (ha5.v5) {
            layoutParams6.width = gl.M(320.0f);
            layoutParams6.height = gl.M(120.0f);
            if (ha5Var.y4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (ha5.u5) {
            layoutParams6.width = gl.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = gl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (ha5.u5 && !ha5.v5) {
            ((FrameLayout.LayoutParams) b95Var.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) w75Var.getLayoutParams()).rightMargin = gl.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = gl.M(f2);
        } else {
            ((FrameLayout.LayoutParams) b95Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) w75Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) z75Var.getLayoutParams();
        if (ha5.u5) {
            if (!((a66) z75Var.getLayoutManager()).o) {
                ((a66) z75Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = gl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = gl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((a66) z75Var.getLayoutManager()).o) {
                ((a66) z75Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = gl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = gl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        p85Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) p85Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (n85Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) n85Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(gl.M(259.0f), (i16 / 5) * 3);
        if (ha5.v5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = uv6.e(8.0f, i16 - max, 0);
        }
        if (q95Var.getPaddingTop() != e || q95Var.getPaddingBottom() != M2) {
            q95Var.setPadding(i5, e, i5, M2);
        }
        if (qoaVar2 != null) {
            int M6 = ((gl.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) qoaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - gl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) qoaVar2.getLayoutParams();
            layoutParams10.topMargin = gl.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) ha5Var.O1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (gl.M(20.0f) + layoutParams10.topMargin <= size - gl.M(231.0f)) {
                    qoaVar.setVisibility(0);
                    qoaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            qoaVar.setVisibility(4);
            qoaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - gl.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((hb5) arrayList.get(i19)).g(d85Var.b, true);
        }
        this.g0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.i0) {
            this.i0 = measuredHeight;
            ha5Var.U0(false);
        }
        ha5Var.j4.f = getMeasuredWidth();
        ha5Var.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.n0.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.n0.P1();
    }
}
