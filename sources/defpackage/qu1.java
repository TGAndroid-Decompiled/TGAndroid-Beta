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
public final class qu1 extends psa {
    public final ou1 A0;
    public final RectF B0;
    public float C0;
    public float D0;
    public long E0;
    public boolean F0;
    public ColorDrawable G0;
    public final cw1 H0;
    public int q0;
    public int r0;
    public int s0;
    public final ArrayList t0;
    public final ArrayList u0;
    public final ArrayList v0;
    public final ArrayList w0;
    public Paint x0;
    public int y0;
    public final ou1 z0;

    public qu1(cw1 cw1Var, Context context, so5 so5Var) {
        super(context, so5Var);
        this.H0 = cw1Var;
        this.q0 = 0;
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.z0 = new um5(this) {
            public final qu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nkb nkbVar, RectF rectF) {
                byte b = r2;
                nkbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cw1 cw1Var2 = this.b.H0;
                        if (cw1Var2.A0.d1() && cw1Var2.A0.getOverScrollMode() != 2) {
                            cw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        cw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cw1Var2.A0.getChildCount();
                            xr1 xr1Var = cw1Var2.A0;
                            if (i < childCount) {
                                View childAt = xr1Var.getChildAt(i);
                                if (!cw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof md2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        md2 md2Var = (md2) childAt;
                                        if (md2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, md2Var.W);
                                            md2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (md2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(md2Var.getX(), md2Var.getY());
                                            md2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fm1;
                                        xr1 xr1Var2 = cw1Var2.A0;
                                        if (z) {
                                            xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fm1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                xr1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        cw1 cw1Var3 = qu1Var.H0;
                        RectF rectF2 = qu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, cw1Var3.getThemedColor(wtb.d6))));
                            }
                            sl0.b(qu1Var.z0, canvas, rectF, cw1Var3.A0, qu1Var, i2);
                            su suVar = cw1Var3.a4;
                            if (suVar != null) {
                                sl0.b(suVar, canvas, rectF, suVar, qu1Var, i3);
                            }
                            js1 js1Var = cw1Var3.F1;
                            if (js1Var != null && js1Var.getVisibility() == 0) {
                                int childCount2 = cw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((kw1) childAt2).a.m1;
                                        sl0.a(qu1Var2.A0, canvas, rectF, qu1Var2, qu1Var);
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
        this.A0 = new um5(this) {
            public final qu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(nkb nkbVar, RectF rectF) {
                byte b = r2;
                nkbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cw1 cw1Var2 = this.b.H0;
                        if (cw1Var2.A0.d1() && cw1Var2.A0.getOverScrollMode() != 2) {
                            cw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        cw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cw1Var2.A0.getChildCount();
                            xr1 xr1Var = cw1Var2.A0;
                            if (i < childCount) {
                                View childAt = xr1Var.getChildAt(i);
                                if (!cw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof md2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        md2 md2Var = (md2) childAt;
                                        if (md2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, md2Var.W);
                                            md2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (md2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(md2Var.getX(), md2Var.getY());
                                            md2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof fm1;
                                        xr1 xr1Var2 = cw1Var2.A0;
                                        if (z) {
                                            xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((fm1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            xr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                xr1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        qu1 qu1Var = this.b;
                        cw1 cw1Var3 = qu1Var.H0;
                        RectF rectF2 = qu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qu1Var.getWidth(), qu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, cw1Var3.getThemedColor(wtb.d6))));
                            }
                            sl0.b(qu1Var.z0, canvas, rectF, cw1Var3.A0, qu1Var, i2);
                            su suVar = cw1Var3.a4;
                            if (suVar != null) {
                                sl0.b(suVar, canvas, rectF, suVar, qu1Var, i3);
                            }
                            js1 js1Var = cw1Var3.F1;
                            if (js1Var != null && js1Var.getVisibility() == 0) {
                                int childCount2 = cw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = cw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof kw1) && childAt2.getVisibility() == 0) {
                                        qu1 qu1Var2 = ((kw1) childAt2).a.m1;
                                        sl0.a(qu1Var2.A0, canvas, rectF, qu1Var2, qu1Var);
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
        this.B0 = new RectF();
        this.I = new pu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        cw1 cw1Var = this.H0;
        cw1Var.m1.setTranslationY(f);
        aVar = ((e) cw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            at1 at1Var = cw1Var.D1;
            if (at1Var != null) {
                i = at1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            it1Var.setTranslationY(i);
        }
        gk5 gk5Var = cw1Var.L1;
        if (gk5Var != null) {
            gk5Var.setTranslationY(0.0f);
        }
        gk5 gk5Var2 = cw1Var.K1;
        if (gk5Var2 != null) {
            gk5Var2.setTranslationY(0.0f);
        }
        cw1Var.f1.setTranslationY(0.0f);
        cw1Var.R.setTranslationY(0.0f);
        cw1Var.V9 = 0.0f;
        cw1Var.W9 = 0.0f;
        cw1Var.m1.setBackgroundTranslation(0);
        r rVar = cw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        z81 z81Var = cw1Var.N2;
        if (z81Var != null) {
            ul0 ul0Var = (ul0) z81Var.b;
            ul0Var.u = 0.0f;
            ul0Var.d.invalidate();
        }
        cw1Var.setFragmentPanTranslationOffset(0);
        cw1Var.N7();
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final int R() {
        e51 e51Var = this.H0.Y1;
        if (e51Var != null && e51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.R();
    }

    @Override
    public final void U(Drawable drawable) {
        boolean z;
        boolean z2;
        cw1 cw1Var = this.H0;
        n1d n1dVar = cw1Var.Y;
        x25 c = n1dVar.c(drawable);
        float B = pl.B(n1dVar.b(c));
        float B2 = pl.B(n1dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        cw1Var.wc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        cw1Var.xc = z2;
        cw1Var.N.a = c;
        c35 c35Var = cw1Var.J;
        if (c35Var != null) {
            Iterator it = c35Var.w.iterator();
            while (it.hasNext()) {
                fm0 fm0Var = ((hm0) it.next()).h0;
                if (fm0Var != null) {
                    fm0Var.h = true;
                }
            }
        }
        c35 c35Var2 = cw1Var.K;
        if (c35Var2 != null) {
            Iterator it2 = c35Var2.w.iterator();
            while (it2.hasNext()) {
                fm0 fm0Var2 = ((hm0) it2.next()).h0;
                if (fm0Var2 != null) {
                    fm0Var2.h = true;
                }
            }
        }
        l02 l02Var = cw1Var.Z;
        if (l02Var != null) {
            if (cw1Var.T7()) {
                i = cw1Var.getThemedColor(wtb.va);
            }
            l02Var.setOverlayColor(i);
            cw1Var.Z.invalidate();
        }
        pb2 pb2Var = cw1Var.U;
        if (pb2Var != null) {
            pb2Var.invalidate();
        }
        cw1Var.m1.invalidate();
        Iterator it3 = cw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cw1Var.checkSystemBarColors();
    }

    public final void a0(Canvas canvas, float f, md2 md2Var, int i) {
        float f2;
        int save = canvas.save();
        cw1 cw1Var = this.H0;
        float x = md2Var.getX() + cw1Var.A0.getLeft();
        float y = md2Var.getY() + cw1Var.A0.getY() + md2Var.getPaddingTop();
        if (md2Var.a()) {
            f2 = md2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(cw1Var.A0.getLeft(), f, cw1Var.A0.getRight(), ((((cw1Var.A0.getY() + cw1Var.A0.getMeasuredHeight()) - cw1Var.ab) - cw1Var.w.e()) - cw1Var.sd) - pl.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        md2Var.setInvalidatesParent(true);
        if (i == 0) {
            md2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            md2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (md2Var.getCurrentPosition() == null || (md2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            md2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (md2Var.getCurrentPosition() == null || (md2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            md2Var.V0(canvas, f2);
            if (!z) {
                md2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((md2Var.getCurrentPosition() == null || (md2Var.getCurrentPosition().l & 1) != 0) && cw1Var.e9 != null)) {
            float f3 = (cw1Var.Z8 * cw1Var.c9) / 0.2f;
            canvas.save();
            md2Var.u1(canvas, cw1Var.e9, f3, cw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            md2Var.v1(this, canvas, cw1Var.f9, cw1Var.e9, f3);
            canvas.restore();
        }
        md2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        int i2;
        cw1 cw1Var = this.H0;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null && view == os1Var.n0) {
            l02 l02Var = cw1Var.Z;
            if (l02Var != null) {
                i2 = indexOfChild(l02Var);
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
        os1 os1Var2 = cw1Var.a0;
        if (os1Var2 != null && view == os1Var2.n0) {
            yp0 yp0Var = (yp0) view;
            yp0Var.setBackgroundDrawable(cw1Var.L.c(yp0Var.c, cw1Var.E, false));
        }
        os1 os1Var3 = cw1Var.a0;
        if (os1Var3 != null && view == (lVar = os1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(cw1Var.L);
        }
    }

    public final boolean b0(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.b0(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean c0(View view) {
        if (view != this.M) {
            cw1 cw1Var = this.H0;
            if (view != cw1Var.N2 && view != cw1Var.F1 && view != cw1Var.L9 && view != cw1Var.Z && view != cw1Var.Z3 && view != cw1Var.n0 && !(view instanceof kra)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        cw1 cw1Var = this.H0;
        if (cw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mt1 mt1Var;
        cw1 cw1Var = this.H0;
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (mt1Var = cw1Var.eb) != null && mt1Var.s) {
            mt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        cw1 cw1Var = this.H0;
        l6c l6cVar = cw1Var.n0;
        if (view != l6cVar && ((view == null || (view != this.M && view != this.N)) && view != cw1Var.Z && !(view instanceof kra) && l6cVar != null)) {
            f = l6cVar.getProgress() * cw1Var.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        if (f <= 0.0f) {
            return b0(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        boolean b0 = b0(canvas, view, j);
        canvas.restore();
        return b0;
    }

    @Override
    public float getBottomOffset() {
        return this.H0.A0.getBottom();
    }

    public cw1 getChatActivity() {
        return this.H0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.H0.getThemedColor(wtb.ua);
        ColorDrawable colorDrawable = this.G0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.G0 = new ColorDrawable(themedColor);
        }
        return this.G0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.H0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public float getListTranslationY() {
        return this.H0.A0.getTranslationY();
    }

    @Override
    public Drawable getNewDrawable() {
        cw1 cw1Var = this.H0;
        if (cw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = cw1Var.Da.l();
        if (l != null) {
            return l;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.H0.Da.g;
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
        return this.H0.A0.computeVerticalScrollOffset();
    }

    @Override
    public final void onAttachedToWindow() {
        so5 so5Var;
        so5 so5Var2;
        so5 so5Var3;
        xr1 xr1Var;
        super.onAttachedToWindow();
        cw1 cw1Var = this.H0;
        if (!cw1Var.ob) {
            so5Var = ((e) cw1Var).parentLayout;
            if (so5Var != null) {
                so5Var2 = ((e) cw1Var).parentLayout;
                if (((ActionBarLayout) so5Var2).b) {
                    hb hbVar = this.I;
                    so5Var3 = ((e) cw1Var).parentLayout;
                    hbVar.b = (FrameLayout) so5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = cw1Var.m1;
        }
        this.I.c();
        cw1Var.a0.setAdjustPanLayoutHelper(this.I);
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && ((u87Var.h4() || u87.L4(u87Var.k)) && u87Var.T == 0 && u87.B0(u87Var.k) == cw1Var.l6)) {
            MediaController.z().s0(cw1Var.e6(false), cw1Var.M8, cw1Var.K8, true);
        }
        re2 re2Var = cw1Var.oa;
        if (re2Var != null) {
            re2Var.G.I();
            em emVar = re2Var.l0;
            if (emVar != null && (xr1Var = re2Var.b0) != null) {
                emVar.b(xr1Var);
            }
            es7.f(re2Var.f0).b(re2Var, 2);
        }
        cw1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        xr1 xr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cw1 cw1Var = this.H0;
        re2 re2Var = cw1Var.oa;
        if (re2Var != null) {
            es7.f(re2Var.f0).n(re2Var, 2);
            re2Var.G.K();
            em emVar = re2Var.l0;
            if (emVar != null && (xr1Var = re2Var.b0) != null) {
                emVar.o(xr1Var);
            }
            re2Var.R = 0.0f;
            re2Var.Q = 0L;
            cw1Var.oa = null;
        }
        cw1Var.Wa.j();
        pl.e3(new sc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cw1 cw1Var;
        z81 z81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (z81Var = (cw1Var = this.H0).N2) != null && z81Var.a() && cw1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cw1 cw1Var = this.H0;
        sl0.d(cw1Var.R8, cw1Var.fragmentView);
        cw1Var.S8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.H0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        cw1 cw1Var = this.H0;
        cw1Var.U9 = i2;
        cw1Var.N7();
        cw1Var.P7();
    }

    @Override
    public final void L() {
    }

    @Override
    public final void X() {
    }

    @Override
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
