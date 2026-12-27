package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import org.telegram.ui.Components.s;
public final class ew1 extends b6b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final cw1 j0;
    public final cw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final rx1 s0;

    public ew1(rx1 rx1Var, Context context, yw5 yw5Var) {
        super(context, yw5Var);
        this.s0 = rx1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new av5(this) {
            public final ew1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(tyb tybVar, RectF rectF) {
                byte b = r2;
                tybVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        rx1 rx1Var2 = this.b.s0;
                        if (rx1Var2.E0.f1() && rx1Var2.E0.getOverScrollMode() != 2) {
                            rx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        rx1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = rx1Var2.E0.getChildCount();
                            pt1 pt1Var = rx1Var2.E0;
                            if (i < childCount) {
                                View childAt = pt1Var.getChildAt(i);
                                if (!rx1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof wf2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        wf2 wf2Var = (wf2) childAt;
                                        if (wf2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, wf2Var.c0);
                                            wf2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        rx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (wf2Var.t2()) {
                                            canvas.save();
                                            canvas.translate(wf2Var.getX(), wf2Var.getY());
                                            wf2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof zn1;
                                        pt1 pt1Var2 = rx1Var2.E0;
                                        if (z) {
                                            pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((zn1) childAt).G(canvas);
                                            canvas.restore();
                                        } else {
                                            pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                pt1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        ew1 ew1Var = this.b;
                        rx1 rx1Var3 = ew1Var.s0;
                        RectF rectF2 = ew1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, ew1Var.getWidth(), ew1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = rx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ord.k0(ord.q1(f * 0.85f, rx1Var3.getThemedColor(ord.X5))));
                            }
                            rn0.b(ew1Var.j0, canvas, rectF, rx1Var3.E0, ew1Var, i2);
                            cw cwVar = rx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, ew1Var, i3);
                            }
                            zt1 zt1Var = rx1Var3.J1;
                            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                                int childCount2 = rx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = rx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ay1) && childAt2.getVisibility() == 0) {
                                        ew1 ew1Var2 = ((ay1) childAt2).a.q1;
                                        rn0.a(ew1Var2.k0, canvas, rectF, ew1Var2, ew1Var);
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
        this.k0 = new av5(this) {
            public final ew1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(tyb tybVar, RectF rectF) {
                byte b = r2;
                tybVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        rx1 rx1Var2 = this.b.s0;
                        if (rx1Var2.E0.f1() && rx1Var2.E0.getOverScrollMode() != 2) {
                            rx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        rx1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = rx1Var2.E0.getChildCount();
                            pt1 pt1Var = rx1Var2.E0;
                            if (i < childCount) {
                                View childAt = pt1Var.getChildAt(i);
                                if (!rx1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof wf2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        wf2 wf2Var = (wf2) childAt;
                                        if (wf2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, wf2Var.c0);
                                            wf2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        rx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (wf2Var.t2()) {
                                            canvas.save();
                                            canvas.translate(wf2Var.getX(), wf2Var.getY());
                                            wf2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof zn1;
                                        pt1 pt1Var2 = rx1Var2.E0;
                                        if (z) {
                                            pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((zn1) childAt).G(canvas);
                                            canvas.restore();
                                        } else {
                                            pt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                pt1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        ew1 ew1Var = this.b;
                        rx1 rx1Var3 = ew1Var.s0;
                        RectF rectF2 = ew1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, ew1Var.getWidth(), ew1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = rx1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ord.k0(ord.q1(f * 0.85f, rx1Var3.getThemedColor(ord.X5))));
                            }
                            rn0.b(ew1Var.j0, canvas, rectF, rx1Var3.E0, ew1Var, i2);
                            cw cwVar = rx1Var3.e4;
                            if (cwVar != null) {
                                rn0.b(cwVar, canvas, rectF, cwVar, ew1Var, i3);
                            }
                            zt1 zt1Var = rx1Var3.J1;
                            if (zt1Var != null && zt1Var.getVisibility() == 0) {
                                int childCount2 = rx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = rx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ay1) && childAt2.getVisibility() == 0) {
                                        ew1 ew1Var2 = ((ay1) childAt2).a.q1;
                                        rn0.a(ew1Var2.k0, canvas, rectF, ew1Var2, ew1Var);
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
        this.l0 = new RectF();
        this.L = new dw1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        rx1 rx1Var = this.s0;
        rx1Var.q1.setTranslationY(f);
        aVar = ((e) rx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            pu1 pu1Var = rx1Var.H1;
            if (pu1Var != null) {
                i = pu1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            wu1Var.setTranslationY(i);
        }
        ns5 ns5Var = rx1Var.P1;
        if (ns5Var != null) {
            ns5Var.setTranslationY(0.0f);
        }
        ns5 ns5Var2 = rx1Var.O1;
        if (ns5Var2 != null) {
            ns5Var2.setTranslationY(0.0f);
        }
        rx1Var.j1.setTranslationY(0.0f);
        rx1Var.V.setTranslationY(0.0f);
        rx1Var.ca = 0.0f;
        rx1Var.q1.setBackgroundTranslation(0);
        s sVar = rx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        ya1 ya1Var = rx1Var.R2;
        if (ya1Var != null) {
            tn0 tn0Var = (tn0) ya1Var.b;
            tn0Var.u = 0.0f;
            tn0Var.d.invalidate();
        }
        rx1Var.setFragmentPanTranslationOffset(0);
        rx1Var.W7();
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final int J() {
        z61 z61Var = this.s0.c2;
        if (z61Var != null && z61Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        rx1 rx1Var = this.s0;
        g2f g2fVar = rx1Var.c0;
        wa5 c = g2fVar.c(drawable);
        float B = an.B(g2fVar.b(c));
        float B2 = an.B(g2fVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        rx1Var.Nc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        rx1Var.Oc = z2;
        rx1Var.R.a = c;
        fb5 fb5Var = rx1Var.N;
        if (fb5Var != null) {
            Iterator it = fb5Var.w.iterator();
            while (it.hasNext()) {
                co0 co0Var = ((eo0) it.next()).k0;
                if (co0Var != null) {
                    co0Var.h = true;
                }
            }
        }
        fb5 fb5Var2 = rx1Var.O;
        if (fb5Var2 != null) {
            Iterator it2 = fb5Var2.w.iterator();
            while (it2.hasNext()) {
                co0 co0Var2 = ((eo0) it2.next()).k0;
                if (co0Var2 != null) {
                    co0Var2.h = true;
                }
            }
        }
        i22 i22Var = rx1Var.d0;
        if (i22Var != null) {
            if (pxa.B0) {
                i = rx1Var.getThemedColor(ord.pa);
            }
            i22Var.setOverlayColor(i);
            rx1Var.d0.invalidate();
        }
        wd2 wd2Var = rx1Var.Y;
        if (wd2Var != null) {
            wd2Var.invalidate();
        }
        rx1Var.q1.invalidate();
        Iterator it3 = rx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        rx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, wf2 wf2Var, int i) {
        float f2;
        int save = canvas.save();
        rx1 rx1Var = this.s0;
        float x = wf2Var.getX() + rx1Var.E0.getLeft();
        float y = wf2Var.getY() + rx1Var.E0.getY() + wf2Var.getPaddingTop();
        if (wf2Var.a()) {
            f2 = wf2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(rx1Var.E0.getLeft(), f, rx1Var.E0.getRight(), ((((rx1Var.E0.getY() + rx1Var.E0.getMeasuredHeight()) - rx1Var.kb) - rx1Var.w.e()) - rx1Var.Jd) - an.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        wf2Var.setInvalidatesParent(true);
        if (i == 0) {
            wf2Var.C1(f2, canvas, true);
        } else if (i == 1) {
            wf2Var.j1(canvas, f2);
        } else if (i == 2) {
            if (wf2Var.getCurrentPosition() == null || (wf2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            wf2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (wf2Var.getCurrentPosition() == null || (wf2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            wf2Var.W0(canvas, f2);
            if (!z) {
                wf2Var.s1(canvas, f2, null);
            }
        } else if (i == 4 && ((wf2Var.getCurrentPosition() == null || (wf2Var.getCurrentPosition().l & 1) != 0) && rx1Var.l9 != null)) {
            float f3 = (rx1Var.g9 * rx1Var.j9) / 0.2f;
            canvas.save();
            wf2Var.x1(canvas, rx1Var.l9, f3, rx1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            wf2Var.y1(this, canvas, rx1Var.m9, rx1Var.l9, f3);
            canvas.restore();
        }
        wf2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            rx1 rx1Var = this.s0;
            if (view != rx1Var.R2 && view != rx1Var.J1 && view != rx1Var.S9 && view != rx1Var.d0 && view != rx1Var.d4 && view != rx1Var.r0 && !(view instanceof w4b)) {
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
        rx1 rx1Var = this.s0;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null && view == eu1Var.q0) {
            i22 i22Var = rx1Var.d0;
            if (i22Var != null) {
                i2 = indexOfChild(i22Var);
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
        eu1 eu1Var2 = rx1Var.e0;
        if (eu1Var2 != null && view == eu1Var2.q0) {
            ur0 ur0Var = (ur0) view;
            ur0Var.setBackgroundDrawable(rx1Var.P.c(ur0Var.c, rx1Var.I, false));
        }
        eu1 eu1Var3 = rx1Var.e0;
        if (eu1Var3 != null && view == (lVar = eu1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(rx1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        rx1 rx1Var = this.s0;
        if (rx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            rx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        av1 av1Var;
        rx1 rx1Var = this.s0;
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            r22Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (av1Var = rx1Var.ob) != null && av1Var.s) {
            av1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        rx1 rx1Var = this.s0;
        n4e n4eVar = rx1Var.r0;
        if (view != n4eVar && ((view == null || (view != this.P && view != this.Q)) && view != rx1Var.d0 && !(view instanceof w4b) && n4eVar != null)) {
            f = n4eVar.getProgress() * rx1Var.r0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public rx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(ord.oa);
        ColorDrawable colorDrawable = this.q0;
        if (colorDrawable != null && this.r0 == themedColor) {
            return colorDrawable;
        }
        ColorDrawable colorDrawable2 = new ColorDrawable(themedColor);
        this.q0 = colorDrawable2;
        this.r0 = themedColor;
        return colorDrawable2;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.s0.yb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        if (pxa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Na.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Na.g;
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
    public final void onAttachedToWindow() {
        yw5 yw5Var;
        yw5 yw5Var2;
        yw5 yw5Var3;
        pt1 pt1Var;
        super.onAttachedToWindow();
        rx1 rx1Var = this.s0;
        if (!rx1Var.yb) {
            yw5Var = ((e) rx1Var).parentLayout;
            if (yw5Var != null) {
                yw5Var2 = ((e) rx1Var).parentLayout;
                if (((ActionBarLayout) yw5Var2).b) {
                    kb kbVar = this.L;
                    yw5Var3 = ((e) rx1Var).parentLayout;
                    kbVar.b = (FrameLayout) yw5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = rx1Var.q1;
        }
        this.L.c();
        rx1Var.e0.setAdjustPanLayoutHelper(this.L);
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && ((vh7Var.s4() || vh7.X4(vh7Var.k)) && vh7Var.T == 0 && vh7.E0(vh7Var.k) == rx1Var.q6)) {
            MediaController.x().o0(rx1Var.l6(false), rx1Var.S8, rx1Var.Q8, true);
        }
        eh2 eh2Var = rx1Var.ya;
        if (eh2Var != null) {
            eh2Var.J.H();
            pn pnVar = eh2Var.p0;
            if (pnVar != null && (pt1Var = eh2Var.e0) != null) {
                pnVar.b(pt1Var);
            }
            e38.f(eh2Var.i0).b(eh2Var, 2);
        }
        rx1Var.gb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        pt1 pt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        rx1 rx1Var = this.s0;
        eh2 eh2Var = rx1Var.ya;
        if (eh2Var != null) {
            e38.f(eh2Var.i0).n(eh2Var, 2);
            eh2Var.J.J();
            pn pnVar = eh2Var.p0;
            if (pnVar != null && (pt1Var = eh2Var.e0) != null) {
                pnVar.o(pt1Var);
            }
            eh2Var.U = 0.0f;
            eh2Var.T = 0L;
            rx1Var.ya = null;
        }
        rx1Var.gb.j();
        an.h3(new wd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rx1 rx1Var;
        ya1 ya1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (ya1Var = (rx1Var = this.s0).R2) != null && ya1Var.a() && rx1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rx1 rx1Var = this.s0;
        rn0.d(rx1Var.Y8, rx1Var.fragmentView);
        rx1Var.Z8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.s0.Y4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        rx1 rx1Var = this.s0;
        rx1Var.ba = i2;
        rx1Var.W7();
        rx1Var.Y7();
    }
}
