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
public final class pu1 extends osa {
    public final nu1 A0;
    public final RectF B0;
    public float C0;
    public float D0;
    public long E0;
    public boolean F0;
    public ColorDrawable G0;
    public final bw1 H0;
    public int q0;
    public int r0;
    public int s0;
    public final ArrayList t0;
    public final ArrayList u0;
    public final ArrayList v0;
    public final ArrayList w0;
    public Paint x0;
    public int y0;
    public final nu1 z0;

    public pu1(bw1 bw1Var, Context context, qo5 qo5Var) {
        super(context, qo5Var);
        this.H0 = bw1Var;
        this.q0 = 0;
        this.t0 = new ArrayList();
        this.u0 = new ArrayList();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.z0 = new sm5(this) {
            public final pu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(mkb mkbVar, RectF rectF) {
                byte b = r2;
                mkbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        bw1 bw1Var2 = this.b.H0;
                        if (bw1Var2.A0.d1() && bw1Var2.A0.getOverScrollMode() != 2) {
                            bw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        bw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = bw1Var2.A0.getChildCount();
                            wr1 wr1Var = bw1Var2.A0;
                            if (i < childCount) {
                                View childAt = wr1Var.getChildAt(i);
                                if (!bw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof ld2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        ld2 ld2Var = (ld2) childAt;
                                        if (ld2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, ld2Var.W);
                                            ld2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        bw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (ld2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(ld2Var.getX(), ld2Var.getY());
                                            ld2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof em1;
                                        wr1 wr1Var2 = bw1Var2.A0;
                                        if (z) {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((em1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                wr1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        bw1 bw1Var3 = pu1Var.H0;
                        RectF rectF2 = pu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = bw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, bw1Var3.getThemedColor(wtb.d6))));
                            }
                            rl0.b(pu1Var.z0, canvas, rectF, bw1Var3.A0, pu1Var, i2);
                            ru ruVar = bw1Var3.a4;
                            if (ruVar != null) {
                                rl0.b(ruVar, canvas, rectF, ruVar, pu1Var, i3);
                            }
                            is1 is1Var = bw1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = bw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = bw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof jw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((jw1) childAt2).a.m1;
                                        rl0.a(pu1Var2.A0, canvas, rectF, pu1Var2, pu1Var);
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
        this.A0 = new sm5(this) {
            public final pu1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(mkb mkbVar, RectF rectF) {
                byte b = r2;
                mkbVar.b = true;
            }

            @Override
            public final void e(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        bw1 bw1Var2 = this.b.H0;
                        if (bw1Var2.A0.d1() && bw1Var2.A0.getOverScrollMode() != 2) {
                            bw1Var2.A0.e(canvas, rectF);
                            return;
                        }
                        bw1Var2.A0.G1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = bw1Var2.A0.getChildCount();
                            wr1 wr1Var = bw1Var2.A0;
                            if (i < childCount) {
                                View childAt = wr1Var.getChildAt(i);
                                if (!bw1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof ld2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        ld2 ld2Var = (ld2) childAt;
                                        if (ld2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, ld2Var.W);
                                            ld2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        bw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (ld2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(ld2Var.getX(), ld2Var.getY());
                                            ld2Var.i1(canvas);
                                            canvas.restore();
                                        }
                                    } else {
                                        boolean z = childAt instanceof em1;
                                        wr1 wr1Var2 = bw1Var2.A0;
                                        if (z) {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            ((em1) childAt).L(canvas);
                                            canvas.restore();
                                        } else {
                                            wr1Var2.drawChild(canvas, childAt, uptimeMillis);
                                        }
                                    }
                                }
                                i++;
                            } else {
                                wr1Var.H1(canvas, rectF);
                                return;
                            }
                        }
                        break;
                    default:
                        pu1 pu1Var = this.b;
                        bw1 bw1Var3 = pu1Var.H0;
                        RectF rectF2 = pu1Var.B0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, pu1Var.getWidth(), pu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = bw1Var3.yd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, wtb.l0(wtb.p1(f * 0.85f, bw1Var3.getThemedColor(wtb.d6))));
                            }
                            rl0.b(pu1Var.z0, canvas, rectF, bw1Var3.A0, pu1Var, i2);
                            ru ruVar = bw1Var3.a4;
                            if (ruVar != null) {
                                rl0.b(ruVar, canvas, rectF, ruVar, pu1Var, i3);
                            }
                            is1 is1Var = bw1Var3.F1;
                            if (is1Var != null && is1Var.getVisibility() == 0) {
                                int childCount2 = bw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = bw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof jw1) && childAt2.getVisibility() == 0) {
                                        pu1 pu1Var2 = ((jw1) childAt2).a.m1;
                                        rl0.a(pu1Var2.A0, canvas, rectF, pu1Var2, pu1Var);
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
        this.I = new ou1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        bw1 bw1Var = this.H0;
        bw1Var.m1.setTranslationY(f);
        aVar = ((e) bw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        ht1 ht1Var = bw1Var.Qb;
        if (ht1Var != null) {
            zs1 zs1Var = bw1Var.D1;
            if (zs1Var != null) {
                i = zs1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            ht1Var.setTranslationY(i);
        }
        ek5 ek5Var = bw1Var.L1;
        if (ek5Var != null) {
            ek5Var.setTranslationY(0.0f);
        }
        ek5 ek5Var2 = bw1Var.K1;
        if (ek5Var2 != null) {
            ek5Var2.setTranslationY(0.0f);
        }
        bw1Var.f1.setTranslationY(0.0f);
        bw1Var.R.setTranslationY(0.0f);
        bw1Var.V9 = 0.0f;
        bw1Var.W9 = 0.0f;
        bw1Var.m1.setBackgroundTranslation(0);
        r rVar = bw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        y81 y81Var = bw1Var.N2;
        if (y81Var != null) {
            tl0 tl0Var = (tl0) y81Var.b;
            tl0Var.u = 0.0f;
            tl0Var.d.invalidate();
        }
        bw1Var.setFragmentPanTranslationOffset(0);
        bw1Var.N7();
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
        d51 d51Var = this.H0.Y1;
        if (d51Var != null && d51Var.isShowing()) {
            this.f = 0;
            return 0;
        }
        return super.R();
    }

    @Override
    public final void U(Drawable drawable) {
        boolean z;
        boolean z2;
        bw1 bw1Var = this.H0;
        m1d m1dVar = bw1Var.Y;
        v25 c = m1dVar.c(drawable);
        float B = ol.B(m1dVar.b(c));
        float B2 = ol.B(m1dVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        bw1Var.wc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        bw1Var.xc = z2;
        bw1Var.N.a = c;
        a35 a35Var = bw1Var.J;
        if (a35Var != null) {
            Iterator it = a35Var.w.iterator();
            while (it.hasNext()) {
                em0 em0Var = ((gm0) it.next()).h0;
                if (em0Var != null) {
                    em0Var.h = true;
                }
            }
        }
        a35 a35Var2 = bw1Var.K;
        if (a35Var2 != null) {
            Iterator it2 = a35Var2.w.iterator();
            while (it2.hasNext()) {
                em0 em0Var2 = ((gm0) it2.next()).h0;
                if (em0Var2 != null) {
                    em0Var2.h = true;
                }
            }
        }
        k02 k02Var = bw1Var.Z;
        if (k02Var != null) {
            if (bw1Var.T7()) {
                i = bw1Var.getThemedColor(wtb.va);
            }
            k02Var.setOverlayColor(i);
            bw1Var.Z.invalidate();
        }
        ob2 ob2Var = bw1Var.U;
        if (ob2Var != null) {
            ob2Var.invalidate();
        }
        bw1Var.m1.invalidate();
        Iterator it3 = bw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        bw1Var.checkSystemBarColors();
    }

    public final void a0(Canvas canvas, float f, ld2 ld2Var, int i) {
        float f2;
        int save = canvas.save();
        bw1 bw1Var = this.H0;
        float x = ld2Var.getX() + bw1Var.A0.getLeft();
        float y = ld2Var.getY() + bw1Var.A0.getY() + ld2Var.getPaddingTop();
        if (ld2Var.a()) {
            f2 = ld2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(bw1Var.A0.getLeft(), f, bw1Var.A0.getRight(), ((((bw1Var.A0.getY() + bw1Var.A0.getMeasuredHeight()) - bw1Var.ab) - bw1Var.w.e()) - bw1Var.sd) - ol.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        ld2Var.setInvalidatesParent(true);
        if (i == 0) {
            ld2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            ld2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (ld2Var.getCurrentPosition() == null || (ld2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            ld2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (ld2Var.getCurrentPosition() == null || (ld2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            ld2Var.V0(canvas, f2);
            if (!z) {
                ld2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((ld2Var.getCurrentPosition() == null || (ld2Var.getCurrentPosition().l & 1) != 0) && bw1Var.e9 != null)) {
            float f3 = (bw1Var.Z8 * bw1Var.c9) / 0.2f;
            canvas.save();
            ld2Var.u1(canvas, bw1Var.e9, f3, bw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            ld2Var.v1(this, canvas, bw1Var.f9, bw1Var.e9, f3);
            canvas.restore();
        }
        ld2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        int i2;
        bw1 bw1Var = this.H0;
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null && view == ns1Var.n0) {
            k02 k02Var = bw1Var.Z;
            if (k02Var != null) {
                i2 = indexOfChild(k02Var);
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
        ns1 ns1Var2 = bw1Var.a0;
        if (ns1Var2 != null && view == ns1Var2.n0) {
            xp0 xp0Var = (xp0) view;
            xp0Var.setBackgroundDrawable(bw1Var.L.c(xp0Var.c, bw1Var.E, false));
        }
        ns1 ns1Var3 = bw1Var.a0;
        if (ns1Var3 != null && view == (lVar = ns1Var3.D2)) {
            lVar.setBlurredBackgroundFactory(bw1Var.L);
        }
    }

    public final boolean b0(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.b0(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean c0(View view) {
        if (view != this.M) {
            bw1 bw1Var = this.H0;
            if (view != bw1Var.N2 && view != bw1Var.F1 && view != bw1Var.L9 && view != bw1Var.Z && view != bw1Var.Z3 && view != bw1Var.n0 && !(view instanceof jra)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        bw1 bw1Var = this.H0;
        if (bw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            bw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        lt1 lt1Var;
        bw1 bw1Var = this.H0;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (lt1Var = bw1Var.eb) != null && lt1Var.s) {
            lt1Var.a(true);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        bw1 bw1Var = this.H0;
        k6c k6cVar = bw1Var.n0;
        if (view != k6cVar && ((view == null || (view != this.M && view != this.N)) && view != bw1Var.Z && !(view instanceof jra) && k6cVar != null)) {
            f = k6cVar.getProgress() * bw1Var.n0.getContentWidth();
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

    public bw1 getChatActivity() {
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
        bw1 bw1Var = this.H0;
        if (bw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = bw1Var.Da.l();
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
        qo5 qo5Var;
        qo5 qo5Var2;
        qo5 qo5Var3;
        wr1 wr1Var;
        super.onAttachedToWindow();
        bw1 bw1Var = this.H0;
        if (!bw1Var.ob) {
            qo5Var = ((e) bw1Var).parentLayout;
            if (qo5Var != null) {
                qo5Var2 = ((e) bw1Var).parentLayout;
                if (((ActionBarLayout) qo5Var2).b) {
                    hb hbVar = this.I;
                    qo5Var3 = ((e) bw1Var).parentLayout;
                    hbVar.b = (FrameLayout) qo5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = bw1Var.m1;
        }
        this.I.c();
        bw1Var.a0.setAdjustPanLayoutHelper(this.I);
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && ((s87Var.g4() || s87.K4(s87Var.k)) && s87Var.T == 0 && s87.B0(s87Var.k) == bw1Var.l6)) {
            MediaController.y().r0(bw1Var.e6(false), bw1Var.M8, bw1Var.K8, true);
        }
        qe2 qe2Var = bw1Var.oa;
        if (qe2Var != null) {
            qe2Var.G.I();
            dm dmVar = qe2Var.l0;
            if (dmVar != null && (wr1Var = qe2Var.b0) != null) {
                dmVar.b(wr1Var);
            }
            ds7.f(qe2Var.f0).b(qe2Var, 2);
        }
        bw1Var.Wa.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        wr1 wr1Var;
        super.onDetachedFromWindow();
        this.I.d();
        bw1 bw1Var = this.H0;
        qe2 qe2Var = bw1Var.oa;
        if (qe2Var != null) {
            ds7.f(qe2Var.f0).n(qe2Var, 2);
            qe2Var.G.K();
            dm dmVar = qe2Var.l0;
            if (dmVar != null && (wr1Var = qe2Var.b0) != null) {
                dmVar.o(wr1Var);
            }
            qe2Var.R = 0.0f;
            qe2Var.Q = 0L;
            bw1Var.oa = null;
        }
        bw1Var.Wa.j();
        ol.d3(new rc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bw1 bw1Var;
        y81 y81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (y81Var = (bw1Var = this.H0).N2) != null && y81Var.a() && bw1Var.N2.getTag() != null) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        bw1 bw1Var = this.H0;
        rl0.d(bw1Var.R8, bw1Var.fragmentView);
        bw1Var.S8.d();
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
        bw1 bw1Var = this.H0;
        bw1Var.U9 = i2;
        bw1Var.N7();
        bw1Var.P7();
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
