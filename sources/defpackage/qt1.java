package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.r;
public final class qt1 extends rqa {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final cv1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final ot1 v0;
    public final ot1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    public qt1(cv1 cv1Var, Context context, zm5 zm5Var) {
        super(context, zm5Var);
        this.D0 = cv1Var;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new bl5(this) {
            public final qt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(oib oibVar, RectF rectF) {
                byte b = r2;
                oibVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.D0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        cv1Var2.A0.C1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cv1Var2.A0.getChildCount();
                            yq1 yq1Var = cv1Var2.A0;
                            if (i < childCount) {
                                View childAt = yq1Var.getChildAt(i);
                                if (!cv1Var2.Wa(childAt, rectF)) {
                                    if (childAt instanceof fc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        fc2 fc2Var = (fc2) childAt;
                                        if (fc2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, fc2Var.W);
                                            fc2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (fc2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(fc2Var.getX(), fc2Var.getY());
                                            fc2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fl1;
                                        yq1 yq1Var2 = cv1Var2.A0;
                                        if (z) {
                                            yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fl1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                yq1Var.D1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qt1 qt1Var = this.b;
                        cv1 cv1Var3 = qt1Var.D0;
                        RectF rectF2 = qt1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, xrb.l0(xrb.p1(f * 0.85f, cv1Var3.getThemedColor(xrb.d6))));
                            }
                            uk0.b(qt1Var.v0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
                            fu fuVar = cv1Var3.a4;
                            if (fuVar != null) {
                                uk0.b(fuVar, canvas, rectF, fuVar, qt1Var, i3);
                            }
                            kr1 kr1Var = cv1Var3.F1;
                            if (kr1Var != null && kr1Var.getVisibility() == 0) {
                                int childCount2 = cv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kv1) && childAt2.getVisibility() == 0) {
                                        qt1 qt1Var2 = ((kv1) childAt2).a.m1;
                                        uk0.a(qt1Var2.w0, canvas, rectF, qt1Var2, qt1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.w0 = new bl5(this) {
            public final qt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(oib oibVar, RectF rectF) {
                byte b = r2;
                oibVar.b = true;
            }

            @Override
            public final void f(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.D0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.f(canvas, rectF);
                            return;
                        }
                        cv1Var2.A0.C1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cv1Var2.A0.getChildCount();
                            yq1 yq1Var = cv1Var2.A0;
                            if (i < childCount) {
                                View childAt = yq1Var.getChildAt(i);
                                if (!cv1Var2.Wa(childAt, rectF)) {
                                    if (childAt instanceof fc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        fc2 fc2Var = (fc2) childAt;
                                        if (fc2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, fc2Var.W);
                                            fc2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (fc2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(fc2Var.getX(), fc2Var.getY());
                                            fc2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fl1;
                                        yq1 yq1Var2 = cv1Var2.A0;
                                        if (z) {
                                            yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fl1) childAt).K(canvas);
                                            canvas.restore();
                                        } else {
                                            yq1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                yq1Var.D1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qt1 qt1Var = this.b;
                        cv1 cv1Var3 = qt1Var.D0;
                        RectF rectF2 = qt1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, xrb.l0(xrb.p1(f * 0.85f, cv1Var3.getThemedColor(xrb.d6))));
                            }
                            uk0.b(qt1Var.v0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
                            fu fuVar = cv1Var3.a4;
                            if (fuVar != null) {
                                uk0.b(fuVar, canvas, rectF, fuVar, qt1Var, i3);
                            }
                            kr1 kr1Var = cv1Var3.F1;
                            if (kr1Var != null && kr1Var.getVisibility() == 0) {
                                int childCount2 = cv1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cv1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kv1) && childAt2.getVisibility() == 0) {
                                        qt1 qt1Var2 = ((kv1) childAt2).a.m1;
                                        uk0.a(qt1Var2.w0, canvas, rectF, qt1Var2, qt1Var);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.x0 = new RectF();
        this.I = new pt1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        cv1 cv1Var = this.D0;
        cv1Var.m1.setTranslationY(f);
        aVar = ((e) cv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        is1 is1Var = cv1Var.Qb;
        if (is1Var != null) {
            bs1 bs1Var = cv1Var.D1;
            if (bs1Var != null) {
                i = bs1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            is1Var.setTranslationY(i);
        }
        ni5 ni5Var = cv1Var.L1;
        if (ni5Var != null) {
            ni5Var.setTranslationY(0.0f);
        }
        ni5 ni5Var2 = cv1Var.K1;
        if (ni5Var2 != null) {
            ni5Var2.setTranslationY(0.0f);
        }
        cv1Var.f1.setTranslationY(0.0f);
        cv1Var.R.setTranslationY(0.0f);
        cv1Var.V9 = 0.0f;
        cv1Var.W9 = 0.0f;
        cv1Var.m1.setBackgroundTranslation(0);
        r rVar = cv1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        b81 b81Var = cv1Var.N2;
        if (b81Var != null) {
            wk0 wk0Var = (wk0) b81Var.b;
            wk0Var.u = 0.0f;
            wk0Var.d.invalidate();
        }
        cv1Var.setFragmentPanTranslationOffset(0);
        cv1Var.M7();
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int Q() {
        g41 g41Var = this.D0.Y1;
        if (g41Var != null && g41Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.Q();
    }

    @Override
    public final void T(Drawable drawable) {
        boolean z;
        boolean z2;
        cv1 cv1Var = this.D0;
        ozc ozcVar = cv1Var.Y;
        if (drawable instanceof sj7) {
            ((sj7) drawable).o();
        }
        e15 c = ozcVar.c(drawable);
        float B = hl.B(ozcVar.b(c));
        float B2 = hl.B(ozcVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        cv1Var.wc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        cv1Var.xc = z2;
        cv1Var.N.a = c;
        j15 j15Var = cv1Var.J;
        if (j15Var != null) {
            Iterator it = j15Var.w.iterator();
            while (it.hasNext()) {
                hl0 hl0Var = ((jl0) it.next()).h0;
                if (hl0Var != null) {
                    hl0Var.h = true;
                }
            }
        }
        j15 j15Var2 = cv1Var.K;
        if (j15Var2 != null) {
            Iterator it2 = j15Var2.w.iterator();
            while (it2.hasNext()) {
                hl0 hl0Var2 = ((jl0) it2.next()).h0;
                if (hl0Var2 != null) {
                    hl0Var2.h = true;
                }
            }
        }
        mz1 mz1Var = cv1Var.Z;
        if (mz1Var != null) {
            if (cv1Var.S7()) {
                i = cv1Var.getThemedColor(xrb.va);
            }
            mz1Var.setOverlayColor(i);
            cv1Var.Z.invalidate();
        }
        ha2 ha2Var = cv1Var.U;
        if (ha2Var != null) {
            ha2Var.invalidate();
        }
        cv1Var.m1.invalidate();
        Iterator it3 = cv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, fc2 fc2Var, int i) {
        float f2;
        int save = canvas.save();
        cv1 cv1Var = this.D0;
        float x = fc2Var.getX() + cv1Var.A0.getLeft();
        float y = fc2Var.getY() + cv1Var.A0.getY() + fc2Var.getPaddingTop();
        if (fc2Var.a()) {
            f2 = fc2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(cv1Var.A0.getLeft(), f, cv1Var.A0.getRight(), ((((cv1Var.A0.getY() + cv1Var.A0.getMeasuredHeight()) - cv1Var.ab) - cv1Var.w.e()) - cv1Var.sd) - hl.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        fc2Var.setInvalidatesParent(true);
        if (i == 0) {
            fc2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            fc2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (fc2Var.getCurrentPosition() == null || (fc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            fc2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (fc2Var.getCurrentPosition() == null || (fc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            fc2Var.V0(canvas, f2);
            if (!z) {
                fc2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((fc2Var.getCurrentPosition() == null || (fc2Var.getCurrentPosition().l & 1) != 0) && cv1Var.e9 != null)) {
            float f3 = (cv1Var.Z8 * cv1Var.c9) / 0.2f;
            canvas.save();
            fc2Var.u1(canvas, cv1Var.e9, f3, cv1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            fc2Var.v1(this, canvas, cv1Var.f9, cv1Var.e9, f3);
            canvas.restore();
        }
        fc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean Z(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.Z(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean a0(View view) {
        if (view != this.M) {
            cv1 cv1Var = this.D0;
            if (view != cv1Var.N2 && view != cv1Var.F1 && view != cv1Var.L9 && view != cv1Var.Z && view != cv1Var.Z3 && view != cv1Var.n0 && !(view instanceof mpa)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        int i2;
        cv1 cv1Var = this.D0;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null && view == pr1Var.n0) {
            mz1 mz1Var = cv1Var.Z;
            if (mz1Var != null) {
                i2 = indexOfChild(mz1Var);
            } else {
                i2 = -1;
            }
            if (i2 >= 0) {
                i = i2;
            }
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
        pr1 pr1Var2 = cv1Var.a0;
        if (pr1Var2 != null && view == pr1Var2.n0) {
            ap0 ap0Var = (ap0) view;
            ap0Var.setBackgroundDrawable(cv1Var.L.c(ap0Var.c, cv1Var.E, false));
        }
        pr1 pr1Var3 = cv1Var.a0;
        if (pr1Var3 != null && view == (lVar = pr1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(cv1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        cv1 cv1Var = this.D0;
        if (cv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ms1 ms1Var;
        cv1 cv1Var = this.D0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ms1Var = cv1Var.eb) != null && ms1Var.s) {
            ms1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        cv1 cv1Var = this.D0;
        l4c l4cVar = cv1Var.n0;
        if (view != l4cVar && view != this.M && view != cv1Var.Z && !(view instanceof mpa) && l4cVar != null) {
            f = l4cVar.getProgress() * cv1Var.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return Z(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean Z = Z(canvas, view, j);
        canvas.restore();
        return Z;
    }

    @Override
    public float getBottomOffset() {
        return this.D0.A0.getBottom();
    }

    public cv1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(xrb.ua);
        ColorDrawable colorDrawable = this.C0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.C0 = new ColorDrawable(themedColor);
        }
        return this.C0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.D0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public float getListTranslationY() {
        return this.D0.A0.getTranslationY();
    }

    @Override
    public Drawable getNewDrawable() {
        cv1 cv1Var = this.D0;
        if (cv1Var.S7()) {
            return getCompactBackground();
        }
        Drawable l = cv1Var.Da.l();
        if (l != null) {
            return l;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.D0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        if (wallPaperSettings != null && wallPaperSettings.motion) {
            return true;
        }
        return false;
    }

    @Override
    public int getScrollOffset() {
        return this.D0.A0.computeVerticalScrollOffset();
    }

    @Override
    public final void onAttachedToWindow() {
        zm5 zm5Var;
        zm5 zm5Var2;
        zm5 zm5Var3;
        yq1 yq1Var;
        super.onAttachedToWindow();
        cv1 cv1Var = this.D0;
        if (!cv1Var.ob) {
            zm5Var = ((e) cv1Var).parentLayout;
            if (zm5Var != null) {
                zm5Var2 = ((e) cv1Var).parentLayout;
                if (((ActionBarLayout) zm5Var2).b) {
                    hb hbVar = this.I;
                    zm5Var3 = ((e) cv1Var).parentLayout;
                    hbVar.b = (FrameLayout) zm5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = cv1Var.m1;
        }
        this.I.c();
        cv1Var.a0.setAdjustPanLayoutHelper(this.I);
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && ((a77Var.g4() || a77.K4(a77Var.k)) && a77Var.T == 0 && a77.B0(a77Var.k) == cv1Var.l6)) {
            MediaController.z().s0(cv1Var.d6(false), cv1Var.M8, cv1Var.K8, true);
        }
        jd2 jd2Var = cv1Var.oa;
        if (jd2Var != null) {
            jd2Var.G.I();
            wl wlVar = jd2Var.l0;
            if (wlVar != null && (yq1Var = jd2Var.b0) != null) {
                wlVar.b(yq1Var);
            }
            lq7.f(jd2Var.f0).b(jd2Var, 2);
        }
        cv1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        yq1 yq1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cv1 cv1Var = this.D0;
        jd2 jd2Var = cv1Var.oa;
        if (jd2Var != null) {
            lq7.f(jd2Var.f0).n(jd2Var, 2);
            jd2Var.G.K();
            wl wlVar = jd2Var.l0;
            if (wlVar != null && (yq1Var = jd2Var.b0) != null) {
                wlVar.o(yq1Var);
            }
            jd2Var.R = 0.0f;
            jd2Var.Q = 0L;
            cv1Var.oa = null;
        }
        cv1Var.Wa.j();
        hl.d3(new kc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cv1 cv1Var;
        b81 b81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (b81Var = (cv1Var = this.D0).N2) != null && b81Var.a() && cv1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cv1 cv1Var = this.D0;
        uk0.c(cv1Var.R8, cv1Var.fragmentView);
        cv1Var.S8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.D0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        cv1 cv1Var = this.D0;
        cv1Var.U9 = i2;
        cv1Var.M7();
        cv1Var.O7();
    }

    @Override
    public final void L() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
