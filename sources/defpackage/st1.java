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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.s;
public final class st1 extends cqa {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final qt1 j0;
    public final qt1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final wu1 s0;

    public st1(wu1 wu1Var, Context context, fo5 fo5Var) {
        super(context, fo5Var);
        this.s0 = wu1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new hm5(this) {
            public final st1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(thb thbVar, RectF rectF) {
                byte b = r2;
                thbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wu1 wu1Var2 = this.b.s0;
                        if (wu1Var2.E0.f1() && wu1Var2.E0.getOverScrollMode() != 2) {
                            wu1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        wu1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = wu1Var2.E0.getChildCount();
                            jr1 jr1Var = wu1Var2.E0;
                            if (i < childCount) {
                                View childAt = jr1Var.getChildAt(i);
                                if (!wu1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof hc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        hc2 hc2Var = (hc2) childAt;
                                        if (hc2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, hc2Var.c0);
                                            hc2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        wu1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (hc2Var.v2()) {
                                            canvas.save();
                                            canvas.translate(hc2Var.getX(), hc2Var.getY());
                                            hc2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof wl1;
                                        jr1 jr1Var2 = wu1Var2.E0;
                                        if (z) {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((wl1) childAt).F(canvas);
                                            canvas.restore();
                                        } else {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                jr1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        st1 st1Var = this.b;
                        wu1 wu1Var3 = st1Var.s0;
                        RectF rectF2 = st1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, st1Var.getWidth(), st1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wu1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ave.k0(ave.q1(f * 0.85f, wu1Var3.getThemedColor(ave.X5))));
                            }
                            pm0.b(st1Var.j0, canvas, rectF, wu1Var3.E0, st1Var, i2);
                            pv pvVar = wu1Var3.e4;
                            if (pvVar != null) {
                                pm0.b(pvVar, canvas, rectF, pvVar, st1Var, i3);
                            }
                            tr1 tr1Var = wu1Var3.J1;
                            if (tr1Var != null && tr1Var.getVisibility() == 0) {
                                int childCount2 = wu1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wu1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ev1) && childAt2.getVisibility() == 0) {
                                        st1 st1Var2 = ((ev1) childAt2).a.q1;
                                        pm0.a(st1Var2.k0, canvas, rectF, st1Var2, st1Var);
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
        this.k0 = new hm5(this) {
            public final st1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(thb thbVar, RectF rectF) {
                byte b = r2;
                thbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wu1 wu1Var2 = this.b.s0;
                        if (wu1Var2.E0.f1() && wu1Var2.E0.getOverScrollMode() != 2) {
                            wu1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        wu1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = wu1Var2.E0.getChildCount();
                            jr1 jr1Var = wu1Var2.E0;
                            if (i < childCount) {
                                View childAt = jr1Var.getChildAt(i);
                                if (!wu1Var2.ib(childAt, rectF)) {
                                    if (childAt instanceof hc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        hc2 hc2Var = (hc2) childAt;
                                        if (hc2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, hc2Var.c0);
                                            hc2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        wu1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (hc2Var.v2()) {
                                            canvas.save();
                                            canvas.translate(hc2Var.getX(), hc2Var.getY());
                                            hc2Var.k1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof wl1;
                                        jr1 jr1Var2 = wu1Var2.E0;
                                        if (z) {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((wl1) childAt).F(canvas);
                                            canvas.restore();
                                        } else {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                jr1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        st1 st1Var = this.b;
                        wu1 wu1Var3 = st1Var.s0;
                        RectF rectF2 = st1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, st1Var.getWidth(), st1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wu1Var3.Pd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, ave.k0(ave.q1(f * 0.85f, wu1Var3.getThemedColor(ave.X5))));
                            }
                            pm0.b(st1Var.j0, canvas, rectF, wu1Var3.E0, st1Var, i2);
                            pv pvVar = wu1Var3.e4;
                            if (pvVar != null) {
                                pm0.b(pvVar, canvas, rectF, pvVar, st1Var, i3);
                            }
                            tr1 tr1Var = wu1Var3.J1;
                            if (tr1Var != null && tr1Var.getVisibility() == 0) {
                                int childCount2 = wu1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wu1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof ev1) && childAt2.getVisibility() == 0) {
                                        st1 st1Var2 = ((ev1) childAt2).a.q1;
                                        pm0.a(st1Var2.k0, canvas, rectF, st1Var2, st1Var);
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
        this.L = new rt1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        wu1 wu1Var = this.s0;
        wu1Var.q1.setTranslationY(f);
        aVar = ((e) wu1Var).actionBar;
        aVar.setTranslationY(0.0f);
        ms1 ms1Var = wu1Var.fc;
        if (ms1Var != null) {
            gs1 gs1Var = wu1Var.H1;
            if (gs1Var != null) {
                i = gs1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            ms1Var.setTranslationY(i);
        }
        wj5 wj5Var = wu1Var.P1;
        if (wj5Var != null) {
            wj5Var.setTranslationY(0.0f);
        }
        wj5 wj5Var2 = wu1Var.O1;
        if (wj5Var2 != null) {
            wj5Var2.setTranslationY(0.0f);
        }
        wu1Var.j1.setTranslationY(0.0f);
        wu1Var.V.setTranslationY(0.0f);
        wu1Var.ca = 0.0f;
        wu1Var.q1.setBackgroundTranslation(0);
        s sVar = wu1Var.u3;
        if (sVar != null) {
            sVar.B0 = 0.0f;
            sVar.f0();
        }
        i91 i91Var = wu1Var.R2;
        if (i91Var != null) {
            rm0 rm0Var = (rm0) i91Var.b;
            rm0Var.u = 0.0f;
            rm0Var.d.invalidate();
        }
        wu1Var.setFragmentPanTranslationOffset(0);
        wu1Var.W7();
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
        l51 l51Var = this.s0.c2;
        if (l51Var != null && l51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        wu1 wu1Var = this.s0;
        f4g f4gVar = wu1Var.c0;
        b45 c = f4gVar.c(drawable);
        float B = pm.B(f4gVar.b(c));
        float B2 = pm.B(f4gVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        wu1Var.Nc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        wu1Var.Oc = z2;
        wu1Var.R.a = c;
        k45 k45Var = wu1Var.N;
        if (k45Var != null) {
            Iterator it = k45Var.w.iterator();
            while (it.hasNext()) {
                an0 an0Var = ((cn0) it.next()).k0;
                if (an0Var != null) {
                    an0Var.h = true;
                }
            }
        }
        k45 k45Var2 = wu1Var.O;
        if (k45Var2 != null) {
            Iterator it2 = k45Var2.w.iterator();
            while (it2.hasNext()) {
                an0 an0Var2 = ((cn0) it2.next()).k0;
                if (an0Var2 != null) {
                    an0Var2.h = true;
                }
            }
        }
        kz1 kz1Var = wu1Var.d0;
        if (kz1Var != null) {
            if (oia.B0) {
                i = wu1Var.getThemedColor(ave.pa);
            }
            kz1Var.setOverlayColor(i);
            wu1Var.d0.invalidate();
        }
        ma2 ma2Var = wu1Var.Y;
        if (ma2Var != null) {
            ma2Var.invalidate();
        }
        wu1Var.q1.invalidate();
        Iterator it3 = wu1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        wu1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, hc2 hc2Var, int i) {
        float f2;
        int save = canvas.save();
        wu1 wu1Var = this.s0;
        float x = hc2Var.getX() + wu1Var.E0.getLeft();
        float y = hc2Var.getY() + wu1Var.E0.getY() + hc2Var.getPaddingTop();
        if (hc2Var.a()) {
            f2 = hc2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(wu1Var.E0.getLeft(), f, wu1Var.E0.getRight(), ((((wu1Var.E0.getY() + wu1Var.E0.getMeasuredHeight()) - wu1Var.kb) - wu1Var.w.e()) - wu1Var.Jd) - pm.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        hc2Var.setInvalidatesParent(true);
        if (i == 0) {
            hc2Var.D1(f2, canvas, true);
        } else if (i == 1) {
            hc2Var.j1(canvas, f2);
        } else if (i == 2) {
            if (hc2Var.getCurrentPosition() == null || (hc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            hc2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (hc2Var.getCurrentPosition() == null || (hc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            hc2Var.W0(canvas, f2);
            if (!z) {
                hc2Var.s1(canvas, f2, null);
            }
        } else if (i == 4 && ((hc2Var.getCurrentPosition() == null || (hc2Var.getCurrentPosition().l & 1) != 0) && wu1Var.l9 != null)) {
            float f3 = (wu1Var.g9 * wu1Var.j9) / 0.2f;
            canvas.save();
            hc2Var.x1(canvas, wu1Var.l9, f3, wu1Var.h9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            hc2Var.y1(this, canvas, wu1Var.m9, wu1Var.l9, f3);
            canvas.restore();
        }
        hc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            wu1 wu1Var = this.s0;
            if (view != wu1Var.R2 && view != wu1Var.J1 && view != wu1Var.S9 && view != wu1Var.d0 && view != wu1Var.d4 && view != wu1Var.r0 && !(view instanceof yoa)) {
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
        wu1 wu1Var = this.s0;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null && view == xr1Var.q0) {
            kz1 kz1Var = wu1Var.d0;
            if (kz1Var != null) {
                i2 = indexOfChild(kz1Var);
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
        xr1 xr1Var2 = wu1Var.e0;
        if (xr1Var2 != null && view == xr1Var2.q0) {
            oq0 oq0Var = (oq0) view;
            oq0Var.setBackgroundDrawable(wu1Var.P.c(oq0Var.c, wu1Var.I, false));
        }
        xr1 xr1Var3 = wu1Var.e0;
        if (xr1Var3 != null && view == (lVar = xr1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(wu1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        wu1 wu1Var = this.s0;
        if (wu1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            wu1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        qs1 qs1Var;
        wu1 wu1Var = this.s0;
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            tz1Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (qs1Var = wu1Var.ob) != null && qs1Var.s) {
            qs1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        wu1 wu1Var = this.s0;
        b7f b7fVar = wu1Var.r0;
        if (view != b7fVar && ((view == null || (view != this.P && view != this.Q)) && view != wu1Var.d0 && !(view instanceof yoa) && b7fVar != null)) {
            f = b7fVar.getProgress() * wu1Var.r0.getContentWidth();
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

    public wu1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(ave.oa);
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
        if (oia.B0) {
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
        ibd ibdVar = this.s0.Na.g;
        if (ibdVar == null) {
            return super.getNewDrawableMotion();
        }
        jbd jbdVar = ibdVar.settings;
        if (jbdVar != null && jbdVar.motion) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        fo5 fo5Var;
        fo5 fo5Var2;
        fo5 fo5Var3;
        jr1 jr1Var;
        super.onAttachedToWindow();
        wu1 wu1Var = this.s0;
        if (!wu1Var.yb) {
            fo5Var = ((e) wu1Var).parentLayout;
            if (fo5Var != null) {
                fo5Var2 = ((e) wu1Var).parentLayout;
                if (((ActionBarLayout) fo5Var2).b) {
                    kb kbVar = this.L;
                    fo5Var3 = ((e) wu1Var).parentLayout;
                    kbVar.b = (FrameLayout) fo5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = wu1Var.q1;
        }
        this.L.c();
        wu1Var.e0.setAdjustPanLayoutHelper(this.L);
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null && ((z77Var.u4() || z77.Z4(z77Var.k)) && z77Var.T == 0 && z77.E0(z77Var.k) == wu1Var.q6)) {
            MediaController.x().o0(wu1Var.l6(false), wu1Var.S8, wu1Var.Q8, true);
        }
        md2 md2Var = wu1Var.ya;
        if (md2Var != null) {
            md2Var.J.H();
            en enVar = md2Var.p0;
            if (enVar != null && (jr1Var = md2Var.e0) != null) {
                enVar.b(jr1Var);
            }
            ws7.f(md2Var.i0).b(md2Var, 2);
        }
        wu1Var.gb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        jr1 jr1Var;
        super.onDetachedFromWindow();
        this.L.d();
        wu1 wu1Var = this.s0;
        md2 md2Var = wu1Var.ya;
        if (md2Var != null) {
            ws7.f(md2Var.i0).n(md2Var, 2);
            md2Var.J.J();
            en enVar = md2Var.p0;
            if (enVar != null && (jr1Var = md2Var.e0) != null) {
                enVar.o(jr1Var);
            }
            md2Var.U = 0.0f;
            md2Var.T = 0L;
            wu1Var.ya = null;
        }
        wu1Var.gb.j();
        pm.h3(new ud((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wu1 wu1Var;
        i91 i91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (i91Var = (wu1Var = this.s0).R2) != null && i91Var.a() && wu1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        wu1 wu1Var = this.s0;
        pm0.d(wu1Var.Y8, wu1Var.fragmentView);
        wu1Var.Z8.d();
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
        wu1 wu1Var = this.s0;
        wu1Var.ba = i2;
        wu1Var.W7();
        wu1Var.Y7();
    }
}
