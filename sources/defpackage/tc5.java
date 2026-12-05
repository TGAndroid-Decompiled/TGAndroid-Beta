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
public final class tc5 extends bua {
    public boolean q0;
    public final RectF r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final HashMap w0;
    public final nd5 x0;

    public tc5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.x0 = nd5Var;
        this.q0 = false;
        this.r0 = new RectF();
        this.w0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nd5 nd5Var = this.x0;
        va5 va5Var = nd5Var.k1;
        eb5 eb5Var = nd5Var.a4;
        vc5 vc5Var = nd5Var.F1;
        ib5 ib5Var = nd5Var.P3;
        if (nd5Var.g4) {
            if (view == vc5Var) {
                int childCount = vc5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = vc5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ib5Var || view == va5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (nd5.r5 || ib5Var.c != 1.0f || (view != nd5Var.D1 && view != nd5Var.V1 && view != nd5Var.C1 && view != nd5Var.T2 && view != nd5Var.q3)) {
            if (nd5Var.r4 && view == ib5Var) {
                canvas.save();
                canvas.translate(eb5Var.getX() + ib5Var.getX(), eb5Var.getY() + ib5Var.getY());
                eb5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != nd5Var.o4 && view != nd5Var.T3 && view != nd5Var.I4 && (!nd5Var.Z3 || !nd5Var.V3 || (view != vc5Var && view != va5Var && view != nd5Var.R1 && view != nd5Var.g3))) {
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
        nd5 nd5Var = this.x0;
        ImageReceiver imageReceiver = nd5Var.O1;
        Drawable drawable = nd5Var.U1;
        ib5 ib5Var = nd5Var.P3;
        float f2 = nd5Var.o2 - M2;
        int M3 = pl.M(15.0f) + getMeasuredHeight();
        int i = nd5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - nd5Var.r0) / ((M2 - nd5Var.r0) - pl.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        nd5Var.J1();
        if (ib5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                lvb.s0.setColor(nd5Var.K3);
                float M4 = nd5Var.r0 + paddingTop + pl.M(24.0f);
                RectF rectF = this.r0;
                rectF.set(nd5Var.s0, nd5Var.r0 + paddingTop, getMeasuredWidth() - nd5Var.s0, M4);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
            }
            lvb.s0.setColor(Color.argb((int) (nd5Var.D1.getAlpha() * 255.0f), (int) (Color.red(nd5Var.K3) * 0.8f), (int) (Color.green(nd5Var.K3) * 0.8f), (int) (Color.blue(nd5Var.K3) * 0.8f)));
            canvas.drawRect(nd5Var.s0, 0.0f, getMeasuredWidth() - nd5Var.s0, (int) (nd5Var.f0 * 1.0f), lvb.s0);
            ec5 ec5Var = nd5Var.p2;
            if (ec5Var != null) {
                lvb.s0.setColor(ec5Var.getBackgroundColor());
                canvas.drawRect(nd5Var.s0, 0.0f, getMeasuredWidth() - nd5Var.s0, (int) (nd5Var.f0 * 1.0f), lvb.s0);
            }
        }
        if (ib5Var.c != 0.0f) {
            lvb.s0.setColor(mo2.o(lvb.w0(null, lvb.Xg, false), (int) (ib5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lvb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - pl.M(30.0f), (getMeasuredHeight() / 2.0f) - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        nd5 nd5Var = this.x0;
        mb5 mb5Var = nd5Var.o4;
        if (nd5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = nd5Var.T3.getX();
            float y2 = nd5Var.T3.getY();
            float x3 = nd5Var.T3.getX() + nd5Var.T3.getMeasuredWidth();
            float y3 = nd5Var.T3.getY() + nd5Var.T3.getMeasuredHeight();
            RectF rectF = this.r0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(mb5Var.getX(), mb5Var.getY(), mb5Var.getX() + mb5Var.getMeasuredWidth(), mb5Var.getY() + mb5Var.getMeasuredWidth() + nd5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                nd5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && nd5Var.o2 != 0.0f && motionEvent.getY() < nd5Var.o2 - pl.M(37.0f) && nd5Var.D1.getAlpha() == 0.0f && !nd5Var.U3 && nd5Var.p2 == null && !nd5Var.P3.b) {
            nd5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        nd5 nd5Var = this.x0;
        if (nd5Var.I4 != null && i == 4) {
            nd5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        nd5 nd5Var = this.x0;
        View view = nd5Var.w4;
        View view2 = nd5Var.v4;
        va5 va5Var = nd5Var.k1;
        ib5 ib5Var = nd5Var.P3;
        vc5 vc5Var = nd5Var.F1;
        if (nd5.r5 && this.u0 != nd5Var.u4 && this.v0) {
            f = vc5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.u0 = nd5Var.u4;
        ib5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ib5Var.s = false;
        nd5Var.A1();
        this.v0 = true;
        if (z2 && vc5Var.getLeft() != f) {
            float left = f - vc5Var.getLeft();
            vc5Var.setTranslationX(left);
            va5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = vc5Var.animate().translationX(0.0f).setDuration(350L);
            j63 j63Var = j63.f;
            duration.setInterpolator(j63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
            va5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(j63Var).start();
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
        nd5 nd5Var = this.x0;
        ub5 ub5Var = nd5Var.v1;
        bb5 bb5Var = nd5Var.C1;
        LinearLayout linearLayout = nd5Var.q3;
        gc5 gc5Var = nd5Var.D1;
        vf5 vf5Var = nd5Var.c4;
        td5 td5Var = nd5Var.d4;
        vg4 vg4Var = nd5Var.N1;
        cuc cucVar = nd5Var.r1;
        gta gtaVar = nd5Var.J1;
        View view = nd5Var.V1;
        View view2 = nd5Var.w4;
        View view3 = nd5Var.v4;
        ArrayList arrayList = nd5Var.N3;
        gta gtaVar2 = nd5Var.L1;
        sb5 sb5Var = nd5Var.w1;
        ArrayList arrayList2 = nd5Var.O3;
        td9 td9Var = nd5Var.b4;
        ib5 ib5Var = nd5Var.P3;
        vc5 vc5Var = nd5Var.F1;
        eb5 eb5Var = nd5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.q0 = true;
        if (View.MeasureSpec.getSize(i) > size && !pl.Q1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = nd5Var.X1;
        if (launchActivity != null && pl.H1(launchActivity)) {
            z = nd5.q5;
        }
        View.MeasureSpec.getSize(i);
        ib5Var.getClass();
        if (pl.Q1() && View.MeasureSpec.getSize(i) > size && !nd5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (nd5.q5 != z) {
            nd5.q5 = z;
            if (cucVar.getMeasuredWidth() == 0) {
                int i14 = cucVar.getLayoutParams().width;
            }
            nd5Var.V = false;
            if (nd5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            vg4Var.x1(i12);
            vc5Var.c0();
            eb5Var.c0();
            this.t0 = true;
            TextView textView = nd5Var.H1;
            if (textView != null) {
                if (!nd5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (nd5.r5 != z2) {
            nd5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            td9Var.setVisibility(i11);
            vc5Var.c0();
            eb5Var.c0();
            z3 = true;
            this.t0 = true;
        } else {
            z3 = true;
        }
        if (this.t0) {
            nd5Var.y0(z3);
            nd5Var.E1.f();
            td5Var.G(td9Var, false);
            if (nd5.r5) {
                vf5Var.I(td9Var, false);
            }
            if (nd5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            td9Var.setVisibility(i7);
            if (nd5.r5 && !ib5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            vf5Var.H(td9Var, z4, true);
            boolean z7 = nd5.r5;
            if (z7 && !ib5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            nd5Var.B4 = z5;
            if (!z7 && ib5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            td5Var.F(eb5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            eb5Var.setVisibility(i8);
            if (!nd5.r5 && ib5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            vc5Var.setVisibility(i9);
            if (nd5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            vg4Var.x1(i10);
            nd5Var.G1(false, false);
            vc5Var.c0();
            eb5Var.c0();
            pl.X3(vc5Var);
            this.t0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ib5Var.setIsTablet(nd5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((ne5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (nd5Var.d1()) {
            M = pl.M(72.0f);
        } else {
            M = pl.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ib5Var.getLayoutParams();
        if (nd5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nd5Var.Y1[i17].getLayoutParams();
            if (nd5.r5) {
                layoutParams2.rightMargin = pl.M(328.0f);
            } else {
                layoutParams2.rightMargin = pl.M(8.0f);
            }
        }
        if (td9Var != null) {
            ((FrameLayout.LayoutParams) td9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (sb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (nd5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = pl.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vc5Var.getLayoutParams();
        if (nd5.r5) {
            if (nd5Var.u4) {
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
            if (nd5.q5) {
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
        if (nd5.q5 && !nd5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (nd5.r5) {
                if (nd5Var.u4) {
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
            if (nd5.r5) {
                if (nd5Var.u4) {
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
        if (nd5.q5) {
            eb5Var.setPadding(0, pl.M(9.0f), 0, pl.M(9.0f));
        } else {
            eb5Var.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) nd5Var.k1.getLayoutParams();
        if (nd5.r5) {
            layoutParams6.width = pl.M(320.0f);
            layoutParams6.height = pl.M(120.0f);
            if (nd5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (nd5.q5) {
            layoutParams6.width = pl.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = pl.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (nd5.q5 && !nd5.r5) {
            ((FrameLayout.LayoutParams) gc5Var.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) bb5Var.getLayoutParams()).rightMargin = pl.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = pl.M(f2);
        } else {
            ((FrameLayout.LayoutParams) gc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) bb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) eb5Var.getLayoutParams();
        if (nd5.q5) {
            if (!((g96) eb5Var.getLayoutManager()).o) {
                ((g96) eb5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = pl.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = pl.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((g96) eb5Var.getLayoutManager()).o) {
                ((g96) eb5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = pl.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = pl.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ub5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ub5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (sb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) sb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(pl.M(259.0f), (i16 / 5) * 3);
        if (nd5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = wx6.e(8.0f, i16 - max, 0);
        }
        if (vc5Var.getPaddingTop() != e || vc5Var.getPaddingBottom() != M2) {
            vc5Var.setPadding(i5, e, i5, M2);
        }
        if (gtaVar2 != null) {
            int M6 = ((pl.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) gtaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - pl.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) gtaVar2.getLayoutParams();
            layoutParams10.topMargin = pl.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) nd5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (pl.M(20.0f) + layoutParams10.topMargin <= size - pl.M(231.0f)) {
                    gtaVar.setVisibility(0);
                    gtaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            gtaVar.setVisibility(4);
            gtaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - pl.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((ne5) arrayList.get(i19)).g(ib5Var.b, true);
        }
        this.q0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.s0) {
            this.s0 = measuredHeight;
            nd5Var.O0(false);
        }
        nd5Var.f4.f = getMeasuredWidth();
        nd5Var.J0();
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
