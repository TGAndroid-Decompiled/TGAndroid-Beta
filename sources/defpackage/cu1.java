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
public final class cu1 extends wra {
    public long A0;
    public boolean B0;
    public ColorDrawable C0;
    public final ov1 D0;
    public int m0;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public final ArrayList r0;
    public final ArrayList s0;
    public Paint t0;
    public int u0;
    public final au1 v0;
    public final au1 w0;
    public final RectF x0;
    public float y0;
    public float z0;

    public cu1(ov1 ov1Var, Context context, wn5 wn5Var) {
        super(context, wn5Var);
        this.D0 = ov1Var;
        this.m0 = 0;
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new ArrayList();
        this.s0 = new ArrayList();
        this.v0 = new yl5(this) {
            public final cu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ujb ujbVar, RectF rectF) {
                byte b = r2;
                ujbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ov1 ov1Var2 = this.b.D0;
                        if (ov1Var2.A0.d1() && ov1Var2.A0.getOverScrollMode() != 2) {
                            ov1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        ov1Var2.A0.F1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = ov1Var2.A0.getChildCount();
                            jr1 jr1Var = ov1Var2.A0;
                            if (i < childCount) {
                                View childAt = jr1Var.getChildAt(i);
                                if (!ov1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof yc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yc2 yc2Var = (yc2) childAt;
                                        if (yc2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yc2Var.W);
                                            yc2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        ov1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yc2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(yc2Var.getX(), yc2Var.getY());
                                            yc2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof rl1;
                                        jr1 jr1Var2 = ov1Var2.A0;
                                        if (z) {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((rl1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                jr1Var.G1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        cu1 cu1Var = this.b;
                        ov1 ov1Var3 = cu1Var.D0;
                        RectF rectF2 = cu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, cu1Var.getWidth(), cu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ov1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, etb.l0(etb.p1(f * 0.85f, ov1Var3.getThemedColor(etb.d6))));
                            }
                            fl0.b(cu1Var.v0, canvas, rectF, ov1Var3.A0, cu1Var, i2);
                            eu euVar = ov1Var3.a4;
                            if (euVar != null) {
                                fl0.b(euVar, canvas, rectF, euVar, cu1Var, i3);
                            }
                            vr1 vr1Var = ov1Var3.F1;
                            if (vr1Var != null && vr1Var.getVisibility() == 0) {
                                int childCount2 = ov1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ov1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof wv1) && childAt2.getVisibility() == 0) {
                                        cu1 cu1Var2 = ((wv1) childAt2).a.m1;
                                        fl0.a(cu1Var2.w0, canvas, rectF, cu1Var2, cu1Var);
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
        this.w0 = new yl5(this) {
            public final cu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ujb ujbVar, RectF rectF) {
                byte b = r2;
                ujbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        ov1 ov1Var2 = this.b.D0;
                        if (ov1Var2.A0.d1() && ov1Var2.A0.getOverScrollMode() != 2) {
                            ov1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        ov1Var2.A0.F1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = ov1Var2.A0.getChildCount();
                            jr1 jr1Var = ov1Var2.A0;
                            if (i < childCount) {
                                View childAt = jr1Var.getChildAt(i);
                                if (!ov1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof yc2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        yc2 yc2Var = (yc2) childAt;
                                        if (yc2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, yc2Var.W);
                                            yc2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        ov1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (yc2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(yc2Var.getX(), yc2Var.getY());
                                            yc2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof rl1;
                                        jr1 jr1Var2 = ov1Var2.A0;
                                        if (z) {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((rl1) childAt).I(canvas);
                                            canvas.restore();
                                        } else {
                                            jr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                jr1Var.G1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        cu1 cu1Var = this.b;
                        ov1 ov1Var3 = cu1Var.D0;
                        RectF rectF2 = cu1Var.x0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, cu1Var.getWidth(), cu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = ov1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, etb.l0(etb.p1(f * 0.85f, ov1Var3.getThemedColor(etb.d6))));
                            }
                            fl0.b(cu1Var.v0, canvas, rectF, ov1Var3.A0, cu1Var, i2);
                            eu euVar = ov1Var3.a4;
                            if (euVar != null) {
                                fl0.b(euVar, canvas, rectF, euVar, cu1Var, i3);
                            }
                            vr1 vr1Var = ov1Var3.F1;
                            if (vr1Var != null && vr1Var.getVisibility() == 0) {
                                int childCount2 = ov1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = ov1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof wv1) && childAt2.getVisibility() == 0) {
                                        cu1 cu1Var2 = ((wv1) childAt2).a.m1;
                                        fl0.a(cu1Var2.w0, canvas, rectF, cu1Var2, cu1Var);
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
        this.I = new bu1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        ov1 ov1Var = this.D0;
        ov1Var.m1.setTranslationY(f);
        aVar = ((e) ov1Var).actionBar;
        aVar.setTranslationY(0.0f);
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            ms1 ms1Var = ov1Var.D1;
            if (ms1Var != null) {
                i = ms1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            us1Var.setTranslationY(i);
        }
        kj5 kj5Var = ov1Var.L1;
        if (kj5Var != null) {
            kj5Var.setTranslationY(0.0f);
        }
        kj5 kj5Var2 = ov1Var.K1;
        if (kj5Var2 != null) {
            kj5Var2.setTranslationY(0.0f);
        }
        ov1Var.f1.setTranslationY(0.0f);
        ov1Var.R.setTranslationY(0.0f);
        ov1Var.V9 = 0.0f;
        ov1Var.W9 = 0.0f;
        ov1Var.m1.setBackgroundTranslation(0);
        r rVar = ov1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        m81 m81Var = ov1Var.N2;
        if (m81Var != null) {
            hl0 hl0Var = (hl0) m81Var.b;
            hl0Var.u = 0.0f;
            hl0Var.d.invalidate();
        }
        ov1Var.setFragmentPanTranslationOffset(0);
        ov1Var.N7();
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
        r41 r41Var = this.D0.Y1;
        if (r41Var != null && r41Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.Q();
    }

    @Override
    public final void T(Drawable drawable) {
        boolean z;
        boolean z2;
        ov1 ov1Var = this.D0;
        s0d s0dVar = ov1Var.Y;
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        b25 c = s0dVar.c(drawable);
        float B = gl.B(s0dVar.b(c));
        float B2 = gl.B(s0dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        ov1Var.wc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        ov1Var.xc = z2;
        ov1Var.N.a = c;
        g25 g25Var = ov1Var.J;
        if (g25Var != null) {
            Iterator it = g25Var.w.iterator();
            while (it.hasNext()) {
                sl0 sl0Var = ((ul0) it.next()).h0;
                if (sl0Var != null) {
                    sl0Var.h = true;
                }
            }
        }
        g25 g25Var2 = ov1Var.K;
        if (g25Var2 != null) {
            Iterator it2 = g25Var2.w.iterator();
            while (it2.hasNext()) {
                sl0 sl0Var2 = ((ul0) it2.next()).h0;
                if (sl0Var2 != null) {
                    sl0Var2.h = true;
                }
            }
        }
        xz1 xz1Var = ov1Var.Z;
        if (xz1Var != null) {
            if (ov1Var.T7()) {
                i = ov1Var.getThemedColor(etb.va);
            }
            xz1Var.setOverlayColor(i);
            ov1Var.Z.invalidate();
        }
        bb2 bb2Var = ov1Var.U;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
        ov1Var.m1.invalidate();
        Iterator it3 = ov1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        ov1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, yc2 yc2Var, int i) {
        float f2;
        int save = canvas.save();
        ov1 ov1Var = this.D0;
        float x = yc2Var.getX() + ov1Var.A0.getLeft();
        float y = yc2Var.getY() + ov1Var.A0.getY() + yc2Var.getPaddingTop();
        if (yc2Var.a()) {
            f2 = yc2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(ov1Var.A0.getLeft(), f, ov1Var.A0.getRight(), ((((ov1Var.A0.getY() + ov1Var.A0.getMeasuredHeight()) - ov1Var.ab) - ov1Var.w.e()) - ov1Var.sd) - gl.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        yc2Var.setInvalidatesParent(true);
        if (i == 0) {
            yc2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            yc2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (yc2Var.getCurrentPosition() == null || (yc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yc2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (yc2Var.getCurrentPosition() == null || (yc2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            yc2Var.V0(canvas, f2);
            if (!z) {
                yc2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((yc2Var.getCurrentPosition() == null || (yc2Var.getCurrentPosition().l & 1) != 0) && ov1Var.e9 != null)) {
            float f3 = (ov1Var.Z8 * ov1Var.c9) / 0.2f;
            canvas.save();
            yc2Var.u1(canvas, ov1Var.e9, f3, ov1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            yc2Var.v1(this, canvas, ov1Var.f9, ov1Var.e9, f3);
            canvas.restore();
        }
        yc2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean Z(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu1.Z(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean a0(View view) {
        if (view != this.M) {
            ov1 ov1Var = this.D0;
            if (view != ov1Var.N2 && view != ov1Var.F1 && view != ov1Var.L9 && view != ov1Var.Z && view != ov1Var.Z3 && view != ov1Var.n0 && !(view instanceof uqa)) {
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
        ov1 ov1Var = this.D0;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null && view == as1Var.n0) {
            xz1 xz1Var = ov1Var.Z;
            if (xz1Var != null) {
                i2 = indexOfChild(xz1Var);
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
        as1 as1Var2 = ov1Var.a0;
        if (as1Var2 != null && view == as1Var2.n0) {
            lp0 lp0Var = (lp0) view;
            lp0Var.setBackgroundDrawable(ov1Var.L.c(lp0Var.c, ov1Var.E, false));
        }
        as1 as1Var3 = ov1Var.a0;
        if (as1Var3 != null && view == (lVar = as1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(ov1Var.L);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        ov1 ov1Var = this.D0;
        if (ov1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            ov1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ys1 ys1Var;
        ov1 ov1Var = this.D0;
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            g02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ys1Var = ov1Var.eb) != null && ys1Var.s) {
            ys1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        ov1 ov1Var = this.D0;
        s5c s5cVar = ov1Var.n0;
        if (view != s5cVar && view != this.M && view != ov1Var.Z && !(view instanceof uqa) && s5cVar != null) {
            f = s5cVar.getProgress() * ov1Var.n0.getContentWidth();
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

    public ov1 getChatActivity() {
        return this.D0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.D0.getThemedColor(etb.ua);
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
        ov1 ov1Var = this.D0;
        if (ov1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = ov1Var.Da.l();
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
        wn5 wn5Var;
        wn5 wn5Var2;
        wn5 wn5Var3;
        jr1 jr1Var;
        super.onAttachedToWindow();
        ov1 ov1Var = this.D0;
        if (!ov1Var.ob) {
            wn5Var = ((e) ov1Var).parentLayout;
            if (wn5Var != null) {
                wn5Var2 = ((e) ov1Var).parentLayout;
                if (((ActionBarLayout) wn5Var2).b) {
                    gb gbVar = this.I;
                    wn5Var3 = ((e) ov1Var).parentLayout;
                    gbVar.b = (FrameLayout) wn5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = ov1Var.m1;
        }
        this.I.c();
        ov1Var.a0.setAdjustPanLayoutHelper(this.I);
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && ((z77Var.g4() || z77.K4(z77Var.k)) && z77Var.T == 0 && z77.B0(z77Var.k) == ov1Var.l6)) {
            MediaController.z().s0(ov1Var.e6(false), ov1Var.M8, ov1Var.K8, true);
        }
        de2 de2Var = ov1Var.oa;
        if (de2Var != null) {
            de2Var.G.I();
            vl vlVar = de2Var.l0;
            if (vlVar != null && (jr1Var = de2Var.b0) != null) {
                vlVar.b(jr1Var);
            }
            or7.f(de2Var.f0).b(de2Var, 2);
        }
        ov1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        jr1 jr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        ov1 ov1Var = this.D0;
        de2 de2Var = ov1Var.oa;
        if (de2Var != null) {
            or7.f(de2Var.f0).n(de2Var, 2);
            de2Var.G.K();
            vl vlVar = de2Var.l0;
            if (vlVar != null && (jr1Var = de2Var.b0) != null) {
                vlVar.o(jr1Var);
            }
            de2Var.R = 0.0f;
            de2Var.Q = 0L;
            ov1Var.oa = null;
        }
        ov1Var.Wa.j();
        gl.d3(new jc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ov1 ov1Var;
        m81 m81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (m81Var = (ov1Var = this.D0).N2) != null && m81Var.a() && ov1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ov1 ov1Var = this.D0;
        fl0.d(ov1Var.R8, ov1Var.fragmentView);
        ov1Var.S8.d();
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
        ov1 ov1Var = this.D0;
        ov1Var.U9 = i2;
        ov1Var.N7();
        ov1Var.P7();
    }

    @Override
    public final void K() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
