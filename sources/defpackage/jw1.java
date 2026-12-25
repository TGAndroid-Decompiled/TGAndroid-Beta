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
public final class jw1 extends j5b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final hw1 j0;
    public final hw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final wx1 s0;

    public jw1(wx1 wx1Var, Context context, dx5 dx5Var) {
        super(context, dx5Var);
        this.s0 = wx1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new fv5(this) {
            public final jw1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(txb txbVar, RectF rectF) {
                byte b = r2;
                txbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wx1 wx1Var2 = this.b.s0;
                        if (wx1Var2.E0.f1() && wx1Var2.E0.getOverScrollMode() != 2) {
                            wx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        wx1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = wx1Var2.E0.getChildCount();
                            tt1 tt1Var = wx1Var2.E0;
                            if (i < childCount) {
                                View childAt = tt1Var.getChildAt(i);
                                if (!wx1Var2.fb(childAt, rectF)) {
                                    if (childAt instanceof dg2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        dg2 dg2Var = (dg2) childAt;
                                        if (dg2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, dg2Var.c0);
                                            dg2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        wx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (dg2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(dg2Var.getX(), dg2Var.getY());
                                            dg2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof do1;
                                        tt1 tt1Var2 = wx1Var2.E0;
                                        if (z) {
                                            tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((do1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                tt1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        jw1 jw1Var = this.b;
                        wx1 wx1Var3 = jw1Var.s0;
                        RectF rectF2 = jw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, jw1Var.getWidth(), jw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, d7c.k0(d7c.q1(f * 0.85f, wx1Var3.getThemedColor(d7c.X5))));
                            }
                            un0.b(jw1Var.j0, canvas, rectF, wx1Var3.E0, jw1Var, i2);
                            ew ewVar = wx1Var3.e4;
                            if (ewVar != null) {
                                un0.b(ewVar, canvas, rectF, ewVar, jw1Var, i3);
                            }
                            eu1 eu1Var = wx1Var3.J1;
                            if (eu1Var != null && eu1Var.getVisibility() == 0) {
                                int childCount2 = wx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof fy1) && childAt2.getVisibility() == 0) {
                                        jw1 jw1Var2 = ((fy1) childAt2).a.q1;
                                        un0.a(jw1Var2.k0, canvas, rectF, jw1Var2, jw1Var);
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
        this.k0 = new fv5(this) {
            public final jw1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(txb txbVar, RectF rectF) {
                byte b = r2;
                txbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        wx1 wx1Var2 = this.b.s0;
                        if (wx1Var2.E0.f1() && wx1Var2.E0.getOverScrollMode() != 2) {
                            wx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        wx1Var2.E0.I1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = wx1Var2.E0.getChildCount();
                            tt1 tt1Var = wx1Var2.E0;
                            if (i < childCount) {
                                View childAt = tt1Var.getChildAt(i);
                                if (!wx1Var2.fb(childAt, rectF)) {
                                    if (childAt instanceof dg2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        dg2 dg2Var = (dg2) childAt;
                                        if (dg2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, dg2Var.c0);
                                            dg2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        wx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (dg2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(dg2Var.getX(), dg2Var.getY());
                                            dg2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof do1;
                                        tt1 tt1Var2 = wx1Var2.E0;
                                        if (z) {
                                            tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((do1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            tt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                tt1Var.J1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        jw1 jw1Var = this.b;
                        wx1 wx1Var3 = jw1Var.s0;
                        RectF rectF2 = jw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, jw1Var.getWidth(), jw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = wx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, d7c.k0(d7c.q1(f * 0.85f, wx1Var3.getThemedColor(d7c.X5))));
                            }
                            un0.b(jw1Var.j0, canvas, rectF, wx1Var3.E0, jw1Var, i2);
                            ew ewVar = wx1Var3.e4;
                            if (ewVar != null) {
                                un0.b(ewVar, canvas, rectF, ewVar, jw1Var, i3);
                            }
                            eu1 eu1Var = wx1Var3.J1;
                            if (eu1Var != null && eu1Var.getVisibility() == 0) {
                                int childCount2 = wx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = wx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof fy1) && childAt2.getVisibility() == 0) {
                                        jw1 jw1Var2 = ((fy1) childAt2).a.q1;
                                        un0.a(jw1Var2.k0, canvas, rectF, jw1Var2, jw1Var);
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
        this.L = new iw1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        wx1 wx1Var = this.s0;
        wx1Var.q1.setTranslationY(f);
        aVar = ((e) wx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        bv1 bv1Var = wx1Var.ec;
        if (bv1Var != null) {
            uu1 uu1Var = wx1Var.H1;
            if (uu1Var != null) {
                i = uu1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            bv1Var.setTranslationY(i);
        }
        ss5 ss5Var = wx1Var.P1;
        if (ss5Var != null) {
            ss5Var.setTranslationY(0.0f);
        }
        ss5 ss5Var2 = wx1Var.O1;
        if (ss5Var2 != null) {
            ss5Var2.setTranslationY(0.0f);
        }
        wx1Var.j1.setTranslationY(0.0f);
        wx1Var.V.setTranslationY(0.0f);
        wx1Var.ba = 0.0f;
        wx1Var.q1.setBackgroundTranslation(0);
        s sVar = wx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.f0();
        }
        cb1 cb1Var = wx1Var.R2;
        if (cb1Var != null) {
            wn0 wn0Var = (wn0) cb1Var.b;
            wn0Var.u = 0.0f;
            wn0Var.d.invalidate();
        }
        wx1Var.setFragmentPanTranslationOffset(0);
        wx1Var.T7();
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
        d71 d71Var = this.s0.c2;
        if (d71Var != null && d71Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        wx1 wx1Var = this.s0;
        phd phdVar = wx1Var.c0;
        ab5 c = phdVar.c(drawable);
        float B = cn.B(phdVar.b(c));
        float B2 = cn.B(phdVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        wx1Var.Mc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        wx1Var.Nc = z2;
        wx1Var.R.a = c;
        jb5 jb5Var = wx1Var.N;
        if (jb5Var != null) {
            Iterator it = jb5Var.w.iterator();
            while (it.hasNext()) {
                fo0 fo0Var = ((ho0) it.next()).k0;
                if (fo0Var != null) {
                    fo0Var.h = true;
                }
            }
        }
        jb5 jb5Var2 = wx1Var.O;
        if (jb5Var2 != null) {
            Iterator it2 = jb5Var2.w.iterator();
            while (it2.hasNext()) {
                fo0 fo0Var2 = ((ho0) it2.next()).k0;
                if (fo0Var2 != null) {
                    fo0Var2.h = true;
                }
            }
        }
        n22 n22Var = wx1Var.d0;
        if (n22Var != null) {
            if (xwa.B0) {
                i = wx1Var.getThemedColor(d7c.pa);
            }
            n22Var.setOverlayColor(i);
            wx1Var.d0.invalidate();
        }
        de2 de2Var = wx1Var.Y;
        if (de2Var != null) {
            de2Var.invalidate();
        }
        wx1Var.q1.invalidate();
        Iterator it3 = wx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        wx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, dg2 dg2Var, int i) {
        float f2;
        int save = canvas.save();
        wx1 wx1Var = this.s0;
        float x = dg2Var.getX() + wx1Var.E0.getLeft();
        float y = dg2Var.getY() + wx1Var.E0.getY() + dg2Var.getPaddingTop();
        if (dg2Var.a()) {
            f2 = dg2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(wx1Var.E0.getLeft(), f, wx1Var.E0.getRight(), ((((wx1Var.E0.getY() + wx1Var.E0.getMeasuredHeight()) - wx1Var.jb) - wx1Var.w.e()) - wx1Var.Id) - cn.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        dg2Var.setInvalidatesParent(true);
        if (i == 0) {
            dg2Var.B1(f2, canvas, true);
        } else if (i == 1) {
            dg2Var.i1(canvas, f2);
        } else if (i == 2) {
            if (dg2Var.getCurrentPosition() == null || (dg2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            dg2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (dg2Var.getCurrentPosition() == null || (dg2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            dg2Var.W0(canvas, f2);
            if (!z) {
                dg2Var.r1(canvas, f2, null);
            }
        } else if (i == 4 && ((dg2Var.getCurrentPosition() == null || (dg2Var.getCurrentPosition().l & 1) != 0) && wx1Var.k9 != null)) {
            float f3 = (wx1Var.f9 * wx1Var.i9) / 0.2f;
            canvas.save();
            dg2Var.w1(canvas, wx1Var.k9, f3, wx1Var.g9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            dg2Var.x1(this, canvas, wx1Var.l9, wx1Var.k9, f3);
            canvas.restore();
        }
        dg2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            wx1 wx1Var = this.s0;
            if (view != wx1Var.R2 && view != wx1Var.J1 && view != wx1Var.R9 && view != wx1Var.d0 && view != wx1Var.d4 && view != wx1Var.r0 && !(view instanceof e4b)) {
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
        wx1 wx1Var = this.s0;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null && view == ju1Var.q0) {
            n22 n22Var = wx1Var.d0;
            if (n22Var != null) {
                i2 = indexOfChild(n22Var);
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
        ju1 ju1Var2 = wx1Var.e0;
        if (ju1Var2 != null && view == ju1Var2.q0) {
            yr0 yr0Var = (yr0) view;
            yr0Var.setBackgroundDrawable(wx1Var.P.c(yr0Var.c, wx1Var.I, false));
        }
        ju1 ju1Var3 = wx1Var.e0;
        if (ju1Var3 != null && view == (lVar = ju1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(wx1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        wx1 wx1Var = this.s0;
        if (wx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            wx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        fv1 fv1Var;
        wx1 wx1Var = this.s0;
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            w22Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (fv1Var = wx1Var.nb) != null && fv1Var.s) {
            fv1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        wx1 wx1Var = this.s0;
        zjc zjcVar = wx1Var.r0;
        if (view != zjcVar && ((view == null || (view != this.P && view != this.Q)) && view != wx1Var.d0 && !(view instanceof e4b) && zjcVar != null)) {
            f = zjcVar.getProgress() * wx1Var.r0.getContentWidth();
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

    public wx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(d7c.oa);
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
        if (this.s0.xb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public Drawable getNewDrawable() {
        if (xwa.B0) {
            return getCompactBackground();
        }
        Drawable m = this.s0.Ma.m();
        if (m != null) {
            return m;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.s0.Ma.g;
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
        dx5 dx5Var;
        dx5 dx5Var2;
        dx5 dx5Var3;
        tt1 tt1Var;
        super.onAttachedToWindow();
        wx1 wx1Var = this.s0;
        if (!wx1Var.xb) {
            dx5Var = ((e) wx1Var).parentLayout;
            if (dx5Var != null) {
                dx5Var2 = ((e) wx1Var).parentLayout;
                if (((ActionBarLayout) dx5Var2).b) {
                    kb kbVar = this.L;
                    dx5Var3 = ((e) wx1Var).parentLayout;
                    kbVar.b = (FrameLayout) dx5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = wx1Var.q1;
        }
        this.L.c();
        wx1Var.e0.setAdjustPanLayoutHelper(this.L);
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && ((qh7Var.s4() || qh7.X4(qh7Var.k)) && qh7Var.T == 0 && qh7.E0(qh7Var.k) == wx1Var.p6)) {
            MediaController.x().o0(wx1Var.k6(false), wx1Var.R8, wx1Var.P8, true);
        }
        lh2 lh2Var = wx1Var.xa;
        if (lh2Var != null) {
            lh2Var.J.H();
            rn rnVar = lh2Var.p0;
            if (rnVar != null && (tt1Var = lh2Var.e0) != null) {
                rnVar.b(tt1Var);
            }
            v28.f(lh2Var.i0).b(lh2Var, 2);
        }
        wx1Var.fb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        tt1 tt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        wx1 wx1Var = this.s0;
        lh2 lh2Var = wx1Var.xa;
        if (lh2Var != null) {
            v28.f(lh2Var.i0).n(lh2Var, 2);
            lh2Var.J.J();
            rn rnVar = lh2Var.p0;
            if (rnVar != null && (tt1Var = lh2Var.e0) != null) {
                rnVar.o(tt1Var);
            }
            lh2Var.U = 0.0f;
            lh2Var.T = 0L;
            wx1Var.xa = null;
        }
        wx1Var.fb.j();
        cn.g3(new wd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wx1 wx1Var;
        cb1 cb1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (cb1Var = (wx1Var = this.s0).R2) != null && cb1Var.a() && wx1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        wx1 wx1Var = this.s0;
        un0.d(wx1Var.X8, wx1Var.fragmentView);
        wx1Var.Y8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.s0.X4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        wx1 wx1Var = this.s0;
        wx1Var.aa = i2;
        wx1Var.T7();
        wx1Var.V7();
    }
}
