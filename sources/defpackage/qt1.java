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
public final class qt1 extends jpa {
    public int g0;
    public int h0;
    public int i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public Paint n0;
    public int o0;
    public final ot1 p0;
    public final ot1 q0;
    public final RectF r0;
    public float s0;
    public float t0;
    public long u0;
    public boolean v0;
    public ColorDrawable w0;
    public final cv1 x0;

    public qt1(cv1 cv1Var, Context context, vl5 vl5Var) {
        super(context, vl5Var);
        this.x0 = cv1Var;
        this.g0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.p0 = new xj5(this) {
            public final qt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(hhb hhbVar, RectF rectF) {
                byte b = r2;
                hhbVar.b = true;
            }

            @Override
            public final void g(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.x0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.g(canvas, rectF);
                            return;
                        }
                        cv1Var2.A0.C1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cv1Var2.A0.getChildCount();
                            yq1 yq1Var = cv1Var2.A0;
                            if (i < childCount) {
                                View childAt = yq1Var.getChildAt(i);
                                if (!cv1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof ec2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        ec2 ec2Var = (ec2) childAt;
                                        if (ec2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, ec2Var.W);
                                            ec2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (ec2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(ec2Var.getX(), ec2Var.getY());
                                            ec2Var.i1(canvas);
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
                        cv1 cv1Var3 = qt1Var.x0;
                        RectF rectF2 = qt1Var.r0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.vd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, pqb.l0(pqb.p1(f * 0.85f, cv1Var3.getThemedColor(pqb.d6))));
                            }
                            uk0.b(qt1Var.p0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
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
                                        uk0.a(qt1Var2.q0, canvas, rectF, qt1Var2, qt1Var);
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
        this.q0 = new xj5(this) {
            public final qt1 b;

            {
                this.b = this;
            }

            @Override
            public final void a(hhb hhbVar, RectF rectF) {
                byte b = r2;
                hhbVar.b = true;
            }

            @Override
            public final void g(Canvas canvas, RectF rectF) {
                switch (r2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        cv1 cv1Var2 = this.b.x0;
                        if (cv1Var2.A0.c1() && cv1Var2.A0.getOverScrollMode() != 2) {
                            cv1Var2.A0.g(canvas, rectF);
                            return;
                        }
                        cv1Var2.A0.C1(canvas, rectF);
                        int i = 0;
                        while (true) {
                            int childCount = cv1Var2.A0.getChildCount();
                            yq1 yq1Var = cv1Var2.A0;
                            if (i < childCount) {
                                View childAt = yq1Var.getChildAt(i);
                                if (!cv1Var2.Xa(childAt, rectF)) {
                                    if (childAt instanceof ec2) {
                                        canvas.save();
                                        canvas.translate(childAt.getX(), childAt.getY());
                                        ec2 ec2Var = (ec2) childAt;
                                        if (ec2Var.L0()) {
                                            canvas.save();
                                            canvas.translate(0.0f, ec2Var.W);
                                            ec2Var.M0(canvas, true, false);
                                            canvas.restore();
                                        }
                                        canvas.restore();
                                        cv1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                        if (ec2Var.l2()) {
                                            canvas.save();
                                            canvas.translate(ec2Var.getX(), ec2Var.getY());
                                            ec2Var.i1(canvas);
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
                        cv1 cv1Var3 = qt1Var.x0;
                        RectF rectF2 = qt1Var.r0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, qt1Var.getWidth(), qt1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = cv1Var3.vd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, pqb.l0(pqb.p1(f * 0.85f, cv1Var3.getThemedColor(pqb.d6))));
                            }
                            uk0.b(qt1Var.p0, canvas, rectF, cv1Var3.A0, qt1Var, i2);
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
                                        uk0.a(qt1Var2.q0, canvas, rectF, qt1Var2, qt1Var);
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
        this.r0 = new RectF();
        this.I = new pt1(this, this);
    }

    public void setNonNoveTranslation(float f) {
        a aVar;
        int i;
        cv1 cv1Var = this.x0;
        cv1Var.m1.setTranslationY(f);
        aVar = ((e) cv1Var).actionBar;
        aVar.setTranslationY(0.0f);
        is1 is1Var = cv1Var.Nb;
        if (is1Var != null) {
            bs1 bs1Var = cv1Var.D1;
            if (bs1Var != null) {
                i = bs1Var.getCurrentHeight();
            } else {
                i = 0;
            }
            is1Var.setTranslationY(i);
        }
        jh5 jh5Var = cv1Var.L1;
        if (jh5Var != null) {
            jh5Var.setTranslationY(0.0f);
        }
        jh5 jh5Var2 = cv1Var.K1;
        if (jh5Var2 != null) {
            jh5Var2.setTranslationY(0.0f);
        }
        cv1Var.f1.setTranslationY(0.0f);
        cv1Var.R.setTranslationY(0.0f);
        cv1Var.U9 = 0.0f;
        cv1Var.V9 = 0.0f;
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
        cv1Var.N7();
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
        g41 g41Var = this.x0.Y1;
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
        cv1 cv1Var = this.x0;
        wxc wxcVar = cv1Var.Y;
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        j05 c = wxcVar.c(drawable);
        float B = gl.B(wxcVar.b(c));
        float B2 = gl.B(wxcVar.a(c));
        int i = 0;
        if (B <= 0.721f) {
            z = true;
        } else {
            z = false;
        }
        cv1Var.tc = z;
        if (B2 <= 0.9f) {
            z2 = true;
        } else {
            z2 = false;
        }
        cv1Var.uc = z2;
        cv1Var.N.a = c;
        o05 o05Var = cv1Var.J;
        if (o05Var != null) {
            Iterator it = o05Var.w.iterator();
            while (it.hasNext()) {
                hl0 hl0Var = ((jl0) it.next()).h0;
                if (hl0Var != null) {
                    hl0Var.h = true;
                }
            }
        }
        o05 o05Var2 = cv1Var.K;
        if (o05Var2 != null) {
            Iterator it2 = o05Var2.w.iterator();
            while (it2.hasNext()) {
                hl0 hl0Var2 = ((jl0) it2.next()).h0;
                if (hl0Var2 != null) {
                    hl0Var2.h = true;
                }
            }
        }
        mz1 mz1Var = cv1Var.Z;
        if (mz1Var != null) {
            if (cv1Var.T7()) {
                i = cv1Var.getThemedColor(pqb.va);
            }
            mz1Var.setOverlayColor(i);
            cv1Var.Z.invalidate();
        }
        ga2 ga2Var = cv1Var.U;
        if (ga2Var != null) {
            ga2Var.invalidate();
        }
        cv1Var.m1.invalidate();
        Iterator it3 = cv1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        cv1Var.checkSystemBarColors();
    }

    public final void Y(Canvas canvas, float f, ec2 ec2Var, int i) {
        float f2;
        int save = canvas.save();
        cv1 cv1Var = this.x0;
        float x = ec2Var.getX() + cv1Var.A0.getLeft();
        float y = ec2Var.getY() + cv1Var.A0.getY() + ec2Var.getPaddingTop();
        if (ec2Var.a()) {
            f2 = ec2Var.getAlpha();
        } else {
            f2 = 1.0f;
        }
        canvas.clipRect(cv1Var.A0.getLeft(), f, cv1Var.A0.getRight(), ((((cv1Var.A0.getY() + cv1Var.A0.getMeasuredHeight()) - cv1Var.Za) - cv1Var.w.e()) - cv1Var.pd) - gl.M(9.0f));
        canvas.translate(x, y);
        boolean z = true;
        ec2Var.setInvalidatesParent(true);
        if (i == 0) {
            ec2Var.A1(f2, canvas, true);
        } else if (i == 1) {
            ec2Var.h1(canvas, f2);
        } else if (i == 2) {
            if (ec2Var.getCurrentPosition() == null || (ec2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            ec2Var.Q0(f2, canvas, z);
        } else if (i == 3) {
            if (ec2Var.getCurrentPosition() == null || (ec2Var.getCurrentPosition().l & 1) != 0) {
                z = false;
            }
            ec2Var.V0(canvas, f2);
            if (!z) {
                ec2Var.q1(canvas, f2, null);
            }
        } else if (i == 4 && ((ec2Var.getCurrentPosition() == null || (ec2Var.getCurrentPosition().l & 1) != 0) && cv1Var.d9 != null)) {
            float f3 = (cv1Var.Y8 * cv1Var.b9) / 0.2f;
            canvas.save();
            ec2Var.u1(canvas, cv1Var.d9, f3, cv1Var.Z8);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            ec2Var.v1(this, canvas, cv1Var.e9, cv1Var.d9, f3);
            canvas.restore();
        }
        ec2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    public final boolean Z(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt1.Z(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public final boolean a0(View view) {
        if (view != this.M) {
            cv1 cv1Var = this.x0;
            if (view != cv1Var.N2 && view != cv1Var.F1 && view != cv1Var.K9 && view != cv1Var.Z && view != cv1Var.Z3 && view != cv1Var.n0 && !(view instanceof foa)) {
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
        cv1 cv1Var = this.x0;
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
        cv1 cv1Var = this.x0;
        if (cv1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            cv1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ms1 ms1Var;
        cv1 cv1Var = this.x0;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.f();
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && (ms1Var = cv1Var.db) != null && ms1Var.s) {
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
        cv1 cv1Var = this.x0;
        e3c e3cVar = cv1Var.n0;
        if (view != e3cVar && view != this.M && view != cv1Var.Z && !(view instanceof foa) && e3cVar != null) {
            f = e3cVar.getProgress() * cv1Var.n0.getContentWidth();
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
        return this.x0.A0.getBottom();
    }

    public cv1 getChatActivity() {
        return this.x0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.x0.getThemedColor(pqb.ua);
        ColorDrawable colorDrawable = this.w0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.w0 = new ColorDrawable(themedColor);
        }
        return this.w0;
    }

    @Override
    public int getKeyboardHeight() {
        if (this.x0.nb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override
    public float getListTranslationY() {
        return this.x0.A0.getTranslationY();
    }

    @Override
    public Drawable getNewDrawable() {
        cv1 cv1Var = this.x0;
        if (cv1Var.T7()) {
            return getCompactBackground();
        }
        Drawable l = cv1Var.Ca.l();
        if (l != null) {
            return l;
        }
        return super.getNewDrawable();
    }

    @Override
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.x0.Ca.g;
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
        return this.x0.A0.computeVerticalScrollOffset();
    }

    @Override
    public final void onAttachedToWindow() {
        vl5 vl5Var;
        vl5 vl5Var2;
        vl5 vl5Var3;
        yq1 yq1Var;
        super.onAttachedToWindow();
        cv1 cv1Var = this.x0;
        if (!cv1Var.nb) {
            vl5Var = ((e) cv1Var).parentLayout;
            if (vl5Var != null) {
                vl5Var2 = ((e) cv1Var).parentLayout;
                if (((ActionBarLayout) vl5Var2).b) {
                    gb gbVar = this.I;
                    vl5Var3 = ((e) cv1Var).parentLayout;
                    gbVar.b = (FrameLayout) vl5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        } else {
            this.I.b = cv1Var.m1;
        }
        this.I.c();
        cv1Var.a0.setAdjustPanLayoutHelper(this.I);
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && ((y57Var.g4() || y57.K4(y57Var.k)) && y57Var.T == 0 && y57.B0(y57Var.k) == cv1Var.l6)) {
            MediaController.z().t0(cv1Var.d6(false), cv1Var.L8, cv1Var.J8, true);
        }
        id2 id2Var = cv1Var.na;
        if (id2Var != null) {
            id2Var.G.I();
            vl vlVar = id2Var.l0;
            if (vlVar != null && (yq1Var = id2Var.b0) != null) {
                vlVar.b(yq1Var);
            }
            ep7.f(id2Var.f0).b(id2Var, 2);
        }
        cv1Var.Va.i();
    }

    @Override
    public final void onDetachedFromWindow() {
        yq1 yq1Var;
        super.onDetachedFromWindow();
        this.I.d();
        cv1 cv1Var = this.x0;
        id2 id2Var = cv1Var.na;
        if (id2Var != null) {
            ep7.f(id2Var.f0).n(id2Var, 2);
            id2Var.G.K();
            vl vlVar = id2Var.l0;
            if (vlVar != null && (yq1Var = id2Var.b0) != null) {
                vlVar.o(yq1Var);
            }
            id2Var.R = 0.0f;
            id2Var.Q = 0L;
            cv1Var.na = null;
        }
        cv1Var.Va.j();
        gl.d3(new jc((byte) 17));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cv1 cv1Var;
        b81 b81Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) == null && (b81Var = (cv1Var = this.x0).N2) != null && b81Var.a() && cv1Var.N2.getTag() != null) {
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
        cv1 cv1Var = this.x0;
        uk0.c(cv1Var.Q8, cv1Var.fragmentView);
        cv1Var.R8.d();
    }

    @Override
    public final void requestLayout() {
        if (this.x0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        cv1 cv1Var = this.x0;
        cv1Var.T9 = i2;
        cv1Var.N7();
        cv1Var.P7();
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
