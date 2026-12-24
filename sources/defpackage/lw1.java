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
public final class lw1 extends i6b {
    public int a0;
    public int b0;
    public int c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public Paint h0;
    public int i0;
    public final jw1 j0;
    public final jw1 k0;
    public final RectF l0;
    public float m0;
    public float n0;
    public long o0;
    public boolean p0;
    public ColorDrawable q0;
    public int r0;
    public final yx1 s0;

    public lw1(yx1 yx1Var, Context context, hx5 hx5Var) {
        super(context, hx5Var);
        this.s0 = yx1Var;
        this.a0 = 0;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.j0 = new jv5(this) {
            public final lw1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(zyb zybVar, RectF rectF) {
                byte b = r2;
                zybVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yx1 yx1Var2 = this.b.s0;
                        if (yx1Var2.E0.f1() && yx1Var2.E0.getOverScrollMode() != 2) {
                            yx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        yx1Var2.E0.H1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = yx1Var2.E0.getChildCount();
                            vt1 vt1Var = yx1Var2.E0;
                            if (i < childCount) {
                                View childAt = vt1Var.getChildAt(i);
                                if (!yx1Var2.eb(childAt, rectF)) {
                                    if (childAt instanceof eg2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        eg2 eg2Var = (eg2) childAt;
                                        if (eg2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, eg2Var.c0);
                                            eg2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (eg2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(eg2Var.getX(), eg2Var.getY());
                                            eg2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fo1;
                                        vt1 vt1Var2 = yx1Var2.E0;
                                        if (z) {
                                            vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fo1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                vt1Var.I1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        lw1 lw1Var = this.b;
                        yx1 yx1Var3 = lw1Var.s0;
                        RectF rectF2 = lw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, lw1Var.getWidth(), lw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, l8c.k0(l8c.q1(f * 0.85f, yx1Var3.getThemedColor(l8c.X5))));
                            }
                            vn0.b(lw1Var.j0, canvas, rectF, yx1Var3.E0, lw1Var, i2);
                            ew ewVar = yx1Var3.e4;
                            if (ewVar != null) {
                                vn0.b(ewVar, canvas, rectF, ewVar, lw1Var, i3);
                            }
                            gu1 gu1Var = yx1Var3.J1;
                            if (gu1Var != null && gu1Var.getVisibility() == 0) {
                                int childCount2 = yx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof hy1) && childAt2.getVisibility() == 0) {
                                        lw1 lw1Var2 = ((hy1) childAt2).a.q1;
                                        vn0.a(lw1Var2.k0, canvas, rectF, lw1Var2, lw1Var);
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
        this.k0 = new jv5(this) {
            public final lw1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(zyb zybVar, RectF rectF) {
                byte b = r2;
                zybVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        yx1 yx1Var2 = this.b.s0;
                        if (yx1Var2.E0.f1() && yx1Var2.E0.getOverScrollMode() != 2) {
                            yx1Var2.E0.e(canvas, rectF);
                            return;
                        }
                        yx1Var2.E0.H1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = yx1Var2.E0.getChildCount();
                            vt1 vt1Var = yx1Var2.E0;
                            if (i < childCount) {
                                View childAt = vt1Var.getChildAt(i);
                                if (!yx1Var2.eb(childAt, rectF)) {
                                    if (childAt instanceof eg2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        eg2 eg2Var = (eg2) childAt;
                                        if (eg2Var.M0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, eg2Var.c0);
                                            eg2Var.N0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        yx1Var2.E0.drawChild(canvas, childAt, uptimeMillis);
                                        if (eg2Var.s2()) {
                                            canvas.save();
                                            canvas.translate(eg2Var.getX(), eg2Var.getY());
                                            eg2Var.j1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fo1;
                                        vt1 vt1Var2 = yx1Var2.E0;
                                        if (z) {
                                            vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fo1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            vt1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                vt1Var.I1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        lw1 lw1Var = this.b;
                        yx1 yx1Var3 = lw1Var.s0;
                        RectF rectF2 = lw1Var.l0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, lw1Var.getWidth(), lw1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = yx1Var3.Od.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, l8c.k0(l8c.q1(f * 0.85f, yx1Var3.getThemedColor(l8c.X5))));
                            }
                            vn0.b(lw1Var.j0, canvas, rectF, yx1Var3.E0, lw1Var, i2);
                            ew ewVar = yx1Var3.e4;
                            if (ewVar != null) {
                                vn0.b(ewVar, canvas, rectF, ewVar, lw1Var, i3);
                            }
                            gu1 gu1Var = yx1Var3.J1;
                            if (gu1Var != null && gu1Var.getVisibility() == 0) {
                                int childCount2 = yx1Var3.J1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = yx1Var3.J1.getChildAt(i4);
                                    if ((childAt2 instanceof hy1) && childAt2.getVisibility() == 0) {
                                        lw1 lw1Var2 = ((hy1) childAt2).a.q1;
                                        vn0.a(lw1Var2.k0, canvas, rectF, lw1Var2, lw1Var);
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
        this.L = new kw1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        yx1 yx1Var = this.s0;
        yx1Var.q1.setTranslationY(f);
        aVar = ((e) yx1Var).actionBar;
        aVar.setTranslationY(0.0f);
        dv1 dv1Var = yx1Var.ec;
        if (dv1Var != null) {
            wu1 wu1Var = yx1Var.H1;
            if (wu1Var != null) {
                i = wu1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            dv1Var.setTranslationY(i);
        }
        ws5 ws5Var = yx1Var.P1;
        if (ws5Var != null) {
            ws5Var.setTranslationY(0.0f);
        }
        ws5 ws5Var2 = yx1Var.O1;
        if (ws5Var2 != null) {
            ws5Var2.setTranslationY(0.0f);
        }
        yx1Var.j1.setTranslationY(0.0f);
        yx1Var.V.setTranslationY(0.0f);
        yx1Var.ba = 0.0f;
        yx1Var.q1.setBackgroundTranslation(0);
        s sVar = yx1Var.u3;
        if (sVar != null) {
            sVar.A0 = 0.0f;
            sVar.c0();
        }
        eb1 eb1Var = yx1Var.R2;
        if (eb1Var != null) {
            xn0 xn0Var = (xn0) eb1Var.b;
            xn0Var.u = 0.0f;
            xn0Var.d.invalidate();
        }
        yx1Var.setFragmentPanTranslationOffset(0);
        yx1Var.T7();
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
        f71 f71Var = this.s0.c2;
        if (f71Var != null && f71Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.J();
    }

    @Override
    public final void M(Drawable drawable) {
        boolean z;
        boolean z2;
        yx1 yx1Var = this.s0;
        zid zidVar = yx1Var.c0;
        cb5 c = zidVar.c(drawable);
        float B = cn.B(zidVar.b(c));
        float B2 = cn.B(zidVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        yx1Var.Mc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        yx1Var.Nc = z2;
        yx1Var.R.a = c;
        lb5 lb5Var = yx1Var.N;
        if (lb5Var != null) {
            Iterator it = lb5Var.w.iterator();
            while (it.hasNext()) {
                go0 go0Var = ((io0) it.next()).k0;
                if (go0Var != null) {
                    go0Var.h = true;
                }
            }
        }
        lb5 lb5Var2 = yx1Var.O;
        if (lb5Var2 != null) {
            Iterator it2 = lb5Var2.w.iterator();
            while (it2.hasNext()) {
                go0 go0Var2 = ((io0) it2.next()).k0;
                if (go0Var2 != null) {
                    go0Var2.h = true;
                }
            }
        }
        p22 p22Var = yx1Var.d0;
        if (p22Var != null) {
            if (yxa.B0) {
                i = yx1Var.getThemedColor(l8c.pa);
            }
            p22Var.setOverlayColor(i);
            yx1Var.d0.invalidate();
        }
        ee2 ee2Var = yx1Var.Y;
        if (ee2Var != null) {
            ee2Var.invalidate();
        }
        yx1Var.q1.invalidate();
        Iterator it3 = yx1Var.J.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        yx1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, eg2 eg2Var, int i) {
        float f2;
        int save = canvas.save();
        yx1 yx1Var = this.s0;
        float x = eg2Var.getX() + yx1Var.E0.getLeft();
        float y = eg2Var.getY() + yx1Var.E0.getY() + eg2Var.getPaddingTop();
        if (eg2Var.a()) {
            f2 = eg2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(yx1Var.E0.getLeft(), f, yx1Var.E0.getRight(), ((((yx1Var.E0.getY() + yx1Var.E0.getMeasuredHeight()) - yx1Var.jb) - yx1Var.w.e()) - yx1Var.Id) - cn.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        eg2Var.setInvalidatesParent(true);
        if (i == 0) {
            eg2Var.B1(f2, canvas, true);
        } else if (i == 1) {
            eg2Var.i1(canvas, f2);
        } else if (i == 2) {
            if (eg2Var.getCurrentPosition() == null || (eg2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            eg2Var.R0(f2, canvas, z);
        } else if (i == 3) {
            if (eg2Var.getCurrentPosition() == null || (eg2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            eg2Var.W0(canvas, f2);
            if (!z) {
                eg2Var.r1(canvas, f2, null);
            }
        } else if (i == 4 && ((eg2Var.getCurrentPosition() == null || (eg2Var.getCurrentPosition().l & 1) != 0) && yx1Var.k9 != null)) {
            float f3 = (yx1Var.f9 * yx1Var.i9) / 0.2f;
            canvas.save();
            eg2Var.w1(canvas, yx1Var.k9, f3, yx1Var.g9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            eg2Var.x1(this, canvas, yx1Var.l9, yx1Var.k9, f3);
            canvas.restore();
        }
        eg2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean T(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw1.T(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean U(View view) {
        if (view != this.P) {
            yx1 yx1Var = this.s0;
            if (view != yx1Var.R2 && view != yx1Var.J1 && view != yx1Var.R9 && view != yx1Var.d0 && view != yx1Var.d4 && view != yx1Var.r0 && !(view instanceof e5b)) {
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
        yx1 yx1Var = this.s0;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null && view == lu1Var.q0) {
            p22 p22Var = yx1Var.d0;
            if (p22Var != null) {
                i2 = indexOfChild(p22Var);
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
        lu1 lu1Var2 = yx1Var.e0;
        if (lu1Var2 != null && view == lu1Var2.q0) {
            zr0 zr0Var = (zr0) view;
            zr0Var.setBackgroundDrawable(yx1Var.P.c(zr0Var.c, yx1Var.I, false));
        }
        lu1 lu1Var3 = yx1Var.e0;
        if (lu1Var3 != null && view == (lVar = lu1Var3.G2)) {
            lVar.setBlurredBackgroundFactory(yx1Var.P);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        yx1 yx1Var = this.s0;
        if (yx1Var.g4 != null && motionEvent.getActionMasked() == 8) {
            yx1Var.g4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        hv1 hv1Var;
        yx1 yx1Var = this.s0;
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            y22Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (hv1Var = yx1Var.nb) != null && hv1Var.s) {
            hv1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        yx1 yx1Var = this.s0;
        jlc jlcVar = yx1Var.r0;
        if (view != jlcVar && ((view == null || (view != this.P && view != this.Q)) && view != yx1Var.d0 && !(view instanceof e5b) && jlcVar != null)) {
            f = jlcVar.getProgress() * yx1Var.r0.getContentWidth();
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

    public yx1 getChatActivity() {
        return this.s0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.s0.getThemedColor(l8c.oa);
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
        if (yxa.B0) {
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
        hx5 hx5Var;
        hx5 hx5Var2;
        hx5 hx5Var3;
        vt1 vt1Var;
        super.onAttachedToWindow();
        yx1 yx1Var = this.s0;
        if (!yx1Var.xb) {
            hx5Var = ((e) yx1Var).parentLayout;
            if (hx5Var != null) {
                hx5Var2 = ((e) yx1Var).parentLayout;
                if (((ActionBarLayout) hx5Var2).b) {
                    kb kbVar = this.L;
                    hx5Var3 = ((e) yx1Var).parentLayout;
                    kbVar.b = (FrameLayout) hx5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.L.b = yx1Var.q1;
        }
        this.L.c();
        yx1Var.e0.setAdjustPanLayoutHelper(this.L);
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && ((fi7Var.s4() || fi7.X4(fi7Var.k)) && fi7Var.T == 0 && fi7.E0(fi7Var.k) == yx1Var.p6)) {
            MediaController.x().o0(yx1Var.k6(false), yx1Var.R8, yx1Var.P8, true);
        }
        nh2 nh2Var = yx1Var.xa;
        if (nh2Var != null) {
            nh2Var.J.H();
            rn rnVar = nh2Var.p0;
            if (rnVar != null && (vt1Var = nh2Var.e0) != null) {
                rnVar.b(vt1Var);
            }
            j38.f(nh2Var.i0).b(nh2Var, 2);
        }
        yx1Var.fb.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        vt1 vt1Var;
        super.onDetachedFromWindow();
        this.L.d();
        yx1 yx1Var = this.s0;
        nh2 nh2Var = yx1Var.xa;
        if (nh2Var != null) {
            j38.f(nh2Var.i0).n(nh2Var, 2);
            nh2Var.J.J();
            rn rnVar = nh2Var.p0;
            if (rnVar != null && (vt1Var = nh2Var.e0) != null) {
                rnVar.o(vt1Var);
            }
            nh2Var.U = 0.0f;
            nh2Var.T = 0L;
            yx1Var.xa = null;
        }
        yx1Var.fb.j();
        cn.g3(new wd((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yx1 yx1Var;
        eb1 eb1Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (eb1Var = (yx1Var = this.s0).R2) != null && eb1Var.a() && yx1Var.R2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        yx1 yx1Var = this.s0;
        vn0.d(yx1Var.X8, yx1Var.fragmentView);
        yx1Var.Y8.d();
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
        yx1 yx1Var = this.s0;
        yx1Var.aa = i2;
        yx1Var.T7();
        yx1Var.V7();
    }
}
